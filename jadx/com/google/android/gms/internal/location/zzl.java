package com.google.android.gms.internal.location;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzl extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzl> CREATOR = new e();

    /* renamed from: a, reason: collision with root package name */
    final int f14208a;

    /* renamed from: b, reason: collision with root package name */
    final zzj f14209b;

    /* renamed from: c, reason: collision with root package name */
    final p4.c f14210c;

    /* renamed from: d, reason: collision with root package name */
    final i4.c f14211d;

    zzl(int i5, zzj zzjVar, IBinder iBinder, IBinder iBinder2) {
        this.f14208a = i5;
        this.f14209b = zzjVar;
        i4.c cVar = null;
        this.f14210c = iBinder == null ? null : p4.b.f(iBinder);
        if (iBinder2 != null) {
            IInterface queryLocalInterface = iBinder2.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            cVar = queryLocalInterface instanceof i4.c ? (i4.c) queryLocalInterface : new a(iBinder2);
        }
        this.f14211d = cVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f14208a);
        A3.b.u(parcel, 2, this.f14209b, i5, false);
        p4.c cVar = this.f14210c;
        A3.b.m(parcel, 3, cVar == null ? null : cVar.asBinder(), false);
        i4.c cVar2 = this.f14211d;
        A3.b.m(parcel, 4, cVar2 != null ? cVar2.asBinder() : null, false);
        A3.b.b(parcel, a5);
    }
}
