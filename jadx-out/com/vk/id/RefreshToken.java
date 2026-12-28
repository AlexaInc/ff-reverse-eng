package com.vk.id;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class RefreshToken {
    private final java.util.Set<java.lang.String> scopes;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String token;

    public RefreshToken(@org.jetbrains.annotations.NotNull java.lang.String token, java.util.Set<java.lang.String> set) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(token, "token");
        this.token = token;
        this.scopes = set;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.Intrinsics.a(com.vk.id.RefreshToken.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.Intrinsics.d(obj, "null cannot be cast to non-null type com.vk.id.RefreshToken");
        com.vk.id.RefreshToken refreshToken = (com.vk.id.RefreshToken) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.token, refreshToken.token) && kotlin.jvm.internal.Intrinsics.a(this.scopes, refreshToken.scopes);
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getToken() {
        return this.token;
    }

    public int hashCode() {
        int hashCode = this.token.hashCode() * 31;
        java.util.Set<java.lang.String> set = this.scopes;
        return hashCode + (set != null ? set.hashCode() : 0);
    }
}
