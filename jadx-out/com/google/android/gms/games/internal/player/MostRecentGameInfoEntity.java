package com.google.android.gms.games.internal.player;

@com.google.android.apps.common.proguard.UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_apk/classes.dex */
public final class MostRecentGameInfoEntity extends com.google.android.gms.games.internal.zzh implements com.google.android.gms.games.internal.player.zza {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.games.internal.player.MostRecentGameInfoEntity> CREATOR = new com.google.android.gms.games.internal.player.a();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f16635a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f16636b;

    /* renamed from: c, reason: collision with root package name */
    private final long f16637c;

    /* renamed from: d, reason: collision with root package name */
    private final android.net.Uri f16638d;

    /* renamed from: e, reason: collision with root package name */
    private final android.net.Uri f16639e;

    /* renamed from: f, reason: collision with root package name */
    private final android.net.Uri f16640f;

    public MostRecentGameInfoEntity(com.google.android.gms.games.internal.player.zza zzaVar) {
        this.f16635a = zzaVar.b();
        this.f16636b = zzaVar.f();
        this.f16637c = zzaVar.zza();
        this.f16638d = zzaVar.c();
        this.f16639e = zzaVar.a();
        this.f16640f = zzaVar.zzb();
    }

    static int I2(com.google.android.gms.games.internal.player.zza zzaVar) {
        return z3.AbstractC3517i.b(zzaVar.b(), zzaVar.f(), java.lang.Long.valueOf(zzaVar.zza()), zzaVar.c(), zzaVar.a(), zzaVar.zzb());
    }

    static java.lang.String J2(com.google.android.gms.games.internal.player.zza zzaVar) {
        return z3.AbstractC3517i.c(zzaVar).a("GameId", zzaVar.b()).a("GameName", zzaVar.f()).a("ActivityTimestampMillis", java.lang.Long.valueOf(zzaVar.zza())).a("GameIconUri", zzaVar.c()).a("GameHiResUri", zzaVar.a()).a("GameFeaturedUri", zzaVar.zzb()).toString();
    }

    static boolean K2(com.google.android.gms.games.internal.player.zza zzaVar, java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.games.internal.player.zza)) {
            return false;
        }
        if (zzaVar == obj) {
            return true;
        }
        com.google.android.gms.games.internal.player.zza zzaVar2 = (com.google.android.gms.games.internal.player.zza) obj;
        return z3.AbstractC3517i.a(zzaVar2.b(), zzaVar.b()) && z3.AbstractC3517i.a(zzaVar2.f(), zzaVar.f()) && z3.AbstractC3517i.a(java.lang.Long.valueOf(zzaVar2.zza()), java.lang.Long.valueOf(zzaVar.zza())) && z3.AbstractC3517i.a(zzaVar2.c(), zzaVar.c()) && z3.AbstractC3517i.a(zzaVar2.a(), zzaVar.a()) && z3.AbstractC3517i.a(zzaVar2.zzb(), zzaVar.zzb());
    }

    @Override // com.google.android.gms.games.internal.player.zza
    public final android.net.Uri a() {
        return this.f16639e;
    }

    @Override // com.google.android.gms.games.internal.player.zza
    public final java.lang.String b() {
        return this.f16635a;
    }

    @Override // com.google.android.gms.games.internal.player.zza
    public final android.net.Uri c() {
        return this.f16638d;
    }

    public final boolean equals(java.lang.Object obj) {
        return K2(this, obj);
    }

    @Override // com.google.android.gms.games.internal.player.zza
    public final java.lang.String f() {
        return this.f16636b;
    }

    public final int hashCode() {
        return I2(this);
    }

    public final java.lang.String toString() {
        return J2(this);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        com.google.android.gms.games.internal.player.a.a(this, parcel, i9);
    }

    @Override // com.google.android.gms.games.internal.player.zza
    public final long zza() {
        return this.f16637c;
    }

    @Override // com.google.android.gms.games.internal.player.zza
    public final android.net.Uri zzb() {
        return this.f16640f;
    }

    MostRecentGameInfoEntity(java.lang.String str, java.lang.String str2, long j9, android.net.Uri uri, android.net.Uri uri2, android.net.Uri uri3) {
        this.f16635a = str;
        this.f16636b = str2;
        this.f16637c = j9;
        this.f16638d = uri;
        this.f16639e = uri2;
        this.f16640f = uri3;
    }
}
