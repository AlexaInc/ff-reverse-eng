package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzbf extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements java.lang.Iterable<java.lang.String> {
    public static final android.os.Parcelable.Creator<com.google.android.gms.measurement.internal.zzbf> CREATOR = new com.google.android.gms.measurement.internal.C();

    /* renamed from: a, reason: collision with root package name */
    private final android.os.Bundle f19801a;

    zzbf(android.os.Bundle bundle) {
        this.f19801a = bundle;
    }

    public final android.os.Bundle J2() {
        return new android.os.Bundle(this.f19801a);
    }

    final java.lang.Double K2(java.lang.String str) {
        return java.lang.Double.valueOf(this.f19801a.getDouble("value"));
    }

    final java.lang.Long L2(java.lang.String str) {
        return java.lang.Long.valueOf(this.f19801a.getLong(str));
    }

    final java.lang.Object M2(java.lang.String str) {
        return this.f19801a.get(str);
    }

    final java.lang.String N2(java.lang.String str) {
        return this.f19801a.getString(str);
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator<java.lang.String> iterator() {
        return new com.google.android.gms.measurement.internal.B(this);
    }

    public final java.lang.String toString() {
        return this.f19801a.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.f(parcel, 2, J2(), false);
        A3.b.b(parcel, a9);
    }

    public final int zza() {
        return this.f19801a.size();
    }
}
