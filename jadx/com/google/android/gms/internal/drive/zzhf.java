package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzhf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzhf> CREATOR = new K();

    /* renamed from: a, reason: collision with root package name */
    private final DriveId f14131a;

    /* renamed from: b, reason: collision with root package name */
    private final MetadataBundle f14132b;

    public zzhf(DriveId driveId, MetadataBundle metadataBundle) {
        this.f14131a = driveId;
        this.f14132b = metadataBundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f14131a, i5, false);
        A3.b.u(parcel, 3, this.f14132b, i5, false);
        A3.b.b(parcel, a5);
    }
}
