package com.beetalk.sdk.account.security.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class SecurityVerifierBindInfo {

    @org.jetbrains.annotations.NotNull
    private final java.lang.String email;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String emailToBe;
    private final boolean isInCoolDown;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String mobile;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String mobileToBe;
    private final long remainingCoolDownTime;

    private SecurityVerifierBindInfo(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, long j9, boolean z9) {
        this.mobile = str;
        this.email = str2;
        this.mobileToBe = str3;
        this.emailToBe = str4;
        this.remainingCoolDownTime = j9;
        this.isInCoolDown = z9;
    }

    public final java.lang.String a() {
        return this.email;
    }

    public final java.lang.String b() {
        return this.emailToBe;
    }

    public final java.lang.String c() {
        return this.mobile;
    }

    public final java.lang.String d() {
        return this.mobileToBe;
    }

    public final long e() {
        return this.remainingCoolDownTime;
    }

    public final boolean f() {
        return this.isInCoolDown;
    }

    public java.lang.String toString() {
        return "SecurityVerifierBindInfo(mobile='" + this.mobile + "', email='" + this.email + "', mobileToBe='" + this.mobileToBe + "', emailToBe='" + this.emailToBe + "', remainingCoolDownTime=" + this.remainingCoolDownTime + ", isInCoolDown=" + this.isInCoolDown + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SecurityVerifierBindInfo(@org.jetbrains.annotations.NotNull g1.b response) {
        this(response.f(), response.d(), response.g(), response.e(), response.h(), response.h() > 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(response, "response");
    }
}
