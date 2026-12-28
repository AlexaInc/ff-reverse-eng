package com.google.android.gms.fido.u2f.api.common;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes.dex */
public class RegisterResponseData extends com.google.android.gms.fido.u2f.api.common.ResponseData {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.u2f.api.common.RegisterResponseData> CREATOR = new com.google.android.gms.fido.u2f.api.common.i();

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f16509a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.fido.u2f.api.common.ProtocolVersion f16510b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f16511c;

    RegisterResponseData(byte[] bArr, java.lang.String str, java.lang.String str2) {
        this.f16509a = bArr;
        try {
            this.f16510b = com.google.android.gms.fido.u2f.api.common.ProtocolVersion.l(str);
            this.f16511c = str2;
        } catch (com.google.android.gms.fido.u2f.api.common.ProtocolVersion.a e9) {
            throw new java.lang.IllegalArgumentException(e9);
        }
    }

    public java.lang.String I2() {
        return this.f16511c;
    }

    public byte[] J2() {
        return this.f16509a;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.fido.u2f.api.common.RegisterResponseData)) {
            return false;
        }
        com.google.android.gms.fido.u2f.api.common.RegisterResponseData registerResponseData = (com.google.android.gms.fido.u2f.api.common.RegisterResponseData) obj;
        return z3.AbstractC3517i.a(this.f16510b, registerResponseData.f16510b) && java.util.Arrays.equals(this.f16509a, registerResponseData.f16509a) && z3.AbstractC3517i.a(this.f16511c, registerResponseData.f16511c);
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(this.f16510b, java.lang.Integer.valueOf(java.util.Arrays.hashCode(this.f16509a)), this.f16511c);
    }

    public java.lang.String toString() {
        g4.C1998g a9 = g4.AbstractC1999h.a(this);
        a9.b("protocolVersion", this.f16510b);
        g4.C c9 = g4.C.c();
        byte[] bArr = this.f16509a;
        a9.b("registerData", c9.d(bArr, 0, bArr.length));
        java.lang.String str = this.f16511c;
        if (str != null) {
            a9.b("clientDataString", str);
        }
        return a9.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.g(parcel, 2, J2(), false);
        A3.b.w(parcel, 3, this.f16510b.toString(), false);
        A3.b.w(parcel, 4, I2(), false);
        A3.b.b(parcel, a9);
    }
}
