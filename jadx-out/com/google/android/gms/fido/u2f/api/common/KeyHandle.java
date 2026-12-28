package com.google.android.gms.fido.u2f.api.common;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes.dex */
public class KeyHandle extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.u2f.api.common.KeyHandle> CREATOR = new com.google.android.gms.fido.u2f.api.common.e();

    /* renamed from: a, reason: collision with root package name */
    private final int f16488a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f16489b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.fido.u2f.api.common.ProtocolVersion f16490c;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.List f16491d;

    KeyHandle(int i9, byte[] bArr, java.lang.String str, java.util.List list) {
        this.f16488a = i9;
        this.f16489b = bArr;
        try {
            this.f16490c = com.google.android.gms.fido.u2f.api.common.ProtocolVersion.l(str);
            this.f16491d = list;
        } catch (com.google.android.gms.fido.u2f.api.common.ProtocolVersion.a e9) {
            throw new java.lang.IllegalArgumentException(e9);
        }
    }

    public byte[] I2() {
        return this.f16489b;
    }

    public com.google.android.gms.fido.u2f.api.common.ProtocolVersion J2() {
        return this.f16490c;
    }

    public java.util.List K2() {
        return this.f16491d;
    }

    public int L2() {
        return this.f16488a;
    }

    public boolean equals(java.lang.Object obj) {
        java.util.List list;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.fido.u2f.api.common.KeyHandle)) {
            return false;
        }
        com.google.android.gms.fido.u2f.api.common.KeyHandle keyHandle = (com.google.android.gms.fido.u2f.api.common.KeyHandle) obj;
        if (!java.util.Arrays.equals(this.f16489b, keyHandle.f16489b) || !this.f16490c.equals(keyHandle.f16490c)) {
            return false;
        }
        java.util.List list2 = this.f16491d;
        if (list2 == null && keyHandle.f16491d == null) {
            return true;
        }
        return list2 != null && (list = keyHandle.f16491d) != null && list2.containsAll(list) && keyHandle.f16491d.containsAll(this.f16491d);
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Integer.valueOf(java.util.Arrays.hashCode(this.f16489b)), this.f16490c, this.f16491d);
    }

    public java.lang.String toString() {
        java.util.List list = this.f16491d;
        return java.lang.String.format("{keyHandle: %s, version: %s, transports: %s}", com.google.android.gms.common.util.c.a(this.f16489b), this.f16490c, list == null ? "null" : list.toString());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, L2());
        A3.b.g(parcel, 2, I2(), false);
        A3.b.w(parcel, 3, this.f16490c.toString(), false);
        A3.b.A(parcel, 4, K2(), false);
        A3.b.b(parcel, a9);
    }
}
