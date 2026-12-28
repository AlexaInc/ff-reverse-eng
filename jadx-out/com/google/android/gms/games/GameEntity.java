package com.google.android.gms.games;

@com.google.android.apps.common.proguard.UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_apk/classes.dex */
public final class GameEntity extends com.google.android.gms.games.internal.GamesDowngradeableSafeParcel implements com.google.android.gms.games.Game {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.games.GameEntity> CREATOR = new com.google.android.gms.games.b();

    /* renamed from: W0, reason: collision with root package name */
    private final java.lang.String f16527W0;

    /* renamed from: X, reason: collision with root package name */
    private final int f16528X;

    /* renamed from: X0, reason: collision with root package name */
    private final java.lang.String f16529X0;

    /* renamed from: Y, reason: collision with root package name */
    private final boolean f16530Y;

    /* renamed from: Y0, reason: collision with root package name */
    private final java.lang.String f16531Y0;

    /* renamed from: Z, reason: collision with root package name */
    private final boolean f16532Z;

    /* renamed from: Z0, reason: collision with root package name */
    private final boolean f16533Z0;

    /* renamed from: a1, reason: collision with root package name */
    private final boolean f16534a1;

    /* renamed from: b1, reason: collision with root package name */
    private final boolean f16535b1;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f16536c;

    /* renamed from: c1, reason: collision with root package name */
    private final java.lang.String f16537c1;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f16538d;

    /* renamed from: d1, reason: collision with root package name */
    private final boolean f16539d1;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f16540e;

    /* renamed from: e1, reason: collision with root package name */
    private final boolean f16541e1;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.String f16542f;

    /* renamed from: g, reason: collision with root package name */
    private final java.lang.String f16543g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f16544h;

    /* renamed from: i, reason: collision with root package name */
    private final android.net.Uri f16545i;

    /* renamed from: j, reason: collision with root package name */
    private final android.net.Uri f16546j;

    /* renamed from: k, reason: collision with root package name */
    private final android.net.Uri f16547k;

    /* renamed from: l, reason: collision with root package name */
    private final boolean f16548l;

    /* renamed from: v, reason: collision with root package name */
    private final boolean f16549v;

    /* renamed from: w, reason: collision with root package name */
    private final java.lang.String f16550w;

    /* renamed from: x, reason: collision with root package name */
    private final int f16551x;

    /* renamed from: y, reason: collision with root package name */
    private final int f16552y;

    public GameEntity(com.google.android.gms.games.Game game) {
        this.f16536c = game.O();
        this.f16540e = game.c0();
        this.f16542f = game.n1();
        this.f16543g = game.getDescription();
        this.f16544h = game.s0();
        this.f16538d = game.k();
        this.f16545i = game.j();
        this.f16527W0 = game.getIconImageUrl();
        this.f16546j = game.s();
        this.f16529X0 = game.getHiResImageUrl();
        this.f16547k = game.D2();
        this.f16531Y0 = game.getFeaturedImageUrl();
        this.f16548l = game.b();
        this.f16549v = game.a();
        this.f16550w = game.zza();
        this.f16551x = 1;
        this.f16552y = game.m1();
        this.f16528X = game.u0();
        this.f16530Y = game.e();
        this.f16532Z = game.d();
        this.f16533Z0 = game.c();
        this.f16534a1 = game.zzb();
        this.f16535b1 = game.Z0();
        this.f16537c1 = game.Q0();
        this.f16539d1 = game.n2();
        this.f16541e1 = game.f();
    }

    static int M2(com.google.android.gms.games.Game game) {
        return z3.AbstractC3517i.b(game.O(), game.k(), game.c0(), game.n1(), game.getDescription(), game.s0(), game.j(), game.s(), game.D2(), java.lang.Boolean.valueOf(game.b()), java.lang.Boolean.valueOf(game.a()), game.zza(), java.lang.Integer.valueOf(game.m1()), java.lang.Integer.valueOf(game.u0()), java.lang.Boolean.valueOf(game.e()), java.lang.Boolean.valueOf(game.d()), java.lang.Boolean.valueOf(game.c()), java.lang.Boolean.valueOf(game.zzb()), java.lang.Boolean.valueOf(game.Z0()), game.Q0(), java.lang.Boolean.valueOf(game.n2()), java.lang.Boolean.valueOf(game.f()));
    }

    static java.lang.String O2(com.google.android.gms.games.Game game) {
        return z3.AbstractC3517i.c(game).a("ApplicationId", game.O()).a("DisplayName", game.k()).a("PrimaryCategory", game.c0()).a("SecondaryCategory", game.n1()).a("Description", game.getDescription()).a("DeveloperName", game.s0()).a("IconImageUri", game.j()).a("IconImageUrl", game.getIconImageUrl()).a("HiResImageUri", game.s()).a("HiResImageUrl", game.getHiResImageUrl()).a("FeaturedImageUri", game.D2()).a("FeaturedImageUrl", game.getFeaturedImageUrl()).a("PlayEnabledGame", java.lang.Boolean.valueOf(game.b())).a("InstanceInstalled", java.lang.Boolean.valueOf(game.a())).a("InstancePackageName", game.zza()).a("AchievementTotalCount", java.lang.Integer.valueOf(game.m1())).a("LeaderboardCount", java.lang.Integer.valueOf(game.u0())).a("AreSnapshotsEnabled", java.lang.Boolean.valueOf(game.Z0())).a("ThemeColor", game.Q0()).a("HasGamepadSupport", java.lang.Boolean.valueOf(game.n2())).toString();
    }

