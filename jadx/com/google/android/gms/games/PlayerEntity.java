package com.google.android.gms.games;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.games.internal.GamesDowngradeableSafeParcel;
import com.google.android.gms.games.internal.player.MostRecentGameInfoEntity;
import z3.AbstractC2537b;
import z3.AbstractC2544i;

@UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class PlayerEntity extends GamesDowngradeableSafeParcel implements Player {

    @NonNull
    public static final Parcelable.Creator<PlayerEntity> CREATOR = new d();

    /* renamed from: W0, reason: collision with root package name */
    private final String f13470W0;

    /* renamed from: X, reason: collision with root package name */
    private final String f13471X;

    /* renamed from: X0, reason: collision with root package name */
    private final Uri f13472X0;

    /* renamed from: Y, reason: collision with root package name */
    private final String f13473Y;

    /* renamed from: Y0, reason: collision with root package name */
    private final String f13474Y0;

    /* renamed from: Z, reason: collision with root package name */
    private final Uri f13475Z;

    /* renamed from: Z0, reason: collision with root package name */
    private final long f13476Z0;

    /* renamed from: a1, reason: collision with root package name */
    private final zzu f13477a1;

    /* renamed from: b1, reason: collision with root package name */
    private final zza f13478b1;

    /* renamed from: c, reason: collision with root package name */
    private final String f13479c;

    /* renamed from: c1, reason: collision with root package name */
    private final boolean f13480c1;

    /* renamed from: d, reason: collision with root package name */
    private final String f13481d;

    /* renamed from: d1, reason: collision with root package name */
    private final String f13482d1;

    /* renamed from: e, reason: collision with root package name */
    private final Uri f13483e;

    /* renamed from: f, reason: collision with root package name */
    private final Uri f13484f;

    /* renamed from: g, reason: collision with root package name */
    private final long f13485g;

    /* renamed from: h, reason: collision with root package name */
    private final int f13486h;

    /* renamed from: i, reason: collision with root package name */
    private final long f13487i;

    /* renamed from: j, reason: collision with root package name */
    private final String f13488j;

    /* renamed from: k, reason: collision with root package name */
    private final String f13489k;

    /* renamed from: l, reason: collision with root package name */
    private final String f13490l;

    /* renamed from: v, reason: collision with root package name */
    private final MostRecentGameInfoEntity f13491v;

    /* renamed from: w, reason: collision with root package name */
    private final PlayerLevelInfo f13492w;

    /* renamed from: x, reason: collision with root package name */
    private final boolean f13493x;

    /* renamed from: y, reason: collision with root package name */
    private final boolean f13494y;

    /* JADX WARN: Type inference failed for: r4v14, types: [com.google.android.gms.games.PlayerRelationshipInfo, java.lang.Object] */
    public PlayerEntity(Player player) {
        String z22 = player.z2();
        this.f13479c = z22;
        String k5 = player.k();
        this.f13481d = k5;
        this.f13483e = player.j();
        this.f13488j = player.getIconImageUrl();
        this.f13484f = player.s();
        this.f13489k = player.getHiResImageUrl();
        long e02 = player.e0();
        this.f13485g = e02;
        this.f13486h = player.zza();
        this.f13487i = player.G0();
        this.f13490l = player.getTitle();
        this.f13493x = player.g();
        com.google.android.gms.games.internal.player.zza a5 = player.a();
        this.f13491v = a5 == null ? null : new MostRecentGameInfoEntity(a5);
        this.f13492w = player.M0();
        this.f13494y = player.e();
        this.f13471X = player.b();
        this.f13473Y = player.f();
        this.f13475Z = player.A();
        this.f13470W0 = player.getBannerImageLandscapeUrl();
        this.f13472X0 = player.i0();
        this.f13474Y0 = player.getBannerImagePortraitUrl();
        this.f13476Z0 = player.zzb();
        PlayerRelationshipInfo C12 = player.C1();
        this.f13477a1 = C12 == null ? null : new zzu(C12.k2());
        CurrentPlayerInfo t02 = player.t0();
        this.f13478b1 = (zza) (t02 != null ? t02.k2() : null);
        this.f13480c1 = player.d();
        this.f13482d1 = player.c();
        AbstractC2537b.c(z22);
        AbstractC2537b.c(k5);
        AbstractC2537b.d(e02 > 0);
    }

    static int M2(Player player) {
        return AbstractC2544i.b(player.z2(), player.k(), Boolean.valueOf(player.e()), player.j(), player.s(), Long.valueOf(player.e0()), player.getTitle(), player.M0(), player.b(), player.f(), player.A(), player.i0(), Long.valueOf(player.zzb()), player.C1(), player.t0(), Boolean.valueOf(player.d()), player.c());
    }

    static String O2(Player player) {
        AbstractC2544i.a a5 = AbstractC2544i.c(player).a("PlayerId", player.z2()).a("DisplayName", player.k()).a("HasDebugAccess", Boolean.valueOf(player.e())).a("IconImageUri", player.j()).a("IconImageUrl", player.getIconImageUrl()).a("HiResImageUri", player.s()).a("HiResImageUrl", player.getHiResImageUrl()).a("RetrievedTimestamp", Long.valueOf(player.e0())).a("Title", player.getTitle()).a("LevelInfo", player.M0()).a("GamerTag", player.b()).a("Name", player.f()).a("BannerImageLandscapeUri", player.A()).a("BannerImageLandscapeUrl", player.getBannerImageLandscapeUrl()).a("BannerImagePortraitUri", player.i0()).a("BannerImagePortraitUrl", player.getBannerImagePortraitUrl()).a("CurrentPlayerInfo", player.t0()).a("TotalUnlockedAchievement", Long.valueOf(player.zzb()));
        if (player.d()) {
            a5.a("AlwaysAutoSignIn", Boolean.valueOf(player.d()));
        }
        if (player.C1() != null) {
            a5.a("RelationshipInfo", player.C1());
        }
        if (player.c() != null) {
            a5.a("GamePlayerId", player.c());
        }
        return a5.toString();
    }

    static boolean R2(Player player, Object obj) {
        if (!(obj instanceof Player)) {
            return false;
        }
        if (player == obj) {
            return true;
        }
        Player player2 = (Player) obj;
        return AbstractC2544i.a(player2.z2(), player.z2()) && AbstractC2544i.a(player2.k(), player.k()) && AbstractC2544i.a(Boolean.valueOf(player2.e()), Boolean.valueOf(player.e())) && AbstractC2544i.a(player2.j(), player.j()) && AbstractC2544i.a(player2.s(), player.s()) && AbstractC2544i.a(Long.valueOf(player2.e0()), Long.valueOf(player.e0())) && AbstractC2544i.a(player2.getTitle(), player.getTitle()) && AbstractC2544i.a(player2.M0(), player.M0()) && AbstractC2544i.a(player2.b(), player.b()) && AbstractC2544i.a(player2.f(), player.f()) && AbstractC2544i.a(player2.A(), player.A()) && AbstractC2544i.a(player2.i0(), player.i0()) && AbstractC2544i.a(Long.valueOf(player2.zzb()), Long.valueOf(player.zzb())) && AbstractC2544i.a(player2.t0(), player.t0()) && AbstractC2544i.a(player2.C1(), player.C1()) && AbstractC2544i.a(Boolean.valueOf(player2.d()), Boolean.valueOf(player.d())) && AbstractC2544i.a(player2.c(), player.c());
    }

    @Override // com.google.android.gms.games.Player
    public Uri A() {
        return this.f13475Z;
    }

    @Override // com.google.android.gms.games.Player
    public PlayerRelationshipInfo C1() {
        return this.f13477a1;
    }

    @Override // com.google.android.gms.games.Player
    public long G0() {
        return this.f13487i;
    }

    @Override // com.google.android.gms.games.Player
    public PlayerLevelInfo M0() {
        return this.f13492w;
    }

    @Override // com.google.android.gms.games.Player
    public final com.google.android.gms.games.internal.player.zza a() {
        return this.f13491v;
    }

    @Override // com.google.android.gms.games.Player
    public final String b() {
        return this.f13471X;
    }

    @Override // com.google.android.gms.games.Player
    public final String c() {
        return this.f13482d1;
    }

    @Override // com.google.android.gms.games.Player
    public final boolean d() {
        return this.f13480c1;
    }

    @Override // com.google.android.gms.games.Player
    public final boolean e() {
        return this.f13494y;
    }

    @Override // com.google.android.gms.games.Player
    public long e0() {
        return this.f13485g;
    }

    public boolean equals(Object obj) {
        return R2(this, obj);
    }

    @Override // com.google.android.gms.games.Player
    public final String f() {
        return this.f13473Y;
    }

    @Override // com.google.android.gms.games.Player
    public final boolean g() {
        return this.f13493x;
    }

    @Override // com.google.android.gms.games.Player
    public String getBannerImageLandscapeUrl() {
        return this.f13470W0;
    }

    @Override // com.google.android.gms.games.Player
    public String getBannerImagePortraitUrl() {
        return this.f13474Y0;
    }

    @Override // com.google.android.gms.games.Player
    public String getHiResImageUrl() {
        return this.f13489k;
    }

    @Override // com.google.android.gms.games.Player
    public String getIconImageUrl() {
        return this.f13488j;
    }

    @Override // com.google.android.gms.games.Player
    public String getTitle() {
        return this.f13490l;
    }

    public int hashCode() {
        return M2(this);
    }

    @Override // com.google.android.gms.games.Player
    public Uri i0() {
        return this.f13472X0;
    }

    @Override // com.google.android.gms.games.Player
    public Uri j() {
        return this.f13483e;
    }

    @Override // com.google.android.gms.games.Player
    public String k() {
        return this.f13481d;
    }

    @Override // y3.e
    public final /* bridge */ /* synthetic */ Object k2() {
        return this;
    }

    @Override // com.google.android.gms.games.Player
    public Uri s() {
        return this.f13484f;
    }

    @Override // com.google.android.gms.games.Player
    public CurrentPlayerInfo t0() {
        return this.f13478b1;
    }

    public String toString() {
        return O2(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        if (K2()) {
            parcel.writeString(this.f13479c);
            parcel.writeString(this.f13481d);
            Uri uri = this.f13483e;
            parcel.writeString(uri == null ? null : uri.toString());
            Uri uri2 = this.f13484f;
            parcel.writeString(uri2 != null ? uri2.toString() : null);
            parcel.writeLong(this.f13485g);
            return;
        }
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 1, z2(), false);
        A3.b.w(parcel, 2, k(), false);
        A3.b.u(parcel, 3, j(), i5, false);
        A3.b.u(parcel, 4, s(), i5, false);
        A3.b.r(parcel, 5, e0());
        A3.b.n(parcel, 6, this.f13486h);
        A3.b.r(parcel, 7, G0());
        A3.b.w(parcel, 8, getIconImageUrl(), false);
        A3.b.w(parcel, 9, getHiResImageUrl(), false);
        A3.b.w(parcel, 14, getTitle(), false);
        A3.b.u(parcel, 15, this.f13491v, i5, false);
        A3.b.u(parcel, 16, M0(), i5, false);
        A3.b.c(parcel, 18, this.f13493x);
        A3.b.c(parcel, 19, this.f13494y);
        A3.b.w(parcel, 20, this.f13471X, false);
        A3.b.w(parcel, 21, this.f13473Y, false);
        A3.b.u(parcel, 22, A(), i5, false);
        A3.b.w(parcel, 23, getBannerImageLandscapeUrl(), false);
        A3.b.u(parcel, 24, i0(), i5, false);
        A3.b.w(parcel, 25, getBannerImagePortraitUrl(), false);
        A3.b.r(parcel, 29, this.f13476Z0);
        A3.b.u(parcel, 33, C1(), i5, false);
        A3.b.u(parcel, 35, t0(), i5, false);
        A3.b.c(parcel, 36, this.f13480c1);
        A3.b.w(parcel, 37, this.f13482d1, false);
        A3.b.b(parcel, a5);
    }

    @Override // com.google.android.gms.games.Player
    public String z2() {
        return this.f13479c;
    }

    @Override // com.google.android.gms.games.Player
    public final int zza() {
        return this.f13486h;
    }

    @Override // com.google.android.gms.games.Player
    public final long zzb() {
        return this.f13476Z0;
    }

    PlayerEntity(String str, String str2, Uri uri, Uri uri2, long j5, int i5, long j6, String str3, String str4, String str5, MostRecentGameInfoEntity mostRecentGameInfoEntity, PlayerLevelInfo playerLevelInfo, boolean z5, boolean z6, String str6, String str7, Uri uri3, String str8, Uri uri4, String str9, long j7, zzu zzuVar, zza zzaVar, boolean z7, String str10) {
        this.f13479c = str;
        this.f13481d = str2;
        this.f13483e = uri;
        this.f13488j = str3;
        this.f13484f = uri2;
        this.f13489k = str4;
        this.f13485g = j5;
        this.f13486h = i5;
        this.f13487i = j6;
        this.f13490l = str5;
        this.f13493x = z5;
        this.f13491v = mostRecentGameInfoEntity;
        this.f13492w = playerLevelInfo;
        this.f13494y = z6;
        this.f13471X = str6;
        this.f13473Y = str7;
        this.f13475Z = uri3;
        this.f13470W0 = str8;
        this.f13472X0 = uri4;
        this.f13474Y0 = str9;
        this.f13476Z0 = j7;
        this.f13477a1 = zzuVar;
        this.f13478b1 = zzaVar;
        this.f13480c1 = z7;
        this.f13482d1 = str10;
    }
}
