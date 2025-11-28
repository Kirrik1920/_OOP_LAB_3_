package com.kirik.lab3.i18n;

import android.content.Context;
import android.content.SharedPreferences;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;

import java.util.Locale;

public final class LanguageManager {

    private static final String PREFS_NAME = "lab3oop.prefs";
    private static final String KEY_LANGUAGE = "app_language";

    private LanguageManager() {
    }

    public static void applyStoredLanguage(Context context) {
        String languageTag = getCurrentLanguageTag(context);
        AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(languageTag));
    }

    public static void changeLanguage(Context context, String languageTag) {
        SharedPreferences preferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        preferences.edit().putString(KEY_LANGUAGE, languageTag).apply();
        AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(languageTag));
    }

    public static String getCurrentLanguageTag(Context context) {
        SharedPreferences preferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        return preferences.getString(KEY_LANGUAGE, Locale.getDefault().toLanguageTag());
    }
}


