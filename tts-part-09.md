
    public static Builder builder(
        CharSequence text, @Nullable Locale locale, boolean isLocaleAttached) {
      return builder(text, locale, isLocaleAttached, Performance.CHANGE_LOCALE_NONE);
    }

    public static Builder builder(
        CharSequence text,
        @Nullable Locale locale,
        boolean isLocaleAttached,
        @ChangeLocaleAction int changeLocaleAction) {
      return new AutoValue_FailoverTextToSpeech_UtteranceInfoCombo.Builder()
          .setText(text)
          .setLocale(locale)
          .setIsLocaleAttached(isLocaleAttached)
          .setIsSeparatorInUtterance(false)
          .setIsAggressiveChunking(false)
          .setFlushGlobalTtsQueue(true)
          .setChangeLocaleAction(changeLocaleAction);
    }

    /** Builders of the utterance info combo. */
    @AutoValue.Builder
    public abstract static class Builder {
      public abstract Builder setText(CharSequence text);

      public abstract Builder setLocale(@Nullable Locale locale);

      public abstract Builder setIsLocaleAttached(boolean value);

      public abstract Builder setIsSeparatorInUtterance(boolean value);

      public abstract Builder setIsAggressiveChunking(boolean value);

      public abstract Builder setFlushGlobalTtsQueue(boolean value);

      public abstract Builder setChangeLocaleAction(@ChangeLocaleAction int changeLocaleAction);

      public abstract UtteranceInfoCombo build();
    }
  }

  /** Details of the utterance that is sent to the TTS engine. */
  public record SpeakRequest(
      Locale locale, CharSequence text, int queueMode, Bundle bundle, String utteranceId) {}

}
