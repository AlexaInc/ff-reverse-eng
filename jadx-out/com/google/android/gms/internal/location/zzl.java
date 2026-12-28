package com.google.android.gms.internal.location;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzl extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.location.zzl> CREATOR = new com.google.android.gms.internal.location.e();

    /* renamed from: a, reason: collision with root package name */
    final int f17291a;

    /* renamed from: b, reason: collision with root package name */
    final com.google.android.gms.internal.location.zzj f17292b;

    /* renamed from: c, reason: collision with root package name */
    final p4.c f17293c;

    /* renamed from: d, reason: collision with root package name */
    final i4.c f17294d;

    zzl(int i9, com.google.android.gms.internal.location.zzj zzjVar, android.os.IBinder iBinder, android.os.IBinder iBinder2) {
        this.f17291a = i9;
        this.f17292b = zzjVar;
        i4.c cVar = null;
        this.f17293c = iBinder == null ? null : p4.b.f(iBinder);
        if (iBinder2 != null) {
            android.os.IInterface queryLocalInterface = iBinder2.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            cVar = queryLocalInterface instanceof i4.c ? (i4.c) queryLocalInterface : new com.google.android.gms.internal.location.a(iBinder2);
        }
        this.f17294d = cVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f17291a);
        A3.b.u(parcel, 2, this.f17292b, i9, false);
        p4.c cVar = this.f17293c;
        A3.b.m(parcel, 3, cVar == null ? null : cVar.asBinder(), false);
        i4.c cVar2 = this.f17294d;
        A3.b.m(parcel, 4, cVar2 != null ? cVar2.asBinder() : null, false);
        A3.b.b(parcel, a9);
    }
}
