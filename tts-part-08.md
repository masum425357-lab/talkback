    @Override
    public void onStop(String utteranceId, boolean interrupted) {
      if (speechCacheManager != null && speechCacheManager.handleOnStop(utteranceId, interrupted)) {
        return;
      }
      handleUtteranceCompleted(utteranceId, /* success= */ !interrupted);
    }

    @Override
    public void onError(String utteranceId) {
      if (speechCacheManager != null && speechCacheManager.handleOnError(utteranceId)) {
        return;
      }
      handleUtteranceCompleted(utteranceId, /* success= */ false);
    }

    @Override
    public void onDone(String utteranceId) {
      if (speechCacheManager != null && speechCacheManager.handleOnDone(utteranceId)) {
        return;
      }
      handleUtteranceCompleted(utteranceId, /* success= */ true);
    }
  }

  private final UtteranceProgressCallback utteranceProgressCallback =
      new UtteranceProgressCallback();

  /**
   * When changing TTS engines, switches the active TTS engine when the new engine is initialized.
   */
  private final OnInitListener mTtsChangeListener =
      new OnInitListener() {
        @Override
        public void onInit(int status) {
          mHandler.onTtsInitialized(status);
        }
      };

  /** Callbacks used to observe configuration changes. */
  private final ComponentCallbacks mComponentCallbacks =
      new ComponentCallbacks() {
        @Override
        public void onLowMemory() {
          // Do nothing.
        }

        @Override
        public void onConfigurationChanged(Configuration newConfig) {
          FailoverTextToSpeech.this.onConfigurationChanged(newConfig);
        }
      };

  /** {@link BroadcastReceiver} for detecting media mount and unmount. */
  private class MediaMountStateMonitor extends SameThreadBroadcastReceiver {
    private final IntentFilter mMediaIntentFilter;

    public MediaMountStateMonitor() {
      mMediaIntentFilter = new IntentFilter();
      mMediaIntentFilter.addAction(Intent.ACTION_MEDIA_MOUNTED);
      mMediaIntentFilter.addAction(Intent.ACTION_MEDIA_UNMOUNTED);
      mMediaIntentFilter.addDataScheme("file");
    }

    public IntentFilter getFilter() {
      return mMediaIntentFilter;
    }

    @Override
    public void onReceiveIntent(Intent intent) {
      final String action = intent.getAction();

      mHandler.onMediaStateChanged(action);
    }
  }

  /** Handler used to return to the main thread from the TTS thread. */
  private static class SpeechHandler extends WeakReferenceHandler<FailoverTextToSpeech> {
    /** Hand-off engine initialized. */
    private static final int MSG_INITIALIZED = 1;

    /** Hand-off utterance started. */
    private static final int MSG_UTTERANCE_STARTED = 2;

    /** Hand-off utterance completed. */
    private static final int MSG_UTTERANCE_COMPLETED = 3;

    /** Hand-off media state changes. */
    private static final int MSG_MEDIA_STATE_CHANGED = 4;

    /** Hand-off a range of utterance started. */
    private static final int MSG_UTTERANCE_RANGE_STARTED = 5;

    public SpeechHandler(FailoverTextToSpeech parent) {
      super(parent);
    }

    @SuppressWarnings("unchecked")
    @Override
    public void handleMessage(Message msg, FailoverTextToSpeech parent) {
      switch (msg.what) {
        case MSG_INITIALIZED -> parent.handleTtsInitialized(msg.arg1);
        case MSG_UTTERANCE_STARTED -> {
          long talkbackDelay = SystemClock.uptimeMillis() - msg.getWhen();
          parent.handleUtteranceStarted((String) msg.obj, talkbackDelay);
        }
        case MSG_UTTERANCE_COMPLETED -> {
          Pair<String, Boolean> data = (Pair<String, Boolean>) msg.obj;
          parent.handleUtteranceCompleted(
              /* utteranceId= */ data.first, /* success= */ data.second);
        }
        case MSG_MEDIA_STATE_CHANGED -> parent.handleMediaStateChanged((String) msg.obj);
        case MSG_UTTERANCE_RANGE_STARTED ->
            parent.handleUtteranceRangeStarted((String) msg.obj, msg.arg1, msg.arg2);
        default -> {}
      }
    }

    public void onTtsInitialized(int status) {
      obtainMessage(MSG_INITIALIZED, status, 0).sendToTarget();
    }

    public void onUtteranceStarted(String utteranceId) {
      obtainMessage(MSG_UTTERANCE_STARTED, utteranceId).sendToTarget();
    }

    public void onUtteranceRangeStarted(String utteranceId, int start, int end) {
      obtainMessage(MSG_UTTERANCE_RANGE_STARTED, start, end, utteranceId).sendToTarget();
    }

    public void onUtteranceCompleted(String utteranceId, boolean success) {
      obtainMessage(MSG_UTTERANCE_COMPLETED, Pair.create(utteranceId, success)).sendToTarget();
    }

    public void onMediaStateChanged(String action) {
      obtainMessage(MSG_MEDIA_STATE_CHANGED, action).sendToTarget();
    }
  }

  /** Listener for TTS events. */
  public interface FailoverTtsListener {
    /** Called after the class has initialized with a tts engine. */
    default void onTtsInitialized(boolean wasSwitchingEngines, String enginePackageName) {}

    /** Called before an utterance is sent to the TTS engine. */
    default void onBeforeUtteranceRequested(
        String utteranceId, UtteranceInfoCombo utteranceInfoCombo) {}

    /*
     * Called before an utterance starts speaking.
     */
    default void onUtteranceStarted(String utteranceId) {}

    /**
     * Called before an utterance starts speaking.
     *
     * @param delay The time (in milliseconds) elapsed between {@link
     *     UtteranceProgressListener#onStart(String)} invoked and the callback dispatched by {@link
     *     SpeechHandler}.
     */
    default void onUtteranceStarted(String utteranceId, long delay) {
      onUtteranceStarted(utteranceId);
    }

    /*
     * Called before speaking the range of an utterance.
     */
    void onUtteranceRangeStarted(String utteranceId, int start, int end);

    /*
     * Called after an utterance has completed speaking.
     */
    void onUtteranceCompleted(String utteranceId, boolean success);

    /** Called when the default pitch changes. */
    default void onDefaultPitchChanged(float pitch) {}

    /** Called when the default rate changes. */
    default void onDefaultRateChanged(float rate) {}
  }

  /** Details of the utterance that is sent to the TTS engine. */
  @AutoValue
  public abstract static class UtteranceInfoCombo {
    public abstract CharSequence text();

    public abstract @Nullable Locale locale();

    public abstract boolean isLocaleAttached();

    public abstract boolean isSeparatorInUtterance();

    public abstract boolean isAggressiveChunking();

    public abstract boolean flushGlobalTtsQueue();

    @ChangeLocaleAction
    public abstract int changeLocaleAction();

    public static Builder builder(
