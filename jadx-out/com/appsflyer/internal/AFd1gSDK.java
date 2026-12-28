package com.appsflyer.internal;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public enum AFd1gSDK {
    TEXT("text/plain"),
    JSON("application/json"),
    OCTET_STREAM("application/octet-stream"),
    XML("application/xml"),
    HTML("text/html"),
    FORM("application/x-www-form-urlencoded"),
    IMAGE_JPEG("image/jpeg"),
    IMAGE_PNG("image/png");


    @org.jetbrains.annotations.NotNull
    public final java.lang.String getCurrencyIso4217Code;

    AFd1gSDK(java.lang.String str) {
        this.getCurrencyIso4217Code = str;
    }
}
