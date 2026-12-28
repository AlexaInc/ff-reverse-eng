package com.google.android.gms.drive.query.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzx extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.drive.query.internal.zzx> CREATOR = new com.google.android.gms.drive.query.internal.i();

    /* renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.drive.query.internal.zzx f16259b = new com.google.android.gms.drive.query.internal.zzx("=");

    /* renamed from: c, reason: collision with root package name */
    public static final com.google.android.gms.drive.query.internal.zzx f16260c = new com.google.android.gms.drive.query.internal.zzx("<");

    /* renamed from: d, reason: collision with root package name */
    public static final com.google.android.gms.drive.query.internal.zzx f16261d = new com.google.android.gms.drive.query.internal.zzx("<=");

    /* renamed from: e, reason: collision with root package name */
    public static final com.google.android.gms.drive.query.internal.zzx f16262e = new com.google.android.gms.drive.query.internal.zzx(">");

    /* renamed from: f, reason: collision with root package name */
    public static final com.google.android.gms.drive.query.internal.zzx f16263f = new com.google.android.gms.drive.query.internal.zzx(">=");

    /* renamed from: g, reason: collision with root package name */
    public static final com.google.android.gms.drive.query.internal.zzx f16264g = new com.google.android.gms.drive.query.internal.zzx("and");

    /* renamed from: h, reason: collision with root package name */
    public static final com.google.android.gms.drive.query.internal.zzx f16265h = new com.google.android.gms.drive.query.internal.zzx("or");

    /* renamed from: i, reason: collision with root package name */
    private static final com.google.android.gms.drive.query.internal.zzx f16266i = new com.google.android.gms.drive.query.internal.zzx("not");

    /* renamed from: j, reason: collision with root package name */
    public static final com.google.android.gms.drive.query.internal.zzx f16267j = new com.google.android.gms.drive.query.internal.zzx("contains");

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f16268a;

    zzx(java.lang.String str) {
        this.f16268a = str;
    }

    public final java.lang.String I2() {
        return this.f16268a;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || com.google.android.gms.drive.query.internal.zzx.class != obj.getClass()) {
            return false;
        }
        com.google.android.gms.drive.query.internal.zzx zzxVar = (com.google.android.gms.drive.query.internal.zzx) obj;
        java.lang.String str = this.f16268a;
        if (str == null) {
            if (zzxVar.f16268a != null) {
                return false;
            }
        } else if (!str.equals(zzxVar.f16268a)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        java.lang.String str = this.f16268a;
        return (str == null ? 0 : str.hashCode()) + 31;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 1, this.f16268a, false);
        A3.b.b(parcel, a9);
    }
}
