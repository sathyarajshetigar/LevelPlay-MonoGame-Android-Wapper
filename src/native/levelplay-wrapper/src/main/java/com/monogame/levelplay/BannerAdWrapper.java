package com.monogame.levelplay;

import android.content.Context;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.monogame.levelplay.listeners.BannerAdListener;

public final class BannerAdWrapper {

    private static final String NOT_IMPLEMENTED = "BannerAdWrapper is not implemented yet.";

    private final Context context;
    private final String adUnitId;
    private BannerAdListener listener;
    private View bannerView;

    public BannerAdWrapper(@NonNull Context context, @NonNull String adUnitId) {
        this.context = context.getApplicationContext();
        this.adUnitId = adUnitId;
    }

    public String getAdUnitId() {
        return adUnitId;
    }

    @Nullable
    public View getBannerView() {
        return bannerView;
    }

    public void setListener(@Nullable BannerAdListener listener) {
        this.listener = listener;
    }

    public void setAdSize(@NonNull BannerSize size) {
        throw new UnsupportedOperationException(NOT_IMPLEMENTED);
    }

    public void setPlacementName(@NonNull String placementName) {
        throw new UnsupportedOperationException(NOT_IMPLEMENTED);
    }

    public void loadAd() {
        throw new UnsupportedOperationException(NOT_IMPLEMENTED);
    }

    public void pauseAutoRefresh() {
        throw new UnsupportedOperationException(NOT_IMPLEMENTED);
    }

    public void resumeAutoRefresh() {
        throw new UnsupportedOperationException(NOT_IMPLEMENTED);
    }

    public void destroy() {
        throw new UnsupportedOperationException(NOT_IMPLEMENTED);
    }

    public enum BannerSize {
        BANNER,
        LARGE,
        MEDIUM_RECTANGLE
    }
}
