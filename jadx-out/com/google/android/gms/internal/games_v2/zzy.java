package com.google.android.gms.internal.games_v2;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzy extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.games_v2.zzy> CREATOR = new com.google.android.gms.internal.games_v2.e();

    /* renamed from: a, reason: collision with root package name */
    private final int f17255a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.internal.games_v2.zzaf f17256b;

    zzy(int i9, com.google.android.gms.internal.games_v2.zzaf zzafVar) {
        this.f17255a = i9;
        this.f17256b = zzafVar;
    }

    public static com.google.android.gms.internal.games_v2.zzy I2(int i9) {
        return new com.google.android.gms.internal.games_v2.zzy(i9, null);
    }

    public static com.google.android.gms.internal.games_v2.zzy J2(int i9, com.google.android.gms.internal.games_v2.zzaf zzafVar) {
        return new com.google.android.gms.internal.games_v2.zzy(i9, zzafVar);
    }

    public final boolean c() {
        return this.f17256b == null;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.internal.games_v2.zzy)) {
            return false;
        }
        com.google.android.gms.internal.games_v2.zzy zzyVar = (com.google.android.gms.internal.games_v2.zzy) obj;
        return this.f17255a == zzyVar.f17255a && z3.AbstractC3517i.a(this.f17256b, zzyVar.f17256b);
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Integer.valueOf(this.f17255a), this.f17256b);
    }

    public final java.lang.String toString() {
        return z3.AbstractC3517i.c(this).a("signInType", java.lang.Integer.valueOf(this.f17255a)).a("previousStepResolutionResult", this.f17256b).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f17255a);
        A3.b.u(parcel, 2, this.f17256b, i9, false);
        A3.b.b(parcel, a9);
    }

    public final int zza() {
        return this.f17255a;
    }
}
