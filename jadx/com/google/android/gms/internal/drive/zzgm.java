package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.query.internal.FilterHolder;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzgm extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzgm> CREATOR = new B();

    /* renamed from: a, reason: collision with root package name */
    private final String f14109a;

    /* renamed from: b, reason: collision with root package name */
    private final String[] f14110b;

    /* renamed from: c, reason: collision with root package name */
    private final DriveId f14111c;

    /* renamed from: d, reason: collision with root package name */
    private final FilterHolder f14112d;

    public zzgm(String str, String[] strArr, DriveId driveId, FilterHolder filterHolder) {
        this.f14109a = str;
        this.f14110b = strArr;
        this.f14111c = driveId;
        this.f14112d = filterHolder;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 2, this.f14109a, false);
        A3.b.x(parcel, 3, this.f14110b, false);
        A3.b.u(parcel, 4, this.f14111c, i5, false);
        A3.b.u(parcel, 5, this.f14112d, i5, false);
        A3.b.b(parcel, a5);
    }
}
