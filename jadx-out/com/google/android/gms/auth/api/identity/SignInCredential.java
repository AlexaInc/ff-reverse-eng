package com.google.android.gms.auth.api.identity;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes.dex */
public final class SignInCredential extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.auth.api.identity.SignInCredential> CREATOR = new com.google.android.gms.auth.api.identity.k();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f15608a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f15609b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f15610c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f15611d;

    /* renamed from: e, reason: collision with root package name */
    private final android.net.Uri f15612e;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.String f15613f;

    /* renamed from: g, reason: collision with root package name */
    private final java.lang.String f15614g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f15615h;

    /* renamed from: i, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.PublicKeyCredential f15616i;

    SignInCredential(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, android.net.Uri uri, java.lang.String str5, java.lang.String str6, java.lang.String str7, com.google.android.gms.fido.fido2.api.common.PublicKeyCredential publicKeyCredential) {
        this.f15608a = (java.lang.String) z3.AbstractC3519k.l(str);
        this.f15609b = str2;
        this.f15610c = str3;
        this.f15611d = str4;
        this.f15612e = uri;
        this.f15613f = str5;
        this.f15614g = str6;
        this.f15615h = str7;
        this.f15616i = publicKeyCredential;
    }

    public java.lang.String I2() {
        return this.f15611d;
    }

    public java.lang.String J2() {
        return this.f15610c;
    }

    public java.lang.String K2() {
        return this.f15614g;
    }

    public java.lang.String L2() {
        return this.f15608a;
    }

    public java.lang.String M2() {
        return this.f15613f;
    }

    public java.lang.String N2() {
        return this.f15615h;
    }

    public android.net.Uri O2() {
        return this.f15612e;
    }

    public com.google.android.gms.fido.fido2.api.common.PublicKeyCredential P2() {
        return this.f15616i;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.auth.api.identity.SignInCredential)) {
            return false;
        }
        com.google.android.gms.auth.api.identity.SignInCredential signInCredential = (com.google.android.gms.auth.api.identity.SignInCredential) obj;
        return z3.AbstractC3517i.a(this.f15608a, signInCredential.f15608a) && z3.AbstractC3517i.a(this.f15609b, signInCredential.f15609b) && z3.AbstractC3517i.a(this.f15610c, signInCredential.f15610c) && z3.AbstractC3517i.a(this.f15611d, signInCredential.f15611d) && z3.AbstractC3517i.a(this.f15612e, signInCredential.f15612e) && z3.AbstractC3517i.a(this.f15613f, signInCredential.f15613f) && z3.AbstractC3517i.a(this.f15614g, signInCredential.f15614g) && z3.AbstractC3517i.a(this.f15615h, signInCredential.f15615h) && z3.AbstractC3517i.a(this.f15616i, signInCredential.f15616i);
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(this.f15608a, this.f15609b, this.f15610c, this.f15611d, this.f15612e, this.f15613f, this.f15614g, this.f15615h, this.f15616i);
    }

    public java.lang.String k() {
        return this.f15609b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 1, L2(), false);
        A3.b.w(parcel, 2, k(), false);
        A3.b.w(parcel, 3, J2(), false);
        A3.b.w(parcel, 4, I2(), false);
        A3.b.u(parcel, 5, O2(), i9, false);
        A3.b.w(parcel, 6, M2(), false);
        A3.b.w(parcel, 7, K2(), false);
        A3.b.w(parcel, 8, N2(), false);
        A3.b.u(parcel, 9, P2(), i9, false);
        A3.b.b(parcel, a9);
    }
}
