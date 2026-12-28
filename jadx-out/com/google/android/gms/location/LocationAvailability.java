package com.google.android.gms.location;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class LocationAvailability extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements com.google.android.gms.common.internal.ReflectedParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.location.LocationAvailability> CREATOR = new com.google.android.gms.location.b();

    /* renamed from: a, reason: collision with root package name */
    int f18710a;

    /* renamed from: b, reason: collision with root package name */
    int f18711b;

    /* renamed from: c, reason: collision with root package name */
    long f18712c;

    /* renamed from: d, reason: collision with root package name */
    int f18713d;

    /* renamed from: e, reason: collision with root package name */
    com.google.android.gms.location.zzbo[] f18714e;

    LocationAvailability(int i9, int i10, int i11, long j9, com.google.android.gms.location.zzbo[] zzboVarArr) {
        this.f18713d = i9;
        this.f18710a = i10;
        this.f18711b = i11;
        this.f18712c = j9;
        this.f18714e = zzboVarArr;
    }

    public boolean I2() {
        return this.f18713d < 1000;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj instanceof com.google.android.gms.location.LocationAvailability) {
            com.google.android.gms.location.LocationAvailability locationAvailability = (com.google.android.gms.location.LocationAvailability) obj;
            if (this.f18710a == locationAvailability.f18710a && this.f18711b == locationAvailability.f18711b && this.f18712c == locationAvailability.f18712c && this.f18713d == locationAvailability.f18713d && java.util.Arrays.equals(this.f18714e, locationAvailability.f18714e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Integer.valueOf(this.f18713d), java.lang.Integer.valueOf(this.f18710a), java.lang.Integer.valueOf(this.f18711b), java.lang.Long.valueOf(this.f18712c), this.f18714e);
    }

    public java.lang.String toString() {
        boolean I22 = I2();
        java.lang.StringBuilder sb = new java.lang.StringBuilder(48);
        sb.append("LocationAvailability[isLocationAvailable: ");
        sb.append(I22);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f18710a);
        A3.b.n(parcel, 2, this.f18711b);
        A3.b.r(parcel, 3, this.f18712c);
        A3.b.n(parcel, 4, this.f18713d);
        A3.b.z(parcel, 5, this.f18714e, i9, false);
        A3.b.b(parcel, a9);
    }
}
