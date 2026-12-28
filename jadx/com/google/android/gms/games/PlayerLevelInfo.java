package com.google.android.gms.games;

import T3.y;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.games.internal.zzh;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class PlayerLevelInfo extends zzh {

    @NonNull
    public static final Parcelable.Creator<PlayerLevelInfo> CREATOR = new y();

    /* renamed from: a, reason: collision with root package name */
    private final long f13498a;

    /* renamed from: b, reason: collision with root package name */
    private final long f13499b;

    /* renamed from: c, reason: collision with root package name */
    private final PlayerLevel f13500c;

    /* renamed from: d, reason: collision with root package name */
    private final PlayerLevel f13501d;

    public PlayerLevelInfo(long j5, long j6, PlayerLevel playerLevel, PlayerLevel playerLevel2) {
        AbstractC2546k.p(j5 != -1);
        AbstractC2546k.l(playerLevel);
        AbstractC2546k.l(playerLevel2);
        this.f13498a = j5;
        this.f13499b = j6;
        this.f13500c = playerLevel;
        this.f13501d = playerLevel2;
    }

    public PlayerLevel I2() {
        return this.f13500c;
    }

    public long J2() {
        return this.f13498a;
    }

    public long K2() {
        return this.f13499b;
    }

    public PlayerLevel L2() {
        return this.f13501d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PlayerLevelInfo)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        PlayerLevelInfo playerLevelInfo = (PlayerLevelInfo) obj;
        return AbstractC2544i.a(Long.valueOf(this.f13498a), Long.valueOf(playerLevelInfo.f13498a)) && AbstractC2544i.a(Long.valueOf(this.f13499b), Long.valueOf(playerLevelInfo.f13499b)) && AbstractC2544i.a(this.f13500c, playerLevelInfo.f13500c) && AbstractC2544i.a(this.f13501d, playerLevelInfo.f13501d);
    }

    public int hashCode() {
        return AbstractC2544i.b(Long.valueOf(this.f13498a), Long.valueOf(this.f13499b), this.f13500c, this.f13501d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.r(parcel, 1, J2());
        A3.b.r(parcel, 2, K2());
        A3.b.u(parcel, 3, I2(), i5, false);
        A3.b.u(parcel, 4, L2(), i5, false);
        A3.b.b(parcel, a5);
    }
}
