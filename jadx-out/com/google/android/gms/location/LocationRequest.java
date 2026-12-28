package com.google.android.gms.location;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class LocationRequest extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements com.google.android.gms.common.internal.ReflectedParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.location.LocationRequest> CREATOR = new com.google.android.gms.location.c();

    /* renamed from: a, reason: collision with root package name */
    int f18715a;

    /* renamed from: b, reason: collision with root package name */
    long f18716b;

    /* renamed from: c, reason: collision with root package name */
    long f18717c;

    /* renamed from: d, reason: collision with root package name */
    boolean f18718d;

    /* renamed from: e, reason: collision with root package name */
    long f18719e;

    /* renamed from: f, reason: collision with root package name */
    int f18720f;

    /* renamed from: g, reason: collision with root package name */
    float f18721g;

    /* renamed from: h, reason: collision with root package name */
    long f18722h;

    /* renamed from: i, reason: collision with root package name */
    boolean f18723i;

    LocationRequest(int i9, long j9, long j10, boolean z9, long j11, int i10, float f9, long j12, boolean z10) {
        this.f18715a = i9;
        this.f18716b = j9;
        this.f18717c = j10;
        this.f18718d = z9;
        this.f18719e = j11;
        this.f18720f = i10;
        this.f18721g = f9;
        this.f18722h = j12;
        this.f18723i = z10;
    }

    public long I2() {
        long j9 = this.f18722h;
        long j10 = this.f18716b;
        return j9 < j10 ? j10 : j9;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj instanceof com.google.android.gms.location.LocationRequest) {
            com.google.android.gms.location.LocationRequest locationRequest = (com.google.android.gms.location.LocationRequest) obj;
            if (this.f18715a == locationRequest.f18715a && this.f18716b == locationRequest.f18716b && this.f18717c == locationRequest.f18717c && this.f18718d == locationRequest.f18718d && this.f18719e == locationRequest.f18719e && this.f18720f == locationRequest.f18720f && this.f18721g == locationRequest.f18721g && I2() == locationRequest.I2() && this.f18723i == locationRequest.f18723i) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Integer.valueOf(this.f18715a), java.lang.Long.valueOf(this.f18716b), java.lang.Float.valueOf(this.f18721g), java.lang.Long.valueOf(this.f18722h));
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("Request[");
        int i9 = this.f18715a;
        sb.append(i9 != 100 ? i9 != 102 ? i9 != 104 ? i9 != 105 ? "???" : "PRIORITY_NO_POWER" : "PRIORITY_LOW_POWER" : "PRIORITY_BALANCED_POWER_ACCURACY" : "PRIORITY_HIGH_ACCURACY");
        if (this.f18715a != 105) {
            sb.append(" requested=");
            sb.append(this.f18716b);
            sb.append("ms");
        }
        sb.append(" fastest=");
        sb.append(this.f18717c);
        sb.append("ms");
        if (this.f18722h > this.f18716b) {
            sb.append(" maxWait=");
            sb.append(this.f18722h);
            sb.append("ms");
        }
        if (this.f18721g > 0.0f) {
            sb.append(" smallestDisplacement=");
            sb.append(this.f18721g);
            sb.append("m");
        }
        long j9 = this.f18719e;
        if (j9 != Long.MAX_VALUE) {
            long elapsedRealtime = android.os.SystemClock.elapsedRealtime();
            sb.append(" expireIn=");
            sb.append(j9 - elapsedRealtime);
            sb.append("ms");
        }
        if (this.f18720f != Integer.MAX_VALUE) {
            sb.append(" num=");
            sb.append(this.f18720f);
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f18715a);
        A3.b.r(parcel, 2, this.f18716b);
        A3.b.r(parcel, 3, this.f18717c);
        A3.b.c(parcel, 4, this.f18718d);
        A3.b.r(parcel, 5, this.f18719e);
        A3.b.n(parcel, 6, this.f18720f);
        A3.b.k(parcel, 7, this.f18721g);
        A3.b.r(parcel, 8, this.f18722h);
        A3.b.c(parcel, 9, this.f18723i);
        A3.b.b(parcel, a9);
    }
}
