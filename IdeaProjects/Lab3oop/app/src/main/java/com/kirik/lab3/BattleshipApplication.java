package com.kirik.lab3;

import android.app.Application;

import com.kirik.lab3.i18n.LanguageManager;
import com.kirik.lab3.logging.GameLogger;

public class BattleshipApplication extends Application {

    @Override
    public void onCreate() {
        super.onCreate();
        GameLogger.init();
        LanguageManager.applyStoredLanguage(this);
    }
}

