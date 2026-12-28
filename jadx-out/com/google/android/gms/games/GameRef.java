package com.google.android.gms.games;

@android.annotation.SuppressLint({"ParcelCreator"})
/* loaded from: /home/user/ff_apk/classes.dex */
public final class GameRef extends T3.v implements com.google.android.gms.games.Game {
    @Override // com.google.android.gms.games.Game
    public final android.net.Uri D2() {
        return r("featured_image_uri");
    }

    @Override // com.google.android.gms.games.Game
    public final java.lang.String O() {
        return o("external_game_id");
    }

    @Override // com.google.android.gms.games.Game
    public final java.lang.String Q0() {
        return o("theme_color");
    }

    @Override // com.google.android.gms.games.Game
    public final boolean Z0() {
        return m("snapshots_enabled") > 0;
    }

    @Override // com.google.android.gms.games.Game
    public final boolean a() {
        return m("installed") > 0;
    }

    @Override // com.google.android.gms.games.Game
    public final boolean b() {
        return i("play_enabled_game");
    }

    @Override // com.google.android.gms.games.Game
    public final boolean c() {
        return i("muted");
    }

    @Override // com.google.android.gms.games.Game
    public final java.lang.String c0() {
        return o("primary_category");
    }

    @Override // com.google.android.gms.games.Game
    public final boolean d() {
        return m("turn_based_support") > 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.google.android.gms.games.Game
    public final boolean e() {
        return m("real_time_support") > 0;
    }

    @Override // y3.d
    public final boolean equals(java.lang.Object obj) {
        return com.google.android.gms.games.GameEntity.R2(this, obj);
    }

    @Override // com.google.android.gms.games.Game
    public final boolean f() {
        if (!p("profileless_recall_enabled_v3") || q("profileless_recall_enabled_v3")) {
            return false;
        }
        return i("profileless_recall_enabled_v3");
    }

    @Override // com.google.android.gms.games.Game
    public final java.lang.String getDescription() {
        return o("game_description");
    }

    @Override // com.google.android.gms.games.Game
    public java.lang.String getFeaturedImageUrl() {
        return o("featured_image_url");
    }

    @Override // com.google.android.gms.games.Game
    public java.lang.String getHiResImageUrl() {
        return o("game_hi_res_image_url");
    }

    @Override // com.google.android.gms.games.Game
    public java.lang.String getIconImageUrl() {
        return o("game_icon_image_url");
    }

    @Override // y3.d
    public final int hashCode() {
        return com.google.android.gms.games.GameEntity.M2(this);
    }

    @Override // com.google.android.gms.games.Game
    public final android.net.Uri j() {
        return r("game_icon_image_uri");
    }

    @Override // com.google.android.gms.games.Game
    public final java.lang.String k() {
        return o("display_name");
    }

    @Override // com.google.android.gms.games.Game
    public final int m1() {
        return m("achievement_total_count");
    }

    @Override // com.google.android.gms.games.Game
    public final java.lang.String n1() {
        return o("secondary_category");
    }

    @Override // com.google.android.gms.games.Game
    public final boolean n2() {
        return m("gamepad_support") > 0;
    }

    @Override // com.google.android.gms.games.Game
    public final android.net.Uri s() {
        return r("game_hi_res_image_uri");
    }

    @Override // com.google.android.gms.games.Game
    public final java.lang.String s0() {
        return o("developer_name");
    }

    public final java.lang.String toString() {
        return com.google.android.gms.games.GameEntity.O2(this);
    }

    @Override // com.google.android.gms.games.Game
    public final int u0() {
        return m("leaderboard_count");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        new com.google.android.gms.games.GameEntity(this).writeToParcel(parcel, i9);
    }

    @Override // com.google.android.gms.games.Game
    public final java.lang.String zza() {
        return o("package_name");
    }

    @Override // com.google.android.gms.games.Game
    public final boolean zzb() {
        return i("identity_sharing_confirmed");
    }
}
