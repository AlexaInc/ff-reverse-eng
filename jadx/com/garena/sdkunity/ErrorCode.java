package com.garena.sdkunity;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public enum ErrorCode {
    SUCCESS(0, "no error"),
    REFRESH_TOKEN_FAILED(2006, "Token refreshed failed"),
    NETWORK_EXCEPTION(2008, "Network error."),
    ACCESS_TOKEN_INVALID_GRANT(2017, "Access token invalid grant"),
    ERROR_USER_BANNED(2018, "User banned");


    /* renamed from: a, reason: collision with root package name */
    private final String f12241a;

    /* renamed from: b, reason: collision with root package name */
    private final int f12242b;

    ErrorCode(int i5, String str) {
        this.f12241a = str;
        this.f12242b = i5;
    }

    public int getCode() {
        return this.f12242b;
    }
}
