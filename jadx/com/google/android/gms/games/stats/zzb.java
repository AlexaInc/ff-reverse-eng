package com.google.android.gms.games.stats;

import android.os.Bundle;
import android.os.Parcel;
import y3.d;
import z3.AbstractC2537b;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzb extends d implements PlayerStats {

    /* renamed from: d, reason: collision with root package name */
    private Bundle f13685d;

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final float G2() {
        return l("ave_session_length_minutes");
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final int S() {
        return m("num_sessions");
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final float a0() {
        return l("spend_percentile");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // y3.d
    public final boolean equals(Object obj) {
        return PlayerStatsEntity.K2(this, obj);
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final float f1() {
        return l("num_sessions_percentile");
    }

    @Override // y3.d
    public final int hashCode() {
        return PlayerStatsEntity.I2(this);
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final float j1() {
        if (p("spend_probability")) {
            return l("spend_probability");
        }
        return -1.0f;
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final int l1() {
        return m("num_purchases");
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final float l2() {
        if (p("high_spender_probability")) {
            return l("high_spender_probability");
        }
        return -1.0f;
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final int o2() {
        return m("days_since_last_played");
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final float r0() {
        if (p("total_spend_next_28_days")) {
            return l("total_spend_next_28_days");
        }
        return -1.0f;
    }

    public final String toString() {
        return PlayerStatsEntity.J2(this);
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final float u() {
        return l("churn_probability");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        a.a(new PlayerStatsEntity(this), parcel, i5);
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final Bundle zza() {
        Bundle bundle = this.f13685d;
        if (bundle != null) {
            return bundle;
        }
        this.f13685d = new Bundle();
        String o5 = o("unknown_raw_keys");
        String o6 = o("unknown_raw_values");
        if (o5 != null && o6 != null) {
            String[] split = o5.split(",");
            String[] split2 = o6.split(",");
            AbstractC2537b.e(split.length <= split2.length, "Invalid raw arguments!");
            for (int i5 = 0; i5 < split.length; i5++) {
                this.f13685d.putString(split[i5], split2[i5]);
            }
        }
        return this.f13685d;
    }
}
