package com.monogame.levelplay.models;

import androidx.annotation.Nullable;

public final class AdInfo {

    private final String adUnitId;
    private final String adFormat;
    private final String adNetwork;
    private final String adNetworkData;
    private final Double revenue;
    private final String precision;
    private final String encryptedCpm;

    public AdInfo(
            String adUnitId,
            String adFormat,
            String adNetwork,
            @Nullable String adNetworkData,
            @Nullable Double revenue,
            @Nullable String precision,
            @Nullable String encryptedCpm) {
        this.adUnitId = adUnitId;
        this.adFormat = adFormat;
        this.adNetwork = adNetwork;
        this.adNetworkData = adNetworkData;
        this.revenue = revenue;
        this.precision = precision;
        this.encryptedCpm = encryptedCpm;
    }

    public String getAdUnitId() {
        return adUnitId;
    }

    public String getAdFormat() {
        return adFormat;
    }

    public String getAdNetwork() {
        return adNetwork;
    }

    @Nullable
    public String getAdNetworkData() {
        return adNetworkData;
    }

    @Nullable
    public Double getRevenue() {
        return revenue;
    }

    @Nullable
    public String getPrecision() {
        return precision;
    }

    @Nullable
    public String getEncryptedCpm() {
        return encryptedCpm;
    }
}
