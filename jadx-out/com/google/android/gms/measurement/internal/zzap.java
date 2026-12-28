package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzap extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.measurement.internal.zzap> CREATOR = new r4.C3175b();

    /* renamed from: a, reason: collision with root package name */
    public final android.os.Bundle f19800a;

    public zzap(android.os.Bundle bundle) {
        this.f19800a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        android.os.Bundle bundle = this.f19800a;
        int a9 = A3.b.a(parcel);
        A3.b.f(parcel, 1, bundle, false);
        A3.b.b(parcel, a9);
    }
}
