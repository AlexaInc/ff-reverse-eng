package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveId;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzgw extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzgw> CREATOR = new G();

    /* renamed from: a, reason: collision with root package name */
    private final DriveId f14121a;

    /* renamed from: b, reason: collision with root package name */
    private final List f14122b;

    public zzgw(DriveId driveId, List list) {
        this.f14121a = driveId;
        this.f14122b = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f14121a, i5, false);
        A3.b.A(parcel, 3, this.f14122b, false);
        A3.b.b(parcel, a5);
    }
}
