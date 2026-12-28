package com.google.android.gms.signin.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zak extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.signin.internal.zak> CREATOR = new com.google.android.gms.signin.internal.e();

    /* renamed from: a, reason: collision with root package name */
    final int f19870a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.common.ConnectionResult f19871b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.common.internal.zav f19872c;

    zak(int i9, com.google.android.gms.common.ConnectionResult connectionResult, com.google.android.gms.common.internal.zav zavVar) {
        this.f19870a = i9;
        this.f19871b = connectionResult;
        this.f19872c = zavVar;
    }

    public final com.google.android.gms.common.ConnectionResult I2() {
        return this.f19871b;
    }

    public final com.google.android.gms.common.internal.zav J2() {
        return this.f19872c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f19870a);
        A3.b.u(parcel, 2, this.f19871b, i9, false);
        A3.b.u(parcel, 3, this.f19872c, i9, false);
        A3.b.b(parcel, a9);
    }
}
