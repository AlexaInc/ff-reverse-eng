package com.google.android.gms.games;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.games.internal.zzh;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzu extends zzh implements PlayerRelationshipInfo {
    public static final Parcelable.Creator<zzu> CREATOR = new f();

    /* renamed from: a, reason: collision with root package name */
    private final int f13698a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13699b;

    /* renamed from: c, reason: collision with root package name */
    private final String f13700c;

    /* renamed from: d, reason: collision with root package name */
    private final String f13701d;

    public zzu(int i5, String str, String str2, String str3) {
        this.f13698a = i5;
        this.f13699b = str;
        this.f13700c = str2;
        this.f13701d = str3;
    }

    static int I2(PlayerRelationshipInfo playerRelationshipInfo) {
        return AbstractC2544i.b(Integer.valueOf(playerRelationshipInfo.b0()), playerRelationshipInfo.zzb(), playerRelationshipInfo.zza(), playerRelationshipInfo.a());
    }

    static String J2(PlayerRelationshipInfo playerRelationshipInfo) {
        AbstractC2544i.a c5 = AbstractC2544i.c(playerRelationshipInfo);
        c5.a("FriendStatus", Integer.valueOf(playerRelationshipInfo.b0()));
        if (playerRelationshipInfo.zzb() != null) {
            c5.a("Nickname", playerRelationshipInfo.zzb());
        }
        if (playerRelationshipInfo.zza() != null) {
            c5.a("InvitationNickname", playerRelationshipInfo.zza());
        }
        if (playerRelationshipInfo.a() != null) {
            c5.a("NicknameAbuseReportToken", playerRelationshipInfo.zza());
        }
        return c5.toString();
    }

    static boolean K2(PlayerRelationshipInfo playerRelationshipInfo, Object obj) {
        if (!(obj instanceof PlayerRelationshipInfo)) {
            return false;
        }
        if (obj == playerRelationshipInfo) {
            return true;
        }
        PlayerRelationshipInfo playerRelationshipInfo2 = (PlayerRelationshipInfo) obj;
        return playerRelationshipInfo2.b0() == playerRelationshipInfo.b0() && AbstractC2544i.a(playerRelationshipInfo2.zzb(), playerRelationshipInfo.zzb()) && AbstractC2544i.a(playerRelationshipInfo2.zza(), playerRelationshipInfo.zza()) && AbstractC2544i.a(playerRelationshipInfo2.a(), playerRelationshipInfo.a());
    }

    @Override // com.google.android.gms.games.PlayerRelationshipInfo
    public final String a() {
        return this.f13701d;
    }

    @Override // com.google.android.gms.games.PlayerRelationshipInfo
    public final int b0() {
        return this.f13698a;
    }

    public final boolean equals(Object obj) {
        return K2(this, obj);
    }

    public final int hashCode() {
        return I2(this);
    }

    @Override // y3.e
    public final /* bridge */ /* synthetic */ Object k2() {
        return this;
    }

    public final String toString() {
        return J2(this);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        f.a(this, parcel, i5);
    }

    @Override // com.google.android.gms.games.PlayerRelationshipInfo
    public final String zza() {
        return this.f13700c;
    }

    @Override // com.google.android.gms.games.PlayerRelationshipInfo
    public final String zzb() {
        return this.f13699b;
    }

    public zzu(PlayerRelationshipInfo playerRelationshipInfo) {
        this.f13698a = playerRelationshipInfo.b0();
        this.f13699b = playerRelationshipInfo.zzb();
        this.f13700c = playerRelationshipInfo.zza();
        this.f13701d = playerRelationshipInfo.a();
    }
}
