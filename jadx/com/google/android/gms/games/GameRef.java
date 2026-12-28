package com.google.android.gms.games;

import T3.v;
import android.annotation.SuppressLint;
import android.net.Uri;
import android.os.Parcel;

@SuppressLint({"ParcelCreator"})
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class GameRef extends v implements Game {
    @Override // com.google.android.gms.games.Game
    public final Uri D2() {
        return r("featured_image_uri");
    }

    @Override // com.google.android.gms.games.Game
    public final String O() {
        return o("external_game_id");
    }

    @Override // com.google.android.gms.games.Game
    public final String Q0() {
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
    public final String c0() {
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
    public final boolean equals(Object obj) {
        return GameEntity.R2(this, obj);
    }

    @Override // com.google.android.gms.games.Game
    public final boolean f() {
        if (!p("profileless_recall_enabled_v3") || q("profileless_recall_enabled_v3")) {
            return false;
        }
        return i("profileless_recall_enabled_v3");
    }

    @Override // com.google.android.gms.games.Game
    public final String getDescription() {
        return o("game_description");
    }

    @Override // com.google.android.gms.games.Game
    public String getFeaturedImageUrl() {
        return o("featured_image_url");
    }

    @Override // com.google.android.gms.games.Game
    public String getHiResImageUrl() {
        return o("game_hi_res_image_url");
    }

    @Override // com.google.android.gms.games.Game
    public String getIconImageUrl() {
        return o("game_icon_image_url");
    }

    @Override // y3.d
    public final int hashCode() {
        return GameEntity.M2(this);
    }

    @Override // com.google.android.gms.games.Game
    public final Uri j() {
        return r("game_icon_image_uri");
    }

    @Override // com.google.android.gms.games.Game
    public final String k() {
        return o("display_name");
    }

    @Override // com.google.android.gms.games.Game
    public final int m1() {
        return m("achievement_total_count");
    }

    @Override // com.google.android.gms.games.Game
    public final String n1() {
        return o("secondary_category");
    }

    @Override // com.google.android.gms.games.Game
    public final boolean n2() {
        return m("gamepad_support") > 0;
    }

    @Override // com.google.android.gms.games.Game
    public final Uri s() {
        return r("game_hi_res_image_uri");
    }

    @Override // com.google.android.gms.games.Game
    public final String s0() {
        return o("developer_name");
    }

    public final String toString() {
        return GameEntity.O2(this);
    }

    @Override // com.google.android.gms.games.Game
    public final int u0() {
        return m("leaderboard_count");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        new GameEntity(this).writeToParcel(parcel, i5);
    }

    @Override // com.google.android.gms.games.Game
    public final String zza() {
        return o("package_name");
    }

    @Override // com.google.android.gms.games.Game
    public final boolean zzb() {
        return i("identity_sharing_confirmed");
    }
}
