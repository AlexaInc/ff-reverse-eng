package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzy extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzy> CREATOR = new t2();

    /* renamed from: a, reason: collision with root package name */
    private final DriveId f14164a;

    /* renamed from: b, reason: collision with root package name */
    private final MetadataBundle f14165b;

    public zzy(DriveId driveId, MetadataBundle metadataBundle) {
        this.f14164a = (DriveId) AbstractC2546k.l(driveId);
        this.f14165b = (MetadataBundle) AbstractC2546k.l(metadataBundle);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f14164a, i5, false);
        A3.b.u(parcel, 3, this.f14165b, i5, false);
        A3.b.b(parcel, a5);
    }
}
