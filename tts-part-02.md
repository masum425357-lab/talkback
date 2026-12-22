      Map<String, Integer> customFlags,
      int stream,
      float volume,
      boolean preventDeviceSleep,
      boolean flushGlobalTtsQueue,
      EventId eventId) {
    String utteranceId = params.get(Engine.KEY_PARAM_UTTERANCE_ID);
    addRecentUtteranceId(utteranceId);

    // Handle empty text immediately.
    if (TextUtils.isEmpty(text)) {
      mHandler.onUtteranceCompleted(params.get(Engine.KEY_PARAM_UTTERANCE_ID), /* success= */ true);
      return;
    }

    int result;

    volume *= calculateVolumeAdjustment();

    if (preventDeviceSleep && wakeLock != null && !wakeLock.isHeld()) {
      wakeLock.acquire(10 * 60 * 1000L /*10 minutes*/);
    }

    Exception failureException = null;
    try {
      result =
          trySpeak(
              text,
              locale,
              pitch,
              rate,
              params,
              customFlags,
              stream,
              volume,
              flushGlobalTtsQueue,
              eventId);
    } catch (Exception e) {
      failureException = e;
      result = TextToSpeech.ERROR;
      allowDeviceSleep();
    }

    if (result == TextToSpeech.ERROR) {
      attemptTtsFailover(ttsEngine);
    }

    if ((result != TextToSpeech.SUCCESS) && params.containsKey(Engine.KEY_PARAM_UTTERANCE_ID)) {
      if (failureException != null) {
        LogUtils.w(TAG, "Failed to speak %s due to an exception", text);
        failureException.printStackTrace();
      } else {
        LogUtils.w(TAG, "Failed to speak %s", text);
      }

      mHandler.onUtteranceCompleted(params.get(Engine.KEY_PARAM_UTTERANCE_ID), /* success= */ true);
    }
  }

  /** Adjust volume if we are in a phone call and speaking with phone audio stream */
  private float calculateVolumeAdjustment() {
    float multiple = 1.0f;

    // Accessibility services will eventually have their own audio stream, making this
    // adjustment unnecessary.
    if (!BuildVersionUtils.isAtLeastN()) {

      // If we are in a phone call...
      // (Phone call state is often reported late, missing the first utterance.)
      if (telephonyManager != null) {
        int callState = telephonyManager.getCallState();
        if (callState != TelephonyManager.CALL_STATE_IDLE) {
          // find audio stream volumes
          if (audioManager != null) {
            int volumeMusic = audioManager.getStreamVolume(AudioManager.STREAM_MUSIC);
            if (volumeMusic <= 0) {
              return 0.0f;
            }
            int volumeVoice = audioManager.getStreamVolume(AudioManager.STREAM_VOICE_CALL);
            int maxVolMusic = audioManager.getStreamMaxVolume(AudioManager.STREAM_MUSIC);
            int maxVolVoice = audioManager.getStreamMaxVolume(AudioManager.STREAM_VOICE_CALL);
            float volumeMusicFrac =
                (maxVolMusic <= 0) ? -1.0f : (float) volumeMusic / (float) maxVolMusic;
            float volumeVoiceCallFrac =
                (maxVolVoice <= 0) ? -1.0f : (float) volumeVoice / (float) maxVolVoice;
            // If phone volume is higher than talkback/media volume...
            if (0.0f <= volumeMusicFrac && volumeMusicFrac < volumeVoiceCallFrac) {
              // Reduce effective volume closer to media volume.
              // The UI volume seekbars have an exponential effect on volume,
              // but text-to-speech volume multiple has a linear effect.
              // So take the Nth root of the volume difference to reduce speech
              // volume multiplier exponentially, to match the volume seekbar effect.
              float diff = volumeVoiceCallFrac - volumeMusicFrac;
              float numberDoublingSteps = diff / VOLUME_FRAC_PER_DOUBLING;
              multiple = (float) Math.pow(2.0f, -numberDoublingSteps);
            }
          }
        }
      }
    }
    return multiple;
  }

  /** Releases the {@link WakeLock} */
  private void allowDeviceSleep() {
    allowDeviceSleep(null);
  }

  private void allowDeviceSleep(@Nullable String completedUtteranceId) {
    if (wakeLock != null && wakeLock.isHeld()) {
      boolean isRecent = recentUtteranceIds.contains(completedUtteranceId);
      boolean isLast = Objects.equals(recentUtteranceIds.peekLast(), completedUtteranceId);
      if (completedUtteranceId == null || isLast || !isRecent) {
        try {
          wakeLock.release();
        } catch (RuntimeException unused) {
          // Ignore: already released by timeout.
          // TODO: Log this exception from GoogleLogger.
        }
      }
    }
  }

  private void addRecentUtteranceId(String utteranceId) {
    recentUtteranceIds.add(utteranceId);
    while (recentUtteranceIds.size() > 10) {
      recentUtteranceIds.poll();
    }
  }

  @VisibleForTesting
  public List<String> getRecentUtteranceIds() {
    return Collections.unmodifiableList(new ArrayList<>(recentUtteranceIds));
  }

  /** Stops speech from all applications. No utterance callbacks will be sent. */
  public void stopAll() {
    try {
      allowDeviceSleep();
      ensureQueueFlush();
      tts.speak("", SPEECH_FLUSH_ALL, null);
    } catch (Exception e) {
      // Don't care, we're not speaking.
    }
  }

  /** Stops all speech that originated from TalkBack. No utterance callbacks will be sent. */
  public void stopFromTalkBack() {
    try {
      allowDeviceSleep();
      tts.speak("", TextToSpeech.QUEUE_FLUSH, null);
    } catch (Exception e) {
      // Don't care, we're not speaking.
    }
  }

  /**
   * Unregisters receivers, observers, and shuts down the text-to-speech engine. No calls should be
   * made to this object after calling this method.
   */
  public void shutdown() {
    allowDeviceSleep();
    context.unregisterReceiver(mediaStateMonitor);
    unregisterGoogleTtsFixCallbacks();
    mHandler.removeCallbacksAndMessages(null);

    resolver.unregisterContentObserver(mSynthObserver);
    resolver.unregisterContentObserver(mPitchObserver);
    resolver.unregisterContentObserver(mRateObserver);

    TextToSpeechUtils.attemptTtsShutdown(tts);
    tts = null;

    TextToSpeechUtils.attemptTtsShutdown(tempTts);
    tempTts = null;
    if (speechCacheManager != null) {
      speechCacheManager.shutDown();
    }
  }

  /**
   * Primes the TTS engine for the selected voice. This is recommended to minimize latency on first
   * synthesis.
   */
  public void primeTtsEngine() {
    if (tts == null) {
      addListener(
          new FailoverTtsListener() {
            @Override
            public void onTtsInitialized(boolean wasSwitchingEngines, String enginePackageName) {
              primeTtsEngineInternal();
            }

            @Override
            public void onUtteranceRangeStarted(String utteranceId, int start, int end) {}

            @Override
            public void onUtteranceCompleted(String utteranceId, boolean success) {}
          });
    } else {
