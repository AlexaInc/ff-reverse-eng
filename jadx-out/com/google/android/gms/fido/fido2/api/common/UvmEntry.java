package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public class UvmEntry extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.UvmEntry> CREATOR = new com.google.android.gms.fido.fido2.api.common.m();

    /* renamed from: a, reason: collision with root package name */
    private final int f16443a;

    /* renamed from: b, reason: collision with root package name */
    private final short f16444b;

    /* renamed from: c, reason: collision with root package name */
    private final short f16445c;

    UvmEntry(int i9, short s9, short s10) {
        this.f16443a = i9;
        this.f16444b = s9;
        this.f16445c = s10;
    }

    public short I2() {
        return this.f16444b;
    }

    public short J2() {
        return this.f16445c;
    }

    public int K2() {
        return this.f16443a;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.fido.fido2.api.common.UvmEntry)) {
            return false;
        }
        com.google.android.gms.fido.fido2.api.common.UvmEntry uvmEntry = (com.google.android.gms.fido.fido2.api.common.UvmEntry) obj;
        return this.f16443a == uvmEntry.f16443a && this.f16444b == uvmEntry.f16444b && this.f16445c == uvmEntry.f16445c;
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Integer.valueOf(this.f16443a), java.lang.Short.valueOf(this.f16444b), java.lang.Short.valueOf(this.f16445c));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, K2());
        A3.b.v(parcel, 2, I2());
        A3.b.v(parcel, 3, J2());
        A3.b.b(parcel, a9);
    }
}
