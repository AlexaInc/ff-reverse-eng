package com.google.android.gms.common.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zav extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.internal.zav> CREATOR = new com.google.android.gms.common.internal.l();

    /* renamed from: a, reason: collision with root package name */
    final int f16013a;

    /* renamed from: b, reason: collision with root package name */
    final android.os.IBinder f16014b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.common.ConnectionResult f16015c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f16016d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f16017e;

    zav(int i9, android.os.IBinder iBinder, com.google.android.gms.common.ConnectionResult connectionResult, boolean z9, boolean z10) {
        this.f16013a = i9;
        this.f16014b = iBinder;
        this.f16015c = connectionResult;
        this.f16016d = z9;
        this.f16017e = z10;
    }

    public final com.google.android.gms.common.ConnectionResult I2() {
        return this.f16015c;
    }

    public final com.google.android.gms.common.internal.InterfaceC1179e J2() {
        android.os.IBinder iBinder = this.f16014b;
        if (iBinder == null) {
            return null;
        }
        return com.google.android.gms.common.internal.InterfaceC1179e.a.g(iBinder);
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.common.internal.zav)) {
            return false;
        }
        com.google.android.gms.common.internal.zav zavVar = (com.google.android.gms.common.internal.zav) obj;
        return this.f16015c.equals(zavVar.f16015c) && z3.AbstractC3517i.a(J2(), zavVar.J2());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f16013a);
        A3.b.m(parcel, 2, this.f16014b, false);
        A3.b.u(parcel, 3, this.f16015c, i9, false);
        A3.b.c(parcel, 4, this.f16016d);
        A3.b.c(parcel, 5, this.f16017e);
        A3.b.b(parcel, a9);
    }
}
