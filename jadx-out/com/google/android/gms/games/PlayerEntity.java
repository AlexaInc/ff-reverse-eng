package com.google.android.gms.games;

@com.google.android.apps.common.proguard.UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_apk/classes.dex */
public final class PlayerEntity extends com.google.android.gms.games.internal.GamesDowngradeableSafeParcel implements com.google.android.gms.games.Player {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.games.PlayerEntity> CREATOR = new com.google.android.gms.games.d();

    /* renamed from: W0, reason: collision with root package name */
    private final java.lang.String f16553W0;

    /* renamed from: X, reason: collision with root package name */
    private final java.lang.String f16554X;

    /* renamed from: X0, reason: collision with root package name */
    private final android.net.Uri f16555X0;

    /* renamed from: Y, reason: collision with root package name */
    private final java.lang.String f16556Y;

    /* renamed from: Y0, reason: collision with root package name */
    private final java.lang.String f16557Y0;

    /* renamed from: Z, reason: collision with root package name */
    private final android.net.Uri f16558Z;

    /* renamed from: Z0, reason: collision with root package name */
    private final long f16559Z0;

    /* renamed from: a1, reason: collision with root package name */
    private final com.google.android.gms.games.zzu f16560a1;

    /* renamed from: b1, reason: collision with root package name */
    private final com.google.android.gms.games.zza f16561b1;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f16562c;

    /* renamed from: c1, reason: collision with root package name */
    private final boolean f16563c1;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f16564d;

    /* renamed from: d1, reason: collision with root package name */
    private final java.lang.String f16565d1;

    /* renamed from: e, reason: collision with root package name */
    private final android.net.Uri f16566e;

    /* renamed from: f, reason: collision with root package name */
    private final android.net.Uri f16567f;

    /* renamed from: g, reason: collision with root package name */
    private final long f16568g;

    /* renamed from: h, reason: collision with root package name */
    private final int f16569h;

    /* renamed from: i, reason: collision with root package name */
    private final long f16570i;

    /* renamed from: j, reason: collision with root package name */
    private final java.lang.String f16571j;

    /* renamed from: k, reason: collision with root package name */
    private final java.lang.String f16572k;

    /* renamed from: l, reason: collision with root package name */
    private final java.lang.String f16573l;

    /* renamed from: v, reason: collision with root package name */
    private final com.google.android.gms.games.internal.player.MostRecentGameInfoEntity f16574v;

    /* renamed from: w, reason: collision with root package name */
    private final com.google.android.gms.games.PlayerLevelInfo f16575w;

    /* renamed from: x, reason: collision with root package name */
    private final boolean f16576x;

    /* renamed from: y, reason: collision with root package name */
    private final boolean f16577y;

    /* JADX WARN: Type inference failed for: r4v14, types: [com.google.android.gms.games.PlayerRelationshipInfo, java.lang.Object] */
    public PlayerEntity(com.google.android.gms.games.Player player) {
        java.lang.String z22 = player.z2();
        this.f16562c = z22;
        java.lang.String k9 = player.k();
        this.f16564d = k9;
        this.f16566e = player.j();
        this.f16571j = player.getIconImageUrl();
        this.f16567f = player.s();
        this.f16572k = player.getHiResImageUrl();
        long e02 = player.e0();
        this.f16568g = e02;
        this.f16569h = player.zza();
        this.f16570i = player.G0();
        this.f16573l = player.getTitle();
        this.f16576x = player.g();
        com.google.android.gms.games.internal.player.zza a9 = player.a();
        this.f16574v = a9 == null ? null : new com.google.android.gms.games.internal.player.MostRecentGameInfoEntity(a9);
        this.f16575w = player.M0();
        this.f16577y = player.e();
        this.f16554X = player.b();
        this.f16556Y = player.f();
        this.f16558Z = player.A();
        this.f16553W0 = player.getBannerImageLandscapeUrl();
        this.f16555X0 = player.i0();
        this.f16557Y0 = player.getBannerImagePortraitUrl();
        this.f16559Z0 = player.zzb();
        com.google.android.gms.games.PlayerRelationshipInfo C12 = player.C1();
        this.f16560a1 = C12 == null ? null : new com.google.android.gms.games.zzu(C12.k2());
        com.google.android.gms.games.CurrentPlayerInfo t02 = player.t0();
        this.f16561b1 = (com.google.android.gms.games.zza) (t02 != null ? t02.k2() : null);
        this.f16563c1 = player.d();
        this.f16565d1 = player.c();
        z3.AbstractC3510b.c(z22);
        z3.AbstractC3510b.c(k9);
        z3.AbstractC3510b.d(e02 > 0);
    }

    static int M2(com.google.android.gms.games.Player player) {
        return z3.AbstractC3517i.b(player.z2(), player.k(), java.lang.Boolean.valueOf(player.e()), player.j(), player.s(), java.lang.Long.valueOf(player.e0()), player.getTitle(), player.M0(), player.b(), player.f(), player.A(), player.i0(), java.lang.Long.valueOf(player.zzb()), player.C1(), player.t0(), java.lang.Boolean.valueOf(player.d()), player.c());
    }

