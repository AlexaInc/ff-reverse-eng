package com.appsflyer.internal.components.network.http.exceptions;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ParsingException extends java.io.IOException {

    @androidx.annotation.NonNull
    private final com.appsflyer.internal.AFe1xSDK<java.lang.String> getCurrencyIso4217Code;

    public ParsingException(java.lang.String str, java.lang.Throwable th, @androidx.annotation.NonNull com.appsflyer.internal.AFe1xSDK<java.lang.String> aFe1xSDK) {
        super(str, th);
        this.getCurrencyIso4217Code = aFe1xSDK;
    }

    @androidx.annotation.NonNull
    public com.appsflyer.internal.AFe1xSDK<java.lang.String> getRawResponse() {
        return this.getCurrencyIso4217Code;
    }
}
