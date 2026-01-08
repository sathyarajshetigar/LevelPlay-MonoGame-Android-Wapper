package com.monogame.levelplay;

import android.content.Context;

import androidx.annotation.NonNull;

import com.monogame.levelplay.listeners.InitListener;

/**
 * Entry point used by the Android binding library to access LevelPlay SDK features.
 */
public final class LevelPlayBridge {

    private static final String NOT_IMPLEMENTED = "LevelPlay bridge is not implemented yet.";

    private final Context applicationContext;

    public LevelPlayBridge(@NonNull Context context) {
        this.applicationContext = context.getApplicationContext();
    }

    public void initialize(@NonNull String appKey, String userId, InitListener listener) {
        throw new UnsupportedOperationException(NOT_IMPLEMENTED);
    }

    public void setConsent(boolean consent) {
        throw new UnsupportedOperationException(NOT_IMPLEMENTED);
    }

    public void setDoNotSell(boolean doNotSell) {
        throw new UnsupportedOperationException(NOT_IMPLEMENTED);
    }

    public void setIsChildDirected(boolean childDirected) {
        throw new UnsupportedOperationException(NOT_IMPLEMENTED);
    }

    public void setMetaData(@NonNull String key, @NonNull String value) {
        throw new UnsupportedOperationException(NOT_IMPLEMENTED);
    }

    public void onResume() {
        throw new UnsupportedOperationException(NOT_IMPLEMENTED);
    }

    public void onPause() {
        throw new UnsupportedOperationException(NOT_IMPLEMENTED);
    }

    public Context getApplicationContext() {
        return applicationContext;
    }
}
