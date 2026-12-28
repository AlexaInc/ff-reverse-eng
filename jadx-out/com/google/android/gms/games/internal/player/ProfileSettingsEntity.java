package com.google.android.gms.games.internal.player;

@com.google.android.apps.common.proguard.UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_apk/classes.dex */
public class ProfileSettingsEntity extends com.google.android.gms.games.internal.zzh implements T3.z {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.games.internal.player.ProfileSettingsEntity> CREATOR = new W3.c();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.common.api.Status f16641a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f16642b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f16643c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f16644d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f16645e;

    /* renamed from: f, reason: collision with root package name */
    private final com.google.android.gms.games.internal.player.StockProfileImageEntity f16646f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f16647g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f16648h;

    /* renamed from: i, reason: collision with root package name */
    private final int f16649i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f16650j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f16651k;

    /* renamed from: l, reason: collision with root package name */
    private final int f16652l;

    /* renamed from: v, reason: collision with root package name */
    private final int f16653v;

    /* renamed from: w, reason: collision with root package name */
    private final boolean f16654w;

    /* renamed from: x, reason: collision with root package name */
    private final com.google.android.gms.games.internal.player.zzh f16655x;

    public ProfileSettingsEntity(com.google.android.gms.common.api.Status status, java.lang.String str, boolean z9, boolean z10, boolean z11, com.google.android.gms.games.internal.player.StockProfileImageEntity stockProfileImageEntity, boolean z12, boolean z13, int i9, boolean z14, boolean z15, int i10, int i11, boolean z16, com.google.android.gms.games.internal.player.zzh zzhVar) {
        this.f16641a = status;
        this.f16642b = str;
        this.f16643c = z9;
        this.f16644d = z10;
        this.f16645e = z11;
        this.f16646f = stockProfileImageEntity;
        this.f16647g = z12;
        this.f16648h = z13;
        this.f16649i = i9;
        this.f16650j = z14;
        this.f16651k = z15;
        this.f16652l = i10;
        this.f16653v = i11;
        this.f16654w = z16;
        this.f16655x = zzhVar;
    }

    @Override // T3.z
    public final int a() {
        return this.f16652l;
    }

    @Override // T3.z
    public final com.google.android.gms.games.internal.player.StockProfileImage b() {
        return this.f16646f;
    }

    @Override // T3.z
    public final com.google.android.gms.games.internal.player.zzh c() {
        return this.f16655x;
    }

    @Override // T3.z
    public final boolean d() {
        return this.f16654w;
    }

    @Override // T3.z
    public final boolean e() {
        return this.f16651k;
    }

    public final boolean equals(java.lang.Object obj) {
        if (!(obj instanceof T3.z)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        T3.z zVar = (T3.z) obj;
        return z3.AbstractC3517i.a(this.f16642b, zVar.f()) && z3.AbstractC3517i.a(java.lang.Boolean.valueOf(this.f16643c), java.lang.Boolean.valueOf(zVar.h())) && z3.AbstractC3517i.a(java.lang.Boolean.valueOf(this.f16644d), java.lang.Boolean.valueOf(zVar.l())) && z3.AbstractC3517i.a(java.lang.Boolean.valueOf(this.f16645e), java.lang.Boolean.valueOf(zVar.r())) && z3.AbstractC3517i.a(this.f16641a, zVar.getStatus()) && z3.AbstractC3517i.a(this.f16646f, zVar.b()) && z3.AbstractC3517i.a(java.lang.Boolean.valueOf(this.f16647g), java.lang.Boolean.valueOf(zVar.n())) && z3.AbstractC3517i.a(java.lang.Boolean.valueOf(this.f16648h), java.lang.Boolean.valueOf(zVar.g())) && this.f16649i == zVar.zzb() && this.f16650j == zVar.m() && this.f16651k == zVar.e() && this.f16652l == zVar.a() && this.f16653v == zVar.zza() && this.f16654w == zVar.d() && z3.AbstractC3517i.a(this.f16655x, zVar.c());
    }

    @Override // T3.z
    public final java.lang.String f() {
        return this.f16642b;
    }

    @Override // T3.z
    public final boolean g() {
        return this.f16648h;
    }

    @Override // w3.i
    public final com.google.android.gms.common.api.Status getStatus() {
        return this.f16641a;
    }

    @Override // T3.z
    public final boolean h() {
        return this.f16643c;
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(this.f16642b, java.lang.Boolean.valueOf(this.f16643c), java.lang.Boolean.valueOf(this.f16644d), java.lang.Boolean.valueOf(this.f16645e), this.f16641a, this.f16646f, java.lang.Boolean.valueOf(this.f16647g), java.lang.Boolean.valueOf(this.f16648h), java.lang.Integer.valueOf(this.f16649i), java.lang.Boolean.valueOf(this.f16650j), java.lang.Boolean.valueOf(this.f16651k), java.lang.Integer.valueOf(this.f16652l), java.lang.Integer.valueOf(this.f16653v), java.lang.Boolean.valueOf(this.f16654w), this.f16655x);
    }

    @Override // T3.z
    public final boolean l() {
        return this.f16644d;
    }

    @Override // T3.z
    public final boolean m() {
        return this.f16650j;
    }

    @Override // T3.z
    public final boolean n() {
        return this.f16647g;
    }

    @Override // T3.z
    public final boolean r() {
        return this.f16645e;
    }

    public final java.lang.String toString() {
        return z3.AbstractC3517i.c(this).a("GamerTag", this.f16642b).a("IsGamerTagExplicitlySet", java.lang.Boolean.valueOf(this.f16643c)).a("IsProfileVisible", java.lang.Boolean.valueOf(this.f16644d)).a("IsVisibilityExplicitlySet", java.lang.Boolean.valueOf(this.f16645e)).a("Status", this.f16641a).a("StockProfileImage", this.f16646f).a("IsProfileDiscoverable", java.lang.Boolean.valueOf(this.f16647g)).a("AutoSignIn", java.lang.Boolean.valueOf(this.f16648h)).a("httpErrorCode", java.lang.Integer.valueOf(this.f16649i)).a("IsSettingsChangesProhibited", java.lang.Boolean.valueOf(this.f16650j)).a("AllowFriendInvites", java.lang.Boolean.valueOf(this.f16651k)).a("ProfileVisibility", java.lang.Integer.valueOf(this.f16652l)).a("global_friends_list_visibility", java.lang.Integer.valueOf(this.f16653v)).a("always_auto_sign_in", java.lang.Boolean.valueOf(this.f16654w)).a("profileless_recall_summary", this.f16655x).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 1, this.f16641a, i9, false);
        A3.b.w(parcel, 2, this.f16642b, false);
        A3.b.c(parcel, 3, this.f16643c);
        A3.b.c(parcel, 4, this.f16644d);
        A3.b.c(parcel, 5, this.f16645e);
        A3.b.u(parcel, 6, this.f16646f, i9, false);
        A3.b.c(parcel, 7, this.f16647g);
        A3.b.c(parcel, 8, this.f16648h);
        A3.b.n(parcel, 9, this.f16649i);
        A3.b.c(parcel, 10, this.f16650j);
        A3.b.c(parcel, 11, this.f16651k);
        A3.b.n(parcel, 12, this.f16652l);
        A3.b.n(parcel, 13, this.f16653v);
        A3.b.c(parcel, 14, this.f16654w);
        A3.b.u(parcel, 15, this.f16655x, i9, false);
        A3.b.b(parcel, a9);
    }

    @Override // T3.z
    public final int zza() {
        return this.f16653v;
    }

    @Override // T3.z
    public final int zzb() {
        return this.f16649i;
    }
}
