package com.google.android.gms.games;

import T3.v;
import android.annotation.SuppressLint;
import android.net.Uri;
import android.os.Parcel;
import com.google.android.gms.common.data.DataHolder;

@SuppressLint({"ParcelCreator"})
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class PlayerRef extends v implements Player {

    /* renamed from: d, reason: collision with root package name */
    private final W3.a f13502d;

    /* renamed from: e, reason: collision with root package name */
    private final PlayerLevelInfo f13503e;

    /* renamed from: f, reason: collision with root package name */
    private final com.google.android.gms.games.internal.player.zzc f13504f;

    /* renamed from: g, reason: collision with root package name */
    private final zzw f13505g;

    /* renamed from: h, reason: collision with root package name */
    private final zzc f13506h;

    public PlayerRef(DataHolder dataHolder, int i5, String str) {
        super(dataHolder, i5);
        W3.a aVar = new W3.a(null);
        this.f13502d = aVar;
        this.f13504f = new com.google.android.gms.games.internal.player.zzc(dataHolder, i5, aVar);
        this.f13505g = new zzw(dataHolder, i5, aVar);
        this.f13506h = new zzc(dataHolder, i5, aVar);
        if (q(aVar.f3302k) || n(aVar.f3302k) == -1) {
            this.f13503e = null;
            return;
        }
        int m5 = m(aVar.f3303l);
        int m6 = m(aVar.f3306o);
        PlayerLevel playerLevel = new PlayerLevel(m5, n(aVar.f3304m), n(aVar.f3305n));
        this.f13503e = new PlayerLevelInfo(n(aVar.f3302k), n(aVar.f3308q), playerLevel, m5 != m6 ? new PlayerLevel(m6, n(aVar.f3305n), n(aVar.f3307p)) : playerLevel);
    }

    @Override // com.google.android.gms.games.Player
    public final Uri A() {
        return r(this.f13502d.f3281C);
    }

    @Override // com.google.android.gms.games.Player
    public final PlayerRelationshipInfo C1() {
        zzw zzwVar = this.f13505g;
        if (zzwVar.b0() == -1 && zzwVar.zzb() == null && zzwVar.zza() == null) {
            return null;
        }
        return this.f13505g;
    }

    @Override // com.google.android.gms.games.Player
    public final long G0() {
        if (!p(this.f13502d.f3301j) || q(this.f13502d.f3301j)) {
            return -1L;
        }
        return n(this.f13502d.f3301j);
    }

    @Override // com.google.android.gms.games.Player
    public final PlayerLevelInfo M0() {
        return this.f13503e;
    }

    @Override // com.google.android.gms.games.Player
    public final com.google.android.gms.games.internal.player.zza a() {
        if (q(this.f13502d.f3311t)) {
            return null;
        }
        return this.f13504f;
    }

    @Override // com.google.android.gms.games.Player
    public final String b() {
        return o(this.f13502d.f3279A);
    }

    @Override // com.google.android.gms.games.Player
    public final String c() {
        return w(this.f13502d.f3293b, null);
    }

    @Override // com.google.android.gms.games.Player
    public final boolean d() {
        return p(this.f13502d.f3291M) && i(this.f13502d.f3291M);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.google.android.gms.games.Player
    public final boolean e() {
        return i(this.f13502d.f3317z);
    }

    @Override // com.google.android.gms.games.Player
    public final long e0() {
        return n(this.f13502d.f3299h);
    }

    @Override // y3.d
    public final boolean equals(Object obj) {
        return PlayerEntity.R2(this, obj);
    }

    @Override // com.google.android.gms.games.Player
    public final String f() {
        return o(this.f13502d.f3280B);
    }

    @Override // com.google.android.gms.games.Player
    public final boolean g() {
        return i(this.f13502d.f3310s);
    }

    @Override // com.google.android.gms.games.Player
    public String getBannerImageLandscapeUrl() {
        return o(this.f13502d.f3282D);
    }

    @Override // com.google.android.gms.games.Player
    public String getBannerImagePortraitUrl() {
        return o(this.f13502d.f3284F);
    }

    @Override // com.google.android.gms.games.Player
    public String getHiResImageUrl() {
        return o(this.f13502d.f3298g);
    }

    @Override // com.google.android.gms.games.Player
    public String getIconImageUrl() {
        return o(this.f13502d.f3296e);
    }

    @Override // com.google.android.gms.games.Player
    public final String getTitle() {
        return o(this.f13502d.f3309r);
    }

    @Override // y3.d
    public final int hashCode() {
        return PlayerEntity.M2(this);
    }

    @Override // com.google.android.gms.games.Player
    public final Uri i0() {
        return r(this.f13502d.f3283E);
    }

    @Override // com.google.android.gms.games.Player
    public final Uri j() {
        return r(this.f13502d.f3295d);
    }

    @Override // com.google.android.gms.games.Player
    public final String k() {
        return o(this.f13502d.f3294c);
    }

    @Override // y3.e
    public final /* synthetic */ Object k2() {
        return new PlayerEntity(this);
    }

    @Override // com.google.android.gms.games.Player
    public final Uri s() {
        return r(this.f13502d.f3297f);
    }

    @Override // com.google.android.gms.games.Player
    public final CurrentPlayerInfo t0() {
        if (this.f13506h.B()) {
            return this.f13506h;
        }
        return null;
    }

    public final String toString() {
        return PlayerEntity.O2(this);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        new PlayerEntity(this).writeToParcel(parcel, i5);
    }

    @Override // com.google.android.gms.games.Player
    public final String z2() {
        return o(this.f13502d.f3292a);
    }

    @Override // com.google.android.gms.games.Player
    public final int zza() {
        return m(this.f13502d.f3300i);
    }

    @Override // com.google.android.gms.games.Player
    public final long zzb() {
        String str = this.f13502d.f3285G;
        if (!p(str) || q(str)) {
            return -1L;
        }
        return n(str);
    }
}
