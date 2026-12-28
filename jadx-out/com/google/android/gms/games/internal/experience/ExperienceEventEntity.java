package com.google.android.gms.games.internal.experience;

@com.google.android.apps.common.proguard.UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_apk/classes.dex */
public final class ExperienceEventEntity extends com.google.android.gms.games.internal.zzh implements com.google.android.gms.games.internal.experience.ExperienceEvent {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.games.internal.experience.ExperienceEventEntity> CREATOR = new com.google.android.gms.games.internal.experience.a();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f16617a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.games.GameEntity f16618b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f16619c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f16620d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f16621e;

    /* renamed from: f, reason: collision with root package name */
    private final android.net.Uri f16622f;

    /* renamed from: g, reason: collision with root package name */
    private final long f16623g;

    /* renamed from: h, reason: collision with root package name */
    private final long f16624h;

    /* renamed from: i, reason: collision with root package name */
    private final long f16625i;

    /* renamed from: j, reason: collision with root package name */
    private final int f16626j;

    /* renamed from: k, reason: collision with root package name */
    private final int f16627k;

    ExperienceEventEntity(java.lang.String str, com.google.android.gms.games.GameEntity gameEntity, java.lang.String str2, java.lang.String str3, java.lang.String str4, android.net.Uri uri, long j9, long j10, long j11, int i9, int i10) {
        this.f16617a = str;
        this.f16618b = gameEntity;
        this.f16619c = str2;
        this.f16620d = str3;
        this.f16621e = str4;
        this.f16622f = uri;
        this.f16623g = j9;
        this.f16624h = j10;
        this.f16625i = j11;
        this.f16626j = i9;
        this.f16627k = i10;
    }

    @Override // com.google.android.gms.games.internal.experience.ExperienceEvent
    public final long a() {
        return this.f16623g;
    }

    @Override // com.google.android.gms.games.internal.experience.ExperienceEvent
    public final long b() {
        return this.f16624h;
    }

    @Override // com.google.android.gms.games.internal.experience.ExperienceEvent
    public final long c() {
        return this.f16625i;
    }

    @Override // com.google.android.gms.games.internal.experience.ExperienceEvent
    public final java.lang.String d() {
        return this.f16620d;
    }

    @Override // com.google.android.gms.games.internal.experience.ExperienceEvent
    public final com.google.android.gms.games.Game e() {
        return this.f16618b;
    }

    public final boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.games.internal.experience.ExperienceEvent)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        com.google.android.gms.games.internal.experience.ExperienceEvent experienceEvent = (com.google.android.gms.games.internal.experience.ExperienceEvent) obj;
        return z3.AbstractC3517i.a(experienceEvent.h(), this.f16617a) && z3.AbstractC3517i.a(experienceEvent.e(), this.f16618b) && z3.AbstractC3517i.a(experienceEvent.g(), this.f16619c) && z3.AbstractC3517i.a(experienceEvent.d(), this.f16620d) && z3.AbstractC3517i.a(experienceEvent.getIconImageUrl(), getIconImageUrl()) && z3.AbstractC3517i.a(experienceEvent.f(), this.f16622f) && z3.AbstractC3517i.a(java.lang.Long.valueOf(experienceEvent.a()), java.lang.Long.valueOf(this.f16623g)) && z3.AbstractC3517i.a(java.lang.Long.valueOf(experienceEvent.b()), java.lang.Long.valueOf(this.f16624h)) && z3.AbstractC3517i.a(java.lang.Long.valueOf(experienceEvent.c()), java.lang.Long.valueOf(this.f16625i)) && z3.AbstractC3517i.a(java.lang.Integer.valueOf(experienceEvent.zzb()), java.lang.Integer.valueOf(this.f16626j)) && z3.AbstractC3517i.a(java.lang.Integer.valueOf(experienceEvent.zza()), java.lang.Integer.valueOf(this.f16627k));
    }

    @Override // com.google.android.gms.games.internal.experience.ExperienceEvent
    public final android.net.Uri f() {
        return this.f16622f;
    }

    @Override // com.google.android.gms.games.internal.experience.ExperienceEvent
    public final java.lang.String g() {
        return this.f16619c;
    }

    @Override // com.google.android.gms.games.internal.experience.ExperienceEvent
    public java.lang.String getIconImageUrl() {
        return this.f16621e;
    }

    @Override // com.google.android.gms.games.internal.experience.ExperienceEvent
    public final java.lang.String h() {
        return this.f16617a;
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(this.f16617a, this.f16618b, this.f16619c, this.f16620d, getIconImageUrl(), this.f16622f, java.lang.Long.valueOf(this.f16623g), java.lang.Long.valueOf(this.f16624h), java.lang.Long.valueOf(this.f16625i), java.lang.Integer.valueOf(this.f16626j), java.lang.Integer.valueOf(this.f16627k));
    }

    public final java.lang.String toString() {
        return z3.AbstractC3517i.c(this).a("ExperienceId", this.f16617a).a("Game", this.f16618b).a("DisplayTitle", this.f16619c).a("DisplayDescription", this.f16620d).a("IconImageUrl", getIconImageUrl()).a("IconImageUri", this.f16622f).a("CreatedTimestamp", java.lang.Long.valueOf(this.f16623g)).a("XpEarned", java.lang.Long.valueOf(this.f16624h)).a("CurrentXp", java.lang.Long.valueOf(this.f16625i)).a(com.appff.haptic.base.Utils.EVENT_KEY_HE_TYPE, java.lang.Integer.valueOf(this.f16626j)).a("NewLevel", java.lang.Integer.valueOf(this.f16627k)).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        java.lang.String str = this.f16617a;
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 1, str, false);
        A3.b.u(parcel, 2, this.f16618b, i9, false);
        A3.b.w(parcel, 3, this.f16619c, false);
        A3.b.w(parcel, 4, this.f16620d, false);
        A3.b.w(parcel, 5, getIconImageUrl(), false);
        A3.b.u(parcel, 6, this.f16622f, i9, false);
        A3.b.r(parcel, 7, this.f16623g);
        A3.b.r(parcel, 8, this.f16624h);
        A3.b.r(parcel, 9, this.f16625i);
        A3.b.n(parcel, 10, this.f16626j);
        A3.b.n(parcel, 11, this.f16627k);
        A3.b.b(parcel, a9);
    }

    @Override // com.google.android.gms.games.internal.experience.ExperienceEvent
    public final int zza() {
        return this.f16627k;
    }

    @Override // com.google.android.gms.games.internal.experience.ExperienceEvent
    public final int zzb() {
        return this.f16626j;
    }
}
