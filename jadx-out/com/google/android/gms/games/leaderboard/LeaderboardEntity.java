package com.google.android.gms.games.leaderboard;

@com.google.android.apps.common.proguard.UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_apk/classes.dex */
public final class LeaderboardEntity implements Y3.a {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f16703a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f16704b;

    /* renamed from: c, reason: collision with root package name */
    private final android.net.Uri f16705c;

    /* renamed from: d, reason: collision with root package name */
    private final int f16706d;

    /* renamed from: e, reason: collision with root package name */
    private final java.util.ArrayList f16707e;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.String f16708f;

    static int i(Y3.a aVar) {
        return z3.AbstractC3517i.b(aVar.N1(), aVar.k(), aVar.j(), java.lang.Integer.valueOf(aVar.L0()), aVar.o0());
    }

    static java.lang.String l(Y3.a aVar) {
        return z3.AbstractC3517i.c(aVar).a("LeaderboardId", aVar.N1()).a("DisplayName", aVar.k()).a("IconImageUri", aVar.j()).a("IconImageUrl", aVar.getIconImageUrl()).a("ScoreOrder", java.lang.Integer.valueOf(aVar.L0())).a("Variants", aVar.o0()).toString();
    }

    static boolean m(Y3.a aVar, java.lang.Object obj) {
        if (!(obj instanceof Y3.a)) {
            return false;
        }
        if (aVar == obj) {
            return true;
        }
        Y3.a aVar2 = (Y3.a) obj;
        return z3.AbstractC3517i.a(aVar2.N1(), aVar.N1()) && z3.AbstractC3517i.a(aVar2.k(), aVar.k()) && z3.AbstractC3517i.a(aVar2.j(), aVar.j()) && z3.AbstractC3517i.a(java.lang.Integer.valueOf(aVar2.L0()), java.lang.Integer.valueOf(aVar.L0())) && z3.AbstractC3517i.a(aVar2.o0(), aVar.o0());
    }

    @Override // Y3.a
    public final int L0() {
        return this.f16706d;
    }

    @Override // Y3.a
    public final java.lang.String N1() {
        return this.f16703a;
    }

    public final boolean equals(java.lang.Object obj) {
        return m(this, obj);
    }

    @Override // Y3.a
    public java.lang.String getIconImageUrl() {
        return this.f16708f;
    }

    public final int hashCode() {
        return i(this);
    }

    @Override // Y3.a
    public final android.net.Uri j() {
        return this.f16705c;
    }

    @Override // Y3.a
    public final java.lang.String k() {
        return this.f16704b;
    }

    @Override // Y3.a
    public final java.util.ArrayList o0() {
        return new java.util.ArrayList(this.f16707e);
    }

    public final java.lang.String toString() {
        return l(this);
    }
}
