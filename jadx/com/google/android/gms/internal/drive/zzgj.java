package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveId;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzgj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzgj> CREATOR = new A();

    /* renamed from: a, reason: collision with root package name */
    private final DriveId f14106a;

    /* renamed from: b, reason: collision with root package name */
    private final int f14107b;

    /* renamed from: c, reason: collision with root package name */
    private final int f14108c;

    public zzgj(DriveId driveId, int i5, int i6) {
        this.f14106a = driveId;
        this.f14107b = i5;
        this.f14108c = i6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f14106a, i5, false);
        A3.b.n(parcel, 3, this.f14107b);
        A3.b.n(parcel, 4, this.f14108c);
        A3.b.b(parcel, a5);
    }
}
