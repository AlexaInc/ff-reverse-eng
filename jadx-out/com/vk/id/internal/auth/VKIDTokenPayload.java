package com.vk.id.internal.auth;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class VKIDTokenPayload {

    @org.jetbrains.annotations.NotNull
    private final java.lang.String accessToken;
    private final long expiresIn;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String idToken;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String refreshToken;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String scope;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String state;
    private final long userId;

    public VKIDTokenPayload(@org.jetbrains.annotations.NotNull java.lang.String accessToken, @org.jetbrains.annotations.NotNull java.lang.String refreshToken, @org.jetbrains.annotations.NotNull java.lang.String idToken, long j9, long j10, @org.jetbrains.annotations.NotNull java.lang.String state, @org.jetbrains.annotations.NotNull java.lang.String scope) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(refreshToken, "refreshToken");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(idToken, "idToken");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(state, "state");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(scope, "scope");
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.idToken = idToken;
        this.expiresIn = j9;
        this.userId = j10;
        this.state = state;
        this.scope = scope;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.vk.id.internal.auth.VKIDTokenPayload)) {
            return false;
        }
        com.vk.id.internal.auth.VKIDTokenPayload vKIDTokenPayload = (com.vk.id.internal.auth.VKIDTokenPayload) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.accessToken, vKIDTokenPayload.accessToken) && kotlin.jvm.internal.Intrinsics.a(this.refreshToken, vKIDTokenPayload.refreshToken) && kotlin.jvm.internal.Intrinsics.a(this.idToken, vKIDTokenPayload.idToken) && this.expiresIn == vKIDTokenPayload.expiresIn && this.userId == vKIDTokenPayload.userId && kotlin.jvm.internal.Intrinsics.a(this.state, vKIDTokenPayload.state) && kotlin.jvm.internal.Intrinsics.a(this.scope, vKIDTokenPayload.scope);
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getAccessToken() {
        return this.accessToken;
    }

    public final long getExpiresIn() {
        return this.expiresIn;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getIdToken() {
        return this.idToken;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getRefreshToken() {
        return this.refreshToken;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getScope() {
        return this.scope;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getState() {
        return this.state;
    }

    public final long getUserId() {
        return this.userId;
    }

    public int hashCode() {
        return (((((((((((this.accessToken.hashCode() * 31) + this.refreshToken.hashCode()) * 31) + this.idToken.hashCode()) * 31) + Y0.u.a(this.expiresIn)) * 31) + Y0.u.a(this.userId)) * 31) + this.state.hashCode()) * 31) + this.scope.hashCode();
    }

    @org.jetbrains.annotations.NotNull
    public java.lang.String toString() {
        return "VKIDTokenPayload(accessToken=" + this.accessToken + ", refreshToken=" + this.refreshToken + ", idToken=" + this.idToken + ", expiresIn=" + this.expiresIn + ", userId=" + this.userId + ", state=" + this.state + ", scope=" + this.scope + ")";
    }
}
