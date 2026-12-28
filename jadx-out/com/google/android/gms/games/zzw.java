package com.google.android.gms.games;

@android.annotation.SuppressLint({"ParcelCreator"})
/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzw extends T3.v implements com.google.android.gms.games.PlayerRelationshipInfo {

    /* renamed from: d, reason: collision with root package name */
    private final W3.a f16785d;

    public zzw(com.google.android.gms.common.data.DataHolder dataHolder, int i9, W3.a aVar) {
        super(dataHolder, i9);
        this.f16785d = aVar;
    }

    @Override // com.google.android.gms.games.PlayerRelationshipInfo
    public final java.lang.String a() {
        return w(this.f16785d.f5433K, null);
    }

    @Override // com.google.android.gms.games.PlayerRelationshipInfo
    public final int b0() {
        return y(this.f16785d.f5430H, -1);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // y3.d
    public final boolean equals(java.lang.Object obj) {
        return com.google.android.gms.games.zzu.K2(this, obj);
    }

    @Override // y3.d
    public final int hashCode() {
        return com.google.android.gms.games.zzu.I2(this);
    }

    @Override // y3.e
    public final /* synthetic */ java.lang.Object k2() {
        return new com.google.android.gms.games.zzu(this);
    }

    public final java.lang.String toString() {
        return com.google.android.gms.games.zzu.J2(this);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        com.google.android.gms.games.f.a(new com.google.android.gms.games.zzu(this), parcel, i9);
    }

    @Override // com.google.android.gms.games.PlayerRelationshipInfo
    public final java.lang.String zza() {
        return w(this.f16785d.f5432J, null);
    }

    @Override // com.google.android.gms.games.PlayerRelationshipInfo
    public final java.lang.String zzb() {
        return w(this.f16785d.f5431I, null);
    }
}
