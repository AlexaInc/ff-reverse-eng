package com.google.android.gms.games.achievement;

@com.google.android.apps.common.proguard.UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_apk/classes.dex */
public final class AchievementEntity extends com.google.android.gms.games.internal.zzh implements com.google.android.gms.games.achievement.Achievement {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.games.achievement.AchievementEntity> CREATOR = new com.google.android.gms.games.achievement.b();

    /* renamed from: X, reason: collision with root package name */
    private final float f16590X;

    /* renamed from: Y, reason: collision with root package name */
    private final java.lang.String f16591Y;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f16592a;

    /* renamed from: b, reason: collision with root package name */
    private final int f16593b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f16594c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f16595d;

    /* renamed from: e, reason: collision with root package name */
    private final android.net.Uri f16596e;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.String f16597f;

    /* renamed from: g, reason: collision with root package name */
    private final android.net.Uri f16598g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f16599h;

    /* renamed from: i, reason: collision with root package name */
    private final int f16600i;

    /* renamed from: j, reason: collision with root package name */
    private final java.lang.String f16601j;

    /* renamed from: k, reason: collision with root package name */
    private final com.google.android.gms.games.PlayerEntity f16602k;

    /* renamed from: l, reason: collision with root package name */
    private final int f16603l;

    /* renamed from: v, reason: collision with root package name */
    private final int f16604v;

    /* renamed from: w, reason: collision with root package name */
    private final java.lang.String f16605w;

    /* renamed from: x, reason: collision with root package name */
    private final long f16606x;

    /* renamed from: y, reason: collision with root package name */
    private final long f16607y;

    public AchievementEntity(com.google.android.gms.games.achievement.Achievement achievement) {
        java.lang.String c12 = achievement.c1();
        this.f16592a = c12;
        this.f16593b = achievement.getType();
        this.f16594c = achievement.getName();
        java.lang.String description = achievement.getDescription();
        this.f16595d = description;
        this.f16596e = achievement.x();
        this.f16597f = achievement.getUnlockedImageUrl();
        this.f16598g = achievement.h1();
        this.f16599h = achievement.getRevealedImageUrl();
        com.google.android.gms.games.Player zzb = achievement.zzb();
        if (zzb != null) {
            this.f16602k = new com.google.android.gms.games.PlayerEntity(zzb);
        } else {
            this.f16602k = null;
        }
        this.f16603l = achievement.getState();
        this.f16606x = achievement.P1();
        this.f16607y = achievement.E0();
        this.f16590X = achievement.zza();
        this.f16591Y = achievement.a();
        if (achievement.getType() == 1) {
            this.f16600i = achievement.e2();
            this.f16601j = achievement.G();
            this.f16604v = achievement.r1();
            this.f16605w = achievement.X();
        } else {
            this.f16600i = 0;
            this.f16601j = null;
            this.f16604v = 0;
            this.f16605w = null;
        }
        z3.AbstractC3510b.c(c12);
        z3.AbstractC3510b.c(description);
    }

    static int I2(com.google.android.gms.games.achievement.Achievement achievement) {
        int i9;
        int i10;
        if (achievement.getType() == 1) {
            i9 = achievement.r1();
            i10 = achievement.e2();
        } else {
            i9 = 0;
            i10 = 0;
        }
        return z3.AbstractC3517i.b(achievement.c1(), achievement.a(), achievement.getName(), java.lang.Integer.valueOf(achievement.getType()), achievement.getDescription(), java.lang.Long.valueOf(achievement.E0()), java.lang.Integer.valueOf(achievement.getState()), java.lang.Long.valueOf(achievement.P1()), achievement.zzb(), java.lang.Integer.valueOf(i9), java.lang.Integer.valueOf(i10));
    }

    static java.lang.String J2(com.google.android.gms.games.achievement.Achievement achievement) {
        z3.AbstractC3517i.a a9 = z3.AbstractC3517i.c(achievement).a("Id", achievement.c1()).a("Game Id", achievement.a()).a(com.appff.haptic.base.Utils.EVENT_KEY_HE_TYPE, java.lang.Integer.valueOf(achievement.getType())).a("Name", achievement.getName()).a("Description", achievement.getDescription()).a("Player", achievement.zzb()).a("State", java.lang.Integer.valueOf(achievement.getState())).a("Rarity Percent", java.lang.Float.valueOf(achievement.zza()));
        if (achievement.getType() == 1) {
            a9.a("CurrentSteps", java.lang.Integer.valueOf(achievement.r1()));
            a9.a("TotalSteps", java.lang.Integer.valueOf(achievement.e2()));
        }
        return a9.toString();
    }

