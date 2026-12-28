package com.google.android.gms.games;

import T3.x;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.games.internal.zzh;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class PlayerLevel extends zzh {

    @NonNull
    public static final Parcelable.Creator<PlayerLevel> CREATOR = new x();

    /* renamed from: a, reason: collision with root package name */
    private final int f13495a;

    /* renamed from: b, reason: collision with root package name */
    private final long f13496b;

    /* renamed from: c, reason: collision with root package name */
    private final long f13497c;

    public PlayerLevel(int i5, long j5, long j6) {
        AbstractC2546k.q(j5 >= 0, "Min XP must be positive!");
        AbstractC2546k.q(j6 > j5, "Max XP must be more than min XP!");
        this.f13495a = i5;
        this.f13496b = j5;
        this.f13497c = j6;
    }

    public int I2() {
        return this.f13495a;
    }

    public long J2() {
        return this.f13497c;
    }

    public long K2() {
        return this.f13496b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PlayerLevel)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        PlayerLevel playerLevel = (PlayerLevel) obj;
        return AbstractC2544i.a(Integer.valueOf(playerLevel.I2()), Integer.valueOf(I2())) && AbstractC2544i.a(Long.valueOf(playerLevel.K2()), Long.valueOf(K2())) && AbstractC2544i.a(Long.valueOf(playerLevel.J2()), Long.valueOf(J2()));
    }

    public int hashCode() {
        return AbstractC2544i.b(Integer.valueOf(this.f13495a), Long.valueOf(this.f13496b), Long.valueOf(this.f13497c));
    }

    public String toString() {
        return AbstractC2544i.c(this).a("LevelNumber", Integer.valueOf(I2())).a("MinXp", Long.valueOf(K2())).a("MaxXp", Long.valueOf(J2())).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, I2());
        A3.b.r(parcel, 2, K2());
        A3.b.r(parcel, 3, J2());
        A3.b.b(parcel, a5);
    }
}
