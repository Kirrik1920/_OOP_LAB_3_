package com.kirik.lab3.logging;

import android.util.Log;

import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;

/**
 * Basic bridge from {@link java.util.logging.Logger} to Android's {@link Log}.
 */
public class AndroidLogHandler extends Handler {

    @Override
    public void publish(LogRecord record) {
        if (!isLoggable(record)) {
            return;
        }

        final String tag = record.getLoggerName() != null
                ? record.getLoggerName()
                : "Battleship";
        final String message = getFormatter() == null
                ? record.getMessage()
                : getFormatter().format(record);

        Log.println(mapLevel(record.getLevel()), sanitizeTag(tag), message);
    }

    @Override
    public void flush() {
        // Nothing to flush.
    }

    @Override
    public void close() throws SecurityException {
        // Nothing to close.
    }

    private int mapLevel(Level level) {
        if (level == null) {
            return Log.DEBUG;
        }
        if (level.intValue() >= Level.SEVERE.intValue()) {
            return Log.ERROR;
        }
        if (level.intValue() >= Level.WARNING.intValue()) {
            return Log.WARN;
        }
        if (level.intValue() >= Level.INFO.intValue()) {
            return Log.INFO;
        }
        return Log.DEBUG;
    }

    private String sanitizeTag(String tag) {
        if (tag.length() > 23) {
            return tag.substring(tag.length() - 23);
        }
        return tag;
    }
}


