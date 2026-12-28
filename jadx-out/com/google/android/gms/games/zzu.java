package com.google.android.gms.games;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzu extends com.google.android.gms.games.internal.zzh implements com.google.android.gms.games.PlayerRelationshipInfo {
    public static final android.os.Parcelable.Creator<com.google.android.gms.games.zzu> CREATOR = new com.google.android.gms.games.f();

    /* renamed from: a, reason: collision with root package name */
    private final int f16781a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f16782b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f16783c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f16784d;

    public zzu(int i9, java.lang.String str, java.lang.String str2, java.lang.String str3) {
        this.f16781a = i9;
        this.f16782b = str;
        this.f16783c = str2;
        this.f16784d = str3;
    }

    static int I2(com.google.android.gms.games.PlayerRelationshipInfo playerRelationshipInfo) {
        return z3.AbstractC3517i.b(java.lang.Integer.valueOf(playerRelationshipInfo.b0()), playerRelationshipInfo.zzb(), playerRelationshipInfo.zza(), playerRelationshipInfo.a());
    }

    static java.lang.String J2(com.google.android.gms.games.PlayerRelationshipInfo playerRelationshipInfo) {
        z3.AbstractC3517i.a c9 = z3.AbstractC3517i.c(playerRelationshipInfo);
        c9.a("FriendStatus", java.lang.Integer.valueOf(playerRelationshipInfo.b0()));
        if (playerRelationshipInfo.zzb() != null) {
            c9.a("Nickname", playerRelationshipInfo.zzb());
        }
        if (playerRelationshipInfo.zza() != null) {
            c9.a("InvitationNickname", playerRelationshipInfo.zza());
        }
        if (playerRelationshipInfo.a() != null) {
            c9.a("NicknameAbuseReportToken", playerRelationshipInfo.zza());
        }
        return c9.toString();
    }

    static boolean K2(com.google.android.gms.games.PlayerRelationshipInfo playerRelationshipInfo, java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.games.PlayerRelationshipInfo)) {
            return false;
        }
        if (obj == playerRelationshipInfo) {
            return true;
        }
        com.google.android.gms.games.PlayerRelationshipInfo playerRelationshipInfo2 = (com.google.android.gms.games.PlayerRelationshipInfo) obj;
        return playerRelationshipInfo2.b0() == playerRelationshipInfo.b0() && z3.AbstractC3517i.a(playerRelationshipInfo2.zzb(), playerRelationshipInfo.zzb()) && z3.AbstractC3517i.a(playerRelationshipInfo2.zza(), playerRelationshipInfo.zza()) && z3.AbstractC3517i.a(playerRelationshipInfo2.a(), playerRelationshipInfo.a());
    }

    @Override // com.google.android.gms.games.PlayerRelationshipInfo
    public final java.lang.String a() {
        return this.f16784d;
    }

    @Override // com.google.android.gms.games.PlayerRelationshipInfo
    public final int b0() {
        return this.f16781a;
    }

    public final boolean equals(java.lang.Object obj) {
        return K2(this, obj);
    }

    public final int hashCode() {
        return I2(this);
    }

    @Override // y3.e
    public final /* bridge */ /* synthetic */ java.lang.Object k2() {
        return this;
    }

    public final java.lang.String toString() {
        return J2(this);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        com.google.android.gms.games.f.a(this, parcel, i9);
    }

    @Override // com.google.android.gms.games.PlayerRelationshipInfo
    public final java.lang.String zza() {
        return this.f16783c;
    }

    @Override // com.google.android.gms.games.PlayerRelationshipInfo
    public final java.lang.String zzb() {
        return this.f16782b;
    }

    public zzu(com.google.android.gms.games.PlayerRelationshipInfo playerRelationshipInfo) {
        this.f16781a = playerRelationshipInfo.b0();
        this.f16782b = playerRelationshipInfo.zzb();
        this.f16783c = playerRelationshipInfo.zza();
        this.f16784d = playerRelationshipInfo.a();
    }
}
