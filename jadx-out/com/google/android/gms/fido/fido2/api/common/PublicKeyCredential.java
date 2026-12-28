package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public class PublicKeyCredential extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.PublicKeyCredential> CREATOR = new com.google.android.gms.fido.fido2.api.common.d();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f16383a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f16384b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f16385c;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.AuthenticatorAttestationResponse f16386d;

    /* renamed from: e, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse f16387e;

    /* renamed from: f, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.AuthenticatorErrorResponse f16388f;

    /* renamed from: g, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.AuthenticationExtensionsClientOutputs f16389g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f16390h;

    PublicKeyCredential(java.lang.String str, java.lang.String str2, byte[] bArr, com.google.android.gms.fido.fido2.api.common.AuthenticatorAttestationResponse authenticatorAttestationResponse, com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse authenticatorAssertionResponse, com.google.android.gms.fido.fido2.api.common.AuthenticatorErrorResponse authenticatorErrorResponse, com.google.android.gms.fido.fido2.api.common.AuthenticationExtensionsClientOutputs authenticationExtensionsClientOutputs, java.lang.String str3) {
        boolean z9 = true;
        if ((authenticatorAttestationResponse == null || authenticatorAssertionResponse != null || authenticatorErrorResponse != null) && ((authenticatorAttestationResponse != null || authenticatorAssertionResponse == null || authenticatorErrorResponse != null) && (authenticatorAttestationResponse != null || authenticatorAssertionResponse != null || authenticatorErrorResponse == null))) {
            z9 = false;
        }
        z3.AbstractC3519k.a(z9);
        this.f16383a = str;
        this.f16384b = str2;
        this.f16385c = bArr;
        this.f16386d = authenticatorAttestationResponse;
        this.f16387e = authenticatorAssertionResponse;
        this.f16388f = authenticatorErrorResponse;
        this.f16389g = authenticationExtensionsClientOutputs;
        this.f16390h = str3;
    }

    public java.lang.String I2() {
        return this.f16390h;
    }

    public com.google.android.gms.fido.fido2.api.common.AuthenticationExtensionsClientOutputs J2() {
        return this.f16389g;
    }

    public java.lang.String K2() {
        return this.f16383a;
    }

    public byte[] L2() {
        return this.f16385c;
    }

    public java.lang.String M2() {
        return this.f16384b;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.fido.fido2.api.common.PublicKeyCredential)) {
            return false;
        }
        com.google.android.gms.fido.fido2.api.common.PublicKeyCredential publicKeyCredential = (com.google.android.gms.fido.fido2.api.common.PublicKeyCredential) obj;
        return z3.AbstractC3517i.a(this.f16383a, publicKeyCredential.f16383a) && z3.AbstractC3517i.a(this.f16384b, publicKeyCredential.f16384b) && java.util.Arrays.equals(this.f16385c, publicKeyCredential.f16385c) && z3.AbstractC3517i.a(this.f16386d, publicKeyCredential.f16386d) && z3.AbstractC3517i.a(this.f16387e, publicKeyCredential.f16387e) && z3.AbstractC3517i.a(this.f16388f, publicKeyCredential.f16388f) && z3.AbstractC3517i.a(this.f16389g, publicKeyCredential.f16389g) && z3.AbstractC3517i.a(this.f16390h, publicKeyCredential.f16390h);
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(this.f16383a, this.f16384b, this.f16385c, this.f16387e, this.f16386d, this.f16388f, this.f16389g, this.f16390h);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 1, K2(), false);
        A3.b.w(parcel, 2, M2(), false);
        A3.b.g(parcel, 3, L2(), false);
        A3.b.u(parcel, 4, this.f16386d, i9, false);
        A3.b.u(parcel, 5, this.f16387e, i9, false);
        A3.b.u(parcel, 6, this.f16388f, i9, false);
        A3.b.u(parcel, 7, J2(), i9, false);
        A3.b.w(parcel, 8, I2(), false);
        A3.b.b(parcel, a9);
    }
}
