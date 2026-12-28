package com.facebook.login;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    private final com.facebook.AccessToken f14492a;

    /* renamed from: b, reason: collision with root package name */
    private final com.facebook.AuthenticationToken f14493b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.Set f14494c;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.Set f14495d;

    public y(com.facebook.AccessToken accessToken, com.facebook.AuthenticationToken authenticationToken, java.util.Set recentlyGrantedPermissions, java.util.Set recentlyDeniedPermissions) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(recentlyGrantedPermissions, "recentlyGrantedPermissions");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(recentlyDeniedPermissions, "recentlyDeniedPermissions");
        this.f14492a = accessToken;
        this.f14493b = authenticationToken;
        this.f14494c = recentlyGrantedPermissions;
        this.f14495d = recentlyDeniedPermissions;
    }

    public final com.facebook.AccessToken a() {
        return this.f14492a;
    }

    public final java.util.Set b() {
        return this.f14494c;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.facebook.login.y)) {
            return false;
        }
        com.facebook.login.y yVar = (com.facebook.login.y) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.f14492a, yVar.f14492a) && kotlin.jvm.internal.Intrinsics.a(this.f14493b, yVar.f14493b) && kotlin.jvm.internal.Intrinsics.a(this.f14494c, yVar.f14494c) && kotlin.jvm.internal.Intrinsics.a(this.f14495d, yVar.f14495d);
    }

    public int hashCode() {
        int hashCode = this.f14492a.hashCode() * 31;
        com.facebook.AuthenticationToken authenticationToken = this.f14493b;
        return ((((hashCode + (authenticationToken == null ? 0 : authenticationToken.hashCode())) * 31) + this.f14494c.hashCode()) * 31) + this.f14495d.hashCode();
    }

    public java.lang.String toString() {
        return "LoginResult(accessToken=" + this.f14492a + ", authenticationToken=" + this.f14493b + ", recentlyGrantedPermissions=" + this.f14494c + ", recentlyDeniedPermissions=" + this.f14495d + ")";
    }
}
