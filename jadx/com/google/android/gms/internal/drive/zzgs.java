package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.events.zzt;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzgs extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzgs> CREATOR = new E();

    /* renamed from: a, reason: collision with root package name */
    private final DriveId f14117a;

    /* renamed from: b, reason: collision with root package name */
    private final int f14118b;

    /* renamed from: c, reason: collision with root package name */
    private final zzt f14119c;

    zzgs(DriveId driveId, int i5, zzt zztVar) {
        this.f14117a = driveId;
        this.f14118b = i5;
        this.f14119c = zztVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f14117a, i5, false);
        A3.b.n(parcel, 3, this.f14118b);
        A3.b.u(parcel, 4, this.f14119c, i5, false);
        A3.b.b(parcel, a5);
    }
}
