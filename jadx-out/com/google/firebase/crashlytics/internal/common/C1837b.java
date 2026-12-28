package com.google.firebase.crashlytics.internal.common;

/* renamed from: com.google.firebase.crashlytics.internal.common.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
final class C1837b extends com.google.firebase.crashlytics.internal.common.H.a {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f22054a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f22055b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f22056c;

    C1837b(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        if (str == null) {
            throw new java.lang.NullPointerException("Null crashlyticsInstallId");
        }
        this.f22054a = str;
        this.f22055b = str2;
        this.f22056c = str3;
    }

    @Override // com.google.firebase.crashlytics.internal.common.H.a
    public java.lang.String c() {
        return this.f22054a;
    }

    @Override // com.google.firebase.crashlytics.internal.common.H.a
    public java.lang.String d() {
        return this.f22056c;
    }

    @Override // com.google.firebase.crashlytics.internal.common.H.a
    public java.lang.String e() {
        return this.f22055b;
    }

    public boolean equals(java.lang.Object obj) {
        java.lang.String str;
        java.lang.String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof com.google.firebase.crashlytics.internal.common.H.a) {
            com.google.firebase.crashlytics.internal.common.H.a aVar = (com.google.firebase.crashlytics.internal.common.H.a) obj;
            if (this.f22054a.equals(aVar.c()) && ((str = this.f22055b) != null ? str.equals(aVar.e()) : aVar.e() == null) && ((str2 = this.f22056c) != null ? str2.equals(aVar.d()) : aVar.d() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (this.f22054a.hashCode() ^ 1000003) * 1000003;
        java.lang.String str = this.f22055b;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        java.lang.String str2 = this.f22056c;
        return hashCode2 ^ (str2 != null ? str2.hashCode() : 0);
    }

    public java.lang.String toString() {
        return "InstallIds{crashlyticsInstallId=" + this.f22054a + ", firebaseInstallationId=" + this.f22055b + ", firebaseAuthenticationToken=" + this.f22056c + "}";
    }
}
