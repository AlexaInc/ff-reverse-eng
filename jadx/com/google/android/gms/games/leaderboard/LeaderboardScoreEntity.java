package com.google.android.gms.games.leaderboard;

import Y3.b;
import android.net.Uri;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.games.Player;
import com.google.android.gms.games.PlayerEntity;
import z3.AbstractC2544i;

@UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class LeaderboardScoreEntity implements b {

    /* renamed from: a, reason: collision with root package name */
    private final long f13626a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13627b;

    /* renamed from: c, reason: collision with root package name */
    private final String f13628c;

    /* renamed from: d, reason: collision with root package name */
    private final long f13629d;

    /* renamed from: e, reason: collision with root package name */
    private final long f13630e;

    /* renamed from: f, reason: collision with root package name */
    private final String f13631f;

    /* renamed from: g, reason: collision with root package name */
    private final Uri f13632g;

    /* renamed from: h, reason: collision with root package name */
    private final Uri f13633h;

    /* renamed from: i, reason: collision with root package name */
    private final PlayerEntity f13634i;

    /* renamed from: j, reason: collision with root package name */
    private final String f13635j;

    /* renamed from: k, reason: collision with root package name */
    private final String f13636k;

    /* renamed from: l, reason: collision with root package name */
    private final String f13637l;

    static int i(b bVar) {
        return AbstractC2544i.b(Long.valueOf(bVar.B0()), bVar.r2(), Long.valueOf(bVar.A0()), bVar.S1(), Long.valueOf(bVar.v0()), bVar.G1(), bVar.Q1(), bVar.g2(), bVar.C());
    }

    static String l(b bVar) {
        return AbstractC2544i.c(bVar).a("Rank", Long.valueOf(bVar.B0())).a("DisplayRank", bVar.r2()).a("Score", Long.valueOf(bVar.A0())).a("DisplayScore", bVar.S1()).a("Timestamp", Long.valueOf(bVar.v0())).a("DisplayName", bVar.G1()).a("IconImageUri", bVar.Q1()).a("IconImageUrl", bVar.getScoreHolderIconImageUrl()).a("HiResImageUri", bVar.g2()).a("HiResImageUrl", bVar.getScoreHolderHiResImageUrl()).a("Player", bVar.C() == null ? null : bVar.C()).a("ScoreTag", bVar.f0()).toString();
    }

    static boolean m(b bVar, Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        if (bVar == obj) {
            return true;
        }
        b bVar2 = (b) obj;
        return AbstractC2544i.a(Long.valueOf(bVar2.B0()), Long.valueOf(bVar.B0())) && AbstractC2544i.a(bVar2.r2(), bVar.r2()) && AbstractC2544i.a(Long.valueOf(bVar2.A0()), Long.valueOf(bVar.A0())) && AbstractC2544i.a(bVar2.S1(), bVar.S1()) && AbstractC2544i.a(Long.valueOf(bVar2.v0()), Long.valueOf(bVar.v0())) && AbstractC2544i.a(bVar2.G1(), bVar.G1()) && AbstractC2544i.a(bVar2.Q1(), bVar.Q1()) && AbstractC2544i.a(bVar2.g2(), bVar.g2()) && AbstractC2544i.a(bVar2.C(), bVar.C()) && AbstractC2544i.a(bVar2.f0(), bVar.f0());
    }

    @Override // Y3.b
    public final long A0() {
        return this.f13629d;
    }

    @Override // Y3.b
    public final long B0() {
        return this.f13626a;
    }

    @Override // Y3.b
    public final Player C() {
        return this.f13634i;
    }

    @Override // Y3.b
    public final String G1() {
        PlayerEntity playerEntity = this.f13634i;
        return playerEntity == null ? this.f13631f : playerEntity.k();
    }

    @Override // Y3.b
    public final Uri Q1() {
        PlayerEntity playerEntity = this.f13634i;
        return playerEntity == null ? this.f13632g : playerEntity.j();
    }

    @Override // Y3.b
    public final String S1() {
        return this.f13628c;
    }

    public final boolean equals(Object obj) {
        return m(this, obj);
    }

    @Override // Y3.b
    public final String f0() {
        return this.f13635j;
    }

    @Override // Y3.b
    public final Uri g2() {
        PlayerEntity playerEntity = this.f13634i;
        return playerEntity == null ? this.f13633h : playerEntity.s();
    }

    @Override // Y3.b
    public String getScoreHolderHiResImageUrl() {
        PlayerEntity playerEntity = this.f13634i;
        return playerEntity == null ? this.f13637l : playerEntity.getHiResImageUrl();
    }

    @Override // Y3.b
    public String getScoreHolderIconImageUrl() {
        PlayerEntity playerEntity = this.f13634i;
        return playerEntity == null ? this.f13636k : playerEntity.getIconImageUrl();
    }

    public final int hashCode() {
        return i(this);
    }

    @Override // Y3.b
    public final String r2() {
        return this.f13627b;
    }

    public final String toString() {
        return l(this);
    }

    @Override // Y3.b
    public final long v0() {
        return this.f13630e;
    }
}
