package com.google.android.gms.games;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.games.internal.GamesDowngradeableSafeParcel;
import z3.AbstractC2544i;

@UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class GameEntity extends GamesDowngradeableSafeParcel implements Game {

    @NonNull
    public static final Parcelable.Creator<GameEntity> CREATOR = new b();

    /* renamed from: W0, reason: collision with root package name */
    private final String f13444W0;

    /* renamed from: X, reason: collision with root package name */
    private final int f13445X;

    /* renamed from: X0, reason: collision with root package name */
    private final String f13446X0;

    /* renamed from: Y, reason: collision with root package name */
    private final boolean f13447Y;

    /* renamed from: Y0, reason: collision with root package name */
    private final String f13448Y0;

    /* renamed from: Z, reason: collision with root package name */
    private final boolean f13449Z;

    /* renamed from: Z0, reason: collision with root package name */
    private final boolean f13450Z0;

    /* renamed from: a1, reason: collision with root package name */
    private final boolean f13451a1;

    /* renamed from: b1, reason: collision with root package name */
    private final boolean f13452b1;

    /* renamed from: c, reason: collision with root package name */
    private final String f13453c;

    /* renamed from: c1, reason: collision with root package name */
    private final String f13454c1;

    /* renamed from: d, reason: collision with root package name */
    private final String f13455d;

    /* renamed from: d1, reason: collision with root package name */
    private final boolean f13456d1;

    /* renamed from: e, reason: collision with root package name */
    private final String f13457e;

    /* renamed from: e1, reason: collision with root package name */
    private final boolean f13458e1;

    /* renamed from: f, reason: collision with root package name */
    private final String f13459f;

    /* renamed from: g, reason: collision with root package name */
    private final String f13460g;

    /* renamed from: h, reason: collision with root package name */
    private final String f13461h;

    /* renamed from: i, reason: collision with root package name */
    private final Uri f13462i;

    /* renamed from: j, reason: collision with root package name */
    private final Uri f13463j;

    /* renamed from: k, reason: collision with root package name */
    private final Uri f13464k;

    /* renamed from: l, reason: collision with root package name */
    private final boolean f13465l;

    /* renamed from: v, reason: collision with root package name */
    private final boolean f13466v;

    /* renamed from: w, reason: collision with root package name */
    private final String f13467w;

    /* renamed from: x, reason: collision with root package name */
    private final int f13468x;

    /* renamed from: y, reason: collision with root package name */
    private final int f13469y;

    public GameEntity(Game game) {
        this.f13453c = game.O();
        this.f13457e = game.c0();
        this.f13459f = game.n1();
        this.f13460g = game.getDescription();
        this.f13461h = game.s0();
        this.f13455d = game.k();
        this.f13462i = game.j();
        this.f13444W0 = game.getIconImageUrl();
        this.f13463j = game.s();
        this.f13446X0 = game.getHiResImageUrl();
        this.f13464k = game.D2();
        this.f13448Y0 = game.getFeaturedImageUrl();
        this.f13465l = game.b();
        this.f13466v = game.a();
        this.f13467w = game.zza();
        this.f13468x = 1;
        this.f13469y = game.m1();
        this.f13445X = game.u0();
        this.f13447Y = game.e();
        this.f13449Z = game.d();
        this.f13450Z0 = game.c();
        this.f13451a1 = game.zzb();
        this.f13452b1 = game.Z0();
        this.f13454c1 = game.Q0();
        this.f13456d1 = game.n2();
        this.f13458e1 = game.f();
    }

    static int M2(Game game) {
        return AbstractC2544i.b(game.O(), game.k(), game.c0(), game.n1(), game.getDescription(), game.s0(), game.j(), game.s(), game.D2(), Boolean.valueOf(game.b()), Boolean.valueOf(game.a()), game.zza(), Integer.valueOf(game.m1()), Integer.valueOf(game.u0()), Boolean.valueOf(game.e()), Boolean.valueOf(game.d()), Boolean.valueOf(game.c()), Boolean.valueOf(game.zzb()), Boolean.valueOf(game.Z0()), game.Q0(), Boolean.valueOf(game.n2()), Boolean.valueOf(game.f()));
    }

    static String O2(Game game) {
        return AbstractC2544i.c(game).a("ApplicationId", game.O()).a("DisplayName", game.k()).a("PrimaryCategory", game.c0()).a("SecondaryCategory", game.n1()).a("Description", game.getDescription()).a("DeveloperName", game.s0()).a("IconImageUri", game.j()).a("IconImageUrl", game.getIconImageUrl()).a("HiResImageUri", game.s()).a("HiResImageUrl", game.getHiResImageUrl()).a("FeaturedImageUri", game.D2()).a("FeaturedImageUrl", game.getFeaturedImageUrl()).a("PlayEnabledGame", Boolean.valueOf(game.b())).a("InstanceInstalled", Boolean.valueOf(game.a())).a("InstancePackageName", game.zza()).a("AchievementTotalCount", Integer.valueOf(game.m1())).a("LeaderboardCount", Integer.valueOf(game.u0())).a("AreSnapshotsEnabled", Boolean.valueOf(game.Z0())).a("ThemeColor", game.Q0()).a("HasGamepadSupport", Boolean.valueOf(game.n2())).toString();
    }

    static boolean R2(Game game, Object obj) {
        if (!(obj instanceof Game)) {
            return false;
        }
        if (game == obj) {
            return true;
        }
        Game game2 = (Game) obj;
        return AbstractC2544i.a(game2.O(), game.O()) && AbstractC2544i.a(game2.k(), game.k()) && AbstractC2544i.a(game2.c0(), game.c0()) && AbstractC2544i.a(game2.n1(), game.n1()) && AbstractC2544i.a(game2.getDescription(), game.getDescription()) && AbstractC2544i.a(game2.s0(), game.s0()) && AbstractC2544i.a(game2.j(), game.j()) && AbstractC2544i.a(game2.s(), game.s()) && AbstractC2544i.a(game2.D2(), game.D2()) && AbstractC2544i.a(Boolean.valueOf(game2.b()), Boolean.valueOf(game.b())) && AbstractC2544i.a(Boolean.valueOf(game2.a()), Boolean.valueOf(game.a())) && AbstractC2544i.a(game2.zza(), game.zza()) && AbstractC2544i.a(Integer.valueOf(game2.m1()), Integer.valueOf(game.m1())) && AbstractC2544i.a(Integer.valueOf(game2.u0()), Integer.valueOf(game.u0())) && AbstractC2544i.a(Boolean.valueOf(game2.e()), Boolean.valueOf(game.e())) && AbstractC2544i.a(Boolean.valueOf(game2.d()), Boolean.valueOf(game.d())) && AbstractC2544i.a(Boolean.valueOf(game2.c()), Boolean.valueOf(game.c())) && AbstractC2544i.a(Boolean.valueOf(game2.zzb()), Boolean.valueOf(game.zzb())) && AbstractC2544i.a(Boolean.valueOf(game2.Z0()), Boolean.valueOf(game.Z0())) && AbstractC2544i.a(game2.Q0(), game.Q0()) && AbstractC2544i.a(Boolean.valueOf(game2.n2()), Boolean.valueOf(game.n2())) && AbstractC2544i.a(Boolean.valueOf(game2.f()), Boolean.valueOf(game.f()));
    }

    @Override // com.google.android.gms.games.Game
    public Uri D2() {
        return this.f13464k;
    }

    @Override // com.google.android.gms.games.Game
    public String O() {
        return this.f13453c;
    }

    @Override // com.google.android.gms.games.Game
    public String Q0() {
        return this.f13454c1;
    }

    @Override // com.google.android.gms.games.Game
    public boolean Z0() {
        return this.f13452b1;
    }

    @Override // com.google.android.gms.games.Game
    public final boolean a() {
        return this.f13466v;
    }

    @Override // com.google.android.gms.games.Game
    public final boolean b() {
        return this.f13465l;
    }

    @Override // com.google.android.gms.games.Game
    public final boolean c() {
        return this.f13450Z0;
    }

    @Override // com.google.android.gms.games.Game
    public String c0() {
        return this.f13457e;
    }

    @Override // com.google.android.gms.games.Game
    public final boolean d() {
        return this.f13449Z;
    }

    @Override // com.google.android.gms.games.Game
    public final boolean e() {
        return this.f13447Y;
    }

    public boolean equals(Object obj) {
        return R2(this, obj);
    }

    @Override // com.google.android.gms.games.Game
    public final boolean f() {
        return this.f13458e1;
    }

    @Override // com.google.android.gms.games.Game
    public String getDescription() {
        return this.f13460g;
    }

    @Override // com.google.android.gms.games.Game
    public String getFeaturedImageUrl() {
        return this.f13448Y0;
    }

    @Override // com.google.android.gms.games.Game
    public String getHiResImageUrl() {
        return this.f13446X0;
    }

    @Override // com.google.android.gms.games.Game
    public String getIconImageUrl() {
        return this.f13444W0;
    }

    public int hashCode() {
        return M2(this);
    }

    @Override // com.google.android.gms.games.Game
    public Uri j() {
        return this.f13462i;
    }

    @Override // com.google.android.gms.games.Game
    public String k() {
        return this.f13455d;
    }

    @Override // com.google.android.gms.games.Game
    public int m1() {
        return this.f13469y;
    }

    @Override // com.google.android.gms.games.Game
    public String n1() {
        return this.f13459f;
    }

    @Override // com.google.android.gms.games.Game
    public boolean n2() {
        return this.f13456d1;
    }

    @Override // com.google.android.gms.games.Game
    public Uri s() {
        return this.f13463j;
    }

    @Override // com.google.android.gms.games.Game
    public String s0() {
        return this.f13461h;
    }

    public String toString() {
        return O2(this);
    }

    @Override // com.google.android.gms.games.Game
    public int u0() {
        return this.f13445X;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        if (K2()) {
            parcel.writeString(this.f13453c);
            parcel.writeString(this.f13455d);
            parcel.writeString(this.f13457e);
            parcel.writeString(this.f13459f);
            parcel.writeString(this.f13460g);
            parcel.writeString(this.f13461h);
            Uri uri = this.f13462i;
            parcel.writeString(uri == null ? null : uri.toString());
            Uri uri2 = this.f13463j;
            parcel.writeString(uri2 == null ? null : uri2.toString());
            Uri uri3 = this.f13464k;
            parcel.writeString(uri3 != null ? uri3.toString() : null);
            parcel.writeInt(this.f13465l ? 1 : 0);
            parcel.writeInt(this.f13466v ? 1 : 0);
            parcel.writeString(this.f13467w);
            parcel.writeInt(this.f13468x);
            parcel.writeInt(this.f13469y);
            parcel.writeInt(this.f13445X);
            return;
        }
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 1, O(), false);
        A3.b.w(parcel, 2, k(), false);
        A3.b.w(parcel, 3, c0(), false);
        A3.b.w(parcel, 4, n1(), false);
        A3.b.w(parcel, 5, getDescription(), false);
        A3.b.w(parcel, 6, s0(), false);
        A3.b.u(parcel, 7, j(), i5, false);
        A3.b.u(parcel, 8, s(), i5, false);
        A3.b.u(parcel, 9, D2(), i5, false);
        A3.b.c(parcel, 10, this.f13465l);
        A3.b.c(parcel, 11, this.f13466v);
        A3.b.w(parcel, 12, this.f13467w, false);
        A3.b.n(parcel, 13, this.f13468x);
        A3.b.n(parcel, 14, m1());
        A3.b.n(parcel, 15, u0());
        A3.b.c(parcel, 16, this.f13447Y);
        A3.b.c(parcel, 17, this.f13449Z);
        A3.b.w(parcel, 18, getIconImageUrl(), false);
        A3.b.w(parcel, 19, getHiResImageUrl(), false);
        A3.b.w(parcel, 20, getFeaturedImageUrl(), false);
        A3.b.c(parcel, 21, this.f13450Z0);
        A3.b.c(parcel, 22, this.f13451a1);
        A3.b.c(parcel, 23, Z0());
        A3.b.w(parcel, 24, Q0(), false);
        A3.b.c(parcel, 25, n2());
        A3.b.c(parcel, 28, this.f13458e1);
        A3.b.b(parcel, a5);
    }

    @Override // com.google.android.gms.games.Game
    public final String zza() {
        return this.f13467w;
    }

    @Override // com.google.android.gms.games.Game
    public final boolean zzb() {
        return this.f13451a1;
    }

    GameEntity(String str, String str2, String str3, String str4, String str5, String str6, Uri uri, Uri uri2, Uri uri3, boolean z5, boolean z6, String str7, int i5, int i6, int i7, boolean z7, boolean z8, String str8, String str9, String str10, boolean z9, boolean z10, boolean z11, String str11, boolean z12, boolean z13) {
        this.f13453c = str;
        this.f13455d = str2;
        this.f13457e = str3;
        this.f13459f = str4;
        this.f13460g = str5;
        this.f13461h = str6;
        this.f13462i = uri;
        this.f13444W0 = str8;
        this.f13463j = uri2;
        this.f13446X0 = str9;
        this.f13464k = uri3;
        this.f13448Y0 = str10;
        this.f13465l = z5;
        this.f13466v = z6;
        this.f13467w = str7;
        this.f13468x = i5;
        this.f13469y = i6;
        this.f13445X = i7;
        this.f13447Y = z7;
        this.f13449Z = z8;
        this.f13450Z0 = z9;
        this.f13451a1 = z10;
        this.f13452b1 = z11;
        this.f13454c1 = str11;
        this.f13456d1 = z12;
        this.f13458e1 = z13;
    }
}