    static boolean R2(com.google.android.gms.games.Game game, java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.games.Game)) {
            return false;
        }
        if (game == obj) {
            return true;
        }
        com.google.android.gms.games.Game game2 = (com.google.android.gms.games.Game) obj;
        return z3.AbstractC3517i.a(game2.O(), game.O()) && z3.AbstractC3517i.a(game2.k(), game.k()) && z3.AbstractC3517i.a(game2.c0(), game.c0()) && z3.AbstractC3517i.a(game2.n1(), game.n1()) && z3.AbstractC3517i.a(game2.getDescription(), game.getDescription()) && z3.AbstractC3517i.a(game2.s0(), game.s0()) && z3.AbstractC3517i.a(game2.j(), game.j()) && z3.AbstractC3517i.a(game2.s(), game.s()) && z3.AbstractC3517i.a(game2.D2(), game.D2()) && z3.AbstractC3517i.a(java.lang.Boolean.valueOf(game2.b()), java.lang.Boolean.valueOf(game.b())) && z3.AbstractC3517i.a(java.lang.Boolean.valueOf(game2.a()), java.lang.Boolean.valueOf(game.a())) && z3.AbstractC3517i.a(game2.zza(), game.zza()) && z3.AbstractC3517i.a(java.lang.Integer.valueOf(game2.m1()), java.lang.Integer.valueOf(game.m1())) && z3.AbstractC3517i.a(java.lang.Integer.valueOf(game2.u0()), java.lang.Integer.valueOf(game.u0())) && z3.AbstractC3517i.a(java.lang.Boolean.valueOf(game2.e()), java.lang.Boolean.valueOf(game.e())) && z3.AbstractC3517i.a(java.lang.Boolean.valueOf(game2.d()), java.lang.Boolean.valueOf(game.d())) && z3.AbstractC3517i.a(java.lang.Boolean.valueOf(game2.c()), java.lang.Boolean.valueOf(game.c())) && z3.AbstractC3517i.a(java.lang.Boolean.valueOf(game2.zzb()), java.lang.Boolean.valueOf(game.zzb())) && z3.AbstractC3517i.a(java.lang.Boolean.valueOf(game2.Z0()), java.lang.Boolean.valueOf(game.Z0())) && z3.AbstractC3517i.a(game2.Q0(), game.Q0()) && z3.AbstractC3517i.a(java.lang.Boolean.valueOf(game2.n2()), java.lang.Boolean.valueOf(game.n2())) && z3.AbstractC3517i.a(java.lang.Boolean.valueOf(game2.f()), java.lang.Boolean.valueOf(game.f()));
    }

    @Override // com.google.android.gms.games.Game
    public android.net.Uri D2() {
        return this.f16547k;
    }

    @Override // com.google.android.gms.games.Game
    public java.lang.String O() {
        return this.f16536c;
    }

    @Override // com.google.android.gms.games.Game
    public java.lang.String Q0() {
        return this.f16537c1;
    }

    @Override // com.google.android.gms.games.Game
    public boolean Z0() {
        return this.f16535b1;
    }

    @Override // com.google.android.gms.games.Game
    public final boolean a() {
        return this.f16549v;
    }

    @Override // com.google.android.gms.games.Game
    public final boolean b() {
        return this.f16548l;
    }

    @Override // com.google.android.gms.games.Game
    public final boolean c() {
        return this.f16533Z0;
    }

    @Override // com.google.android.gms.games.Game
    public java.lang.String c0() {
        return this.f16540e;
    }

    @Override // com.google.android.gms.games.Game
    public final boolean d() {
        return this.f16532Z;
    }

    @Override // com.google.android.gms.games.Game
    public final boolean e() {
        return this.f16530Y;
    }

    public boolean equals(java.lang.Object obj) {
        return R2(this, obj);
    }

    @Override // com.google.android.gms.games.Game
    public final boolean f() {
        return this.f16541e1;
    }

    @Override // com.google.android.gms.games.Game
    public java.lang.String getDescription() {
        return this.f16543g;
    }

    @Override // com.google.android.gms.games.Game
    public java.lang.String getFeaturedImageUrl() {
        return this.f16531Y0;
    }

    @Override // com.google.android.gms.games.Game
    public java.lang.String getHiResImageUrl() {
        return this.f16529X0;
    }

    @Override // com.google.android.gms.games.Game
    public java.lang.String getIconImageUrl() {
        return this.f16527W0;
    }

    public int hashCode() {
        return M2(this);
    }

    @Override // com.google.android.gms.games.Game
    public android.net.Uri j() {
        return this.f16545i;
    }

    @Override // com.google.android.gms.games.Game
    public java.lang.String k() {
        return this.f16538d;
    }

    @Override // com.google.android.gms.games.Game
    public int m1() {
        return this.f16552y;
    }

    @Override // com.google.android.gms.games.Game
    public java.lang.String n1() {
        return this.f16542f;
    }

    @Override // com.google.android.gms.games.Game
    public boolean n2() {
        return this.f16539d1;
    }

    @Override // com.google.android.gms.games.Game
    public android.net.Uri s() {
        return this.f16546j;
    }

    @Override // com.google.android.gms.games.Game
    public java.lang.String s0() {
        return this.f16544h;
    }

    public java.lang.String toString() {
        return O2(this);
    }

    @Override // com.google.android.gms.games.Game
    public int u0() {
        return this.f16528X;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        if (K2()) {
            parcel.writeString(this.f16536c);
            parcel.writeString(this.f16538d);
            parcel.writeString(this.f16540e);
            parcel.writeString(this.f16542f);
            parcel.writeString(this.f16543g);
            parcel.writeString(this.f16544h);
            android.net.Uri uri = this.f16545i;
            parcel.writeString(uri == null ? null : uri.toString());
            android.net.Uri uri2 = this.f16546j;
            parcel.writeString(uri2 == null ? null : uri2.toString());
            android.net.Uri uri3 = this.f16547k;
            parcel.writeString(uri3 != null ? uri3.toString() : null);
            parcel.writeInt(this.f16548l ? 1 : 0);
            parcel.writeInt(this.f16549v ? 1 : 0);
            parcel.writeString(this.f16550w);
            parcel.writeInt(this.f16551x);
            parcel.writeInt(this.f16552y);
            parcel.writeInt(this.f16528X);
            return;
        }
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 1, O(), false);
        A3.b.w(parcel, 2, k(), false);
        A3.b.w(parcel, 3, c0(), false);
        A3.b.w(parcel, 4, n1(), false);
        A3.b.w(parcel, 5, getDescription(), false);
        A3.b.w(parcel, 6, s0(), false);
        A3.b.u(parcel, 7, j(), i9, false);
        A3.b.u(parcel, 8, s(), i9, false);
        A3.b.u(parcel, 9, D2(), i9, false);
        A3.b.c(parcel, 10, this.f16548l);
        A3.b.c(parcel, 11, this.f16549v);
        A3.b.w(parcel, 12, this.f16550w, false);
        A3.b.n(parcel, 13, this.f16551x);
        A3.b.n(parcel, 14, m1());
        A3.b.n(parcel, 15, u0());
        A3.b.c(parcel, 16, this.f16530Y);
        A3.b.c(parcel, 17, this.f16532Z);
        A3.b.w(parcel, 18, getIconImageUrl(), false);
        A3.b.w(parcel, 19, getHiResImageUrl(), false);
        A3.b.w(parcel, 20, getFeaturedImageUrl(), false);
        A3.b.c(parcel, 21, this.f16533Z0);
        A3.b.c(parcel, 22, this.f16534a1);
        A3.b.c(parcel, 23, Z0());
        A3.b.w(parcel, 24, Q0(), false);
        A3.b.c(parcel, 25, n2());
        A3.b.c(parcel, 28, this.f16541e1);
        A3.b.b(parcel, a9);
    }

    @Override // com.google.android.gms.games.Game
    public final java.lang.String zza() {
        return this.f16550w;
    }

    @Override // com.google.android.gms.games.Game
    public final boolean zzb() {
        return this.f16534a1;
    }

    GameEntity(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, android.net.Uri uri, android.net.Uri uri2, android.net.Uri uri3, boolean z9, boolean z10, java.lang.String str7, int i9, int i10, int i11, boolean z11, boolean z12, java.lang.String str8, java.lang.String str9, java.lang.String str10, boolean z13, boolean z14, boolean z15, java.lang.String str11, boolean z16, boolean z17) {
        this.f16536c = str;
        this.f16538d = str2;
        this.f16540e = str3;
        this.f16542f = str4;
        this.f16543g = str5;
        this.f16544h = str6;
        this.f16545i = uri;
        this.f16527W0 = str8;
        this.f16546j = uri2;
        this.f16529X0 = str9;
        this.f16547k = uri3;
        this.f16531Y0 = str10;
        this.f16548l = z9;
        this.f16549v = z10;
        this.f16550w = str7;
        this.f16551x = i9;
        this.f16552y = i10;
        this.f16528X = i11;
        this.f16530Y = z11;
        this.f16532Z = z12;
        this.f16533Z0 = z13;
        this.f16534a1 = z14;
        this.f16535b1 = z15;
        this.f16537c1 = str11;
        this.f16539d1 = z16;
        this.f16541e1 = z17;
    }
}
