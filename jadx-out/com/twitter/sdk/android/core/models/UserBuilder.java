package com.twitter.sdk.android.core.models;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class UserBuilder {
    private boolean contributorsEnabled;
    private java.lang.String createdAt;
    private boolean defaultProfile;
    private boolean defaultProfileImage;
    private java.lang.String description;
    private java.lang.String email;
    private com.twitter.sdk.android.core.models.UserEntities entities;
    private int favouritesCount;
    private boolean followRequestSent;
    private int followersCount;
    private int friendsCount;
    private boolean geoEnabled;
    private long id = -1;
    private java.lang.String idStr;
    private boolean isTranslator;
    private java.lang.String lang;
    private int listedCount;
    private java.lang.String location;
    private java.lang.String name;
    private java.lang.String profileBackgroundColor;
    private java.lang.String profileBackgroundImageUrl;
    private java.lang.String profileBackgroundImageUrlHttps;
    private boolean profileBackgroundTile;
    private java.lang.String profileBannerUrl;
    private java.lang.String profileImageUrl;
    private java.lang.String profileImageUrlHttps;
    private java.lang.String profileLinkColor;
    private java.lang.String profileSidebarBorderColor;
    private java.lang.String profileSidebarFillColor;
    private java.lang.String profileTextColor;
    private boolean profileUseBackgroundImage;
    private boolean protectedUser;
    private java.lang.String screenName;
    private boolean showAllInlineMedia;
    private com.twitter.sdk.android.core.models.Tweet status;
    private int statusesCount;
    private java.lang.String timeZone;
    private java.lang.String url;
    private int utcOffset;
    private boolean verified;
    private java.util.List<java.lang.String> withheldInCountries;
    private java.lang.String withheldScope;

    public com.twitter.sdk.android.core.models.User build() {
        return new com.twitter.sdk.android.core.models.User(this.contributorsEnabled, this.createdAt, this.defaultProfile, this.defaultProfileImage, this.description, this.email, this.entities, this.favouritesCount, this.followRequestSent, this.followersCount, this.friendsCount, this.geoEnabled, this.id, this.idStr, this.isTranslator, this.lang, this.listedCount, this.location, this.name, this.profileBackgroundColor, this.profileBackgroundImageUrl, this.profileBackgroundImageUrlHttps, this.profileBackgroundTile, this.profileBannerUrl, this.profileImageUrl, this.profileImageUrlHttps, this.profileLinkColor, this.profileSidebarBorderColor, this.profileSidebarFillColor, this.profileTextColor, this.profileUseBackgroundImage, this.protectedUser, this.screenName, this.showAllInlineMedia, this.status, this.statusesCount, this.timeZone, this.url, this.utcOffset, this.verified, this.withheldInCountries, this.withheldScope);
    }

    public com.twitter.sdk.android.core.models.UserBuilder setContributorsEnabled(boolean z9) {
        this.contributorsEnabled = z9;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setCreatedAt(java.lang.String str) {
        this.createdAt = str;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setDefaultProfile(boolean z9) {
        this.defaultProfile = z9;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setDefaultProfileImage(boolean z9) {
        this.defaultProfileImage = z9;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setDescription(java.lang.String str) {
        this.description = str;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setEmail(java.lang.String str) {
        this.email = str;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setEntities(com.twitter.sdk.android.core.models.UserEntities userEntities) {
        this.entities = userEntities;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setFavouritesCount(int i9) {
        this.favouritesCount = i9;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setFollowRequestSent(boolean z9) {
        this.followRequestSent = z9;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setFollowersCount(int i9) {
        this.followersCount = i9;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setFriendsCount(int i9) {
        this.friendsCount = i9;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setGeoEnabled(boolean z9) {
        this.geoEnabled = z9;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setId(long j9) {
        this.id = j9;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setIdStr(java.lang.String str) {
        this.idStr = str;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setIsTranslator(boolean z9) {
        this.isTranslator = z9;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setLang(java.lang.String str) {
        this.lang = str;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setListedCount(int i9) {
        this.listedCount = i9;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setLocation(java.lang.String str) {
        this.location = str;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setName(java.lang.String str) {
        this.name = str;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setProfileBackgroundColor(java.lang.String str) {
        this.profileBackgroundColor = str;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setProfileBackgroundImageUrl(java.lang.String str) {
        this.profileBackgroundImageUrl = str;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setProfileBackgroundImageUrlHttps(java.lang.String str) {
        this.profileBackgroundImageUrlHttps = str;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setProfileBackgroundTile(boolean z9) {
        this.profileBackgroundTile = z9;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setProfileBannerUrl(java.lang.String str) {
        this.profileBannerUrl = str;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setProfileImageUrl(java.lang.String str) {
        this.profileImageUrl = str;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setProfileImageUrlHttps(java.lang.String str) {
        this.profileImageUrlHttps = str;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setProfileLinkColor(java.lang.String str) {
        this.profileLinkColor = str;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setProfileSidebarBorderColor(java.lang.String str) {
        this.profileSidebarBorderColor = str;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setProfileSidebarFillColor(java.lang.String str) {
        this.profileSidebarFillColor = str;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setProfileTextColor(java.lang.String str) {
        this.profileTextColor = str;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setProfileUseBackgroundImage(boolean z9) {
        this.profileUseBackgroundImage = z9;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setProtectedUser(boolean z9) {
        this.protectedUser = z9;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setScreenName(java.lang.String str) {
        this.screenName = str;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setShowAllInlineMedia(boolean z9) {
        this.showAllInlineMedia = z9;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setStatus(com.twitter.sdk.android.core.models.Tweet tweet) {
        this.status = tweet;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setStatusesCount(int i9) {
        this.statusesCount = i9;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setTimeZone(java.lang.String str) {
        this.timeZone = str;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setUrl(java.lang.String str) {
        this.url = str;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setUtcOffset(int i9) {
        this.utcOffset = i9;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setVerified(boolean z9) {
        this.verified = z9;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setWithheldInCountries(java.util.List<java.lang.String> list) {
        this.withheldInCountries = list;
        return this;
    }

    public com.twitter.sdk.android.core.models.UserBuilder setWithheldScope(java.lang.String str) {
        this.withheldScope = str;
        return this;
    }
}
