package com.monogame.levelplay.listeners;

import androidx.annotation.NonNull;

import com.monogame.levelplay.models.AdError;

public interface InitListener {
    void onInitializationComplete();
    void onInitializationFailed(@NonNull AdError error);
}
