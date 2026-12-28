package com.google.android.gms.location;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzbo extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.location.zzbo> CREATOR = new com.google.android.gms.location.g();

    /* renamed from: a, reason: collision with root package name */
    public final int f18761a;

    /* renamed from: b, reason: collision with root package name */
    public final int f18762b;

    /* renamed from: c, reason: collision with root package name */
    public final long f18763c;

    /* renamed from: d, reason: collision with root package name */
    public final long f18764d;

    zzbo(int i9, int i10, long j9, long j10) {
        this.f18761a = i9;
        this.f18762b = i10;
        this.f18763c = j9;
        this.f18764d = j10;
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj instanceof com.google.android.gms.location.zzbo) {
            com.google.android.gms.location.zzbo zzboVar = (com.google.android.gms.location.zzbo) obj;
            if (this.f18761a == zzboVar.f18761a && this.f18762b == zzboVar.f18762b && this.f18763c == zzboVar.f18763c && this.f18764d == zzboVar.f18764d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Integer.valueOf(this.f18762b), java.lang.Integer.valueOf(this.f18761a), java.lang.Long.valueOf(this.f18764d), java.lang.Long.valueOf(this.f18763c));
    }

    public final java.lang.String toString() {
        return "NetworkLocationStatus: Wifi status: " + this.f18761a + " Cell status: " + this.f18762b + " elapsed time NS: " + this.f18764d + " system time ms: " + this.f18763c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f18761a);
        A3.b.n(parcel, 2, this.f18762b);
        A3.b.r(parcel, 3, this.f18763c);
        A3.b.r(parcel, 4, this.f18764d);
        A3.b.b(parcel, a9);
    }
}
