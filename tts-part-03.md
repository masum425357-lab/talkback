      primeTtsEngineInternal();
    }
  }

  private void primeTtsEngineInternal() {
    if (tts == null) {
      return;
    }
    try {
      File tempFile = File.createTempFile("tmpsynthesize", null, context.getCacheDir());
      tts.synthesizeToFile("1 2 3", null, tempFile, "tmpsynthesize");
      tempFile.deleteOnExit();
    } catch (IOException e) {
      LogUtils.w(TAG, "Exception during TTS init:", e);
    }
  }

  /**
   * Attempts to speak the specified text.
   *
   * @param text to speak, must be under 3999 chars.
   * @param locale language to speak with. Use default language if it's null.
   * @param pitch to speak text in.
   * @param rate to speak text in.
   * @param params to the TTS.
   * @param customFlags to adapt information such as performance features.
   * @param flushGlobalTtsQueue If the global TTS queue should be flushed.
   * @param eventId event id
   * @return The result of speaking the specified text.
   */
  private int trySpeak(
      CharSequence text,
      @Nullable Locale locale,
      float pitch,
      float rate,
      Map<String, String> params,
      Map<String, Integer> customFlags,
      int stream,
      float volume,
      boolean flushGlobalTtsQueue,
      EventId eventId) {
    if (tts == null) {
      return TextToSpeech.ERROR;
    }

    float effectivePitch = (pitch * defaultPitch);
    float effectiveRate;
    if (customFlags.containsKey(RATE_PARAMETER_TYPE)
        && customFlags.get(RATE_PARAMETER_TYPE) == ABSOLUTE) {
      effectiveRate = rate;
    } else {
      effectiveRate = rate * defaultRate;
    }

    synchronized (ttsLock) {
      String utteranceId = params.get(Engine.KEY_PARAM_UTTERANCE_ID);
      boolean isLocaleAttached = locale != null;
      Locale previousLocale = getUsedLocale();
      boolean changeLocale = false;
      int queueMode = flushGlobalTtsQueue ? SPEECH_FLUSH_ALL : QUEUE_ADD;
      if (isLocaleAttached
          && speechCacheManager != null
          && speechCacheManager.hasCache(
              utteranceId, text, locale, queueMode, effectivePitch, effectiveRate)) {
        LogUtils.d(TAG, "cached speech available, don't need to change locale");
      } else if (isLocaleAttached && !locale.equals(mLastUtteranceLocale)) {
        localeInUse = attemptSetLanguage(locale);
        if (localeInUse != null) {
          mLastUtteranceLocale = locale;
        }
        changeLocale = true;
      } else if (!isLocaleAttached && (mLastUtteranceLocale != null)) {
        localeInUse = ensureSupportedLocale();
        mLastUtteranceLocale = null;
        changeLocale = true;
      }
      int changeLocaleAction = Performance.CHANGE_LOCALE_NONE;
      if (changeLocale) {
        changeLocaleAction = getChangeLocaleAction(previousLocale);
      }
      UtteranceInfoCombo.Builder utteranceInfoCombo =
          UtteranceInfoCombo.builder(text, localeInUse, isLocaleAttached, changeLocaleAction)
              .setFlushGlobalTtsQueue(flushGlobalTtsQueue);

      if ((text instanceof Spannable spannable)) {
        IdentifierSpan[] identifierSpans =
            spannable.getSpans(0, text.length(), IdentifierSpan.class);
        if (identifierSpans.length > 0) {
          utteranceInfoCombo.setIsSeparatorInUtterance(true);
          for (IdentifierSpan identifierSpan : identifierSpans) {
            spannable.removeSpan(identifierSpan);
          }
        }
      }

      if (customFlags.get(AGGRESSIVE_CHUNK) != null
          && customFlags.get(AGGRESSIVE_CHUNK) == VALUE_ON) {
        utteranceInfoCombo.setIsAggressiveChunking(true);
      }
      UtteranceInfoCombo utteranceInfo = utteranceInfoCombo.build();
      for (FailoverTtsListener mListener : listeners) {
        mListener.onBeforeUtteranceRequested(utteranceId, utteranceInfo);
      }
      int result =
          speak(
              text,
              locale,
              params,
              utteranceId,
              effectivePitch,
              effectiveRate,
              stream,
              volume,
              utteranceInfo,
              eventId);

      if (result != TextToSpeech.SUCCESS) {
        localeInUse = ensureSupportedLocale();
      }

      LogUtils.d(TAG, "Speak call for %s returned %d", utteranceId, result);
      return result;
    }
  }

  @ChangeLocaleAction
  private int getChangeLocaleAction(Locale previousLocale) {
    if (Objects.equals(localeInUse, previousLocale)) {
      return Performance.CHANGE_LOCALE_SAME;
    }
    if (localeInUse == null) {
      return Performance.CHANGE_LOCALE_UNDEFINED;
    }
    if (previousLocale != null
        && Objects.equals(previousLocale.getLanguage(), localeInUse.getLanguage())) {
      return Performance.CHANGE_LOCALE_SAME_LANGUAGE;
    }
    return Performance.CHANGE_LOCALE_DIFFERENT;
  }

  private int speak(
      CharSequence text,
      Locale locale,
      Map<String, String> params,
      String utteranceId,
      float pitch,
      float rate,
      int stream,
      float volume,
      UtteranceInfoCombo utteranceInfoCombo,
      EventId eventId) {
    Bundle bundle = new Bundle();

    if (params != null) {
      for (String key : params.keySet()) {
        bundle.putString(key, params.get(key));
      }
    }

    bundle.putInt(SpeechParam.PITCH, (int) (pitch * 100));
    bundle.putInt(SpeechParam.RATE, (int) (rate * 100));
    bundle.putInt(Engine.KEY_PARAM_STREAM, stream);
    bundle.putFloat(SpeechParam.VOLUME, volume);
    // When the language in use in not available, TTS will use en-us as the fallback locale.
    bundle.putString(SpeechParam.FALLBACK_LOCALE, "true");

    ensureQueueFlush();

    int queueMode =
        utteranceInfoCombo.flushGlobalTtsQueue() ? SPEECH_FLUSH_ALL : TextToSpeech.QUEUE_ADD;

    // Track latency from event received to feedback queued.
    if (eventId != null && utteranceId != null) {
      Performance.getInstance().onFeedbackQueued(eventId, utteranceId, utteranceInfoCombo);
    }

    if (locale == null) {
      locale = getUsedLocale();
    }

    return speakWithCacheOrTts(utteranceId, text, queueMode, locale, bundle);
  }

  private Locale getUsedLocale() {
    synchronized (ttsLock) {
      return cachedTtsLocale;
    }
  }

  private final PlaybackStateListener playbackStateListener =
      new PlaybackStateListener() {
        @Override
        public void onStateChanged(@Nullable String utteranceId, int state) {
          if ((state == SpeechCachePlayer.STATE_START)) {
            utteranceProgressCallback.onStart(utteranceId);
          } else if (state == SpeechCachePlayer.STATE_READY) {
            utteranceProgressCallback.onAudioCacheAvailable(utteranceId);
          } else if (state == SpeechCachePlayer.STATE_COMPLETED) {
            // Consume the speeches with queue_MODE_ADD.
            List<SpeakRequest> suspendQueueCopy = new ArrayList<>(suspendQueue);
