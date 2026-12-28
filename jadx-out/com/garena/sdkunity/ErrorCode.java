package com.garena.sdkunity;

/* loaded from: /home/user/ff_apk/classes.dex */
public enum ErrorCode {
    SUCCESS(0, "no error"),
    REFRESH_TOKEN_FAILED(2006, "Token refreshed failed"),
    NETWORK_EXCEPTION(2008, "Network error."),
    ACCESS_TOKEN_INVALID_GRANT(2017, "Access token invalid grant"),
    ERROR_USER_BANNED(2018, "User banned");


    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f15324a;

    /* renamed from: b, reason: collision with root package name */
    private final int f15325b;

    ErrorCode(int i9, java.lang.String str) {
        this.f15324a = str;
        this.f15325b = i9;
    }

    public int getCode() {
        return this.f15325b;
    }
}
