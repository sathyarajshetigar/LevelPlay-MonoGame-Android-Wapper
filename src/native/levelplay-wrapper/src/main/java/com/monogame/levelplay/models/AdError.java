package com.monogame.levelplay.models;

public final class AdError {

    private final int errorCode;
    private final String errorMessage;

    public AdError(int errorCode, String errorMessage) {
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
    }

    public int getErrorCode() {
        return errorCode;
    }

    public String getErrorMessage() {
        return errorMessage;
    }
}
