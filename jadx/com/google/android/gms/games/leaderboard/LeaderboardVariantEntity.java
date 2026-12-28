package com.google.android.gms.games.leaderboard;

import Y3.c;
import com.google.android.apps.common.proguard.UsedByReflection;
import h4.AbstractC1545e;
import z3.AbstractC2544i;

@UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class LeaderboardVariantEntity implements c {

    /* renamed from: a, reason: collision with root package name */
    private final int f13638a;

    /* renamed from: b, reason: collision with root package name */
    private final int f13639b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f13640c;

    /* renamed from: d, reason: collision with root package name */
    private final long f13641d;

    /* renamed from: e, reason: collision with root package name */
    private final String f13642e;

    /* renamed from: f, reason: collision with root package name */
    private final long f13643f;

    /* renamed from: g, reason: collision with root package name */
    private final String f13644g;

    /* renamed from: h, reason: collision with root package name */
    private final long f13645h;

    /* renamed from: i, reason: collision with root package name */
    private final String f13646i;

    /* renamed from: j, reason: collision with root package name */
    private final String f13647j;

    /* renamed from: k, reason: collision with root package name */
    private final String f13648k;

    static int i(c cVar) {
        return AbstractC2544i.b(Integer.valueOf(cVar.O1()), Integer.valueOf(cVar.v2()), Boolean.valueOf(cVar.H()), Long.valueOf(cVar.Z1()), cVar.z(), Long.valueOf(cVar.E1()), cVar.c2(), Long.valueOf(cVar.W0()), cVar.zza(), cVar.zzb(), cVar.a());
    }

    static String l(c cVar) {
        String str;
        AbstractC2544i.a a5 = AbstractC2544i.c(cVar).a("TimeSpan", AbstractC1545e.a(cVar.O1()));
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
                    throw new IllegalArgumentException("Unknown leaderboard collection: " + v22);
                }
            }
        } else {
            str = "SOCIAL";
        }
        return a5.a("Collection", str).a("RawPlayerScore", cVar.H() ? Long.valueOf(cVar.Z1()) : "none").a("DisplayPlayerScore", cVar.H() ? cVar.z() : "none").a("PlayerRank", cVar.H() ? Long.valueOf(cVar.E1()) : "none").a("DisplayPlayerRank", cVar.H() ? cVar.c2() : "none").a("NumScores", Long.valueOf(cVar.W0())).a("TopPageNextToken", cVar.zza()).a("WindowPageNextToken", cVar.zzb()).a("WindowPagePrevToken", cVar.a()).toString();
    }

    static boolean m(c cVar, Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        if (cVar == obj) {
            return true;
        }
        c cVar2 = (c) obj;
        return AbstractC2544i.a(Integer.valueOf(cVar2.O1()), Integer.valueOf(cVar.O1())) && AbstractC2544i.a(Integer.valueOf(cVar2.v2()), Integer.valueOf(cVar.v2())) && AbstractC2544i.a(Boolean.valueOf(cVar2.H()), Boolean.valueOf(cVar.H())) && AbstractC2544i.a(Long.valueOf(cVar2.Z1()), Long.valueOf(cVar.Z1())) && AbstractC2544i.a(cVar2.z(), cVar.z()) && AbstractC2544i.a(Long.valueOf(cVar2.E1()), Long.valueOf(cVar.E1())) && AbstractC2544i.a(cVar2.c2(), cVar.c2()) && AbstractC2544i.a(Long.valueOf(cVar2.W0()), Long.valueOf(cVar.W0())) && AbstractC2544i.a(cVar2.zza(), cVar.zza()) && AbstractC2544i.a(cVar2.zzb(), cVar.zzb()) && AbstractC2544i.a(cVar2.a(), cVar.a());
    }

    @Override // Y3.c
    public final long E1() {
        return this.f13643f;
    }

    @Override // Y3.c
    public final boolean H() {
        return this.f13640c;
    }

    @Override // Y3.c
    public final int O1() {
        return this.f13638a;
    }

    @Override // Y3.c
    public final long W0() {
        return this.f13645h;
    }

    @Override // Y3.c
    public final long Z1() {
        return this.f13641d;
    }

    @Override // Y3.c
    public final String a() {
        return this.f13647j;
    }

    @Override // Y3.c
    public final String c2() {
        return this.f13644g;
    }

    public final boolean equals(Object obj) {
        return m(this, obj);
    }

    public final int hashCode() {
        return i(this);
    }

    public final String toString() {
        return l(this);
    }

    @Override // Y3.c
    public final int v2() {
        return this.f13639b;
    }

    @Override // Y3.c
    public final String z() {
        return this.f13642e;
    }

    @Override // Y3.c
    public final String zza() {
        return this.f13646i;
    }

    @Override // Y3.c
    public final String zzb() {
        return this.f13648k;
    }
}
