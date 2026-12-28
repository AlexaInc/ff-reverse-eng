package com.twitter.sdk.android.core.models;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class User implements java.io.Serializable, com.twitter.sdk.android.core.models.Identifiable {
    public static final long INVALID_ID = -1;
    private static final long serialVersionUID = 4663450696842173958L;

    @com.google.gson.annotations.SerializedName("contributors_enabled")
    public final boolean contributorsEnabled;

    @com.google.gson.annotations.SerializedName("created_at")
    public final java.lang.String createdAt;

    @com.google.gson.annotations.SerializedName("default_profile")
    public final boolean defaultProfile;

    @com.google.gson.annotations.SerializedName("default_profile_image")
    public final boolean defaultProfileImage;

    @com.google.gson.annotations.SerializedName("description")
    public final java.lang.String description;

    @com.google.gson.annotations.SerializedName("email")
    public final java.lang.String email;

    @com.google.gson.annotations.SerializedName("entities")
    public final com.twitter.sdk.android.core.models.UserEntities entities;

    @com.google.gson.annotations.SerializedName("favourites_count")
    public final int favouritesCount;

    @com.google.gson.annotations.SerializedName("follow_request_sent")
    public final boolean followRequestSent;

    @com.google.gson.annotations.SerializedName("followers_count")
    public final int followersCount;

    @com.google.gson.annotations.SerializedName("friends_count")
    public final int friendsCount;

    @com.google.gson.annotations.SerializedName("geo_enabled")
    public final boolean geoEnabled;

    @com.google.gson.annotations.SerializedName("id")
    public final long id;

    @com.google.gson.annotations.SerializedName("id_str")
    public final java.lang.String idStr;

    @com.google.gson.annotations.SerializedName("is_translator")
    public final boolean isTranslator;

    @com.google.gson.annotations.SerializedName("lang")
    public final java.lang.String lang;

    @com.google.gson.annotations.SerializedName("listed_count")
    public final int listedCount;

    @com.google.gson.annotations.SerializedName("location")
    public final java.lang.String location;

    @com.google.gson.annotations.SerializedName("name")
    public final java.lang.String name;

    @com.google.gson.annotations.SerializedName("profile_background_color")
    public final java.lang.String profileBackgroundColor;

    @com.google.gson.annotations.SerializedName("profile_background_image_url")
    public final java.lang.String profileBackgroundImageUrl;

    @com.google.gson.annotations.SerializedName("profile_background_image_url_https")
    public final java.lang.String profileBackgroundImageUrlHttps;

    @com.google.gson.annotations.SerializedName("profile_background_tile")
    public final boolean profileBackgroundTile;

    @com.google.gson.annotations.SerializedName("profile_banner_url")
    public final java.lang.String profileBannerUrl;

    @com.google.gson.annotations.SerializedName("profile_image_url")
    public final java.lang.String profileImageUrl;

    @com.google.gson.annotations.SerializedName("profile_image_url_https")
    public final java.lang.String profileImageUrlHttps;

    @com.google.gson.annotations.SerializedName("profile_link_color")
    public final java.lang.String profileLinkColor;

    @com.google.gson.annotations.SerializedName("profile_sidebar_border_color")
    public final java.lang.String profileSidebarBorderColor;

    @com.google.gson.annotations.SerializedName("profile_sidebar_fill_color")
    public final java.lang.String profileSidebarFillColor;

    @com.google.gson.annotations.SerializedName("profile_text_color")
    public final java.lang.String profileTextColor;

    @com.google.gson.annotations.SerializedName("profile_use_background_image")
    public final boolean profileUseBackgroundImage;

    @com.google.gson.annotations.SerializedName("protected")
    public final boolean protectedUser;

    @com.google.gson.annotations.SerializedName("screen_name")
    public final java.lang.String screenName;

    @com.google.gson.annotations.SerializedName("show_all_inline_media")
    public final boolean showAllInlineMedia;

    @com.google.gson.annotations.SerializedName("status")
    public final com.twitter.sdk.android.core.models.Tweet status;

    @com.google.gson.annotations.SerializedName("statuses_count")
    public final int statusesCount;

    @com.google.gson.annotations.SerializedName("time_zone")
    public final java.lang.String timeZone;

    @com.google.gson.annotations.SerializedName("url")
    public final java.lang.String url;

    @com.google.gson.annotations.SerializedName("utc_offset")
    public final int utcOffset;

    @com.google.gson.annotations.SerializedName("verified")
    public final boolean verified;

    @com.google.gson.annotations.SerializedName("withheld_in_countries")
    public final java.util.List<java.lang.String> withheldInCountries;

    @com.google.gson.annotations.SerializedName("withheld_scope")
    public final java.lang.String withheldScope;

    public User(boolean z9, java.lang.String str, boolean z10, boolean z11, java.lang.String str2, java.lang.String str3, com.twitter.sdk.android.core.models.UserEntities userEntities, int i9, boolean z12, int i10, int i11, boolean z13, long j9, java.lang.String str4, boolean z14, java.lang.String str5, int i12, java.lang.String str6, java.lang.String str7, java.lang.String str8, java.lang.String str9, java.lang.String str10, boolean z15, java.lang.String str11, java.lang.String str12, java.lang.String str13, java.lang.String str14, java.lang.String str15, java.lang.String str16, java.lang.String str17, boolean z16, boolean z17, java.lang.String str18, boolean z18, com.twitter.sdk.android.core.models.Tweet tweet, int i13, java.lang.String str19, java.lang.String str20, int i14, boolean z19, java.util.List<java.lang.String> list, java.lang.String str21) {
        this.contributorsEnabled = z9;
        this.createdAt = str;
        this.defaultProfile = z10;
        this.defaultProfileImage = z11;
        this.description = str2;
        this.email = str3;
        this.entities = userEntities;
        this.favouritesCount = i9;
        this.followRequestSent = z12;
        this.followersCount = i10;
        this.friendsCount = i11;
        this.geoEnabled = z13;
        this.id = j9;
        this.idStr = str4;
        this.isTranslator = z14;
        this.lang = str5;
        this.listedCount = i12;
        this.location = str6;
        this.name = str7;
        this.profileBackgroundColor = str8;
        this.profileBackgroundImageUrl = str9;
        this.profileBackgroundImageUrlHttps = str10;
        this.profileBackgroundTile = z15;
        this.profileBannerUrl = str11;
        this.profileImageUrl = str12;
        this.profileImageUrlHttps = str13;
        this.profileLinkColor = str14;
        this.profileSidebarBorderColor = str15;
        this.profileSidebarFillColor = str16;
        this.profileTextColor = str17;
        this.profileUseBackgroundImage = z16;
        this.protectedUser = z17;
        this.screenName = str18;
        this.showAllInlineMedia = z18;
        this.status = tweet;
        this.statusesCount = i13;
        this.timeZone = str19;
        this.url = str20;
        this.utcOffset = i14;
        this.verified = z19;
        this.withheldInCountries = list;
        this.withheldScope = str21;
    }

    @Override // com.twitter.sdk.android.core.models.Identifiable
    public long getId() {
        return this.id;
    }
}
