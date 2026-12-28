package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzh extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.drive.zzh> CREATOR = new com.google.android.gms.internal.drive.U();

    /* renamed from: a, reason: collision with root package name */
    final int f17207a;

    /* renamed from: b, reason: collision with root package name */
    final com.google.android.gms.drive.DriveId f17208b;

    /* renamed from: c, reason: collision with root package name */
    final int f17209c;

    /* renamed from: d, reason: collision with root package name */
    final long f17210d;

    /* renamed from: e, reason: collision with root package name */
    final long f17211e;

    public zzh(int i9, com.google.android.gms.drive.DriveId driveId, int i10, long j9, long j10) {
        this.f17207a = i9;
        this.f17208b = driveId;
        this.f17209c = i10;
        this.f17210d = j9;
        this.f17211e = j10;
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj != null && obj.getClass() == com.google.android.gms.internal.drive.zzh.class) {
            if (obj == this) {
                return true;
            }
            com.google.android.gms.internal.drive.zzh zzhVar = (com.google.android.gms.internal.drive.zzh) obj;
            if (this.f17207a == zzhVar.f17207a && z3.AbstractC3517i.a(this.f17208b, zzhVar.f17208b) && this.f17209c == zzhVar.f17209c && this.f17210d == zzhVar.f17210d && this.f17211e == zzhVar.f17211e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Integer.valueOf(this.f17207a), this.f17208b, java.lang.Integer.valueOf(this.f17209c), java.lang.Long.valueOf(this.f17210d), java.lang.Long.valueOf(this.f17211e));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 2, this.f17207a);
        A3.b.u(parcel, 3, this.f17208b, i9, false);
        A3.b.n(parcel, 4, this.f17209c);
        A3.b.r(parcel, 5, this.f17210d);
        A3.b.r(parcel, 6, this.f17211e);
        A3.b.b(parcel, a9);
    }
}
