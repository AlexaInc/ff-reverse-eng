package com.google.android.gms.games.internal.player;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import z3.AbstractC2544i;

@UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class MostRecentGameInfoEntity extends com.google.android.gms.games.internal.zzh implements zza {

    @NonNull
    public static final Parcelable.Creator<MostRecentGameInfoEntity> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final String f13552a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13553b;

    /* renamed from: c, reason: collision with root package name */
    private final long f13554c;

    /* renamed from: d, reason: collision with root package name */
    private final Uri f13555d;

    /* renamed from: e, reason: collision with root package name */
    private final Uri f13556e;

    /* renamed from: f, reason: collision with root package name */
    private final Uri f13557f;

    public MostRecentGameInfoEntity(zza zzaVar) {
        this.f13552a = zzaVar.b();
        this.f13553b = zzaVar.f();
        this.f13554c = zzaVar.zza();
        this.f13555d = zzaVar.c();
        this.f13556e = zzaVar.a();
        this.f13557f = zzaVar.zzb();
    }

    static int I2(zza zzaVar) {
        return AbstractC2544i.b(zzaVar.b(), zzaVar.f(), Long.valueOf(zzaVar.zza()), zzaVar.c(), zzaVar.a(), zzaVar.zzb());
    }

    static String J2(zza zzaVar) {
        return AbstractC2544i.c(zzaVar).a("GameId", zzaVar.b()).a("GameName", zzaVar.f()).a("ActivityTimestampMillis", Long.valueOf(zzaVar.zza())).a("GameIconUri", zzaVar.c()).a("GameHiResUri", zzaVar.a()).a("GameFeaturedUri", zzaVar.zzb()).toString();
    }

    static boolean K2(zza zzaVar, Object obj) {
        if (!(obj instanceof zza)) {
            return false;
        }
        if (zzaVar == obj) {
            return true;
        }
        zza zzaVar2 = (zza) obj;
        return AbstractC2544i.a(zzaVar2.b(), zzaVar.b()) && AbstractC2544i.a(zzaVar2.f(), zzaVar.f()) && AbstractC2544i.a(Long.valueOf(zzaVar2.zza()), Long.valueOf(zzaVar.zza())) && AbstractC2544i.a(zzaVar2.c(), zzaVar.c()) && AbstractC2544i.a(zzaVar2.a(), zzaVar.a()) && AbstractC2544i.a(zzaVar2.zzb(), zzaVar.zzb());
    }

    @Override // com.google.android.gms.games.internal.player.zza
    public final Uri a() {
        return this.f13556e;
    }

    @Override // com.google.android.gms.games.internal.player.zza
    public final String b() {
        return this.f13552a;
    }

    @Override // com.google.android.gms.games.internal.player.zza
    public final Uri c() {
        return this.f13555d;
    }

    public final boolean equals(Object obj) {
        return K2(this, obj);
    }

    @Override // com.google.android.gms.games.internal.player.zza
    public final String f() {
        return this.f13553b;
    }

    public final int hashCode() {
        return I2(this);
    }

    public final String toString() {
        return J2(this);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        a.a(this, parcel, i5);
    }

    @Override // com.google.android.gms.games.internal.player.zza
    public final long zza() {
        return this.f13554c;
    }

    @Override // com.google.android.gms.games.internal.player.zza
    public final Uri zzb() {
        return this.f13557f;
    }

    MostRecentGameInfoEntity(String str, String str2, long j5, Uri uri, Uri uri2, Uri uri3) {
        this.f13552a = str;
        this.f13553b = str2;
        this.f13554c = j5;
        this.f13555d = uri;
        this.f13556e = uri2;
        this.f13557f = uri3;
    }
}
