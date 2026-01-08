package com.monogame.levelplay.listeners;

import androidx.annotation.NonNull;

import com.monogame.levelplay.models.AdError;
import com.monogame.levelplay.models.AdInfo;
import com.monogame.levelplay.models.Reward;

public interface RewardedAdListener {
    void onAdLoaded(@NonNull AdInfo adInfo);
    void onAdLoadFailed(@NonNull AdError error);
    void onAdDisplayed(@NonNull AdInfo adInfo);
    void onAdDisplayFailed(@NonNull AdError error, @NonNull AdInfo adInfo);
    void onAdClosed(@NonNull AdInfo adInfo);
    void onAdClicked(@NonNull AdInfo adInfo);
    void onAdRewarded(@NonNull Reward reward, @NonNull AdInfo adInfo);
    void onAdInfoChanged(@NonNull AdInfo adInfo);
}
