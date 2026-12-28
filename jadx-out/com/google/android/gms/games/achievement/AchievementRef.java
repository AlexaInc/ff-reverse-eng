package com.google.android.gms.games.achievement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AchievementRef extends y3.d implements com.google.android.gms.games.achievement.Achievement {
    AchievementRef(com.google.android.gms.common.data.DataHolder dataHolder, int i9) {
        super(dataHolder, i9);
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public final long E0() {
        return (!p("instance_xp_value") || q("instance_xp_value")) ? n("definition_xp_value") : n("instance_xp_value");
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public final java.lang.String G() {
        z3.AbstractC3510b.d(m("type") == 1);
        return o("formatted_total_steps");
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public final long P1() {
        return n("last_updated_timestamp");
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public final java.lang.String X() {
        z3.AbstractC3510b.d(m("type") == 1);
        return o("formatted_current_steps");
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public final java.lang.String a() {
        return o("external_game_id");
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public final java.lang.String c1() {
        return o("external_achievement_id");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public final int e2() {
        z3.AbstractC3510b.d(m("type") == 1);
        return m("total_steps");
    }

    @Override // y3.d
    public final boolean equals(java.lang.Object obj) {
        return com.google.android.gms.games.achievement.AchievementEntity.K2(this, obj);
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public final java.lang.String getDescription() {
        return o("description");
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public final java.lang.String getName() {
        return o("name");
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public java.lang.String getRevealedImageUrl() {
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
    public java.lang.String getUnlockedImageUrl() {
        return o("unlocked_icon_image_url");
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public final android.net.Uri h1() {
        return r("revealed_icon_image_uri");
    }

    @Override // y3.d
    public final int hashCode() {
        return com.google.android.gms.games.achievement.AchievementEntity.I2(this);
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public final int r1() {
        z3.AbstractC3510b.d(m("type") == 1);
        return m("current_steps");
    }

    public final java.lang.String toString() {
        return com.google.android.gms.games.achievement.AchievementEntity.J2(this);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        new com.google.android.gms.games.achievement.AchievementEntity(this).writeToParcel(parcel, i9);
    }

    @Override // com.google.android.gms.games.achievement.Achievement
    public final android.net.Uri x() {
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
    public final com.google.android.gms.games.Player zzb() {
        if (q("external_player_id")) {
            return null;
        }
        return new com.google.android.gms.games.PlayerRef(this.f32867a, this.f32868b, null);
    }
}
