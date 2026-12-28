package com.google.android.gms.games.leaderboard;

import Y3.a;
import android.net.Uri;
import com.google.android.apps.common.proguard.UsedByReflection;
import java.util.ArrayList;
import z3.AbstractC2544i;

@UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class LeaderboardEntity implements a {

    /* renamed from: a, reason: collision with root package name */
    private final String f13620a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13621b;

    /* renamed from: c, reason: collision with root package name */
    private final Uri f13622c;

    /* renamed from: d, reason: collision with root package name */
    private final int f13623d;

    /* renamed from: e, reason: collision with root package name */
    private final ArrayList f13624e;

    /* renamed from: f, reason: collision with root package name */
    private final String f13625f;

    static int i(a aVar) {
        return AbstractC2544i.b(aVar.N1(), aVar.k(), aVar.j(), Integer.valueOf(aVar.L0()), aVar.o0());
    }

    static String l(a aVar) {
        return AbstractC2544i.c(aVar).a("LeaderboardId", aVar.N1()).a("DisplayName", aVar.k()).a("IconImageUri", aVar.j()).a("IconImageUrl", aVar.getIconImageUrl()).a("ScoreOrder", Integer.valueOf(aVar.L0())).a("Variants", aVar.o0()).toString();
    }

    static boolean m(a aVar, Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        if (aVar == obj) {
            return true;
        }
        a aVar2 = (a) obj;
        return AbstractC2544i.a(aVar2.N1(), aVar.N1()) && AbstractC2544i.a(aVar2.k(), aVar.k()) && AbstractC2544i.a(aVar2.j(), aVar.j()) && AbstractC2544i.a(Integer.valueOf(aVar2.L0()), Integer.valueOf(aVar.L0())) && AbstractC2544i.a(aVar2.o0(), aVar.o0());
    }

    @Override // Y3.a
    public final int L0() {
        return this.f13623d;
    }

    @Override // Y3.a
    public final String N1() {
        return this.f13620a;
    }

    public final boolean equals(Object obj) {
        return m(this, obj);
    }

    @Override // Y3.a
    public String getIconImageUrl() {
        return this.f13625f;
    }

    public final int hashCode() {
        return i(this);
    }

    @Override // Y3.a
    public final Uri j() {
        return this.f13622c;
    }

    @Override // Y3.a
    public final String k() {
        return this.f13621b;
    }

    @Override // Y3.a
    public final ArrayList o0() {
        return new ArrayList(this.f13624e);
    }

    public final String toString() {
        return l(this);
    }
}