    static java.lang.String O2(com.google.android.gms.games.Player player) {
        z3.AbstractC3517i.a a9 = z3.AbstractC3517i.c(player).a("PlayerId", player.z2()).a("DisplayName", player.k()).a("HasDebugAccess", java.lang.Boolean.valueOf(player.e())).a("IconImageUri", player.j()).a("IconImageUrl", player.getIconImageUrl()).a("HiResImageUri", player.s()).a("HiResImageUrl", player.getHiResImageUrl()).a("RetrievedTimestamp", java.lang.Long.valueOf(player.e0())).a("Title", player.getTitle()).a("LevelInfo", player.M0()).a("GamerTag", player.b()).a("Name", player.f()).a("BannerImageLandscapeUri", player.A()).a("BannerImageLandscapeUrl", player.getBannerImageLandscapeUrl()).a("BannerImagePortraitUri", player.i0()).a("BannerImagePortraitUrl", player.getBannerImagePortraitUrl()).a("CurrentPlayerInfo", player.t0()).a("TotalUnlockedAchievement", java.lang.Long.valueOf(player.zzb()));
        if (player.d()) {
            a9.a("AlwaysAutoSignIn", java.lang.Boolean.valueOf(player.d()));
        }
        if (player.C1() != null) {
            a9.a("RelationshipInfo", player.C1());
        }
        if (player.c() != null) {
            a9.a("GamePlayerId", player.c());
        }
        return a9.toString();
    }

