package com.google.android.gms.fido.u2f.api.common;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes.dex */
public class RegisterRequest extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.u2f.api.common.RegisterRequest> CREATOR = new com.google.android.gms.fido.u2f.api.common.g();

    /* renamed from: a, reason: collision with root package name */
    private final int f16497a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.fido.u2f.api.common.ProtocolVersion f16498b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f16499c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f16500d;

    RegisterRequest(int i9, java.lang.String str, byte[] bArr, java.lang.String str2) {
        this.f16497a = i9;
        try {
            this.f16498b = com.google.android.gms.fido.u2f.api.common.ProtocolVersion.l(str);
            this.f16499c = bArr;
            this.f16500d = str2;
        } catch (com.google.android.gms.fido.u2f.api.common.ProtocolVersion.a e9) {
            throw new java.lang.IllegalArgumentException(e9);
        }
    }

    public java.lang.String I2() {
        return this.f16500d;
    }

    public byte[] J2() {
        return this.f16499c;
    }

    public int K2() {
        return this.f16497a;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.fido.u2f.api.common.RegisterRequest)) {
            return false;
        }
        com.google.android.gms.fido.u2f.api.common.RegisterRequest registerRequest = (com.google.android.gms.fido.u2f.api.common.RegisterRequest) obj;
        if (!java.util.Arrays.equals(this.f16499c, registerRequest.f16499c) || this.f16498b != registerRequest.f16498b) {
            return false;
        }
        java.lang.String str = this.f16500d;
        if (str == null) {
            if (registerRequest.f16500d != null) {
                return false;
            }
        } else if (!str.equals(registerRequest.f16500d)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int hashCode = ((java.util.Arrays.hashCode(this.f16499c) + 31) * 31) + this.f16498b.hashCode();
        java.lang.String str = this.f16500d;
        return (hashCode * 31) + (str == null ? 0 : str.hashCode());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, K2());
        A3.b.w(parcel, 2, this.f16498b.toString(), false);
        A3.b.g(parcel, 3, J2(), false);
        A3.b.w(parcel, 4, I2(), false);
        A3.b.b(parcel, a9);
    }
}
