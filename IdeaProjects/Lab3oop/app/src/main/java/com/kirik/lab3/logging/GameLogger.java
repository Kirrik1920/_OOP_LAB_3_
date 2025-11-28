package com.kirik.lab3.logging;

import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class GameLogger {

    private static final String ROOT_NAME = "Battleship";
    private static boolean initialized = false;

    private GameLogger() {
    }

    public static void init() {
        if (initialized) {
            return;
        }

        Logger rootLogger = Logger.getLogger(ROOT_NAME);
        rootLogger.setUseParentHandlers(false);

        for (Handler handler : rootLogger.getHandlers()) {
            rootLogger.removeHandler(handler);
        }

        AndroidLogHandler androidLogHandler = new AndroidLogHandler();
        androidLogHandler.setLevel(Level.ALL);
        rootLogger.addHandler(androidLogHandler);
        rootLogger.setLevel(Level.ALL);
        initialized = true;
    }

    public static Logger getLogger(Class<?> clazz) {
        return Logger.getLogger(ROOT_NAME + "." + clazz.getSimpleName());
    }
}


