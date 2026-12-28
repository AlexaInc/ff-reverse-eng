package com.google.android.gms.location;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzbx extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.location.zzbx> CREATOR = new p4.o();

    /* renamed from: a, reason: collision with root package name */
    private final int f18768a;

    /* renamed from: b, reason: collision with root package name */
    private final int f18769b;

    /* renamed from: c, reason: collision with root package name */
    private final int f18770c;

    /* renamed from: d, reason: collision with root package name */
    private final int f18771d;

    public zzbx(int i9, int i10, int i11, int i12) {
        z3.AbstractC3519k.q(i9 >= 0 && i9 <= 23, "Start hour must be in range [0, 23].");
        z3.AbstractC3519k.q(i10 >= 0 && i10 <= 59, "Start minute must be in range [0, 59].");
        z3.AbstractC3519k.q(i11 >= 0 && i11 <= 23, "End hour must be in range [0, 23].");
        z3.AbstractC3519k.q(i12 >= 0 && i12 <= 59, "End minute must be in range [0, 59].");
        z3.AbstractC3519k.q(((i9 + i10) + i11) + i12 > 0, "Parameters can't be all 0.");
        this.f18768a = i9;
        this.f18769b = i10;
        this.f18770c = i11;
        this.f18771d = i12;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.location.zzbx)) {
            return false;
        }
        com.google.android.gms.location.zzbx zzbxVar = (com.google.android.gms.location.zzbx) obj;
        return this.f18768a == zzbxVar.f18768a && this.f18769b == zzbxVar.f18769b && this.f18770c == zzbxVar.f18770c && this.f18771d == zzbxVar.f18771d;
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Integer.valueOf(this.f18768a), java.lang.Integer.valueOf(this.f18769b), java.lang.Integer.valueOf(this.f18770c), java.lang.Integer.valueOf(this.f18771d));
    }

    public final java.lang.String toString() {
        int i9 = this.f18768a;
        int i10 = this.f18769b;
        int i11 = this.f18770c;
        int i12 = this.f18771d;
        java.lang.StringBuilder sb = new java.lang.StringBuilder(117);
        sb.append("UserPreferredSleepWindow [startHour=");
        sb.append(i9);
        sb.append(", startMinute=");
        sb.append(i10);
        sb.append(", endHour=");
        sb.append(i11);
        sb.append(", endMinute=");
        sb.append(i12);
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        z3.AbstractC3519k.l(parcel);
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f18768a);
        A3.b.n(parcel, 2, this.f18769b);
        A3.b.n(parcel, 3, this.f18770c);
        A3.b.n(parcel, 4, this.f18771d);
        A3.b.b(parcel, a9);
    }
}
