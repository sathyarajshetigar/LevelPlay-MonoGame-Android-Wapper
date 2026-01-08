package com.monogame.levelplay;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.monogame.levelplay.listeners.RewardedAdListener;

public final class RewardedAdWrapper {

    private static final String NOT_IMPLEMENTED = "RewardedAdWrapper is not implemented yet.";

    private final String adUnitId;
    private RewardedAdListener listener;

    public RewardedAdWrapper(@NonNull String adUnitId) {
        this.adUnitId = adUnitId;
    }

    public String getAdUnitId() {
        return adUnitId;
    }

    public void setListener(@Nullable RewardedAdListener listener) {
        this.listener = listener;
    }

    public boolean isAdReady() {
        return false;
    }

    public void loadAd() {
        throw new UnsupportedOperationException(NOT_IMPLEMENTED);
    }

    public void show(@NonNull android.app.Activity activity) {
        throw new UnsupportedOperationException(NOT_IMPLEMENTED);
    }

    public void show(@NonNull android.app.Activity activity, @NonNull String placementName) {
        throw new UnsupportedOperationException(NOT_IMPLEMENTED);
    }

    public static boolean isPlacementCapped(@NonNull String placementName) {
        throw new UnsupportedOperationException(NOT_IMPLEMENTED);
    }

    @Nullable
    public RewardedAdListener getListener() {
        return listener;
    }
}
