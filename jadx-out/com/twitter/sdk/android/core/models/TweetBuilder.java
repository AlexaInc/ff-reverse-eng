package com.twitter.sdk.android.core.models;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class TweetBuilder {
    private com.twitter.sdk.android.core.models.Card card;
    private com.twitter.sdk.android.core.models.Coordinates coordinates;
    private java.lang.String createdAt;
    private java.lang.Object currentUserRetweet;
    private java.util.List<java.lang.Integer> displayTextRange;
    private com.twitter.sdk.android.core.models.TweetEntities entities;
    private com.twitter.sdk.android.core.models.TweetEntities extendedEntities;
    private java.lang.Integer favoriteCount;
    private boolean favorited;
    private java.lang.String filterLevel;
    private long id = -1;
    private java.lang.String idStr;
    private java.lang.String inReplyToScreenName;
    private long inReplyToStatusId;
    private java.lang.String inReplyToStatusIdStr;
    private long inReplyToUserId;
    private java.lang.String inReplyToUserIdStr;
    private java.lang.String lang;
    private com.twitter.sdk.android.core.models.Place place;
    private boolean possiblySensitive;
    private com.twitter.sdk.android.core.models.Tweet quotedStatus;
    private long quotedStatusId;
    private java.lang.String quotedStatusIdStr;
    private int retweetCount;
    private boolean retweeted;
    private com.twitter.sdk.android.core.models.Tweet retweetedStatus;
    private java.lang.Object scopes;
    private java.lang.String source;
    private java.lang.String text;
    private boolean truncated;
    private com.twitter.sdk.android.core.models.User user;
    private boolean withheldCopyright;
    private java.util.List<java.lang.String> withheldInCountries;
    private java.lang.String withheldScope;

    public com.twitter.sdk.android.core.models.Tweet build() {
        return new com.twitter.sdk.android.core.models.Tweet(this.coordinates, this.createdAt, this.currentUserRetweet, this.entities, this.extendedEntities, this.favoriteCount.intValue(), this.favorited, this.filterLevel, this.id, this.idStr, this.inReplyToScreenName, this.inReplyToStatusId, this.inReplyToStatusIdStr, this.inReplyToUserId, this.inReplyToUserIdStr, this.lang, this.place, this.possiblySensitive, this.scopes, this.quotedStatusId, this.quotedStatusIdStr, this.quotedStatus, this.retweetCount, this.retweeted, this.retweetedStatus, this.source, this.text, this.displayTextRange, this.truncated, this.user, this.withheldCopyright, this.withheldInCountries, this.withheldScope, this.card);
    }

    public com.twitter.sdk.android.core.models.TweetBuilder copy(com.twitter.sdk.android.core.models.Tweet tweet) {
        this.coordinates = tweet.coordinates;
        this.createdAt = tweet.createdAt;
        this.currentUserRetweet = tweet.currentUserRetweet;
        this.entities = tweet.entities;
        this.extendedEntities = tweet.extendedEntities;
        this.favoriteCount = java.lang.Integer.valueOf(tweet.favoriteCount);
        this.favorited = tweet.favorited;
        this.filterLevel = tweet.filterLevel;
        this.id = tweet.id;
        this.idStr = tweet.idStr;
        this.inReplyToScreenName = tweet.inReplyToScreenName;
        this.inReplyToStatusId = tweet.inReplyToStatusId;
        java.lang.String str = tweet.inReplyToStatusIdStr;
        this.inReplyToStatusIdStr = str;
        this.inReplyToUserId = tweet.inReplyToUserId;
        this.inReplyToUserIdStr = str;
        this.lang = tweet.lang;
        this.place = tweet.place;
        this.possiblySensitive = tweet.possiblySensitive;
        this.scopes = tweet.scopes;
        this.quotedStatusId = tweet.quotedStatusId;
        this.quotedStatusIdStr = tweet.quotedStatusIdStr;
        this.quotedStatus = tweet.quotedStatus;
        this.retweetCount = tweet.retweetCount;
        this.retweeted = tweet.retweeted;
        this.retweetedStatus = tweet.retweetedStatus;
        this.source = tweet.source;
        this.text = tweet.text;
        this.displayTextRange = tweet.displayTextRange;
        this.truncated = tweet.truncated;
        this.user = tweet.user;
        this.withheldCopyright = tweet.withheldCopyright;
        this.withheldInCountries = tweet.withheldInCountries;
        this.withheldScope = tweet.withheldScope;
        this.card = tweet.card;
        return this;
    }

    public com.twitter.sdk.android.core.models.TweetBuilder setCard(com.twitter.sdk.android.core.models.Card card) {
        this.card = card;
        return this;
    }

    public com.twitter.sdk.android.core.models.TweetBuilder setCoordinates(com.twitter.sdk.android.core.models.Coordinates coordinates) {
        this.coordinates = coordinates;
        return this;
    }

    public com.twitter.sdk.android.core.models.TweetBuilder setCreatedAt(java.lang.String str) {
        this.createdAt = str;
        return this;
    }

    public com.twitter.sdk.android.core.models.TweetBuilder setCurrentUserRetweet(java.lang.Object obj) {
        this.currentUserRetweet = obj;
        return this;
    }

    public com.twitter.sdk.android.core.models.TweetBuilder setDisplayTextRange(java.util.List<java.lang.Integer> list) {
        this.displayTextRange = list;
        return this;
    }

    public com.twitter.sdk.android.core.models.TweetBuilder setEntities(com.twitter.sdk.android.core.models.TweetEntities tweetEntities) {
        this.entities = tweetEntities;
        return this;
    }

    public com.twitter.sdk.android.core.models.TweetBuilder setExtendedEntities(com.twitter.sdk.android.core.models.TweetEntities tweetEntities) {
        this.extendedEntities = tweetEntities;
        return this;
    }

    public com.twitter.sdk.android.core.models.TweetBuilder setFavoriteCount(java.lang.Integer num) {
        this.favoriteCount = num;
        return this;
    }

    public com.twitter.sdk.android.core.models.TweetBuilder setFavorited(boolean z9) {
        this.favorited = z9;
        return this;
    }

    public com.twitter.sdk.android.core.models.TweetBuilder setFilterLevel(java.lang.String str) {
        this.filterLevel = str;
        return this;
    }

    public com.twitter.sdk.android.core.models.TweetBuilder setId(long j9) {
        this.id = j9;
        return this;
    }

    public com.twitter.sdk.android.core.models.TweetBuilder setIdStr(java.lang.String str) {
        this.idStr = str;
        return this;
    }

    public com.twitter.sdk.android.core.models.TweetBuilder setInReplyToScreenName(java.lang.String str) {
        this.inReplyToScreenName = str;
        return this;
    }

    public com.twitter.sdk.android.core.models.TweetBuilder setInReplyToStatusId(long j9) {
        this.inReplyToStatusId = j9;
        return this;
    }

    public com.twitter.sdk.android.core.models.TweetBuilder setInReplyToStatusIdStr(java.lang.String str) {
        this.inReplyToStatusIdStr = str;
        return this;
    }

    public com.twitter.sdk.android.core.models.TweetBuilder setInReplyToUserId(long j9) {
        this.inReplyToUserId = j9;
        return this;
    }

    public com.twitter.sdk.android.core.models.TweetBuilder setInReplyToUserIdStr(java.lang.String str) {
        this.inReplyToUserIdStr = str;
        return this;
    }

    public com.twitter.sdk.android.core.models.TweetBuilder setLang(java.lang.String str) {
        this.lang = str;
        return this;
    }

    public com.twitter.sdk.android.core.models.TweetBuilder setPlace(com.twitter.sdk.android.core.models.Place place) {
        this.place = place;
        return this;
    }

    public com.twitter.sdk.android.core.models.TweetBuilder setPossiblySensitive(boolean z9) {
        this.possiblySensitive = z9;
        return this;
    }

    public com.twitter.sdk.android.core.models.TweetBuilder setQuotedStatus(com.twitter.sdk.android.core.models.Tweet tweet) {
        this.quotedStatus = tweet;
        return this;
    }

    public com.twitter.sdk.android.core.models.TweetBuilder setQuotedStatusId(long j9) {
        this.quotedStatusId = j9;
        return this;
    }

    public com.twitter.sdk.android.core.models.TweetBuilder setQuotedStatusIdStr(java.lang.String str) {
        this.quotedStatusIdStr = str;
        return this;
    }

    public com.twitter.sdk.android.core.models.TweetBuilder setRetweetCount(int i9) {
        this.retweetCount = i9;
        return this;
    }

    public com.twitter.sdk.android.core.models.TweetBuilder setRetweeted(boolean z9) {
        this.retweeted = z9;
        return this;
    }

    public com.twitter.sdk.android.core.models.TweetBuilder setRetweetedStatus(com.twitter.sdk.android.core.models.Tweet tweet) {
        this.retweetedStatus = tweet;
        return this;
    }

    public com.twitter.sdk.android.core.models.TweetBuilder setScopes(java.lang.Object obj) {
        this.scopes = obj;
        return this;
    }

    public com.twitter.sdk.android.core.models.TweetBuilder setSource(java.lang.String str) {
        this.source = str;
        return this;
    }

    public com.twitter.sdk.android.core.models.TweetBuilder setText(java.lang.String str) {
        this.text = str;
        return this;
    }

    public com.twitter.sdk.android.core.models.TweetBuilder setTruncated(boolean z9) {
        this.truncated = z9;
        return this;
    }

    public com.twitter.sdk.android.core.models.TweetBuilder setUser(com.twitter.sdk.android.core.models.User user) {
        this.user = user;
        return this;
    }

    public com.twitter.sdk.android.core.models.TweetBuilder setWithheldCopyright(boolean z9) {
        this.withheldCopyright = z9;
        return this;
    }

    public com.twitter.sdk.android.core.models.TweetBuilder setWithheldInCountries(java.util.List<java.lang.String> list) {
        this.withheldInCountries = list;
        return this;
    }

    public com.twitter.sdk.android.core.models.TweetBuilder setWithheldScope(java.lang.String str) {
        this.withheldScope = str;
        return this;
    }
}
