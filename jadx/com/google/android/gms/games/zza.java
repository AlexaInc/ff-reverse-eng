package com.google.android.gms.games;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.games.internal.zzh;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zza extends zzh implements CurrentPlayerInfo {
    public static final Parcelable.Creator<zza> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final int f13696a;

    public zza(int i5) {
        this.f13696a = i5;
    }

    static int I2(CurrentPlayerInfo currentPlayerInfo) {
        return AbstractC2544i.b(Integer.valueOf(currentPlayerInfo.w2()));
    }

    static String J2(CurrentPlayerInfo currentPlayerInfo) {
        AbstractC2544i.a c5 = AbstractC2544i.c(currentPlayerInfo);
        c5.a("FriendsListVisibilityStatus", Integer.valueOf(currentPlayerInfo.w2()));
        return c5.toString();
    }

    static boolean K2(CurrentPlayerInfo currentPlayerInfo, Object obj) {
        if (obj instanceof CurrentPlayerInfo) {
            return obj == currentPlayerInfo || ((CurrentPlayerInfo) obj).w2() == currentPlayerInfo.w2();
        }
        return false;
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

    @Override // com.google.android.gms.games.CurrentPlayerInfo
    public final int w2() {
        return this.f13696a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        a.a(this, parcel, i5);
    }

    public zza(CurrentPlayerInfo currentPlayerInfo) {
        this.f13696a = currentPlayerInfo.w2();
    }
}
