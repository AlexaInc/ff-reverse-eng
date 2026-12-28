package com.google.android.gms.games.achievement;

import android.net.Uri;
import android.os.Parcel;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.games.Player;
import com.google.android.gms.games.PlayerRef;
import y3.d;
import z3.AbstractC2537b;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AchievementRef extends d implements Achievement {
    AchievementRef(DataHolder dataHolder, int i5) {
        super(dataHolder, i5);
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public final long E0() {
        return (!p("instance_xp_value") || q("instance_xp_value")) ? n("definition_xp_value") : n("instance_xp_value");
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public final String G() {
        AbstractC2537b.d(m("type") == 1);
        return o("formatted_total_steps");
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public final long P1() {
        return n("last_updated_timestamp");
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public final String X() {
        AbstractC2537b.d(m("type") == 1);
        return o("formatted_current_steps");
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public final String a() {
        return o("external_game_id");
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public final String c1() {
        return o("external_achievement_id");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public final int e2() {
        AbstractC2537b.d(m("type") == 1);
        return m("total_steps");
    }

    @Override // y3.d
    public final boolean equals(Object obj) {
        return AchievementEntity.K2(this, obj);
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public final String getDescription() {
        return o("description");
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public final String getName() {
        return o("name");
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public String getRevealedImageUrl() {
        return o("revealed_icon_image_url");
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public final int getState() {
        return m("state");
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public final int getType() {
        return m("type");
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public String getUnlockedImageUrl() {
        return o("unlocked_icon_image_url");
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public final Uri h1() {
        return r("revealed_icon_image_uri");
    }

    @Override // y3.d
    public final int hashCode() {
        return AchievementEntity.I2(this);
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public final int r1() {
        AbstractC2537b.d(m("type") == 1);
        return m("current_steps");
    }

    public final String toString() {
        return AchievementEntity.J2(this);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        new AchievementEntity(this).writeToParcel(parcel, i5);
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public final Uri x() {
        return r("unlocked_icon_image_uri");
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public final float zza() {
        if (!p("rarity_percent") || q("rarity_percent")) {
            return -1.0f;
        }
        return l("rarity_percent");
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public final Player zzb() {
        if (q("external_player_id")) {
            return null;
        }
        return new PlayerRef(this.f24070a, this.f24071b, null);
    }
}
