package com.google.android.gms.games.achievement;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.appff.haptic.base.Utils;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.games.Player;
import com.google.android.gms.games.PlayerEntity;
import com.google.android.gms.games.internal.zzh;
import z3.AbstractC2537b;
import z3.AbstractC2544i;

@UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AchievementEntity extends zzh implements Achievement {

    @NonNull
    public static final Parcelable.Creator<AchievementEntity> CREATOR = new b();

    /* renamed from: X, reason: collision with root package name */
    private final float f13507X;

    /* renamed from: Y, reason: collision with root package name */
    private final String f13508Y;

    /* renamed from: a, reason: collision with root package name */
    private final String f13509a;

    /* renamed from: b, reason: collision with root package name */
    private final int f13510b;

    /* renamed from: c, reason: collision with root package name */
    private final String f13511c;

    /* renamed from: d, reason: collision with root package name */
    private final String f13512d;

    /* renamed from: e, reason: collision with root package name */
    private final Uri f13513e;

    /* renamed from: f, reason: collision with root package name */
    private final String f13514f;

    /* renamed from: g, reason: collision with root package name */
    private final Uri f13515g;

    /* renamed from: h, reason: collision with root package name */
    private final String f13516h;

    /* renamed from: i, reason: collision with root package name */
    private final int f13517i;

    /* renamed from: j, reason: collision with root package name */
    private final String f13518j;

    /* renamed from: k, reason: collision with root package name */
    private final PlayerEntity f13519k;

    /* renamed from: l, reason: collision with root package name */
    private final int f13520l;

    /* renamed from: v, reason: collision with root package name */
    private final int f13521v;

    /* renamed from: w, reason: collision with root package name */
    private final String f13522w;

    /* renamed from: x, reason: collision with root package name */
    private final long f13523x;

    /* renamed from: y, reason: collision with root package name */
    private final long f13524y;

    public AchievementEntity(Achievement achievement) {
        String c12 = achievement.c1();
        this.f13509a = c12;
        this.f13510b = achievement.getType();
        this.f13511c = achievement.getName();
        String description = achievement.getDescription();
        this.f13512d = description;
        this.f13513e = achievement.x();
        this.f13514f = achievement.getUnlockedImageUrl();
        this.f13515g = achievement.h1();
        this.f13516h = achievement.getRevealedImageUrl();
        Player zzb = achievement.zzb();
        if (zzb != null) {
            this.f13519k = new PlayerEntity(zzb);
        } else {
            this.f13519k = null;
        }
        this.f13520l = achievement.getState();
        this.f13523x = achievement.P1();
        this.f13524y = achievement.E0();
        this.f13507X = achievement.zza();
        this.f13508Y = achievement.a();
        if (achievement.getType() == 1) {
            this.f13517i = achievement.e2();
            this.f13518j = achievement.G();
            this.f13521v = achievement.r1();
            this.f13522w = achievement.X();
        } else {
            this.f13517i = 0;
            this.f13518j = null;
            this.f13521v = 0;
            this.f13522w = null;
        }
        AbstractC2537b.c(c12);
        AbstractC2537b.c(description);
    }

    static int I2(Achievement achievement) {
        int i5;
        int i6;
        if (achievement.getType() == 1) {
            i5 = achievement.r1();
            i6 = achievement.e2();
        } else {
            i5 = 0;
            i6 = 0;
        }
        return AbstractC2544i.b(achievement.c1(), achievement.a(), achievement.getName(), Integer.valueOf(achievement.getType()), achievement.getDescription(), Long.valueOf(achievement.E0()), Integer.valueOf(achievement.getState()), Long.valueOf(achievement.P1()), achievement.zzb(), Integer.valueOf(i5), Integer.valueOf(i6));
    }

    static String J2(Achievement achievement) {
        AbstractC2544i.a a5 = AbstractC2544i.c(achievement).a("Id", achievement.c1()).a("Game Id", achievement.a()).a(Utils.EVENT_KEY_HE_TYPE, Integer.valueOf(achievement.getType())).a("Name", achievement.getName()).a("Description", achievement.getDescription()).a("Player", achievement.zzb()).a("State", Integer.valueOf(achievement.getState())).a("Rarity Percent", Float.valueOf(achievement.zza()));
        if (achievement.getType() == 1) {
            a5.a("CurrentSteps", Integer.valueOf(achievement.r1()));
            a5.a("TotalSteps", Integer.valueOf(achievement.e2()));
        }
        return a5.toString();
    }

    static boolean K2(Achievement achievement, Object obj) {
        if (!(obj instanceof Achievement)) {
            return false;
        }
        if (achievement == obj) {
            return true;
        }
        Achievement achievement2 = (Achievement) obj;
        if (achievement2.getType() != achievement.getType()) {
            return false;
        }
        return (achievement.getType() != 1 || (achievement2.r1() == achievement.r1() && achievement2.e2() == achievement.e2())) && achievement2.E0() == achievement.E0() && achievement2.getState() == achievement.getState() && achievement2.P1() == achievement.P1() && AbstractC2544i.a(achievement2.c1(), achievement.c1()) && AbstractC2544i.a(achievement2.a(), achievement.a()) && AbstractC2544i.a(achievement2.getName(), achievement.getName()) && AbstractC2544i.a(achievement2.getDescription(), achievement.getDescription()) && AbstractC2544i.a(achievement2.zzb(), achievement.zzb()) && achievement2.zza() == achievement.zza();
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public long E0() {
        return this.f13524y;
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public String G() {
        AbstractC2537b.d(getType() == 1);
        return this.f13518j;
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public long P1() {
        return this.f13523x;
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public String X() {
        AbstractC2537b.d(getType() == 1);
        return this.f13522w;
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public final String a() {
        return this.f13508Y;
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public String c1() {
        return this.f13509a;
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public int e2() {
        AbstractC2537b.d(getType() == 1);
        return this.f13517i;
    }

    public boolean equals(Object obj) {
        return K2(this, obj);
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public String getDescription() {
        return this.f13512d;
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public String getName() {
        return this.f13511c;
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public String getRevealedImageUrl() {
        return this.f13516h;
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public int getState() {
        return this.f13520l;
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public int getType() {
        return this.f13510b;
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public String getUnlockedImageUrl() {
        return this.f13514f;
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public Uri h1() {
        return this.f13515g;
    }

    public int hashCode() {
        return I2(this);
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public int r1() {
        AbstractC2537b.d(getType() == 1);
        return this.f13521v;
    }

    public String toString() {
        return J2(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 1, c1(), false);
        A3.b.n(parcel, 2, getType());
        A3.b.w(parcel, 3, getName(), false);
        A3.b.w(parcel, 4, getDescription(), false);
        A3.b.u(parcel, 5, x(), i5, false);
        A3.b.w(parcel, 6, getUnlockedImageUrl(), false);
        A3.b.u(parcel, 7, h1(), i5, false);
        A3.b.w(parcel, 8, getRevealedImageUrl(), false);
        A3.b.n(parcel, 9, this.f13517i);
        A3.b.w(parcel, 10, this.f13518j, false);
        A3.b.u(parcel, 11, this.f13519k, i5, false);
        A3.b.n(parcel, 12, getState());
        A3.b.n(parcel, 13, this.f13521v);
        A3.b.w(parcel, 14, this.f13522w, false);
        A3.b.r(parcel, 15, P1());
        A3.b.r(parcel, 16, E0());
        A3.b.k(parcel, 17, this.f13507X);
        A3.b.w(parcel, 18, this.f13508Y, false);
        A3.b.b(parcel, a5);
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public Uri x() {
        return this.f13513e;
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public final float zza() {
        return this.f13507X;
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public final Player zzb() {
        return this.f13519k;
    }

    AchievementEntity(String str, int i5, String str2, String str3, Uri uri, String str4, Uri uri2, String str5, int i6, String str6, PlayerEntity playerEntity, int i7, int i8, String str7, long j5, long j6, float f5, String str8) {
        this.f13509a = str;
        this.f13510b = i5;
        this.f13511c = str2;
        this.f13512d = str3;
        this.f13513e = uri;
        this.f13514f = str4;
        this.f13515g = uri2;
        this.f13516h = str5;
        this.f13517i = i6;
        this.f13518j = str6;
        this.f13519k = playerEntity;
        this.f13520l = i7;
        this.f13521v = i8;
        this.f13522w = str7;
        this.f13523x = j5;
        this.f13524y = j6;
        this.f13507X = f5;
        this.f13508Y = str8;
    }
}
