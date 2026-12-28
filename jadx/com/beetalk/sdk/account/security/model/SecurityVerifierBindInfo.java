package com.beetalk.sdk.account.security.model;

import g1.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class SecurityVerifierBindInfo {

    @NotNull
    private final String email;

    @NotNull
    private final String emailToBe;
    private final boolean isInCoolDown;

    @NotNull
    private final String mobile;

    @NotNull
    private final String mobileToBe;
    private final long remainingCoolDownTime;

    private SecurityVerifierBindInfo(String str, String str2, String str3, String str4, long j5, boolean z5) {
        this.mobile = str;
        this.email = str2;
        this.mobileToBe = str3;
        this.emailToBe = str4;
        this.remainingCoolDownTime = j5;
        this.isInCoolDown = z5;
    }

    public final String a() {
        return this.email;
    }

    public final String b() {
        return this.emailToBe;
    }

    public final String c() {
        return this.mobile;
    }

    public final String d() {
        return this.mobileToBe;
    }

    public final long e() {
        return this.remainingCoolDownTime;
    }

    public final boolean f() {
        return this.isInCoolDown;
    }

    public String toString() {
        return "SecurityVerifierBindInfo(mobile='" + this.mobile + "', email='" + this.email + "', mobileToBe='" + this.mobileToBe + "', emailToBe='" + this.emailToBe + "', remainingCoolDownTime=" + this.remainingCoolDownTime + ", isInCoolDown=" + this.isInCoolDown + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SecurityVerifierBindInfo(@NotNull b bVar) {
        this(bVar.f(), bVar.d(), bVar.g(), bVar.e(), bVar.h(), bVar.h() > 0);
        Intrinsics.checkNotNullParameter(bVar, "response");
    }
}
