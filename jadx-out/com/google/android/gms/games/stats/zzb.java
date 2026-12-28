package com.google.android.gms.games.stats;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzb extends y3.d implements com.google.android.gms.games.stats.PlayerStats {

    /* renamed from: d, reason: collision with root package name */
    private android.os.Bundle f16768d;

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
    public final boolean equals(java.lang.Object obj) {
        return com.google.android.gms.games.stats.PlayerStatsEntity.K2(this, obj);
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final float f1() {
        return l("num_sessions_percentile");
    }

    @Override // y3.d
    public final int hashCode() {
        return com.google.android.gms.games.stats.PlayerStatsEntity.I2(this);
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

    public final java.lang.String toString() {
        return com.google.android.gms.games.stats.PlayerStatsEntity.J2(this);
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final float u() {
        return l("churn_probability");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        com.google.android.gms.games.stats.a.a(new com.google.android.gms.games.stats.PlayerStatsEntity(this), parcel, i9);
    }

    @Override // com.google.android.gms.games.stats.PlayerStats
    public final android.os.Bundle zza() {
        android.os.Bundle bundle = this.f16768d;
        if (bundle != null) {
            return bundle;
        }
        this.f16768d = new android.os.Bundle();
        java.lang.String o9 = o("unknown_raw_keys");
        java.lang.String o10 = o("unknown_raw_values");
        if (o9 != null && o10 != null) {
            java.lang.String[] split = o9.split(",");
            java.lang.String[] split2 = o10.split(",");
            z3.AbstractC3510b.e(split.length <= split2.length, "Invalid raw arguments!");
            for (int i9 = 0; i9 < split.length; i9++) {
                this.f16768d.putString(split[i9], split2[i9]);
            }
        }
        return this.f16768d;
    }
}
