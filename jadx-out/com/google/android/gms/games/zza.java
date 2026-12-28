package com.google.android.gms.games;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zza extends com.google.android.gms.games.internal.zzh implements com.google.android.gms.games.CurrentPlayerInfo {
    public static final android.os.Parcelable.Creator<com.google.android.gms.games.zza> CREATOR = new com.google.android.gms.games.a();

    /* renamed from: a, reason: collision with root package name */
    private final int f16779a;

    public zza(int i9) {
        this.f16779a = i9;
    }

    static int I2(com.google.android.gms.games.CurrentPlayerInfo currentPlayerInfo) {
        return z3.AbstractC3517i.b(java.lang.Integer.valueOf(currentPlayerInfo.w2()));
    }

    static java.lang.String J2(com.google.android.gms.games.CurrentPlayerInfo currentPlayerInfo) {
        z3.AbstractC3517i.a c9 = z3.AbstractC3517i.c(currentPlayerInfo);
        c9.a("FriendsListVisibilityStatus", java.lang.Integer.valueOf(currentPlayerInfo.w2()));
        return c9.toString();
    }

    static boolean K2(com.google.android.gms.games.CurrentPlayerInfo currentPlayerInfo, java.lang.Object obj) {
        if (obj instanceof com.google.android.gms.games.CurrentPlayerInfo) {
            return obj == currentPlayerInfo || ((com.google.android.gms.games.CurrentPlayerInfo) obj).w2() == currentPlayerInfo.w2();
        }
        return false;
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

    @Override // com.google.android.gms.games.CurrentPlayerInfo
    public final int w2() {
        return this.f16779a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        com.google.android.gms.games.a.a(this, parcel, i9);
    }

    public zza(com.google.android.gms.games.CurrentPlayerInfo currentPlayerInfo) {
        this.f16779a = currentPlayerInfo.w2();
    }
}
