package com.monogame.levelplay.utils;

import android.os.Handler;
import android.os.Looper;

import androidx.annotation.NonNull;

public final class MainThreadHandler {

    private final Handler handler = new Handler(Looper.getMainLooper());

    public void post(@NonNull Runnable runnable) {
        handler.post(runnable);
    }
}
