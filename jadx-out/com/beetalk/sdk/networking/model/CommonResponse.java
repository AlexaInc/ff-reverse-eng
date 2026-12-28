package com.beetalk.sdk.networking.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public class CommonResponse {

    @com.google.gson.annotations.SerializedName("result")
    private final int code;

    @com.google.gson.annotations.SerializedName("error")
    @org.jetbrains.annotations.NotNull
    private java.lang.String error = "";

    public CommonResponse() {
        java.lang.Integer b9 = com.garena.pay.android.l.ERROR.b();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(b9, "getCode(...)");
        this.code = b9.intValue();
    }

    public final int a() {
        return this.code;
    }

    public final java.lang.String b() {
        return this.error;
    }

    public final boolean c() {
        int i9 = this.code;
        java.lang.Integer b9 = com.garena.pay.android.l.SUCCESS.b();
        return b9 != null && i9 == b9.intValue();
    }
}
