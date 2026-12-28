package com.google.firebase.platforminfo;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class a extends com.google.firebase.platforminfo.e {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f22481a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f22482b;

    a(java.lang.String str, java.lang.String str2) {
        if (str == null) {
            throw new java.lang.NullPointerException("Null libraryName");
        }
        this.f22481a = str;
        if (str2 == null) {
            throw new java.lang.NullPointerException("Null version");
        }
        this.f22482b = str2;
    }

    @Override // com.google.firebase.platforminfo.e
    public java.lang.String b() {
        return this.f22481a;
    }

    @Override // com.google.firebase.platforminfo.e
    public java.lang.String c() {
        return this.f22482b;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof com.google.firebase.platforminfo.e) {
            com.google.firebase.platforminfo.e eVar = (com.google.firebase.platforminfo.e) obj;
            if (this.f22481a.equals(eVar.b()) && this.f22482b.equals(eVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f22481a.hashCode() ^ 1000003) * 1000003) ^ this.f22482b.hashCode();
    }

    public java.lang.String toString() {
        return "LibraryVersion{libraryName=" + this.f22481a + ", version=" + this.f22482b + "}";
    }
}
