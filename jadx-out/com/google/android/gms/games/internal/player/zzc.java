package com.google.android.gms.games.internal.player;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzc extends y3.d implements com.google.android.gms.games.internal.player.zza {

    /* renamed from: d, reason: collision with root package name */
    private final W3.a f16658d;

    public zzc(com.google.android.gms.common.data.DataHolder dataHolder, int i9, W3.a aVar) {
        super(dataHolder, i9);
        this.f16658d = aVar;
    }

    @Override // com.google.android.gms.games.internal.player.zza
    public final android.net.Uri a() {
        return r(this.f16658d.f5459x);
    }

    @Override // com.google.android.gms.games.internal.player.zza
    public final java.lang.String b() {
        return o(this.f16658d.f5455t);
    }

    @Override // com.google.android.gms.games.internal.player.zza
    public final android.net.Uri c() {
        return r(this.f16658d.f5458w);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // y3.d
    public final boolean equals(java.lang.Object obj) {
        return com.google.android.gms.games.internal.player.MostRecentGameInfoEntity.K2(this, obj);
    }

    @Override // com.google.android.gms.games.internal.player.zza
    public final java.lang.String f() {
        return o(this.f16658d.f5456u);
    }

    @Override // y3.d
    public final int hashCode() {
        return com.google.android.gms.games.internal.player.MostRecentGameInfoEntity.I2(this);
    }

    public final java.lang.String toString() {
        return com.google.android.gms.games.internal.player.MostRecentGameInfoEntity.J2(this);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        com.google.android.gms.games.internal.player.a.a(new com.google.android.gms.games.internal.player.MostRecentGameInfoEntity(this), parcel, i9);
    }

    @Override // com.google.android.gms.games.internal.player.zza
    public final long zza() {
        return n(this.f16658d.f5457v);
    }

    @Override // com.google.android.gms.games.internal.player.zza
    public final android.net.Uri zzb() {
        return r(this.f16658d.f5460y);
    }
}
