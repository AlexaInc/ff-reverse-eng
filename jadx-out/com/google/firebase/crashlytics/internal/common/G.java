package com.google.firebase.crashlytics.internal.common;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class G {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f22024a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f22025b;

    public G(java.lang.String str, java.lang.String str2) {
        this.f22024a = str;
        this.f22025b = str2;
    }

    public final java.lang.String a() {
        return this.f22025b;
    }

    public final java.lang.String b() {
        return this.f22024a;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.google.firebase.crashlytics.internal.common.G)) {
            return false;
        }
        com.google.firebase.crashlytics.internal.common.G g9 = (com.google.firebase.crashlytics.internal.common.G) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.f22024a, g9.f22024a) && kotlin.jvm.internal.Intrinsics.a(this.f22025b, g9.f22025b);
    }

    public int hashCode() {
        java.lang.String str = this.f22024a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        java.lang.String str2 = this.f22025b;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public java.lang.String toString() {
        return "FirebaseInstallationId(fid=" + this.f22024a + ", authToken=" + this.f22025b + ')';
    }
}
