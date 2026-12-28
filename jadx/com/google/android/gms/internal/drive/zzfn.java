package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveId;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzfn extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzfn> CREATOR = new C0873p();

    /* renamed from: a, reason: collision with root package name */
    DriveId f14086a;

    public zzfn(DriveId driveId) {
        this.f14086a = driveId;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f14086a, i5, false);
        A3.b.b(parcel, a5);
    }
}
