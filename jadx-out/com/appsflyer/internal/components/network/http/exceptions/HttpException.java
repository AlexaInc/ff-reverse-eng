package com.appsflyer.internal.components.network.http.exceptions;

/* loaded from: /home/user/ff_apk/classes.dex */
public class HttpException extends java.io.IOException {
    private final com.appsflyer.internal.AFd1aSDK getMediationNetwork;

    public HttpException(@androidx.annotation.NonNull java.lang.Throwable th, @androidx.annotation.NonNull com.appsflyer.internal.AFd1aSDK aFd1aSDK) {
        super(th.getMessage(), th);
        this.getMediationNetwork = aFd1aSDK;
    }

    @androidx.annotation.NonNull
    public com.appsflyer.internal.AFd1aSDK getMetrics() {
        return this.getMediationNetwork;
    }
}
