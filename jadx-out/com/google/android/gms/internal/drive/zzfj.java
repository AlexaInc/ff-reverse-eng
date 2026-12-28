package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzfj extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.drive.zzfj> CREATOR = new com.google.android.gms.internal.drive.C1227n();

    /* renamed from: a, reason: collision with root package name */
    final com.google.android.gms.internal.drive.zzei f17163a;

    public zzfj(com.google.android.gms.internal.drive.zzei zzeiVar) {
        this.f17163a = zzeiVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f17163a, i9, false);
        A3.b.b(parcel, a9);
    }
}
