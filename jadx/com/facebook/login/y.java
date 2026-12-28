package com.facebook.login;

import com.facebook.AccessToken;
import com.facebook.AuthenticationToken;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    private final AccessToken f11409a;

    /* renamed from: b, reason: collision with root package name */
    private final AuthenticationToken f11410b;

    /* renamed from: c, reason: collision with root package name */
    private final Set f11411c;

    /* renamed from: d, reason: collision with root package name */
    private final Set f11412d;

    public y(AccessToken accessToken, AuthenticationToken authenticationToken, Set set, Set set2) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(set, "recentlyGrantedPermissions");
        Intrinsics.checkNotNullParameter(set2, "recentlyDeniedPermissions");
        this.f11409a = accessToken;
        this.f11410b = authenticationToken;
        this.f11411c = set;
        this.f11412d = set2;
    }

    public final AccessToken a() {
        return this.f11409a;
    }

    public final Set b() {
        return this.f11411c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return Intrinsics.a(this.f11409a, yVar.f11409a) && Intrinsics.a(this.f11410b, yVar.f11410b) && Intrinsics.a(this.f11411c, yVar.f11411c) && Intrinsics.a(this.f11412d, yVar.f11412d);
    }

    public int hashCode() {
        int hashCode = this.f11409a.hashCode() * 31;
        AuthenticationToken authenticationToken = this.f11410b;
        return ((((hashCode + (authenticationToken == null ? 0 : authenticationToken.hashCode())) * 31) + this.f11411c.hashCode()) * 31) + this.f11412d.hashCode();
    }

    public String toString() {
        return "LoginResult(accessToken=" + this.f11409a + ", authenticationToken=" + this.f11410b + ", recentlyGrantedPermissions=" + this.f11411c + ", recentlyDeniedPermissions=" + this.f11412d + ")";
    }
}
