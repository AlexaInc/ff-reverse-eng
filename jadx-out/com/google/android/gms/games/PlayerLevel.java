package com.google.android.gms.games;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class PlayerLevel extends com.google.android.gms.games.internal.zzh {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.games.PlayerLevel> CREATOR = new T3.x();

    /* renamed from: a, reason: collision with root package name */
    private final int f16578a;

    /* renamed from: b, reason: collision with root package name */
    private final long f16579b;

    /* renamed from: c, reason: collision with root package name */
    private final long f16580c;

    public PlayerLevel(int i9, long j9, long j10) {
        z3.AbstractC3519k.q(j9 >= 0, "Min XP must be positive!");
        z3.AbstractC3519k.q(j10 > j9, "Max XP must be more than min XP!");
        this.f16578a = i9;
        this.f16579b = j9;
        this.f16580c = j10;
    }

    public int I2() {
        return this.f16578a;
    }

    public long J2() {
        return this.f16580c;
    }

    public long K2() {
        return this.f16579b;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.games.PlayerLevel)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        com.google.android.gms.games.PlayerLevel playerLevel = (com.google.android.gms.games.PlayerLevel) obj;
        return z3.AbstractC3517i.a(java.lang.Integer.valueOf(playerLevel.I2()), java.lang.Integer.valueOf(I2())) && z3.AbstractC3517i.a(java.lang.Long.valueOf(playerLevel.K2()), java.lang.Long.valueOf(K2())) && z3.AbstractC3517i.a(java.lang.Long.valueOf(playerLevel.J2()), java.lang.Long.valueOf(J2()));
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Integer.valueOf(this.f16578a), java.lang.Long.valueOf(this.f16579b), java.lang.Long.valueOf(this.f16580c));
    }

    public java.lang.String toString() {
        return z3.AbstractC3517i.c(this).a("LevelNumber", java.lang.Integer.valueOf(I2())).a("MinXp", java.lang.Long.valueOf(K2())).a("MaxXp", java.lang.Long.valueOf(J2())).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, I2());
        A3.b.r(parcel, 2, K2());
        A3.b.r(parcel, 3, J2());
        A3.b.b(parcel, a9);
    }
}
