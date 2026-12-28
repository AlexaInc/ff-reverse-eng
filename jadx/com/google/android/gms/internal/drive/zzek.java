package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveId;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzek extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzek> CREATOR = new C0840e();

    /* renamed from: a, reason: collision with root package name */
    private final DriveId f14069a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f14070b;

    public zzek(DriveId driveId, boolean z5) {
        this.f14069a = driveId;
        this.f14070b = z5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f14069a, i5, false);
        A3.b.c(parcel, 3, this.f14070b);
        A3.b.b(parcel, a5);
    }
}
