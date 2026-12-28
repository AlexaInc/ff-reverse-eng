package com.google.android.gms.games.stats;

@com.google.android.apps.common.proguard.UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_apk/classes.dex */
public class PlayerStatsEntity extends com.google.android.gms.games.internal.zzh implements com.google.android.gms.games.stats.PlayerStats {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.games.stats.PlayerStatsEntity> CREATOR = new com.google.android.gms.games.stats.a();

    /* renamed from: a, reason: collision with root package name */
    private final float f16757a;

    /* renamed from: b, reason: collision with root package name */
    private final float f16758b;

    /* renamed from: c, reason: collision with root package name */
    private final int f16759c;

    /* renamed from: d, reason: collision with root package name */
    private final int f16760d;

    /* renamed from: e, reason: collision with root package name */
    private final int f16761e;

    /* renamed from: f, reason: collision with root package name */
    private final float f16762f;

    /* renamed from: g, reason: collision with root package name */
    private final float f16763g;

    /* renamed from: h, reason: collision with root package name */
    private final android.os.Bundle f16764h;

    /* renamed from: i, reason: collision with root package name */
    private final float f16765i;

    /* renamed from: j, reason: collision with root package name */
    private final float f16766j;

    /* renamed from: k, reason: collision with root package name */
    private final float f16767k;

    PlayerStatsEntity(float f9, float f10, int i9, int i10, int i11, float f11, float f12, android.os.Bundle bundle, float f13, float f14, float f15) {
        this.f16757a = f9;
        this.f16758b = f10;
        this.f16759c = i9;
        this.f16760d = i10;
        this.f16761e = i11;
        this.f16762f = f11;
        this.f16763g = f12;
        this.f16764h = bundle;
        this.f16765i = f13;
        this.f16766j = f14;
        this.f16767k = f15;
    }

    static int I2(com.google.android.gms.games.stats.PlayerStats playerStats) {
        return z3.AbstractC3517i.b(java.lang.Float.valueOf(playerStats.G2()), java.lang.Float.valueOf(playerStats.u()), java.lang.Integer.valueOf(playerStats.o2()), java.lang.Integer.valueOf(playerStats.l1()), java.lang.Integer.valueOf(playerStats.S()), java.lang.Float.valueOf(playerStats.f1()), java.lang.Float.valueOf(playerStats.a0()), java.lang.Float.valueOf(playerStats.j1()), java.lang.Float.valueOf(playerStats.l2()), java.lang.Float.valueOf(playerStats.r0()));
    }

    static java.lang.String J2(com.google.android.gms.games.stats.PlayerStats playerStats) {
        return z3.AbstractC3517i.c(playerStats).a("AverageSessionLength", java.lang.Float.valueOf(playerStats.G2())).a("ChurnProbability", java.lang.Float.valueOf(playerStats.u())).a("DaysSinceLastPlayed", java.lang.Integer.valueOf(playerStats.o2())).a("NumberOfPurchases", java.lang.Integer.valueOf(playerStats.l1())).a("NumberOfSessions", java.lang.Integer.valueOf(playerStats.S())).a("SessionPercentile", java.lang.Float.valueOf(playerStats.f1())).a("SpendPercentile", java.lang.Float.valueOf(playerStats.a0())).a("SpendProbability", java.lang.Float.valueOf(playerStats.j1())).a("HighSpenderProbability", java.lang.Float.valueOf(playerStats.l2())).a("TotalSpendNext28Days", java.lang.Float.valueOf(playerStats.r0())).toString();
    }

    static boolean K2(com.google.android.gms.games.stats.PlayerStats playerStats, java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.games.stats.PlayerStats)) {
            return false;
        }
        if (playerStats == obj) {
            return true;
        }
        com.google.android.gms.games.stats.PlayerStats playerStats2 = (com.google.android.gms.games.stats.PlayerStats) obj;
        return z3.AbstractC3517i.a(java.lang.Float.valueOf(playerStats2.G2()), java.lang.Float.valueOf(playerStats.G2())) && z3.AbstractC3517i.a(java.lang.Float.valueOf(playerStats2.u()), java.lang.Float.valueOf(playerStats.u())) && z3.AbstractC3517i.a(java.lang.Integer.valueOf(playerStats2.o2()), java.lang.Integer.valueOf(playerStats.o2())) && z3.AbstractC3517i.a(java.lang.Integer.valueOf(playerStats2.l1()), java.lang.Integer.valueOf(playerStats.l1())) && z3.AbstractC3517i.a(java.lang.Integer.valueOf(playerStats2.S()), java.lang.Integer.valueOf(playerStats.S())) && z3.AbstractC3517i.a(java.lang.Float.valueOf(playerStats2.f1()), java.lang.Float.valueOf(playerStats.f1())) && z3.AbstractC3517i.a(java.lang.Float.valueOf(playerStats2.a0()), java.lang.Float.valueOf(playerStats.a0())) && z3.AbstractC3517i.a(java.lang.Float.valueOf(playerStats2.j1()), java.lang.Float.valueOf(playerStats.j1())) && z3.AbstractC3517i.a(java.lang.Float.valueOf(playerStats2.l2()), java.lang.Float.valueOf(playerStats.l2())) && z3.AbstractC3517i.a(java.lang.Float.valueOf(playerStats2.r0()), java.lang.Float.valueOf(playerStats.r0()));
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final float G2() {
        return this.f16757a;
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final int S() {
        return this.f16761e;
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final float a0() {
        return this.f16763g;
    }

    public final boolean equals(java.lang.Object obj) {
        return K2(this, obj);
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final float f1() {
        return this.f16762f;
    }

    public final int hashCode() {
        return I2(this);
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final float j1() {
        return this.f16765i;
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final int l1() {
        return this.f16760d;
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final float l2() {
        return this.f16766j;
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final int o2() {
        return this.f16759c;
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final float r0() {
        return this.f16767k;
    }

    public final java.lang.String toString() {
        return J2(this);
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final float u() {
        return this.f16758b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        com.google.android.gms.games.stats.a.a(this, parcel, i9);
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final android.os.Bundle zza() {
        return this.f16764h;
    }

    public PlayerStatsEntity(com.google.android.gms.games.stats.PlayerStats playerStats) {
        this.f16757a = playerStats.G2();
        this.f16758b = playerStats.u();
        this.f16759c = playerStats.o2();
        this.f16760d = playerStats.l1();
        this.f16761e = playerStats.S();
        this.f16762f = playerStats.f1();
        this.f16763g = playerStats.a0();
        this.f16765i = playerStats.j1();
        this.f16766j = playerStats.l2();
        this.f16767k = playerStats.r0();
        this.f16764h = playerStats.zza();
    }
}
