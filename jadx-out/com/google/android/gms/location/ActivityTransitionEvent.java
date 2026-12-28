package com.google.android.gms.location;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ActivityTransitionEvent extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.location.ActivityTransitionEvent> CREATOR = new p4.q();

    /* renamed from: a, reason: collision with root package name */
    private final int f18693a;

    /* renamed from: b, reason: collision with root package name */
    private final int f18694b;

    /* renamed from: c, reason: collision with root package name */
    private final long f18695c;

    public ActivityTransitionEvent(int i9, int i10, long j9) {
        com.google.android.gms.location.ActivityTransition.K2(i10);
        this.f18693a = i9;
        this.f18694b = i10;
        this.f18695c = j9;
    }

    public int I2() {
        return this.f18693a;
    }

    public long J2() {
        return this.f18695c;
    }

    public int K2() {
        return this.f18694b;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.location.ActivityTransitionEvent)) {
            return false;
        }
        com.google.android.gms.location.ActivityTransitionEvent activityTransitionEvent = (com.google.android.gms.location.ActivityTransitionEvent) obj;
        return this.f18693a == activityTransitionEvent.f18693a && this.f18694b == activityTransitionEvent.f18694b && this.f18695c == activityTransitionEvent.f18695c;
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Integer.valueOf(this.f18693a), java.lang.Integer.valueOf(this.f18694b), java.lang.Long.valueOf(this.f18695c));
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        int i9 = this.f18693a;
        java.lang.StringBuilder sb2 = new java.lang.StringBuilder(24);
        sb2.append("ActivityType ");
        sb2.append(i9);
        sb.append(sb2.toString());
        sb.append(" ");
        int i10 = this.f18694b;
        java.lang.StringBuilder sb3 = new java.lang.StringBuilder(26);
        sb3.append("TransitionType ");
        sb3.append(i10);
        sb.append(sb3.toString());
        sb.append(" ");
        long j9 = this.f18695c;
        java.lang.StringBuilder sb4 = new java.lang.StringBuilder(41);
        sb4.append("ElapsedRealTimeNanos ");
        sb4.append(j9);
        sb.append(sb4.toString());
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        z3.AbstractC3519k.l(parcel);
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, I2());
        A3.b.n(parcel, 2, K2());
        A3.b.r(parcel, 3, J2());
        A3.b.b(parcel, a9);
    }
}
