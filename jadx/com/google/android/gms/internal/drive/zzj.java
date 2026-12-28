package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.events.zze;
import com.google.android.gms.drive.events.zzt;
import com.google.android.gms.drive.events.zzx;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzj> CREATOR = new K0();

    /* renamed from: a, reason: collision with root package name */
    final DriveId f14133a;

    /* renamed from: b, reason: collision with root package name */
    final int f14134b;

    /* renamed from: c, reason: collision with root package name */
    private final zze f14135c;

    /* renamed from: d, reason: collision with root package name */
    private final zzx f14136d;

    /* renamed from: e, reason: collision with root package name */
    private final zzt f14137e;

    zzj(DriveId driveId, int i5, zze zzeVar, zzx zzxVar, zzt zztVar) {
        this.f14133a = driveId;
        this.f14134b = i5;
        this.f14135c = zzeVar;
        this.f14136d = zzxVar;
        this.f14137e = zztVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f14133a, i5, false);
        A3.b.n(parcel, 3, this.f14134b);
        A3.b.u(parcel, 4, this.f14135c, i5, false);
        A3.b.u(parcel, 5, this.f14136d, i5, false);
        A3.b.u(parcel, 6, this.f14137e, i5, false);
        A3.b.b(parcel, a5);
    }
}
