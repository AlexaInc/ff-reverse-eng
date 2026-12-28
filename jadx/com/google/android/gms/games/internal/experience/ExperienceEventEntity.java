package com.google.android.gms.games.internal.experience;

import A3.b;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.appff.haptic.base.Utils;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.games.Game;
import com.google.android.gms.games.GameEntity;
import com.google.android.gms.games.internal.zzh;
import z3.AbstractC2544i;

@UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class ExperienceEventEntity extends zzh implements ExperienceEvent {

    @NonNull
    public static final Parcelable.Creator<ExperienceEventEntity> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final String f13534a;

    /* renamed from: b, reason: collision with root package name */
    private final GameEntity f13535b;

    /* renamed from: c, reason: collision with root package name */
    private final String f13536c;

    /* renamed from: d, reason: collision with root package name */
    private final String f13537d;

    /* renamed from: e, reason: collision with root package name */
    private final String f13538e;

    /* renamed from: f, reason: collision with root package name */
    private final Uri f13539f;

    /* renamed from: g, reason: collision with root package name */
    private final long f13540g;

    /* renamed from: h, reason: collision with root package name */
    private final long f13541h;

    /* renamed from: i, reason: collision with root package name */
    private final long f13542i;

    /* renamed from: j, reason: collision with root package name */
    private final int f13543j;

    /* renamed from: k, reason: collision with root package name */
    private final int f13544k;

    ExperienceEventEntity(String str, GameEntity gameEntity, String str2, String str3, String str4, Uri uri, long j5, long j6, long j7, int i5, int i6) {
        this.f13534a = str;
        this.f13535b = gameEntity;
        this.f13536c = str2;
        this.f13537d = str3;
        this.f13538e = str4;
        this.f13539f = uri;
        this.f13540g = j5;
        this.f13541h = j6;
        this.f13542i = j7;
        this.f13543j = i5;
        this.f13544k = i6;
    }

    @Override // com.google.android.gms.games.internal.experience.ExperienceEvent
    public final long a() {
        return this.f13540g;
    }

    @Override // com.google.android.gms.games.internal.experience.ExperienceEvent
    public final long b() {
        return this.f13541h;
    }

    @Override // com.google.android.gms.games.internal.experience.ExperienceEvent
    public final long c() {
        return this.f13542i;
    }

    @Override // com.google.android.gms.games.internal.experience.ExperienceEvent
    public final String d() {
        return this.f13537d;
    }

    @Override // com.google.android.gms.games.internal.experience.ExperienceEvent
    public final Game e() {
        return this.f13535b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ExperienceEvent)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        ExperienceEvent experienceEvent = (ExperienceEvent) obj;
        return AbstractC2544i.a(experienceEvent.h(), this.f13534a) && AbstractC2544i.a(experienceEvent.e(), this.f13535b) && AbstractC2544i.a(experienceEvent.g(), this.f13536c) && AbstractC2544i.a(experienceEvent.d(), this.f13537d) && AbstractC2544i.a(experienceEvent.getIconImageUrl(), getIconImageUrl()) && AbstractC2544i.a(experienceEvent.f(), this.f13539f) && AbstractC2544i.a(Long.valueOf(experienceEvent.a()), Long.valueOf(this.f13540g)) && AbstractC2544i.a(Long.valueOf(experienceEvent.b()), Long.valueOf(this.f13541h)) && AbstractC2544i.a(Long.valueOf(experienceEvent.c()), Long.valueOf(this.f13542i)) && AbstractC2544i.a(Integer.valueOf(experienceEvent.zzb()), Integer.valueOf(this.f13543j)) && AbstractC2544i.a(Integer.valueOf(experienceEvent.zza()), Integer.valueOf(this.f13544k));
    }

    @Override // com.google.android.gms.games.internal.experience.ExperienceEvent
    public final Uri f() {
        return this.f13539f;
    }

    @Override // com.google.android.gms.games.internal.experience.ExperienceEvent
    public final String g() {
        return this.f13536c;
    }

    @Override // com.google.android.gms.games.internal.experience.ExperienceEvent
    public String getIconImageUrl() {
        return this.f13538e;
    }

    @Override // com.google.android.gms.games.internal.experience.ExperienceEvent
    public final String h() {
        return this.f13534a;
    }

    public final int hashCode() {
        return AbstractC2544i.b(this.f13534a, this.f13535b, this.f13536c, this.f13537d, getIconImageUrl(), this.f13539f, Long.valueOf(this.f13540g), Long.valueOf(this.f13541h), Long.valueOf(this.f13542i), Integer.valueOf(this.f13543j), Integer.valueOf(this.f13544k));
    }

    public final String toString() {
        return AbstractC2544i.c(this).a("ExperienceId", this.f13534a).a("Game", this.f13535b).a("DisplayTitle", this.f13536c).a("DisplayDescription", this.f13537d).a("IconImageUrl", getIconImageUrl()).a("IconImageUri", this.f13539f).a("CreatedTimestamp", Long.valueOf(this.f13540g)).a("XpEarned", Long.valueOf(this.f13541h)).a("CurrentXp", Long.valueOf(this.f13542i)).a(Utils.EVENT_KEY_HE_TYPE, Integer.valueOf(this.f13543j)).a("NewLevel", Integer.valueOf(this.f13544k)).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        String str = this.f13534a;
        int a5 = b.a(parcel);
        b.w(parcel, 1, str, false);
        b.u(parcel, 2, this.f13535b, i5, false);
        b.w(parcel, 3, this.f13536c, false);
        b.w(parcel, 4, this.f13537d, false);
        b.w(parcel, 5, getIconImageUrl(), false);
        b.u(parcel, 6, this.f13539f, i5, false);
        b.r(parcel, 7, this.f13540g);
        b.r(parcel, 8, this.f13541h);
        b.r(parcel, 9, this.f13542i);
        b.n(parcel, 10, this.f13543j);
        b.n(parcel, 11, this.f13544k);
        b.b(parcel, a5);
    }

    @Override // com.google.android.gms.games.internal.experience.ExperienceEvent
    public final int zza() {
        return this.f13544k;
    }

    @Override // com.google.android.gms.games.internal.experience.ExperienceEvent
    public final int zzb() {
        return this.f13543j;
    }
}
