package com.google.android.gms.internal.location;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzba extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    /* renamed from: a, reason: collision with root package name */
    final com.google.android.gms.location.LocationRequest f17260a;

    /* renamed from: b, reason: collision with root package name */
    final java.util.List f17261b;

    /* renamed from: c, reason: collision with root package name */
    final java.lang.String f17262c;

    /* renamed from: d, reason: collision with root package name */
    final boolean f17263d;

    /* renamed from: e, reason: collision with root package name */
    final boolean f17264e;

    /* renamed from: f, reason: collision with root package name */
    final boolean f17265f;

    /* renamed from: g, reason: collision with root package name */
    final java.lang.String f17266g;

    /* renamed from: h, reason: collision with root package name */
    final boolean f17267h;

    /* renamed from: i, reason: collision with root package name */
    boolean f17268i;

    /* renamed from: j, reason: collision with root package name */
    java.lang.String f17269j;

    /* renamed from: k, reason: collision with root package name */
    long f17270k;

    /* renamed from: l, reason: collision with root package name */
    static final java.util.List f17259l = java.util.Collections.EMPTY_LIST;
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.location.zzba> CREATOR = new com.google.android.gms.internal.location.b();

    zzba(com.google.android.gms.location.LocationRequest locationRequest, java.util.List list, java.lang.String str, boolean z9, boolean z10, boolean z11, java.lang.String str2, boolean z12, boolean z13, java.lang.String str3, long j9) {
        this.f17260a = locationRequest;
        this.f17261b = list;
        this.f17262c = str;
        this.f17263d = z9;
        this.f17264e = z10;
        this.f17265f = z11;
        this.f17266g = str2;
        this.f17267h = z12;
        this.f17268i = z13;
        this.f17269j = str3;
        this.f17270k = j9;
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj instanceof com.google.android.gms.internal.location.zzba) {
            com.google.android.gms.internal.location.zzba zzbaVar = (com.google.android.gms.internal.location.zzba) obj;
            if (z3.AbstractC3517i.a(this.f17260a, zzbaVar.f17260a) && z3.AbstractC3517i.a(this.f17261b, zzbaVar.f17261b) && z3.AbstractC3517i.a(this.f17262c, zzbaVar.f17262c) && this.f17263d == zzbaVar.f17263d && this.f17264e == zzbaVar.f17264e && this.f17265f == zzbaVar.f17265f && z3.AbstractC3517i.a(this.f17266g, zzbaVar.f17266g) && this.f17267h == zzbaVar.f17267h && this.f17268i == zzbaVar.f17268i && z3.AbstractC3517i.a(this.f17269j, zzbaVar.f17269j)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f17260a.hashCode();
    }

    public final java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(this.f17260a);
        if (this.f17262c != null) {
            sb.append(" tag=");
            sb.append(this.f17262c);
        }
        if (this.f17266g != null) {
            sb.append(" moduleId=");
            sb.append(this.f17266g);
        }
        if (this.f17269j != null) {
            sb.append(" contextAttributionTag=");
            sb.append(this.f17269j);
        }
        sb.append(" hideAppOps=");
        sb.append(this.f17263d);
        sb.append(" clients=");
        sb.append(this.f17261b);
        sb.append(" forceCoarseLocation=");
        sb.append(this.f17264e);
        if (this.f17265f) {
            sb.append(" exemptFromBackgroundThrottle");
        }
        if (this.f17267h) {
            sb.append(" locationSettingsIgnored");
        }
        if (this.f17268i) {
            sb.append(" inaccurateLocationsDelayed");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 1, this.f17260a, i9, false);
        A3.b.A(parcel, 5, this.f17261b, false);
        A3.b.w(parcel, 6, this.f17262c, false);
        A3.b.c(parcel, 7, this.f17263d);
        A3.b.c(parcel, 8, this.f17264e);
        A3.b.c(parcel, 9, this.f17265f);
        A3.b.w(parcel, 10, this.f17266g, false);
        A3.b.c(parcel, 11, this.f17267h);
        A3.b.c(parcel, 12, this.f17268i);
        A3.b.w(parcel, 13, this.f17269j, false);
        A3.b.r(parcel, 14, this.f17270k);
        A3.b.b(parcel, a9);
    }
}
