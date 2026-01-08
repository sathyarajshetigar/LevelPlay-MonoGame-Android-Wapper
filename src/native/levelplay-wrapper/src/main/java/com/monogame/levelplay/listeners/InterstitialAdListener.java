package com.monogame.levelplay.listeners;

import androidx.annotation.NonNull;

import com.monogame.levelplay.models.AdError;
import com.monogame.levelplay.models.AdInfo;

public interface InterstitialAdListener {
    void onAdLoaded(@NonNull AdInfo adInfo);
    void onAdLoadFailed(@NonNull AdError error);
    void onAdDisplayed(@NonNull AdInfo adInfo);
    void onAdDisplayFailed(@NonNull AdError error, @NonNull AdInfo adInfo);
    void onAdClosed(@NonNull AdInfo adInfo);
    void onAdClicked(@NonNull AdInfo adInfo);
    void onAdInfoChanged(@NonNull AdInfo adInfo);
}
