package com.twitter.sdk.android.core.models;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class Tweet implements com.twitter.sdk.android.core.models.Identifiable {
    public static final long INVALID_ID = -1;

    @com.google.gson.annotations.SerializedName("card")
    public final com.twitter.sdk.android.core.models.Card card;

    @com.google.gson.annotations.SerializedName("coordinates")
    public final com.twitter.sdk.android.core.models.Coordinates coordinates;

    @com.google.gson.annotations.SerializedName("created_at")
    public final java.lang.String createdAt;

    @com.google.gson.annotations.SerializedName("current_user_retweet")
    public final java.lang.Object currentUserRetweet;

    @com.google.gson.annotations.SerializedName("display_text_range")
    public final java.util.List<java.lang.Integer> displayTextRange;

    @com.google.gson.annotations.SerializedName("entities")
    public final com.twitter.sdk.android.core.models.TweetEntities entities;

    @com.google.gson.annotations.SerializedName("extended_entities")
    public final com.twitter.sdk.android.core.models.TweetEntities extendedEntities;

    @com.google.gson.annotations.SerializedName("favorite_count")
    public final int favoriteCount;

    @com.google.gson.annotations.SerializedName("favorited")
    public final boolean favorited;

    @com.google.gson.annotations.SerializedName("filter_level")
    public final java.lang.String filterLevel;

    @com.google.gson.annotations.SerializedName("id")
    public final long id;

    @com.google.gson.annotations.SerializedName("id_str")
    public final java.lang.String idStr;

    @com.google.gson.annotations.SerializedName("in_reply_to_screen_name")
    public final java.lang.String inReplyToScreenName;

    @com.google.gson.annotations.SerializedName("in_reply_to_status_id")
    public final long inReplyToStatusId;

    @com.google.gson.annotations.SerializedName("in_reply_to_status_id_str")
    public final java.lang.String inReplyToStatusIdStr;

    @com.google.gson.annotations.SerializedName("in_reply_to_user_id")
    public final long inReplyToUserId;

    @com.google.gson.annotations.SerializedName("in_reply_to_user_id_str")
    public final java.lang.String inReplyToUserIdStr;

    @com.google.gson.annotations.SerializedName("lang")
    public final java.lang.String lang;

    @com.google.gson.annotations.SerializedName("place")
    public final com.twitter.sdk.android.core.models.Place place;

    @com.google.gson.annotations.SerializedName("possibly_sensitive")
    public final boolean possiblySensitive;

    @com.google.gson.annotations.SerializedName("quoted_status")
    public final com.twitter.sdk.android.core.models.Tweet quotedStatus;

    @com.google.gson.annotations.SerializedName("quoted_status_id")
    public final long quotedStatusId;

    @com.google.gson.annotations.SerializedName("quoted_status_id_str")
    public final java.lang.String quotedStatusIdStr;

    @com.google.gson.annotations.SerializedName("retweet_count")
    public final int retweetCount;

    @com.google.gson.annotations.SerializedName("retweeted")
    public final boolean retweeted;

    @com.google.gson.annotations.SerializedName("retweeted_status")
    public final com.twitter.sdk.android.core.models.Tweet retweetedStatus;

    @com.google.gson.annotations.SerializedName("scopes")
    public final java.lang.Object scopes;

    @com.google.gson.annotations.SerializedName("source")
    public final java.lang.String source;

    @com.google.gson.annotations.SerializedName(alternate = {"full_text"}, value = "text")
    public final java.lang.String text;

    @com.google.gson.annotations.SerializedName("truncated")
    public final boolean truncated;

    @com.google.gson.annotations.SerializedName("user")
    public final com.twitter.sdk.android.core.models.User user;

    @com.google.gson.annotations.SerializedName("withheld_copyright")
    public final boolean withheldCopyright;

    @com.google.gson.annotations.SerializedName("withheld_in_countries")
    public final java.util.List<java.lang.String> withheldInCountries;

    @com.google.gson.annotations.SerializedName("withheld_scope")
    public final java.lang.String withheldScope;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private Tweet() {
        /*
            r39 = this;
            com.twitter.sdk.android.core.models.TweetEntities r4 = com.twitter.sdk.android.core.models.TweetEntities.EMPTY
            r37 = 0
            r38 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            java.lang.String r11 = "0"
            r12 = 0
            r13 = 0
            java.lang.String r15 = "0"
            r16 = 0
            java.lang.String r18 = "0"
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            java.lang.String r25 = "0"
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r5 = r4
            r0 = r39
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r11, r12, r13, r15, r16, r18, r19, r20, r21, r22, r23, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.twitter.sdk.android.core.models.Tweet.<init>():void");
    }

    public boolean equals(java.lang.Object obj) {
        return obj != null && (obj instanceof com.twitter.sdk.android.core.models.Tweet) && this.id == ((com.twitter.sdk.android.core.models.Tweet) obj).id;
    }

    @Override // com.twitter.sdk.android.core.models.Identifiable
    public long getId() {
        return this.id;
    }

    public int hashCode() {
        return (int) this.id;
    }

    public Tweet(com.twitter.sdk.android.core.models.Coordinates coordinates, java.lang.String str, java.lang.Object obj, com.twitter.sdk.android.core.models.TweetEntities tweetEntities, com.twitter.sdk.android.core.models.TweetEntities tweetEntities2, int i9, boolean z9, java.lang.String str2, long j9, java.lang.String str3, java.lang.String str4, long j10, java.lang.String str5, long j11, java.lang.String str6, java.lang.String str7, com.twitter.sdk.android.core.models.Place place, boolean z10, java.lang.Object obj2, long j12, java.lang.String str8, com.twitter.sdk.android.core.models.Tweet tweet, int i10, boolean z11, com.twitter.sdk.android.core.models.Tweet tweet2, java.lang.String str9, java.lang.String str10, java.util.List<java.lang.Integer> list, boolean z12, com.twitter.sdk.android.core.models.User user, boolean z13, java.util.List<java.lang.String> list2, java.lang.String str11, com.twitter.sdk.android.core.models.Card card) {
        this.coordinates = coordinates;
        this.createdAt = str;
        this.currentUserRetweet = obj;
        this.entities = tweetEntities == null ? com.twitter.sdk.android.core.models.TweetEntities.EMPTY : tweetEntities;
        this.extendedEntities = tweetEntities2 == null ? com.twitter.sdk.android.core.models.TweetEntities.EMPTY : tweetEntities2;
        this.favoriteCount = i9;
        this.favorited = z9;
        this.filterLevel = str2;
        this.id = j9;
        this.idStr = str3;
        this.inReplyToScreenName = str4;
        this.inReplyToStatusId = j10;
        this.inReplyToStatusIdStr = str5;
        this.inReplyToUserId = j11;
        this.inReplyToUserIdStr = str6;
        this.lang = str7;
        this.place = place;
        this.possiblySensitive = z10;
        this.scopes = obj2;
        this.quotedStatusId = j12;
        this.quotedStatusIdStr = str8;
        this.quotedStatus = tweet;
        this.retweetCount = i10;
        this.retweeted = z11;
        this.retweetedStatus = tweet2;
        this.source = str9;
        this.text = str10;
        this.displayTextRange = com.twitter.sdk.android.core.models.ModelUtils.getSafeList(list);
        this.truncated = z12;
        this.user = user;
        this.withheldCopyright = z13;
        this.withheldInCountries = com.twitter.sdk.android.core.models.ModelUtils.getSafeList(list2);
        this.withheldScope = str11;
        this.card = card;
    }
}
