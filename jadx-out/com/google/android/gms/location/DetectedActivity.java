package com.google.android.gms.location;

/* loaded from: /home/user/ff_apk/classes.dex */
public class DetectedActivity extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    /* renamed from: a, reason: collision with root package name */
    int f18704a;

    /* renamed from: b, reason: collision with root package name */
    int f18705b;

    /* renamed from: c, reason: collision with root package name */
    public static final java.util.Comparator f18703c = new com.google.android.gms.location.k();

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.location.DetectedActivity> CREATOR = new p4.t();

    public DetectedActivity(int i9, int i10) {
        this.f18704a = i9;
        this.f18705b = i10;
    }

    public int I2() {
        return this.f18705b;
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj instanceof com.google.android.gms.location.DetectedActivity) {
            com.google.android.gms.location.DetectedActivity detectedActivity = (com.google.android.gms.location.DetectedActivity) obj;
            if (this.f18704a == detectedActivity.f18704a && this.f18705b == detectedActivity.f18705b) {
                return true;
            }
        }
        return false;
    }

    public int getType() {
        int i9 = this.f18704a;
        if (i9 > 22 || i9 < 0) {
            return 4;
        }
        return i9;
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Integer.valueOf(this.f18704a), java.lang.Integer.valueOf(this.f18705b));
    }

    public java.lang.String toString() {
        int type = getType();
        java.lang.String num = type != 0 ? type != 1 ? type != 2 ? type != 3 ? type != 4 ? type != 5 ? type != 7 ? type != 8 ? type != 16 ? type != 17 ? java.lang.Integer.toString(type) : "IN_RAIL_VEHICLE" : "IN_ROAD_VEHICLE" : "RUNNING" : "WALKING" : "TILTING" : "UNKNOWN" : "STILL" : "ON_FOOT" : "ON_BICYCLE" : "IN_VEHICLE";
        int i9 = this.f18705b;
        java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(num).length() + 48);
        sb.append("DetectedActivity [type=");
        sb.append(num);
        sb.append(", confidence=");
        sb.append(i9);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        z3.AbstractC3519k.l(parcel);
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f18704a);
        A3.b.n(parcel, 2, this.f18705b);
        A3.b.b(parcel, a9);
    }
}
