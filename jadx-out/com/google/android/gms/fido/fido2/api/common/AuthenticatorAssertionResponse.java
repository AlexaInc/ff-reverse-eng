package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public class AuthenticatorAssertionResponse extends com.google.android.gms.fido.fido2.api.common.AuthenticatorResponse {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse> CREATOR = new com.google.android.gms.fido.fido2.api.common.p();

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f16338a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f16339b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f16340c;

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f16341d;

    /* renamed from: e, reason: collision with root package name */
    private final byte[] f16342e;

    AuthenticatorAssertionResponse(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.f16338a = (byte[]) z3.AbstractC3519k.l(bArr);
        this.f16339b = (byte[]) z3.AbstractC3519k.l(bArr2);
        this.f16340c = (byte[]) z3.AbstractC3519k.l(bArr3);
        this.f16341d = (byte[]) z3.AbstractC3519k.l(bArr4);
        this.f16342e = bArr5;
    }

    public byte[] I2() {
        return this.f16340c;
    }

    public byte[] J2() {
        return this.f16339b;
    }

    public byte[] K2() {
        return this.f16338a;
    }

    public byte[] L2() {
        return this.f16341d;
    }

    public byte[] M2() {
        return this.f16342e;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse)) {
            return false;
        }
        com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse authenticatorAssertionResponse = (com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse) obj;
        return java.util.Arrays.equals(this.f16338a, authenticatorAssertionResponse.f16338a) && java.util.Arrays.equals(this.f16339b, authenticatorAssertionResponse.f16339b) && java.util.Arrays.equals(this.f16340c, authenticatorAssertionResponse.f16340c) && java.util.Arrays.equals(this.f16341d, authenticatorAssertionResponse.f16341d) && java.util.Arrays.equals(this.f16342e, authenticatorAssertionResponse.f16342e);
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Integer.valueOf(java.util.Arrays.hashCode(this.f16338a)), java.lang.Integer.valueOf(java.util.Arrays.hashCode(this.f16339b)), java.lang.Integer.valueOf(java.util.Arrays.hashCode(this.f16340c)), java.lang.Integer.valueOf(java.util.Arrays.hashCode(this.f16341d)), java.lang.Integer.valueOf(java.util.Arrays.hashCode(this.f16342e)));
    }

    public java.lang.String toString() {
        g4.C1998g a9 = g4.AbstractC1999h.a(this);
        g4.C c9 = g4.C.c();
        byte[] bArr = this.f16338a;
        a9.b("keyHandle", c9.d(bArr, 0, bArr.length));
        g4.C c10 = g4.C.c();
        byte[] bArr2 = this.f16339b;
        a9.b("clientDataJSON", c10.d(bArr2, 0, bArr2.length));
        g4.C c11 = g4.C.c();
        byte[] bArr3 = this.f16340c;
        a9.b("authenticatorData", c11.d(bArr3, 0, bArr3.length));
        g4.C c12 = g4.C.c();
        byte[] bArr4 = this.f16341d;
        a9.b("signature", c12.d(bArr4, 0, bArr4.length));
        byte[] bArr5 = this.f16342e;
        if (bArr5 != null) {
            a9.b("userHandle", g4.C.c().d(bArr5, 0, bArr5.length));
        }
        return a9.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.g(parcel, 2, K2(), false);
        A3.b.g(parcel, 3, J2(), false);
        A3.b.g(parcel, 4, I2(), false);
        A3.b.g(parcel, 5, L2(), false);
        A3.b.g(parcel, 6, M2(), false);
        A3.b.b(parcel, a9);
    }
}