    static boolean R2(com.google.android.gms.games.Player player, java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.games.Player)) {
            return false;
        }
        if (player == obj) {
            return true;
        }
        com.google.android.gms.games.Player player2 = (com.google.android.gms.games.Player) obj;
        return z3.AbstractC3517i.a(player2.z2(), player.z2()) && z3.AbstractC3517i.a(player2.k(), player.k()) && z3.AbstractC3517i.a(java.lang.Boolean.valueOf(player2.e()), java.lang.Boolean.valueOf(player.e())) && z3.AbstractC3517i.a(player2.j(), player.j()) && z3.AbstractC3517i.a(player2.s(), player.s()) && z3.AbstractC3517i.a(java.lang.Long.valueOf(player2.e0()), java.lang.Long.valueOf(player.e0())) && z3.AbstractC3517i.a(player2.getTitle(), player.getTitle()) && z3.AbstractC3517i.a(player2.M0(), player.M0()) && z3.AbstractC3517i.a(player2.b(), player.b()) && z3.AbstractC3517i.a(player2.f(), player.f()) && z3.AbstractC3517i.a(player2.A(), player.A()) && z3.AbstractC3517i.a(player2.i0(), player.i0()) && z3.AbstractC3517i.a(java.lang.Long.valueOf(player2.zzb()), java.lang.Long.valueOf(player.zzb())) && z3.AbstractC3517i.a(player2.t0(), player.t0()) && z3.AbstractC3517i.a(player2.C1(), player.C1()) && z3.AbstractC3517i.a(java.lang.Boolean.valueOf(player2.d()), java.lang.Boolean.valueOf(player.d())) && z3.AbstractC3517i.a(player2.c(), player.c());
    }

    @Override // com.google.android.gms.games.Player
    public android.net.Uri A() {
        return this.f16558Z;
    }

    @Override // com.google.android.gms.games.Player
    public com.google.android.gms.games.PlayerRelationshipInfo C1() {
        return this.f16560a1;
    }

    @Override // com.google.android.gms.games.Player
    public long G0() {
        return this.f16570i;
    }

    @Override // com.google.android.gms.games.Player
    public com.google.android.gms.games.PlayerLevelInfo M0() {
        return this.f16575w;
    }

    @Override // com.google.android.gms.games.Player
    public final com.google.android.gms.games.internal.player.zza a() {
        return this.f16574v;
    }

    @Override // com.google.android.gms.games.Player
    public final java.lang.String b() {
        return this.f16554X;
    }

    @Override // com.google.android.gms.games.Player
    public final java.lang.String c() {
        return this.f16565d1;
    }

    @Override // com.google.android.gms.games.Player
    public final boolean d() {
        return this.f16563c1;
    }

    @Override // com.google.android.gms.games.Player
    public final boolean e() {
        return this.f16577y;
    }

    @Override // com.google.android.gms.games.Player
    public long e0() {
        return this.f16568g;
    }

    public boolean equals(java.lang.Object obj) {
        return R2(this, obj);
    }

    @Override // com.google.android.gms.games.Player
    public final java.lang.String f() {
        return this.f16556Y;
    }

    @Override // com.google.android.gms.games.Player
    public final boolean g() {
        return this.f16576x;
    }

    @Override // com.google.android.gms.games.Player
    public java.lang.String getBannerImageLandscapeUrl() {
        return this.f16553W0;
    }

    @Override // com.google.android.gms.games.Player
    public java.lang.String getBannerImagePortraitUrl() {
        return this.f16557Y0;
    }

    @Override // com.google.android.gms.games.Player
    public java.lang.String getHiResImageUrl() {
        return this.f16572k;
    }

    @Override // com.google.android.gms.games.Player
    public java.lang.String getIconImageUrl() {
        return this.f16571j;
    }

    @Override // com.google.android.gms.games.Player
    public java.lang.String getTitle() {
        return this.f16573l;
    }

    public int hashCode() {
        return M2(this);
    }

    @Override // com.google.android.gms.games.Player
    public android.net.Uri i0() {
        return this.f16555X0;
    }

    @Override // com.google.android.gms.games.Player
    public android.net.Uri j() {
        return this.f16566e;
    }

    @Override // com.google.android.gms.games.Player
    public java.lang.String k() {
        return this.f16564d;
    }

    @Override // y3.e
    public final /* bridge */ /* synthetic */ java.lang.Object k2() {
        return this;
    }

    @Override // com.google.android.gms.games.Player
    public android.net.Uri s() {
        return this.f16567f;
    }

    @Override // com.google.android.gms.games.Player
    public com.google.android.gms.games.CurrentPlayerInfo t0() {
        return this.f16561b1;
    }

    public java.lang.String toString() {
        return O2(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        if (K2()) {
            parcel.writeString(this.f16562c);
            parcel.writeString(this.f16564d);
            android.net.Uri uri = this.f16566e;
            parcel.writeString(uri == null ? null : uri.toString());
            android.net.Uri uri2 = this.f16567f;
            parcel.writeString(uri2 != null ? uri2.toString() : null);
            parcel.writeLong(this.f16568g);
            return;
        }
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 1, z2(), false);
        A3.b.w(parcel, 2, k(), false);
        A3.b.u(parcel, 3, j(), i9, false);
        A3.b.u(parcel, 4, s(), i9, false);
        A3.b.r(parcel, 5, e0());
        A3.b.n(parcel, 6, this.f16569h);
        A3.b.r(parcel, 7, G0());
        A3.b.w(parcel, 8, getIconImageUrl(), false);
        A3.b.w(parcel, 9, getHiResImageUrl(), false);
        A3.b.w(parcel, 14, getTitle(), false);
        A3.b.u(parcel, 15, this.f16574v, i9, false);
        A3.b.u(parcel, 16, M0(), i9, false);
        A3.b.c(parcel, 18, this.f16576x);
        A3.b.c(parcel, 19, this.f16577y);
        A3.b.w(parcel, 20, this.f16554X, false);
        A3.b.w(parcel, 21, this.f16556Y, false);
        A3.b.u(parcel, 22, A(), i9, false);
        A3.b.w(parcel, 23, getBannerImageLandscapeUrl(), false);
        A3.b.u(parcel, 24, i0(), i9, false);
        A3.b.w(parcel, 25, getBannerImagePortraitUrl(), false);
        A3.b.r(parcel, 29, this.f16559Z0);
        A3.b.u(parcel, 33, C1(), i9, false);
        A3.b.u(parcel, 35, t0(), i9, false);
        A3.b.c(parcel, 36, this.f16563c1);
        A3.b.w(parcel, 37, this.f16565d1, false);
        A3.b.b(parcel, a9);
    }

    @Override // com.google.android.gms.games.Player
    public java.lang.String z2() {
        return this.f16562c;
    }

    @Override // com.google.android.gms.games.Player
    public final int zza() {
        return this.f16569h;
    }

    @Override // com.google.android.gms.games.Player
    public final long zzb() {
        return this.f16559Z0;
    }

    PlayerEntity(java.lang.String str, java.lang.String str2, android.net.Uri uri, android.net.Uri uri2, long j9, int i9, long j10, java.lang.String str3, java.lang.String str4, java.lang.String str5, com.google.android.gms.games.internal.player.MostRecentGameInfoEntity mostRecentGameInfoEntity, com.google.android.gms.games.PlayerLevelInfo playerLevelInfo, boolean z9, boolean z10, java.lang.String str6, java.lang.String str7, android.net.Uri uri3, java.lang.String str8, android.net.Uri uri4, java.lang.String str9, long j11, com.google.android.gms.games.zzu zzuVar, com.google.android.gms.games.zza zzaVar, boolean z11, java.lang.String str10) {
        this.f16562c = str;
        this.f16564d = str2;
        this.f16566e = uri;
        this.f16571j = str3;
        this.f16567f = uri2;
        this.f16572k = str4;
        this.f16568g = j9;
        this.f16569h = i9;
        this.f16570i = j10;
        this.f16573l = str5;
        this.f16576x = z9;
        this.f16574v = mostRecentGameInfoEntity;
        this.f16575w = playerLevelInfo;
        this.f16577y = z10;
        this.f16554X = str6;
        this.f16556Y = str7;
        this.f16558Z = uri3;
        this.f16553W0 = str8;
        this.f16555X0 = uri4;
        this.f16557Y0 = str9;
        this.f16559Z0 = j11;
        this.f16560a1 = zzuVar;
        this.f16561b1 = zzaVar;
        this.f16563c1 = z11;
        this.f16565d1 = str10;
    }
}
