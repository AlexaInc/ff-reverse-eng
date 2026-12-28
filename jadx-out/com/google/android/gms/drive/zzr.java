package com.google.android.gms.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzr extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.drive.zzr> CREATOR = new J3.e();

    /* renamed from: a, reason: collision with root package name */
    private java.lang.String f16275a;

    /* renamed from: b, reason: collision with root package name */
    private int f16276b;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.String f16277c;

    /* renamed from: d, reason: collision with root package name */
    private java.lang.String f16278d;

    /* renamed from: e, reason: collision with root package name */
    private int f16279e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f16280f;

    public zzr(java.lang.String str, int i9, java.lang.String str2, java.lang.String str3, int i10, boolean z9) {
        this.f16275a = str;
        this.f16276b = i9;
        this.f16277c = str2;
        this.f16278d = str3;
        this.f16279e = i10;
        this.f16280f = z9;
    }

    private static boolean I2(int i9) {
        switch (i9) {
            case 256:
            case 257:
            case 258:
                return true;
            default:
                return false;
        }
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj != null && obj.getClass() == com.google.android.gms.drive.zzr.class) {
            if (obj == this) {
                return true;
            }
            com.google.android.gms.drive.zzr zzrVar = (com.google.android.gms.drive.zzr) obj;
            if (z3.AbstractC3517i.a(this.f16275a, zzrVar.f16275a) && this.f16276b == zzrVar.f16276b && this.f16279e == zzrVar.f16279e && this.f16280f == zzrVar.f16280f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(this.f16275a, java.lang.Integer.valueOf(this.f16276b), java.lang.Integer.valueOf(this.f16279e), java.lang.Boolean.valueOf(this.f16280f));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 2, !I2(this.f16276b) ? null : this.f16275a, false);
        A3.b.n(parcel, 3, !I2(this.f16276b) ? -1 : this.f16276b);
        A3.b.w(parcel, 4, this.f16277c, false);
        A3.b.w(parcel, 5, this.f16278d, false);
        int i10 = this.f16279e;
        A3.b.n(parcel, 6, (i10 == 0 || i10 == 1 || i10 == 2 || i10 == 3) ? i10 : -1);
        A3.b.c(parcel, 7, this.f16280f);
        A3.b.b(parcel, a9);
    }
}
