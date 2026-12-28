package com.beetalk.sdk.account.security.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class SwapTokenInfo {

    @org.jetbrains.annotations.NotNull
    private final java.lang.String openId;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String token;

    private SwapTokenInfo(java.lang.String str, java.lang.String str2) {
        this.token = str;
        this.openId = str2;
    }

    public final java.lang.String a() {
        return this.openId;
    }

    public final java.lang.String b() {
        return this.token;
    }

    public java.lang.String toString() {
        return "SwapTokenInfo(token: " + this.token + ", openId: " + this.openId + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwapTokenInfo(@org.jetbrains.annotations.NotNull g1.e response) {
        this(response.e(), response.d());
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(response, "response");
    }
}
