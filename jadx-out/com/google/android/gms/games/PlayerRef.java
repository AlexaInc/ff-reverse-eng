package com.google.android.gms.games;

@android.annotation.SuppressLint({"ParcelCreator"})
/* loaded from: /home/user/ff_apk/classes.dex */
public final class PlayerRef extends T3.v implements com.google.android.gms.games.Player {

    /* renamed from: d, reason: collision with root package name */
    private final W3.a f16585d;

    /* renamed from: e, reason: collision with root package name */
    private final com.google.android.gms.games.PlayerLevelInfo f16586e;

    /* renamed from: f, reason: collision with root package name */
    private final com.google.android.gms.games.internal.player.zzc f16587f;

    /* renamed from: g, reason: collision with root package name */
    private final com.google.android.gms.games.zzw f16588g;

    /* renamed from: h, reason: collision with root package name */
    private final com.google.android.gms.games.zzc f16589h;

    public PlayerRef(com.google.android.gms.common.data.DataHolder dataHolder, int i9, java.lang.String str) {
        super(dataHolder, i9);
        W3.a aVar = new W3.a(null);
        this.f16585d = aVar;
        this.f16587f = new com.google.android.gms.games.internal.player.zzc(dataHolder, i9, aVar);
        this.f16588g = new com.google.android.gms.games.zzw(dataHolder, i9, aVar);
        this.f16589h = new com.google.android.gms.games.zzc(dataHolder, i9, aVar);
        if (q(aVar.f5446k) || n(aVar.f5446k) == -1) {
            this.f16586e = null;
            return;
        }
        int m9 = m(aVar.f5447l);
        int m10 = m(aVar.f5450o);
        com.google.android.gms.games.PlayerLevel playerLevel = new com.google.android.gms.games.PlayerLevel(m9, n(aVar.f5448m), n(aVar.f5449n));
        this.f16586e = new com.google.android.gms.games.PlayerLevelInfo(n(aVar.f5446k), n(aVar.f5452q), playerLevel, m9 != m10 ? new com.google.android.gms.games.PlayerLevel(m10, n(aVar.f5449n), n(aVar.f5451p)) : playerLevel);
    }

    @Override // com.google.android.gms.games.Player
    public final android.net.Uri A() {
        return r(this.f16585d.f5425C);
    }

    @Override // com.google.android.gms.games.Player
    public final com.google.android.gms.games.PlayerRelationshipInfo C1() {
        com.google.android.gms.games.zzw zzwVar = this.f16588g;
        if (zzwVar.b0() == -1 && zzwVar.zzb() == null && zzwVar.zza() == null) {
            return null;
        }
        return this.f16588g;
    }

    @Override // com.google.android.gms.games.Player
    public final long G0() {
        if (!p(this.f16585d.f5445j) || q(this.f16585d.f5445j)) {
            return -1L;
        }
        return n(this.f16585d.f5445j);
    }

    @Override // com.google.android.gms.games.Player
    public final com.google.android.gms.games.PlayerLevelInfo M0() {
        return this.f16586e;
    }

    @Override // com.google.android.gms.games.Player
    public final com.google.android.gms.games.internal.player.zza a() {
        if (q(this.f16585d.f5455t)) {
            return null;
        }
        return this.f16587f;
    }

    @Override // com.google.android.gms.games.Player
    public final java.lang.String b() {
        return o(this.f16585d.f5423A);
    }

    @Override // com.google.android.gms.games.Player
    public final java.lang.String c() {
        return w(this.f16585d.f5437b, null);
    }

    @Override // com.google.android.gms.games.Player
    public final boolean d() {
        return p(this.f16585d.f5435M) && i(this.f16585d.f5435M);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.google.android.gms.games.Player
    public final boolean e() {
        return i(this.f16585d.f5461z);
    }

    @Override // com.google.android.gms.games.Player
    public final long e0() {
        return n(this.f16585d.f5443h);
    }

    @Override // y3.d
    public final boolean equals(java.lang.Object obj) {
        return com.google.android.gms.games.PlayerEntity.R2(this, obj);
    }

    @Override // com.google.android.gms.games.Player
    public final java.lang.String f() {
        return o(this.f16585d.f5424B);
    }

    @Override // com.google.android.gms.games.Player
    public final boolean g() {
        return i(this.f16585d.f5454s);
    }

    @Override // com.google.android.gms.games.Player
    public java.lang.String getBannerImageLandscapeUrl() {
        return o(this.f16585d.f5426D);
    }

    @Override // com.google.android.gms.games.Player
    public java.lang.String getBannerImagePortraitUrl() {
        return o(this.f16585d.f5428F);
    }

    @Override // com.google.android.gms.games.Player
    public java.lang.String getHiResImageUrl() {
        return o(this.f16585d.f5442g);
    }

    @Override // com.google.android.gms.games.Player
    public java.lang.String getIconImageUrl() {
        return o(this.f16585d.f5440e);
    }

    @Override // com.google.android.gms.games.Player
    public final java.lang.String getTitle() {
        return o(this.f16585d.f5453r);
    }

    @Override // y3.d
    public final int hashCode() {
        return com.google.android.gms.games.PlayerEntity.M2(this);
    }

    @Override // com.google.android.gms.games.Player
    public final android.net.Uri i0() {
        return r(this.f16585d.f5427E);
    }

    @Override // com.google.android.gms.games.Player
    public final android.net.Uri j() {
        return r(this.f16585d.f5439d);
    }

    @Override // com.google.android.gms.games.Player
    public final java.lang.String k() {
        return o(this.f16585d.f5438c);
    }

    @Override // y3.e
    public final /* synthetic */ java.lang.Object k2() {
        return new com.google.android.gms.games.PlayerEntity(this);
    }

    @Override // com.google.android.gms.games.Player
    public final android.net.Uri s() {
        return r(this.f16585d.f5441f);
    }

    @Override // com.google.android.gms.games.Player
    public final com.google.android.gms.games.CurrentPlayerInfo t0() {
        if (this.f16589h.B()) {
            return this.f16589h;
        }
        return null;
    }

    public final java.lang.String toString() {
        return com.google.android.gms.games.PlayerEntity.O2(this);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        new com.google.android.gms.games.PlayerEntity(this).writeToParcel(parcel, i9);
    }

    @Override // com.google.android.gms.games.Player
    public final java.lang.String z2() {
        return o(this.f16585d.f5436a);
    }

    @Override // com.google.android.gms.games.Player
    public final int zza() {
        return m(this.f16585d.f5444i);
    }

    @Override // com.google.android.gms.games.Player
    public final long zzb() {
        java.lang.String str = this.f16585d.f5429G;
        if (!p(str) || q(str)) {
            return -1L;
        }
        return n(str);
    }
}
