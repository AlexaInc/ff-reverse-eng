package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public class AuthenticatorAttestationResponse extends com.google.android.gms.fido.fido2.api.common.AuthenticatorResponse {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.AuthenticatorAttestationResponse> CREATOR = new com.google.android.gms.fido.fido2.api.common.q();

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f16343a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f16344b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f16345c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String[] f16346d;

    AuthenticatorAttestationResponse(byte[] bArr, byte[] bArr2, byte[] bArr3, java.lang.String[] strArr) {
        this.f16343a = (byte[]) z3.AbstractC3519k.l(bArr);
        this.f16344b = (byte[]) z3.AbstractC3519k.l(bArr2);
        this.f16345c = (byte[]) z3.AbstractC3519k.l(bArr3);
        this.f16346d = (java.lang.String[]) z3.AbstractC3519k.l(strArr);
    }

    public byte[] I2() {
        return this.f16345c;
    }

    public byte[] J2() {
        return this.f16344b;
    }

    public byte[] K2() {
        return this.f16343a;
    }

    public java.lang.String[] L2() {
        return this.f16346d;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.fido.fido2.api.common.AuthenticatorAttestationResponse)) {
            return false;
        }
        com.google.android.gms.fido.fido2.api.common.AuthenticatorAttestationResponse authenticatorAttestationResponse = (com.google.android.gms.fido.fido2.api.common.AuthenticatorAttestationResponse) obj;
        return java.util.Arrays.equals(this.f16343a, authenticatorAttestationResponse.f16343a) && java.util.Arrays.equals(this.f16344b, authenticatorAttestationResponse.f16344b) && java.util.Arrays.equals(this.f16345c, authenticatorAttestationResponse.f16345c);
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Integer.valueOf(java.util.Arrays.hashCode(this.f16343a)), java.lang.Integer.valueOf(java.util.Arrays.hashCode(this.f16344b)), java.lang.Integer.valueOf(java.util.Arrays.hashCode(this.f16345c)));
    }

    public java.lang.String toString() {
        g4.C1998g a9 = g4.AbstractC1999h.a(this);
        g4.C c9 = g4.C.c();
        byte[] bArr = this.f16343a;
        a9.b("keyHandle", c9.d(bArr, 0, bArr.length));
        g4.C c10 = g4.C.c();
        byte[] bArr2 = this.f16344b;
        a9.b("clientDataJSON", c10.d(bArr2, 0, bArr2.length));
        g4.C c11 = g4.C.c();
        byte[] bArr3 = this.f16345c;
        a9.b("attestationObject", c11.d(bArr3, 0, bArr3.length));
        a9.b("transports", java.util.Arrays.toString(this.f16346d));
        return a9.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.g(parcel, 2, K2(), false);
        A3.b.g(parcel, 3, J2(), false);
        A3.b.g(parcel, 4, I2(), false);
        A3.b.x(parcel, 5, L2(), false);
        A3.b.b(parcel, a9);
    }
}
