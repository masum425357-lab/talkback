   * difference of STREAM_MUSIC vs STREAM_VOICE_CALL.
   *
   * <p>On nexus 6, volume doubles every 11% volume seekbar step. On samsung s5, volume doubles
   * every 27% volume step. Setting adjustment too aggressively (too low) causes effective volume to
   * go down when call volume is higher -- the call volume seekbar would work in reverse for
   * TalkBack speech. Setting this adjustment too conservatively (too high) causes the original
   * volume jump to continue, though in lesser degree.
   */
  private static final float VOLUME_FRAC_PER_DOUBLING = 0.25f;

  /**
   * {@link BroadcastReceiver} for determining changes in the media state used for switching the TTS
   * engine.
   */
  private final MediaMountStateMonitor mediaStateMonitor = new MediaMountStateMonitor();

  /** A list of installed TTS engines. */
  private final LinkedList<String> installedTtsEngines = new LinkedList<>();

  private final Context context;
  private final ContentResolver resolver;

  /** The TTS engine. */
  private TextToSpeech tts;

  /** The engine loaded into the current TTS. */
  private String ttsEngine;

  /** The number of time the current TTS has failed consecutively. */
  private int ttsFailures;

  /** The package name of the preferred TTS engine. */
  private String defaultTtsEngine;

  /** The package name of the system TTS engine. */
  private String systemTtsEngine;

  /** A temporary TTS used for switching engines. */
  private @Nullable TextToSpeech tempTts;

  /** The engine loading into the temporary TTS. */
  private @Nullable String tempTtsEngine;

  /** The rate adjustment specified in {@link Settings}. */
  private float defaultRate;

  /** The pitch adjustment specified in {@link Settings}. */
  private float defaultPitch;

  private final List<FailoverTtsListener> listeners = new ArrayList<>();

  /** Wake lock for keeping the device unlocked while reading */
  private WakeLock wakeLock;

  private final AudioManager audioManager;
  private final TelephonyManager telephonyManager;

  private boolean shouldHandleTtsCallbackInHandlerThread = true;

  /**
   * A buffer of N most recent utterance ids, used to ensure that a recent utterance's completion
   * handler does not unlock a WakeLock used by the currently speaking utterance.
   */
  private final Deque<String> recentUtteranceIds =
      new ConcurrentLinkedDeque<>(); // may contain nulls

  private final @Nullable SpeechCacheManager speechCacheManager;

  public FailoverTextToSpeech(Context context) {
    this(context, /* enableSpeechCache= */ false);
  }

  /**
   * Constructs a {@link FailoverTextToSpeech} instance.
   *
   * @param context the context to use
   * @param enableSpeechCache whether to enable local speech cache
   */
  public FailoverTextToSpeech(Context context, boolean enableSpeechCache) {
    this.context = context;
    ContextCompat.registerReceiver(
        context, mediaStateMonitor, mediaStateMonitor.getFilter(), RECEIVER_EXPORTED);
    if (enableSpeechCache) {
      HandlerThread handlerThread =
          new HandlerThread("SpeechCacheManager", Process.THREAD_PRIORITY_AUDIO);
      handlerThread.start();
      Looper looper = handlerThread.getLooper();
      speechCacheManager = new SpeechCacheManager(context, looper);
    } else {
      speechCacheManager = null;
    }

    final Uri defaultSynth = Secure.getUriFor(Secure.TTS_DEFAULT_SYNTH);
    final Uri defaultPitch = Secure.getUriFor(Secure.TTS_DEFAULT_PITCH);
    final Uri defaultRate = Secure.getUriFor(Secure.TTS_DEFAULT_RATE);

    resolver = context.getContentResolver();
    resolver.registerContentObserver(defaultSynth, false, mSynthObserver);
    resolver.registerContentObserver(defaultPitch, false, mPitchObserver);
    resolver.registerContentObserver(defaultRate, false, mRateObserver);

    registerGoogleTtsFixCallbacks();

    updateDefaultPitch();
    updateDefaultRate();

    // Updating the default engine reloads the list of installed engines and
    // the system engine. This also loads the default engine.
    updateDefaultEngine();

    // connect to system services
    initWakeLock(context);
    audioManager = (AudioManager) this.context.getSystemService(Context.AUDIO_SERVICE);
    telephonyManager = (TelephonyManager) this.context.getSystemService(Context.TELEPHONY_SERVICE);
  }

  @VisibleForTesting(otherwise = VisibleForTesting.NONE)
  protected @Nullable Looper getSpeechCacheManagerLooper() {
    return speechCacheManager == null ? null : speechCacheManager.getLooper();
  }

  /** Separate function for overriding in unit tests, because WakeLock cannot be mocked. */
  protected void initWakeLock(Context context) {
    wakeLock =
        ((PowerManager) context.getSystemService(Context.POWER_SERVICE))
            .newWakeLock(PowerManager.SCREEN_DIM_WAKE_LOCK | PowerManager.ON_AFTER_RELEASE, TAG);
  }

  /**
   * Adds a new listener for changes in speaking state.
   *
   * @param listener The listener to add.
   */
  public void addListener(FailoverTtsListener listener) {
    listeners.add(listener);
  }

  /**
   * Removes the given listener.
   *
   * @param listener The listener to remove.
   */
  public void removeListener(FailoverTtsListener listener) {
    listeners.remove(listener);
  }

  /**
   * Whether the text-to-speech engine is ready to speak.
   *
   * @return {@code true} if calling {@link #speak} is expected to succeed.
   */
  public boolean isReady() {
    return (tts != null);
  }

  /**
   * Returns the label for the current text-to-speech engine.
   *
   * @return The localized name of the current engine.
   */
  public @Nullable CharSequence getEngineLabel() {
    return TextToSpeechUtils.getLabelForEngine(context, ttsEngine);
  }

  /**
   * Returns the {@link TextToSpeech} instance that is currently being used as the engine.
   *
   * @return The engine instance.
   */
  @SuppressWarnings("UnusedDeclaration") // Used by analytics
  public TextToSpeech getEngineInstance() {
    return tts;
  }

  /**
   * Sets whether to handle TTS callback in handler thread. If {@code false}, the callback will be
   * handled in binder thread.
   */
  public void setHandleTtsCallbackInHandlerThread(boolean shouldHandleTtsCallbackInHandlerThread) {
    this.shouldHandleTtsCallbackInHandlerThread = shouldHandleTtsCallbackInHandlerThread;
  }

  /**
   * Speak the specified text.
   *
   * @param text The text to speak.
   * @param locale Language of the text.
   * @param pitch The pitch adjustment, in the range [0 ... 1].
   * @param rate The rate adjustment, in the range [0 ... 1].
   * @param params The parameters to pass to the text-to-speech engine.
   * @param customFlags to adapt information such as performance features.
   * @param flushGlobalTtsQueue Whether to flush the global TTS queue.
   * @param eventId {@link EventTypeId}
   */
  public void speak(
      CharSequence text,
      @Nullable Locale locale,
      float pitch,
      float rate,
      Map<String, String> params,
