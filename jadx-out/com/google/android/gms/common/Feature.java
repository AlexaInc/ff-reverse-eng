package com.google.android.gms.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public class Feature extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.Feature> CREATOR = new com.google.android.gms.common.v();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f15732a;

    /* renamed from: b, reason: collision with root package name */
    private final int f15733b;

    /* renamed from: c, reason: collision with root package name */
    private final long f15734c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f15735d;

    public Feature(java.lang.String str, int i9, long j9, boolean z9) {
        this.f15732a = str;
        this.f15733b = i9;
        this.f15734c = j9;
        this.f15735d = z9;
    }

    public boolean I2() {
        return this.f15735d;
    }

    public long J2() {
        long j9 = this.f15734c;
        return j9 == -1 ? this.f15733b : j9;
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj instanceof com.google.android.gms.common.Feature) {
            com.google.android.gms.common.Feature feature = (com.google.android.gms.common.Feature) obj;
            if (z3.AbstractC3517i.a(getName(), feature.getName()) && J2() == feature.J2() && I2() == feature.I2()) {
                return true;
            }
        }
        return false;
    }

    public java.lang.String getName() {
        return this.f15732a;
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(getName(), java.lang.Long.valueOf(J2()), java.lang.Boolean.valueOf(I2()));
    }

    public final java.lang.String toString() {
        z3.AbstractC3517i.a c9 = z3.AbstractC3517i.c(this);
        c9.a("name", getName());
        c9.a("version", java.lang.Long.valueOf(J2()));
        c9.a("is_fully_rolled_out", java.lang.Boolean.valueOf(I2()));
        return c9.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 1, getName(), false);
        A3.b.n(parcel, 2, this.f15733b);
        A3.b.r(parcel, 3, J2());
        A3.b.c(parcel, 4, I2());
        A3.b.b(parcel, a9);
    }

    public Feature(java.lang.String str, long j9) {
        this(str, -1, j9, false);
    }
}
