package com.monogame.levelplay.listeners;

import androidx.annotation.NonNull;

import com.monogame.levelplay.models.AdError;
import com.monogame.levelplay.models.AdInfo;

public interface BannerAdListener {
    void onAdLoaded(@NonNull AdInfo adInfo);
    void onAdLoadFailed(@NonNull AdError error);
    void onAdDisplayed(@NonNull AdInfo adInfo);
    void onAdDisplayFailed(@NonNull AdInfo adInfo, @NonNull AdError error);
    void onAdClicked(@NonNull AdInfo adInfo);
    void onAdExpanded(@NonNull AdInfo adInfo);
    void onAdCollapsed(@NonNull AdInfo adInfo);
    void onAdLeftApplication(@NonNull AdInfo adInfo);
}
