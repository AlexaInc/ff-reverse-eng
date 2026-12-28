package com.google.android.gms.location;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ActivityTransition extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.location.ActivityTransition> CREATOR = new com.google.android.gms.location.i();

    /* renamed from: a, reason: collision with root package name */
    private final int f18691a;

    /* renamed from: b, reason: collision with root package name */
    private final int f18692b;

    ActivityTransition(int i9, int i10) {
        this.f18691a = i9;
        this.f18692b = i10;
    }

    public static void K2(int i9) {
        boolean z9 = false;
        if (i9 >= 0 && i9 <= 1) {
            z9 = true;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(41);
        sb.append("Transition type ");
        sb.append(i9);
        sb.append(" is not valid.");
        z3.AbstractC3519k.b(z9, sb.toString());
    }

    public int I2() {
        return this.f18691a;
    }

    public int J2() {
        return this.f18692b;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.location.ActivityTransition)) {
            return false;
        }
        com.google.android.gms.location.ActivityTransition activityTransition = (com.google.android.gms.location.ActivityTransition) obj;
        return this.f18691a == activityTransition.f18691a && this.f18692b == activityTransition.f18692b;
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Integer.valueOf(this.f18691a), java.lang.Integer.valueOf(this.f18692b));
    }

    public java.lang.String toString() {
        int i9 = this.f18691a;
        int i10 = this.f18692b;
        java.lang.StringBuilder sb = new java.lang.StringBuilder(75);
        sb.append("ActivityTransition [mActivityType=");
        sb.append(i9);
        sb.append(", mTransitionType=");
        sb.append(i10);
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        z3.AbstractC3519k.l(parcel);
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, I2());
        A3.b.n(parcel, 2, J2());
        A3.b.b(parcel, a9);
    }
}
