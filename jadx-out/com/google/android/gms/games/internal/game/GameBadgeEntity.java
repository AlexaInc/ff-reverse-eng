package com.google.android.gms.games.internal.game;

@com.google.android.apps.common.proguard.UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_apk/classes.dex */
public final class GameBadgeEntity extends com.google.android.gms.games.internal.GamesDowngradeableSafeParcel implements com.google.android.gms.games.internal.game.zza {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.games.internal.game.GameBadgeEntity> CREATOR = new com.google.android.gms.games.internal.game.a();

    /* renamed from: c, reason: collision with root package name */
    private final int f16628c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f16629d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f16630e;

    /* renamed from: f, reason: collision with root package name */
    private final android.net.Uri f16631f;

    GameBadgeEntity(int i9, java.lang.String str, java.lang.String str2, android.net.Uri uri) {
        this.f16628c = i9;
        this.f16629d = str;
        this.f16630e = str2;
        this.f16631f = uri;
    }

    public final boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.games.internal.game.zza)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        com.google.android.gms.games.internal.game.zza zzaVar = (com.google.android.gms.games.internal.game.zza) obj;
        return z3.AbstractC3517i.a(java.lang.Integer.valueOf(zzaVar.zza()), this.f16629d) && z3.AbstractC3517i.a(zzaVar.zzb(), this.f16631f);
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Integer.valueOf(this.f16628c), this.f16629d, this.f16630e, this.f16631f);
    }

    public final java.lang.String toString() {
        return z3.AbstractC3517i.c(this).a(com.appff.haptic.base.Utils.EVENT_KEY_HE_TYPE, java.lang.Integer.valueOf(this.f16628c)).a("Title", this.f16629d).a("Description", this.f16630e).a("IconImageUri", this.f16631f).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        if (K2()) {
            parcel.writeInt(this.f16628c);
            parcel.writeString(this.f16629d);
            parcel.writeString(this.f16630e);
            android.net.Uri uri = this.f16631f;
            parcel.writeString(uri == null ? null : uri.toString());
            return;
        }
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f16628c);
        A3.b.w(parcel, 2, this.f16629d, false);
        A3.b.w(parcel, 3, this.f16630e, false);
        A3.b.u(parcel, 4, this.f16631f, i9, false);
        A3.b.b(parcel, a9);
    }

    @Override // com.google.android.gms.games.internal.game.zza
    public final int zza() {
        return this.f16628c;
    }

    @Override // com.google.android.gms.games.internal.game.zza
    public final java.lang.String zzb() {
        return this.f16630e;
    }
}
