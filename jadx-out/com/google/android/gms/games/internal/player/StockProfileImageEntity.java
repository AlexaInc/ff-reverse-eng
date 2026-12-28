package com.google.android.gms.games.internal.player;

@com.google.android.apps.common.proguard.UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_apk/classes.dex */
public final class StockProfileImageEntity extends com.google.android.gms.games.internal.zzh implements com.google.android.gms.games.internal.player.StockProfileImage {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.games.internal.player.StockProfileImageEntity> CREATOR = new W3.e();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f16656a;

    /* renamed from: b, reason: collision with root package name */
    private final android.net.Uri f16657b;

    public StockProfileImageEntity(java.lang.String str, android.net.Uri uri) {
        this.f16656a = str;
        this.f16657b = uri;
    }

    @Override // com.google.android.gms.games.internal.player.StockProfileImage
    public java.lang.String S0() {
        return this.f16656a;
    }

    public final boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.games.internal.player.StockProfileImage)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        com.google.android.gms.games.internal.player.StockProfileImage stockProfileImage = (com.google.android.gms.games.internal.player.StockProfileImage) obj;
        return z3.AbstractC3517i.a(this.f16656a, stockProfileImage.S0()) && z3.AbstractC3517i.a(this.f16657b, stockProfileImage.zza());
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(this.f16656a, this.f16657b);
    }

    public final java.lang.String toString() {
        return z3.AbstractC3517i.c(this).a("ImageId", this.f16656a).a("ImageUri", this.f16657b).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 1, S0(), false);
        A3.b.u(parcel, 2, this.f16657b, i9, false);
        A3.b.b(parcel, a9);
    }

    @Override // com.google.android.gms.games.internal.player.StockProfileImage
    public final android.net.Uri zza() {
        return this.f16657b;
    }
}
