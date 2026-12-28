package com.google.android.gms.games.leaderboard;

@com.google.android.apps.common.proguard.UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_apk/classes.dex */
public final class LeaderboardVariantEntity implements Y3.c {

    /* renamed from: a, reason: collision with root package name */
    private final int f16721a;

    /* renamed from: b, reason: collision with root package name */
    private final int f16722b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f16723c;

    /* renamed from: d, reason: collision with root package name */
    private final long f16724d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f16725e;

    /* renamed from: f, reason: collision with root package name */
    private final long f16726f;

    /* renamed from: g, reason: collision with root package name */
    private final java.lang.String f16727g;

    /* renamed from: h, reason: collision with root package name */
    private final long f16728h;

    /* renamed from: i, reason: collision with root package name */
    private final java.lang.String f16729i;

    /* renamed from: j, reason: collision with root package name */
    private final java.lang.String f16730j;

    /* renamed from: k, reason: collision with root package name */
    private final java.lang.String f16731k;

    static int i(Y3.c cVar) {
        return z3.AbstractC3517i.b(java.lang.Integer.valueOf(cVar.O1()), java.lang.Integer.valueOf(cVar.v2()), java.lang.Boolean.valueOf(cVar.H()), java.lang.Long.valueOf(cVar.Z1()), cVar.z(), java.lang.Long.valueOf(cVar.E1()), cVar.c2(), java.lang.Long.valueOf(cVar.W0()), cVar.zza(), cVar.zzb(), cVar.a());
    }

    static java.lang.String l(Y3.c cVar) {
        java.lang.String str;
        z3.AbstractC3517i.a a9 = z3.AbstractC3517i.c(cVar).a("TimeSpan", h4.AbstractC2039e.a(cVar.O1()));
        int v22 = cVar.v2();
        if (v22 == -1) {
            str = "UNKNOWN";
        } else if (v22 == 0) {
            str = "PUBLIC";
        } else if (v22 != 1) {
            str = "SOCIAL_1P";
            if (v22 != 2) {
                if (v22 == 3) {
                    str = "FRIENDS";
                } else if (v22 != 4) {
                    throw new java.lang.IllegalArgumentException("Unknown leaderboard collection: " + v22);
                }
            }
        } else {
            str = "SOCIAL";
        }
        return a9.a("Collection", str).a("RawPlayerScore", cVar.H() ? java.lang.Long.valueOf(cVar.Z1()) : "none").a("DisplayPlayerScore", cVar.H() ? cVar.z() : "none").a("PlayerRank", cVar.H() ? java.lang.Long.valueOf(cVar.E1()) : "none").a("DisplayPlayerRank", cVar.H() ? cVar.c2() : "none").a("NumScores", java.lang.Long.valueOf(cVar.W0())).a("TopPageNextToken", cVar.zza()).a("WindowPageNextToken", cVar.zzb()).a("WindowPagePrevToken", cVar.a()).toString();
    }

    static boolean m(Y3.c cVar, java.lang.Object obj) {
        if (!(obj instanceof Y3.c)) {
            return false;
        }
        if (cVar == obj) {
            return true;
        }
        Y3.c cVar2 = (Y3.c) obj;
        return z3.AbstractC3517i.a(java.lang.Integer.valueOf(cVar2.O1()), java.lang.Integer.valueOf(cVar.O1())) && z3.AbstractC3517i.a(java.lang.Integer.valueOf(cVar2.v2()), java.lang.Integer.valueOf(cVar.v2())) && z3.AbstractC3517i.a(java.lang.Boolean.valueOf(cVar2.H()), java.lang.Boolean.valueOf(cVar.H())) && z3.AbstractC3517i.a(java.lang.Long.valueOf(cVar2.Z1()), java.lang.Long.valueOf(cVar.Z1())) && z3.AbstractC3517i.a(cVar2.z(), cVar.z()) && z3.AbstractC3517i.a(java.lang.Long.valueOf(cVar2.E1()), java.lang.Long.valueOf(cVar.E1())) && z3.AbstractC3517i.a(cVar2.c2(), cVar.c2()) && z3.AbstractC3517i.a(java.lang.Long.valueOf(cVar2.W0()), java.lang.Long.valueOf(cVar.W0())) && z3.AbstractC3517i.a(cVar2.zza(), cVar.zza()) && z3.AbstractC3517i.a(cVar2.zzb(), cVar.zzb()) && z3.AbstractC3517i.a(cVar2.a(), cVar.a());
    }

    @Override // Y3.c
    public final long E1() {
        return this.f16726f;
    }

    @Override // Y3.c
    public final boolean H() {
        return this.f16723c;
    }

    @Override // Y3.c
    public final int O1() {
        return this.f16721a;
    }

    @Override // Y3.c
    public final long W0() {
        return this.f16728h;
    }

    @Override // Y3.c
    public final long Z1() {
        return this.f16724d;
    }

    @Override // Y3.c
    public final java.lang.String a() {
        return this.f16730j;
    }

    @Override // Y3.c
    public final java.lang.String c2() {
        return this.f16727g;
    }

    public final boolean equals(java.lang.Object obj) {
        return m(this, obj);
    }

    public final int hashCode() {
        return i(this);
    }

    public final java.lang.String toString() {
        return l(this);
    }

    @Override // Y3.c
    public final int v2() {
        return this.f16722b;
    }

    @Override // Y3.c
    public final java.lang.String z() {
        return this.f16725e;
    }

    @Override // Y3.c
    public final java.lang.String zza() {
        return this.f16729i;
    }

    @Override // Y3.c
    public final java.lang.String zzb() {
        return this.f16731k;
    }
}
