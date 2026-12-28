package com.google.android.gms.games.stats;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.games.internal.zzh;
import z3.AbstractC2544i;

@UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class PlayerStatsEntity extends zzh implements PlayerStats {

    @NonNull
    public static final Parcelable.Creator<PlayerStatsEntity> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final float f13674a;

    /* renamed from: b, reason: collision with root package name */
    private final float f13675b;

    /* renamed from: c, reason: collision with root package name */
    private final int f13676c;

    /* renamed from: d, reason: collision with root package name */
    private final int f13677d;

    /* renamed from: e, reason: collision with root package name */
    private final int f13678e;

    /* renamed from: f, reason: collision with root package name */
    private final float f13679f;

    /* renamed from: g, reason: collision with root package name */
    private final float f13680g;

    /* renamed from: h, reason: collision with root package name */
    private final Bundle f13681h;

    /* renamed from: i, reason: collision with root package name */
    private final float f13682i;

    /* renamed from: j, reason: collision with root package name */
    private final float f13683j;

    /* renamed from: k, reason: collision with root package name */
    private final float f13684k;

    PlayerStatsEntity(float f5, float f6, int i5, int i6, int i7, float f7, float f8, Bundle bundle, float f9, float f10, float f11) {
        this.f13674a = f5;
        this.f13675b = f6;
        this.f13676c = i5;
        this.f13677d = i6;
        this.f13678e = i7;
        this.f13679f = f7;
        this.f13680g = f8;
        this.f13681h = bundle;
        this.f13682i = f9;
        this.f13683j = f10;
        this.f13684k = f11;
    }

    static int I2(PlayerStats playerStats) {
        return AbstractC2544i.b(Float.valueOf(playerStats.G2()), Float.valueOf(playerStats.u()), Integer.valueOf(playerStats.o2()), Integer.valueOf(playerStats.l1()), Integer.valueOf(playerStats.S()), Float.valueOf(playerStats.f1()), Float.valueOf(playerStats.a0()), Float.valueOf(playerStats.j1()), Float.valueOf(playerStats.l2()), Float.valueOf(playerStats.r0()));
    }

    static String J2(PlayerStats playerStats) {
        return AbstractC2544i.c(playerStats).a("AverageSessionLength", Float.valueOf(playerStats.G2())).a("ChurnProbability", Float.valueOf(playerStats.u())).a("DaysSinceLastPlayed", Integer.valueOf(playerStats.o2())).a("NumberOfPurchases", Integer.valueOf(playerStats.l1())).a("NumberOfSessions", Integer.valueOf(playerStats.S())).a("SessionPercentile", Float.valueOf(playerStats.f1())).a("SpendPercentile", Float.valueOf(playerStats.a0())).a("SpendProbability", Float.valueOf(playerStats.j1())).a("HighSpenderProbability", Float.valueOf(playerStats.l2())).a("TotalSpendNext28Days", Float.valueOf(playerStats.r0())).toString();
    }

    static boolean K2(PlayerStats playerStats, Object obj) {
        if (!(obj instanceof PlayerStats)) {
            return false;
        }
        if (playerStats == obj) {
            return true;
        }
        PlayerStats playerStats2 = (PlayerStats) obj;
        return AbstractC2544i.a(Float.valueOf(playerStats2.G2()), Float.valueOf(playerStats.G2())) && AbstractC2544i.a(Float.valueOf(playerStats2.u()), Float.valueOf(playerStats.u())) && AbstractC2544i.a(Integer.valueOf(playerStats2.o2()), Integer.valueOf(playerStats.o2())) && AbstractC2544i.a(Integer.valueOf(playerStats2.l1()), Integer.valueOf(playerStats.l1())) && AbstractC2544i.a(Integer.valueOf(playerStats2.S()), Integer.valueOf(playerStats.S())) && AbstractC2544i.a(Float.valueOf(playerStats2.f1()), Float.valueOf(playerStats.f1())) && AbstractC2544i.a(Float.valueOf(playerStats2.a0()), Float.valueOf(playerStats.a0())) && AbstractC2544i.a(Float.valueOf(playerStats2.j1()), Float.valueOf(playerStats.j1())) && AbstractC2544i.a(Float.valueOf(playerStats2.l2()), Float.valueOf(playerStats.l2())) && AbstractC2544i.a(Float.valueOf(playerStats2.r0()), Float.valueOf(playerStats.r0()));
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final float G2() {
        return this.f13674a;
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final int S() {
        return this.f13678e;
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final float a0() {
        return this.f13680g;
    }

    public final boolean equals(Object obj) {
        return K2(this, obj);
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final float f1() {
        return this.f13679f;
    }

    public final int hashCode() {
        return I2(this);
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final float j1() {
        return this.f13682i;
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final int l1() {
        return this.f13677d;
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final float l2() {
        return this.f13683j;
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final int o2() {
        return this.f13676c;
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final float r0() {
        return this.f13684k;
    }

    public final String toString() {
        return J2(this);
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final float u() {
        return this.f13675b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        a.a(this, parcel, i5);
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final Bundle zza() {
        return this.f13681h;
    }

    public PlayerStatsEntity(PlayerStats playerStats) {
        this.f13674a = playerStats.G2();
        this.f13675b = playerStats.u();
        this.f13676c = playerStats.o2();
        this.f13677d = playerStats.l1();
        this.f13678e = playerStats.S();
        this.f13679f = playerStats.f1();
        this.f13680g = playerStats.a0();
        this.f13682i = playerStats.j1();
        this.f13683j = playerStats.l2();
        this.f13684k = playerStats.r0();
        this.f13681h = playerStats.zza();
    }
}