    static boolean K2(com.google.android.gms.games.achievement.Achievement achievement, java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.games.achievement.Achievement)) {
            return false;
        }
        if (achievement == obj) {
            return true;
        }
        com.google.android.gms.games.achievement.Achievement achievement2 = (com.google.android.gms.games.achievement.Achievement) obj;
        if (achievement2.getType() != achievement.getType()) {
            return false;
        }
        return (achievement.getType() != 1 || (achievement2.r1() == achievement.r1() && achievement2.e2() == achievement.e2())) && achievement2.E0() == achievement.E0() && achievement2.getState() == achievement.getState() && achievement2.P1() == achievement.P1() && z3.AbstractC3517i.a(achievement2.c1(), achievement.c1()) && z3.AbstractC3517i.a(achievement2.a(), achievement.a()) && z3.AbstractC3517i.a(achievement2.getName(), achievement.getName()) && z3.AbstractC3517i.a(achievement2.getDescription(), achievement.getDescription()) && z3.AbstractC3517i.a(achievement2.zzb(), achievement.zzb()) && achievement2.zza() == achievement.zza();
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public long E0() {
        return this.f16607y;
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public java.lang.String G() {
        z3.AbstractC3510b.d(getType() == 1);
        return this.f16601j;
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public long P1() {
        return this.f16606x;
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public java.lang.String X() {
        z3.AbstractC3510b.d(getType() == 1);
        return this.f16605w;
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public final java.lang.String a() {
        return this.f16591Y;
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public java.lang.String c1() {
        return this.f16592a;
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public int e2() {
        z3.AbstractC3510b.d(getType() == 1);
        return this.f16600i;
    }

    public boolean equals(java.lang.Object obj) {
        return K2(this, obj);
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public java.lang.String getDescription() {
        return this.f16595d;
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public java.lang.String getName() {
        return this.f16594c;
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public java.lang.String getRevealedImageUrl() {
        return this.f16599h;
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public int getState() {
        return this.f16603l;
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public int getType() {
        return this.f16593b;
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public java.lang.String getUnlockedImageUrl() {
        return this.f16597f;
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public android.net.Uri h1() {
        return this.f16598g;
    }

    public int hashCode() {
        return I2(this);
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public int r1() {
        z3.AbstractC3510b.d(getType() == 1);
        return this.f16604v;
    }

    public java.lang.String toString() {
        return J2(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 1, c1(), false);
        A3.b.n(parcel, 2, getType());
        A3.b.w(parcel, 3, getName(), false);
        A3.b.w(parcel, 4, getDescription(), false);
        A3.b.u(parcel, 5, x(), i9, false);
        A3.b.w(parcel, 6, getUnlockedImageUrl(), false);
        A3.b.u(parcel, 7, h1(), i9, false);
        A3.b.w(parcel, 8, getRevealedImageUrl(), false);
        A3.b.n(parcel, 9, this.f16600i);
        A3.b.w(parcel, 10, this.f16601j, false);
        A3.b.u(parcel, 11, this.f16602k, i9, false);
        A3.b.n(parcel, 12, getState());
        A3.b.n(parcel, 13, this.f16604v);
        A3.b.w(parcel, 14, this.f16605w, false);
        A3.b.r(parcel, 15, P1());
        A3.b.r(parcel, 16, E0());
        A3.b.k(parcel, 17, this.f16590X);
        A3.b.w(parcel, 18, this.f16591Y, false);
        A3.b.b(parcel, a9);
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public android.net.Uri x() {
        return this.f16596e;
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public final float zza() {
        return this.f16590X;
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public final com.google.android.gms.games.Player zzb() {
        return this.f16602k;
    }

    AchievementEntity(java.lang.String str, int i9, java.lang.String str2, java.lang.String str3, android.net.Uri uri, java.lang.String str4, android.net.Uri uri2, java.lang.String str5, int i10, java.lang.String str6, com.google.android.gms.games.PlayerEntity playerEntity, int i11, int i12, java.lang.String str7, long j9, long j10, float f9, java.lang.String str8) {
        this.f16592a = str;
        this.f16593b = i9;
        this.f16594c = str2;
        this.f16595d = str3;
        this.f16596e = uri;
        this.f16597f = str4;
        this.f16598g = uri2;
        this.f16599h = str5;
        this.f16600i = i10;
        this.f16601j = str6;
        this.f16602k = playerEntity;
        this.f16603l = i11;
        this.f16604v = i12;
        this.f16605w = str7;
        this.f16606x = j9;
        this.f16607y = j10;
        this.f16590X = f9;
        this.f16591Y = str8;
    }
}
