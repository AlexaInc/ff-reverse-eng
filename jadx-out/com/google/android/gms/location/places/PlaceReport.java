package com.google.android.gms.location.places;

/* loaded from: /home/user/ff_apk/classes.dex */
public class PlaceReport extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements com.google.android.gms.common.internal.ReflectedParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.location.places.PlaceReport> CREATOR = new com.google.android.gms.location.places.a();

    /* renamed from: a, reason: collision with root package name */
    private final int f18754a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f18755b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f18756c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f18757d;

    PlaceReport(int i9, java.lang.String str, java.lang.String str2, java.lang.String str3) {
        this.f18754a = i9;
        this.f18755b = str;
        this.f18756c = str2;
        this.f18757d = str3;
    }

    public java.lang.String I2() {
        return this.f18755b;
    }

    public java.lang.String J2() {
        return this.f18756c;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.location.places.PlaceReport)) {
            return false;
        }
        com.google.android.gms.location.places.PlaceReport placeReport = (com.google.android.gms.location.places.PlaceReport) obj;
        return z3.AbstractC3517i.a(this.f18755b, placeReport.f18755b) && z3.AbstractC3517i.a(this.f18756c, placeReport.f18756c) && z3.AbstractC3517i.a(this.f18757d, placeReport.f18757d);
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(this.f18755b, this.f18756c, this.f18757d);
    }

    public java.lang.String toString() {
        z3.AbstractC3517i.a c9 = z3.AbstractC3517i.c(this);
        c9.a("placeId", this.f18755b);
        c9.a("tag", this.f18756c);
        if (!"unknown".equals(this.f18757d)) {
            c9.a("source", this.f18757d);
        }
        return c9.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f18754a);
        A3.b.w(parcel, 2, I2(), false);
        A3.b.w(parcel, 3, J2(), false);
        A3.b.w(parcel, 4, this.f18757d, false);
        A3.b.b(parcel, a9);
    }
}
