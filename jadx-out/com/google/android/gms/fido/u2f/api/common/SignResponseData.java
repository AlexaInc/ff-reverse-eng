package com.google.android.gms.fido.u2f.api.common;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes.dex */
public class SignResponseData extends com.google.android.gms.fido.u2f.api.common.ResponseData {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.u2f.api.common.SignResponseData> CREATOR = new S3.b();

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f16523a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f16524b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f16525c;

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f16526d;

    public SignResponseData(byte[] bArr, java.lang.String str, byte[] bArr2, byte[] bArr3) {
        this.f16523a = (byte[]) z3.AbstractC3519k.l(bArr);
        this.f16524b = (java.lang.String) z3.AbstractC3519k.l(str);
        this.f16525c = (byte[]) z3.AbstractC3519k.l(bArr2);
        this.f16526d = (byte[]) z3.AbstractC3519k.l(bArr3);
    }

    public java.lang.String I2() {
        return this.f16524b;
    }

    public byte[] J2() {
        return this.f16523a;
    }

    public byte[] K2() {
        return this.f16525c;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.fido.u2f.api.common.SignResponseData)) {
            return false;
        }
        com.google.android.gms.fido.u2f.api.common.SignResponseData signResponseData = (com.google.android.gms.fido.u2f.api.common.SignResponseData) obj;
        return java.util.Arrays.equals(this.f16523a, signResponseData.f16523a) && z3.AbstractC3517i.a(this.f16524b, signResponseData.f16524b) && java.util.Arrays.equals(this.f16525c, signResponseData.f16525c) && java.util.Arrays.equals(this.f16526d, signResponseData.f16526d);
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Integer.valueOf(java.util.Arrays.hashCode(this.f16523a)), this.f16524b, java.lang.Integer.valueOf(java.util.Arrays.hashCode(this.f16525c)), java.lang.Integer.valueOf(java.util.Arrays.hashCode(this.f16526d)));
    }

    public java.lang.String toString() {
        g4.C1998g a9 = g4.AbstractC1999h.a(this);
        g4.C c9 = g4.C.c();
        byte[] bArr = this.f16523a;
        a9.b("keyHandle", c9.d(bArr, 0, bArr.length));
        a9.b("clientDataString", this.f16524b);
        g4.C c10 = g4.C.c();
        byte[] bArr2 = this.f16525c;
        a9.b("signatureData", c10.d(bArr2, 0, bArr2.length));
        g4.C c11 = g4.C.c();
        byte[] bArr3 = this.f16526d;
        a9.b("application", c11.d(bArr3, 0, bArr3.length));
        return a9.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.g(parcel, 2, J2(), false);
        A3.b.w(parcel, 3, I2(), false);
        A3.b.g(parcel, 4, K2(), false);
        A3.b.g(parcel, 5, this.f16526d, false);
        A3.b.b(parcel, a9);
    }
}
