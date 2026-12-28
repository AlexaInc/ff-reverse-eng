package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzpe extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.measurement.internal.zzpe> CREATOR = new com.google.android.gms.measurement.internal.H5();

    /* renamed from: a, reason: collision with root package name */
    public final java.util.List f19817a;

    zzpe(java.util.List list) {
        this.f19817a = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        java.util.List list = this.f19817a;
        int a9 = A3.b.a(parcel);
        A3.b.A(parcel, 1, list, false);
        A3.b.b(parcel, a9);
    }
}
