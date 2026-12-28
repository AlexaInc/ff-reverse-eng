package com.google.android.gms.games;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class PlayerLevelInfo extends com.google.android.gms.games.internal.zzh {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.games.PlayerLevelInfo> CREATOR = new T3.y();

    /* renamed from: a, reason: collision with root package name */
    private final long f16581a;

    /* renamed from: b, reason: collision with root package name */
    private final long f16582b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.games.PlayerLevel f16583c;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.games.PlayerLevel f16584d;

    public PlayerLevelInfo(long j9, long j10, com.google.android.gms.games.PlayerLevel playerLevel, com.google.android.gms.games.PlayerLevel playerLevel2) {
        z3.AbstractC3519k.p(j9 != -1);
        z3.AbstractC3519k.l(playerLevel);
        z3.AbstractC3519k.l(playerLevel2);
        this.f16581a = j9;
        this.f16582b = j10;
        this.f16583c = playerLevel;
        this.f16584d = playerLevel2;
    }

    public com.google.android.gms.games.PlayerLevel I2() {
        return this.f16583c;
    }

    public long J2() {
        return this.f16581a;
    }

    public long K2() {
        return this.f16582b;
    }

    public com.google.android.gms.games.PlayerLevel L2() {
        return this.f16584d;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.games.PlayerLevelInfo)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        com.google.android.gms.games.PlayerLevelInfo playerLevelInfo = (com.google.android.gms.games.PlayerLevelInfo) obj;
        return z3.AbstractC3517i.a(java.lang.Long.valueOf(this.f16581a), java.lang.Long.valueOf(playerLevelInfo.f16581a)) && z3.AbstractC3517i.a(java.lang.Long.valueOf(this.f16582b), java.lang.Long.valueOf(playerLevelInfo.f16582b)) && z3.AbstractC3517i.a(this.f16583c, playerLevelInfo.f16583c) && z3.AbstractC3517i.a(this.f16584d, playerLevelInfo.f16584d);
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Long.valueOf(this.f16581a), java.lang.Long.valueOf(this.f16582b), this.f16583c, this.f16584d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.r(parcel, 1, J2());
        A3.b.r(parcel, 2, K2());
        A3.b.u(parcel, 3, I2(), i9, false);
        A3.b.u(parcel, 4, L2(), i9, false);
        A3.b.b(parcel, a9);
    }
}
