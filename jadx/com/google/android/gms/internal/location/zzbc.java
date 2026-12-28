package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p4.f;
import p4.h;
import p4.i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzbc extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbc> CREATOR = new c();

    /* renamed from: a, reason: collision with root package name */
    final int f14188a;

    /* renamed from: b, reason: collision with root package name */
    final zzba f14189b;

    /* renamed from: c, reason: collision with root package name */
    final i f14190c;

    /* renamed from: d, reason: collision with root package name */
    final PendingIntent f14191d;

    /* renamed from: e, reason: collision with root package name */
    final f f14192e;

    /* renamed from: f, reason: collision with root package name */
    final i4.c f14193f;

    zzbc(int i5, zzba zzbaVar, IBinder iBinder, PendingIntent pendingIntent, IBinder iBinder2, IBinder iBinder3) {
        this.f14188a = i5;
        this.f14189b = zzbaVar;
        i4.c cVar = null;
        this.f14190c = iBinder == null ? null : h.f(iBinder);
        this.f14191d = pendingIntent;
        this.f14192e = iBinder2 == null ? null : p4.e.f(iBinder2);
        if (iBinder3 != null) {
            IInterface queryLocalInterface = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            cVar = queryLocalInterface instanceof i4.c ? (i4.c) queryLocalInterface : new a(iBinder3);
        }
        this.f14193f = cVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f14188a);
        A3.b.u(parcel, 2, this.f14189b, i5, false);
        i iVar = this.f14190c;
        A3.b.m(parcel, 3, iVar == null ? null : iVar.asBinder(), false);
        A3.b.u(parcel, 4, this.f14191d, i5, false);
        f fVar = this.f14192e;
        A3.b.m(parcel, 5, fVar == null ? null : fVar.asBinder(), false);
        i4.c cVar = this.f14193f;
        A3.b.m(parcel, 6, cVar != null ? cVar.asBinder() : null, false);
        A3.b.b(parcel, a5);
    }
}
