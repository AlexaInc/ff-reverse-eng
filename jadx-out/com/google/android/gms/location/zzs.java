package com.google.android.gms.location;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzs extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.location.zzs> CREATOR = new com.google.android.gms.location.l();

    /* renamed from: a, reason: collision with root package name */
    boolean f18772a;

    /* renamed from: b, reason: collision with root package name */
    long f18773b;

    /* renamed from: c, reason: collision with root package name */
    float f18774c;

    /* renamed from: d, reason: collision with root package name */
    long f18775d;

    /* renamed from: e, reason: collision with root package name */
    int f18776e;

    public zzs() {
        this(true, 50L, 0.0f, Long.MAX_VALUE, com.google.protobuf.Reader.READ_DONE);
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.location.zzs)) {
            return false;
        }
        com.google.android.gms.location.zzs zzsVar = (com.google.android.gms.location.zzs) obj;
        return this.f18772a == zzsVar.f18772a && this.f18773b == zzsVar.f18773b && java.lang.Float.compare(this.f18774c, zzsVar.f18774c) == 0 && this.f18775d == zzsVar.f18775d && this.f18776e == zzsVar.f18776e;
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Boolean.valueOf(this.f18772a), java.lang.Long.valueOf(this.f18773b), java.lang.Float.valueOf(this.f18774c), java.lang.Long.valueOf(this.f18775d), java.lang.Integer.valueOf(this.f18776e));
    }

    public final java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("DeviceOrientationRequest[mShouldUseMag=");
        sb.append(this.f18772a);
        sb.append(" mMinimumSamplingPeriodMs=");
        sb.append(this.f18773b);
        sb.append(" mSmallestAngleChangeRadians=");
        sb.append(this.f18774c);
        long j9 = this.f18775d;
        if (j9 != Long.MAX_VALUE) {
            long elapsedRealtime = android.os.SystemClock.elapsedRealtime();
            sb.append(" expireIn=");
            sb.append(j9 - elapsedRealtime);
            sb.append("ms");
        }
        if (this.f18776e != Integer.MAX_VALUE) {
            sb.append(" num=");
            sb.append(this.f18776e);
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.c(parcel, 1, this.f18772a);
        A3.b.r(parcel, 2, this.f18773b);
        A3.b.k(parcel, 3, this.f18774c);
        A3.b.r(parcel, 4, this.f18775d);
        A3.b.n(parcel, 5, this.f18776e);
        A3.b.b(parcel, a9);
    }

    zzs(boolean z9, long j9, float f9, long j10, int i9) {
        this.f18772a = z9;
        this.f18773b = j9;
        this.f18774c = f9;
        this.f18775d = j10;
        this.f18776e = i9;
    }
}
