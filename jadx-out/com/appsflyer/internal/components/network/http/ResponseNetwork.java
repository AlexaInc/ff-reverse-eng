package com.appsflyer.internal.components.network.http;

/* loaded from: /home/user/ff_apk/classes.dex */
public interface ResponseNetwork<Body> {
    @androidx.annotation.NonNull
    Body getBody();

    java.util.List<java.lang.String> getHeaderField(java.lang.String str);

    int getStatusCode();

    boolean isSuccessful();
}
