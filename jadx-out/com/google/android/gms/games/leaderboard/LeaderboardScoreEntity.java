package com.google.android.gms.games.leaderboard;

@com.google.android.apps.common.proguard.UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_apk/classes.dex */
public final class LeaderboardScoreEntity implements Y3.b {

    /* renamed from: a, reason: collision with root package name */
    private final long f16709a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f16710b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f16711c;

    /* renamed from: d, reason: collision with root package name */
    private final long f16712d;

    /* renamed from: e, reason: collision with root package name */
    private final long f16713e;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.String f16714f;

    /* renamed from: g, reason: collision with root package name */
    private final android.net.Uri f16715g;

    /* renamed from: h, reason: collision with root package name */
    private final android.net.Uri f16716h;

    /* renamed from: i, reason: collision with root package name */
    private final com.google.android.gms.games.PlayerEntity f16717i;

    /* renamed from: j, reason: collision with root package name */
    private final java.lang.String f16718j;

    /* renamed from: k, reason: collision with root package name */
    private final java.lang.String f16719k;

    /* renamed from: l, reason: collision with root package name */
    private final java.lang.String f16720l;

    static int i(Y3.b bVar) {
        return z3.AbstractC3517i.b(java.lang.Long.valueOf(bVar.B0()), bVar.r2(), java.lang.Long.valueOf(bVar.A0()), bVar.S1(), java.lang.Long.valueOf(bVar.v0()), bVar.G1(), bVar.Q1(), bVar.g2(), bVar.C());
    }

    static java.lang.String l(Y3.b bVar) {
        return z3.AbstractC3517i.c(bVar).a("Rank", java.lang.Long.valueOf(bVar.B0())).a("DisplayRank", bVar.r2()).a("Score", java.lang.Long.valueOf(bVar.A0())).a("DisplayScore", bVar.S1()).a("Timestamp", java.lang.Long.valueOf(bVar.v0())).a("DisplayName", bVar.G1()).a("IconImageUri", bVar.Q1()).a("IconImageUrl", bVar.getScoreHolderIconImageUrl()).a("HiResImageUri", bVar.g2()).a("HiResImageUrl", bVar.getScoreHolderHiResImageUrl()).a("Player", bVar.C() == null ? null : bVar.C()).a("ScoreTag", bVar.f0()).toString();
    }

    static boolean m(Y3.b bVar, java.lang.Object obj) {
        if (!(obj instanceof Y3.b)) {
            return false;
        }
        if (bVar == obj) {
            return true;
        }
        Y3.b bVar2 = (Y3.b) obj;
        return z3.AbstractC3517i.a(java.lang.Long.valueOf(bVar2.B0()), java.lang.Long.valueOf(bVar.B0())) && z3.AbstractC3517i.a(bVar2.r2(), bVar.r2()) && z3.AbstractC3517i.a(java.lang.Long.valueOf(bVar2.A0()), java.lang.Long.valueOf(bVar.A0())) && z3.AbstractC3517i.a(bVar2.S1(), bVar.S1()) && z3.AbstractC3517i.a(java.lang.Long.valueOf(bVar2.v0()), java.lang.Long.valueOf(bVar.v0())) && z3.AbstractC3517i.a(bVar2.G1(), bVar.G1()) && z3.AbstractC3517i.a(bVar2.Q1(), bVar.Q1()) && z3.AbstractC3517i.a(bVar2.g2(), bVar.g2()) && z3.AbstractC3517i.a(bVar2.C(), bVar.C()) && z3.AbstractC3517i.a(bVar2.f0(), bVar.f0());
    }

    @Override // Y3.b
    public final long A0() {
        return this.f16712d;
    }

    @Override // Y3.b
    public final long B0() {
        return this.f16709a;
    }

    @Override // Y3.b
    public final com.google.android.gms.games.Player C() {
        return this.f16717i;
    }

    @Override // Y3.b
    public final java.lang.String G1() {
        com.google.android.gms.games.PlayerEntity playerEntity = this.f16717i;
        return playerEntity == null ? this.f16714f : playerEntity.k();
    }

    @Override // Y3.b
    public final android.net.Uri Q1() {
        com.google.android.gms.games.PlayerEntity playerEntity = this.f16717i;
        return playerEntity == null ? this.f16715g : playerEntity.j();
    }

    @Override // Y3.b
    public final java.lang.String S1() {
        return this.f16711c;
    }

    public final boolean equals(java.lang.Object obj) {
        return m(this, obj);
    }

    @Override // Y3.b
    public final java.lang.String f0() {
        return this.f16718j;
    }

    @Override // Y3.b
    public final android.net.Uri g2() {
        com.google.android.gms.games.PlayerEntity playerEntity = this.f16717i;
        return playerEntity == null ? this.f16716h : playerEntity.s();
    }

    @Override // Y3.b
    public java.lang.String getScoreHolderHiResImageUrl() {
        com.google.android.gms.games.PlayerEntity playerEntity = this.f16717i;
        return playerEntity == null ? this.f16720l : playerEntity.getHiResImageUrl();
    }

    @Override // Y3.b
    public java.lang.String getScoreHolderIconImageUrl() {
        com.google.android.gms.games.PlayerEntity playerEntity = this.f16717i;
        return playerEntity == null ? this.f16719k : playerEntity.getIconImageUrl();
    }

    public final int hashCode() {
        return i(this);
    }

    @Override // Y3.b
    public final java.lang.String r2() {
        return this.f16710b;
    }

    public final java.lang.String toString() {
        return l(this);
    }

    @Override // Y3.b
    public final long v0() {
        return this.f16713e;
    }
}
