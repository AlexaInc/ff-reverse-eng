package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzec extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.drive.zzec> CREATOR = new com.google.android.gms.internal.drive.C1194c();

    /* renamed from: a, reason: collision with root package name */
    final android.os.IBinder f17148a;

    zzec(android.os.IBinder iBinder) {
        this.f17148a = iBinder;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.m(parcel, 2, this.f17148a, false);
        A3.b.b(parcel, a9);
    }
}
