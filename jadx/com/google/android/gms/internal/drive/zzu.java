package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzu extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzu> CREATOR = new r2();

    /* renamed from: a, reason: collision with root package name */
    private final MetadataBundle f14151a;

    /* renamed from: b, reason: collision with root package name */
    private final int f14152b;

    /* renamed from: c, reason: collision with root package name */
    private final String f14153c;

    /* renamed from: d, reason: collision with root package name */
    private final DriveId f14154d;

    /* renamed from: e, reason: collision with root package name */
    private final Integer f14155e;

    public zzu(MetadataBundle metadataBundle, int i5, String str, DriveId driveId, Integer num) {
        this.f14151a = metadataBundle;
        this.f14152b = i5;
        this.f14153c = str;
        this.f14154d = driveId;
        this.f14155e = num;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f14151a, i5, false);
        A3.b.n(parcel, 3, this.f14152b);
        A3.b.w(parcel, 4, this.f14153c, false);
        A3.b.u(parcel, 5, this.f14154d, i5, false);
        A3.b.q(parcel, 6, this.f14155e, false);
        A3.b.b(parcel, a5);
    }
}
