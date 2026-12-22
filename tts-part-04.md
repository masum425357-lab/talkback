        public void onStateChanged(@Nullable String utteranceId, int state) {
          if ((state == SpeechCachePlayer.STATE_START)) {
            utteranceProgressCallback.onStart(utteranceId);
          } else if (state == SpeechCachePlayer.STATE_READY) {
            utteranceProgressCallback.onAudioCacheAvailable(utteranceId);
          } else if (state == SpeechCachePlayer.STATE_COMPLETED) {
            // Consume the speeches with queue_MODE_ADD.
            List<SpeakRequest> suspendQueueCopy = new ArrayList<>(suspendQueue);
            suspendQueue.clear();
            for (SpeakRequest speakRequest : suspendQueueCopy) {
              LogUtils.d(TAG, "consume suspend queue speakRequest= %s: ", speakRequest);
              mHandler.post(
                  () -> {
                    if (isReady()) {
                      attemptSetLanguage(speakRequest.locale);
                      tts.speak(
                          speakRequest.text,
                          speakRequest.queueMode,
                          speakRequest.bundle,
                          utteranceId);
                    }
                  });
            }
            mHandler.onUtteranceCompleted(utteranceId, /* success= */ true);
          } else if (state == SpeechCachePlayer.STATE_STOPPED) {
            mHandler.onUtteranceCompleted(utteranceId, /* success= */ false);
          }
        }
      };

  private final List<SpeakRequest> suspendQueue = Collections.synchronizedList(new ArrayList<>());

  /**
   * Speaks the text with cache if possible, otherwiase fallback to {@link
   * TextToSpeech#speak(CharSequence, int, Bundle, String)}} and drop the suspend queue if needed.
   * If the queue mode is {@link TextToSpeech#QUEUE_ADD} and the cache is speaking, the speech will
   * be added to the {@link #suspendQueue} and speaks until the cache is spoken completed.
   *
   * @param utteranceId the id to know status of the utterance when the callback is called.
   * @param text the text to speak
   * @param queueMode The queue mode to use.
   * @param locale the locale to use
   * @param bundle The bundle to use.
   * @return The result of speaking the text.
   */
  private int speakWithCacheOrTts(
      String utteranceId, CharSequence text, int queueMode, Locale locale, Bundle bundle) {
    if (speechCacheManager == null) {
      return tts.speak(text, queueMode, bundle, utteranceId);
    }

    if (speechCacheManager.isSpeaking()) {
      if (queueMode == TextToSpeech.QUEUE_ADD) {
        LogUtils.d(TAG, "speakWithCacheOrTts -- speaking cache, play %s later", utteranceId);
        SpeakRequest speakRequest = new SpeakRequest(locale, text, queueMode, bundle, utteranceId);
        suspendQueue.add(speakRequest);
        return TextToSpeech.SUCCESS;
      } else {
        LogUtils.d(
            TAG,
            "speaking cache, speak %s now and clean queue size %s: ",
            utteranceId,
            suspendQueue.size());
        notifyInterruptedForSuspendQueue();
        // speak next speech immediately
        if (speechCacheManager.speakWithSpeechCachePlayer(
            utteranceId, queueMode, text, bundle, playbackStateListener, locale)) {
          tts.speak("", SPEECH_FLUSH_ALL, null);
          return TextToSpeech.SUCCESS;
        }
        LogUtils.d(TAG, "tts.speak, utteranceId =" + utteranceId);
        return tts.speak(text, queueMode, bundle, utteranceId);
      }
    } else {
      if (speechCacheManager.speakWithSpeechCachePlayer(
          utteranceId, queueMode, text, bundle, playbackStateListener, locale)) {
        tts.speak("", SPEECH_FLUSH_ALL, null);
        return TextToSpeech.SUCCESS;
      }
      LogUtils.d(TAG, "tts.speak, utteranceId =" + utteranceId);
      return tts.speak(text, queueMode, bundle, utteranceId);
    }
  }

  private void notifyInterruptedForSuspendQueue() {
    List<SpeakRequest> suspendQueueCopy = new ArrayList<>(suspendQueue);
    suspendQueue.clear();
    LogUtils.d(TAG, "notifyInterruptedForSuspendQueue suspendQueueCopy = %s", suspendQueueCopy);
    suspendQueueCopy.forEach(
        speakRequest -> utteranceProgressCallback.onStop(speakRequest.utteranceId, true));
  }

  /**
   * Flushes the TextToSpeech queue for fast speech queueing, needed only on Android M.
   * REFERTO
   */
  private void ensureQueueFlush() {
    if (BuildVersionUtils.isM()) {
      tts.speak("", TextToSpeech.QUEUE_FLUSH, null, null);
    }
  }

  /**
   * Try to switch the TTS engine.
   *
   * @param engine The package name of the desired TTS engine
   */
  private void setTtsEngine(String engine, boolean resetFailures) {
    if (resetFailures) {
      ttsFailures = 0;
    }

    // Always try to stop the current engine before switching.
    TextToSpeechUtils.attemptTtsShutdown(tts);
    TextToSpeechUtils.attemptTtsShutdown(tempTts);

    if (tempTts == null || tempTts.getLanguage() == null) {
      // The TTS instance is not existing or not responding, the service has likely stopped, so
      // dispose of our handle and create another one below.
      LogUtils.i(TAG, "Bad TextToSpeech instance detected. Re-creating.");
    } else {
      // We use the fact that a getLanguage() call should never return null unless there is a
      // failure talking to the service. This is tested on tv, but not on other platforms yet.
      LogUtils.e(TAG, "Can't start TTS engine %s while still loading previous engine", engine);
      return;
    }

    LogUtils.logWithLimit(
        TAG, Log.INFO, ttsFailures, MAX_LOG_MESSAGES, "Switching to TTS engine: %s", engine);

    tempTtsEngine = engine;
    tempTts = new TextToSpeech(context, mTtsChangeListener, engine);
  }

  /**
   * Assumes the current engine has failed and attempts to start the next available engine.
   *
   * @param failedEngine The package name of the engine to switch from.
   */
  private void attemptTtsFailover(String failedEngine) {
    LogUtils.logWithLimit(
        TAG,
        Log.ERROR,
        ttsFailures,
        MAX_LOG_MESSAGES,
        "Attempting TTS failover from %s",
        failedEngine);

    ttsFailures++;

    // If there is only one installed engine, or if the current engine
    // hasn't failed enough times, just restart the current engine.
    if ((installedTtsEngines.size() <= 1) || (ttsFailures < MAX_TTS_FAILURES)) {
      setTtsEngine(failedEngine, false);
      return;
    }

    // Move the engine to the back of the list.
    if (failedEngine != null) {
      installedTtsEngines.remove(failedEngine);
      installedTtsEngines.addLast(failedEngine);
    }

    // Try to use the first available TTS engine.
    final String nextEngine = installedTtsEngines.getFirst();

    setTtsEngine(nextEngine, true);
  }

  /**
   * Handles TTS engine initialization.
   *
   * @param status The status returned by the TTS engine.
   */
  @SuppressWarnings("deprecation")
  private void handleTtsInitialized(int status) {
    if (tempTts == null) {
      LogUtils.e(TAG, "Attempted to initialize TTS more than once!");
      return;
    }

    final TextToSpeech tempTts = this.tempTts;
    final String tempTtsEngine = this.tempTtsEngine;

    this.tempTts = null;
    this.tempTtsEngine = null;

    synchronized (ttsLock) {
      cachedTtsLocale = null;
    }

    if (status != TextToSpeech.SUCCESS) {
      attemptTtsFailover(tempTtsEngine);
      return;
    }

    final boolean isSwitchingEngines = (tts != null);

    if (isSwitchingEngines) {
      TextToSpeechUtils.attemptTtsShutdown(tts);
