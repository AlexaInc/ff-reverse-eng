package com.google.android.gms.internal.location;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzbc extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.location.zzbc> CREATOR = new com.google.android.gms.internal.location.c();

    /* renamed from: a, reason: collision with root package name */
    final int f17271a;

    /* renamed from: b, reason: collision with root package name */
    final com.google.android.gms.internal.location.zzba f17272b;

    /* renamed from: c, reason: collision with root package name */
    final p4.i f17273c;

    /* renamed from: d, reason: collision with root package name */
    final android.app.PendingIntent f17274d;

    /* renamed from: e, reason: collision with root package name */
    final p4.f f17275e;

    /* renamed from: f, reason: collision with root package name */
    final i4.c f17276f;

    zzbc(int i9, com.google.android.gms.internal.location.zzba zzbaVar, android.os.IBinder iBinder, android.app.PendingIntent pendingIntent, android.os.IBinder iBinder2, android.os.IBinder iBinder3) {
        this.f17271a = i9;
        this.f17272b = zzbaVar;
        i4.c cVar = null;
        this.f17273c = iBinder == null ? null : p4.h.f(iBinder);
        this.f17274d = pendingIntent;
        this.f17275e = iBinder2 == null ? null : p4.e.f(iBinder2);
        if (iBinder3 != null) {
            android.os.IInterface queryLocalInterface = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            cVar = queryLocalInterface instanceof i4.c ? (i4.c) queryLocalInterface : new com.google.android.gms.internal.location.a(iBinder3);
        }
        this.f17276f = cVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f17271a);
        A3.b.u(parcel, 2, this.f17272b, i9, false);
        p4.i iVar = this.f17273c;
        A3.b.m(parcel, 3, iVar == null ? null : iVar.asBinder(), false);
        A3.b.u(parcel, 4, this.f17274d, i9, false);
        p4.f fVar = this.f17275e;
        A3.b.m(parcel, 5, fVar == null ? null : fVar.asBinder(), false);
        i4.c cVar = this.f17276f;
        A3.b.m(parcel, 6, cVar != null ? cVar.asBinder() : null, false);
        A3.b.b(parcel, a9);
    }
}
