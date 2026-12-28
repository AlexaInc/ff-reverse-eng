package com.google.android.gms.location;

/* loaded from: /home/user/ff_apk/classes.dex */
public class SleepSegmentEvent extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.location.SleepSegmentEvent> CREATOR = new p4.m();

    /* renamed from: a, reason: collision with root package name */
    private final long f18747a;

    /* renamed from: b, reason: collision with root package name */
    private final long f18748b;

    /* renamed from: c, reason: collision with root package name */
    private final int f18749c;

    /* renamed from: d, reason: collision with root package name */
    private final int f18750d;

    /* renamed from: e, reason: collision with root package name */
    private final int f18751e;

    public SleepSegmentEvent(long j9, long j10, int i9, int i10, int i11) {
        z3.AbstractC3519k.b(j9 <= j10, "endTimeMillis must be greater than or equal to startTimeMillis");
        this.f18747a = j9;
        this.f18748b = j10;
        this.f18749c = i9;
        this.f18750d = i10;
        this.f18751e = i11;
    }

    public long I2() {
        return this.f18748b;
    }

    public long J2() {
        return this.f18747a;
    }

    public int K2() {
        return this.f18749c;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj instanceof com.google.android.gms.location.SleepSegmentEvent) {
            com.google.android.gms.location.SleepSegmentEvent sleepSegmentEvent = (com.google.android.gms.location.SleepSegmentEvent) obj;
            if (this.f18747a == sleepSegmentEvent.J2() && this.f18748b == sleepSegmentEvent.I2() && this.f18749c == sleepSegmentEvent.K2() && this.f18750d == sleepSegmentEvent.f18750d && this.f18751e == sleepSegmentEvent.f18751e) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Long.valueOf(this.f18747a), java.lang.Long.valueOf(this.f18748b), java.lang.Integer.valueOf(this.f18749c));
    }

    public java.lang.String toString() {
        long j9 = this.f18747a;
        long j10 = this.f18748b;
        int i9 = this.f18749c;
        java.lang.StringBuilder sb = new java.lang.StringBuilder(84);
        sb.append("startMillis=");
        sb.append(j9);
        sb.append(", endMillis=");
        sb.append(j10);
        sb.append(", status=");
        sb.append(i9);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        z3.AbstractC3519k.l(parcel);
        int a9 = A3.b.a(parcel);
        A3.b.r(parcel, 1, J2());
        A3.b.r(parcel, 2, I2());
        A3.b.n(parcel, 3, K2());
        A3.b.n(parcel, 4, this.f18750d);
        A3.b.n(parcel, 5, this.f18751e);
        A3.b.b(parcel, a9);
    }
}
