package com.appsflyer;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public interface AppsFlyerInAppPurchaseValidationCallback {
    void onInAppPurchaseValidationError(@org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, ? extends java.lang.Object> map);

    void onInAppPurchaseValidationFinished(@org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, ? extends java.lang.Object> map);
}
