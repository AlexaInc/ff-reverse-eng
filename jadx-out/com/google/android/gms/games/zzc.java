package com.google.android.gms.games;

@android.annotation.SuppressLint({"ParcelCreator"})
/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzc extends T3.v implements com.google.android.gms.games.CurrentPlayerInfo {

    /* renamed from: d, reason: collision with root package name */
    private final W3.a f16780d;

    public zzc(com.google.android.gms.common.data.DataHolder dataHolder, int i9, W3.a aVar) {
        super(dataHolder, i9);
        this.f16780d = aVar;
    }

    public final boolean B() {
        return p(this.f16780d.f5434L) && !q(this.f16780d.f5434L);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // y3.d
    public final boolean equals(java.lang.Object obj) {
        return com.google.android.gms.games.zza.K2(this, obj);
    }

    @Override // y3.d
    public final int hashCode() {
        return com.google.android.gms.games.zza.I2(this);
    }

    @Override // y3.e
    public final /* synthetic */ java.lang.Object k2() {
        return new com.google.android.gms.games.zza(this);
    }

    public final java.lang.String toString() {
        return com.google.android.gms.games.zza.J2(this);
    }

    @Override // com.google.android.gms.games.CurrentPlayerInfo
    public final int w2() {
        return y(this.f16780d.f5434L, 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        com.google.android.gms.games.a.a(new com.google.android.gms.games.zza(this), parcel, i9);
    }
}
