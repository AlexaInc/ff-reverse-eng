package com.google.android.gms.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public class DriveId extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements com.google.android.gms.common.internal.ReflectedParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.drive.DriveId> CREATOR = new J3.d();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f16168a;

    /* renamed from: b, reason: collision with root package name */
    private final long f16169b;

    /* renamed from: c, reason: collision with root package name */
    private final long f16170c;

    /* renamed from: d, reason: collision with root package name */
    private final int f16171d;

    /* renamed from: e, reason: collision with root package name */
    private volatile java.lang.String f16172e = null;

    /* renamed from: f, reason: collision with root package name */
    private volatile java.lang.String f16173f = null;

    public DriveId(java.lang.String str, long j9, long j10, int i9) {
        this.f16168a = str;
        boolean z9 = true;
        z3.AbstractC3519k.a(!"".equals(str));
        if (str == null && j9 == -1) {
            z9 = false;
        }
        z3.AbstractC3519k.a(z9);
        this.f16169b = j9;
        this.f16170c = j10;
        this.f16171d = i9;
    }

    public final java.lang.String I2() {
        if (this.f16172e == null) {
            com.google.android.gms.internal.drive.C1215j.a v9 = com.google.android.gms.internal.drive.C1215j.w().v(1);
            java.lang.String str = this.f16168a;
            if (str == null) {
                str = "";
            }
            java.lang.String valueOf = java.lang.String.valueOf(android.util.Base64.encodeToString(((com.google.android.gms.internal.drive.C1215j) ((com.google.android.gms.internal.drive.T0) v9.s(str).t(this.f16169b).u(this.f16170c).w(this.f16171d).q())).e(), 10));
            this.f16172e = valueOf.length() != 0 ? "DriveId:".concat(valueOf) : new java.lang.String("DriveId:");
        }
        return this.f16172e;
    }

    public boolean equals(java.lang.Object obj) {
        java.lang.String str;
        if (obj != null && obj.getClass() == com.google.android.gms.drive.DriveId.class) {
            com.google.android.gms.drive.DriveId driveId = (com.google.android.gms.drive.DriveId) obj;
            if (driveId.f16170c != this.f16170c) {
                return false;
            }
            long j9 = driveId.f16169b;
            if (j9 == -1 && this.f16169b == -1) {
                return driveId.f16168a.equals(this.f16168a);
            }
            java.lang.String str2 = this.f16168a;
            if (str2 != null && (str = driveId.f16168a) != null) {
                return j9 == this.f16169b && str.equals(str2);
            }
            if (j9 == this.f16169b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f16169b == -1) {
            return this.f16168a.hashCode();
        }
        java.lang.String valueOf = java.lang.String.valueOf(java.lang.String.valueOf(this.f16170c));
        java.lang.String valueOf2 = java.lang.String.valueOf(java.lang.String.valueOf(this.f16169b));
        return (valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new java.lang.String(valueOf)).hashCode();
    }

    public java.lang.String toString() {
        return I2();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 2, this.f16168a, false);
        A3.b.r(parcel, 3, this.f16169b);
        A3.b.r(parcel, 4, this.f16170c);
        A3.b.n(parcel, 5, this.f16171d);
        A3.b.b(parcel, a9);
    }
}
