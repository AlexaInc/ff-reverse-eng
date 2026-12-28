package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveId;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzh extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzh> CREATOR = new U();

    /* renamed from: a, reason: collision with root package name */
    final int f14124a;

    /* renamed from: b, reason: collision with root package name */
    final DriveId f14125b;

    /* renamed from: c, reason: collision with root package name */
    final int f14126c;

    /* renamed from: d, reason: collision with root package name */
    final long f14127d;

    /* renamed from: e, reason: collision with root package name */
    final long f14128e;

    public zzh(int i5, DriveId driveId, int i6, long j5, long j6) {
        this.f14124a = i5;
        this.f14125b = driveId;
        this.f14126c = i6;
        this.f14127d = j5;
        this.f14128e = j6;
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == zzh.class) {
            if (obj == this) {
                return true;
            }
            zzh zzhVar = (zzh) obj;
            if (this.f14124a == zzhVar.f14124a && AbstractC2544i.a(this.f14125b, zzhVar.f14125b) && this.f14126c == zzhVar.f14126c && this.f14127d == zzhVar.f14127d && this.f14128e == zzhVar.f14128e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC2544i.b(Integer.valueOf(this.f14124a), this.f14125b, Integer.valueOf(this.f14126c), Long.valueOf(this.f14127d), Long.valueOf(this.f14128e));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 2, this.f14124a);
        A3.b.u(parcel, 3, this.f14125b, i5, false);
        A3.b.n(parcel, 4, this.f14126c);
        A3.b.r(parcel, 5, this.f14127d);
        A3.b.r(parcel, 6, this.f14128e);
        A3.b.b(parcel, a5);
    }
}
