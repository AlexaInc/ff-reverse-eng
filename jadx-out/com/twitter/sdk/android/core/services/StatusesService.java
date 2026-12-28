package com.twitter.sdk.android.core.services;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface StatusesService {
    @N8.o("/1.1/statuses/destroy/{id}.json?tweet_mode=extended&include_cards=true&cards_platform=TwitterKit-13")
    @N8.e
    L8.InterfaceC0500b<com.twitter.sdk.android.core.models.Tweet> destroy(@N8.s("id") java.lang.Long l9, @N8.c("trim_user") java.lang.Boolean bool);

    @N8.f("/1.1/statuses/home_timeline.json?tweet_mode=extended&include_cards=true&cards_platform=TwitterKit-13")
    L8.InterfaceC0500b<java.util.List<com.twitter.sdk.android.core.models.Tweet>> homeTimeline(@N8.t("count") java.lang.Integer num, @N8.t("since_id") java.lang.Long l9, @N8.t("max_id") java.lang.Long l10, @N8.t("trim_user") java.lang.Boolean bool, @N8.t("exclude_replies") java.lang.Boolean bool2, @N8.t("contributor_details") java.lang.Boolean bool3, @N8.t("include_entities") java.lang.Boolean bool4);

    @N8.f("/1.1/statuses/lookup.json?tweet_mode=extended&include_cards=true&cards_platform=TwitterKit-13")
    L8.InterfaceC0500b<java.util.List<com.twitter.sdk.android.core.models.Tweet>> lookup(@N8.t("id") java.lang.String str, @N8.t("include_entities") java.lang.Boolean bool, @N8.t("trim_user") java.lang.Boolean bool2, @N8.t("map") java.lang.Boolean bool3);

    @N8.f("/1.1/statuses/mentions_timeline.json?tweet_mode=extended&include_cards=true&cards_platform=TwitterKit-13")
    L8.InterfaceC0500b<java.util.List<com.twitter.sdk.android.core.models.Tweet>> mentionsTimeline(@N8.t("count") java.lang.Integer num, @N8.t("since_id") java.lang.Long l9, @N8.t("max_id") java.lang.Long l10, @N8.t("trim_user") java.lang.Boolean bool, @N8.t("contributor_details") java.lang.Boolean bool2, @N8.t("include_entities") java.lang.Boolean bool3);

    @N8.o("/2/tweets")
    L8.InterfaceC0500b<com.twitter.sdk.android.core.models.PostTweetResponse> postTweet(@N8.a com.twitter.sdk.android.core.models.TweetContent tweetContent);

    @N8.o("/1.1/statuses/retweet/{id}.json?tweet_mode=extended&include_cards=true&cards_platform=TwitterKit-13")
    @N8.e
    L8.InterfaceC0500b<com.twitter.sdk.android.core.models.Tweet> retweet(@N8.s("id") java.lang.Long l9, @N8.c("trim_user") java.lang.Boolean bool);

    @N8.f("/1.1/statuses/retweets_of_me.json?tweet_mode=extended&include_cards=true&cards_platform=TwitterKit-13")
    L8.InterfaceC0500b<java.util.List<com.twitter.sdk.android.core.models.Tweet>> retweetsOfMe(@N8.t("count") java.lang.Integer num, @N8.t("since_id") java.lang.Long l9, @N8.t("max_id") java.lang.Long l10, @N8.t("trim_user") java.lang.Boolean bool, @N8.t("include_entities") java.lang.Boolean bool2, @N8.t("include_user_entities") java.lang.Boolean bool3);

    @N8.f("/1.1/statuses/show.json?tweet_mode=extended&include_cards=true&cards_platform=TwitterKit-13")
    L8.InterfaceC0500b<com.twitter.sdk.android.core.models.Tweet> show(@N8.t("id") java.lang.Long l9, @N8.t("trim_user") java.lang.Boolean bool, @N8.t("include_my_retweet") java.lang.Boolean bool2, @N8.t("include_entities") java.lang.Boolean bool3);

    @N8.o("/1.1/statuses/unretweet/{id}.json?tweet_mode=extended&include_cards=true&cards_platform=TwitterKit-13")
    @N8.e
    L8.InterfaceC0500b<com.twitter.sdk.android.core.models.Tweet> unretweet(@N8.s("id") java.lang.Long l9, @N8.c("trim_user") java.lang.Boolean bool);

    @N8.o("/1.1/statuses/update.json?tweet_mode=extended&include_cards=true&cards_platform=TwitterKit-13")
    @N8.e
    L8.InterfaceC0500b<com.twitter.sdk.android.core.models.Tweet> update(@N8.c("status") java.lang.String str, @N8.c("in_reply_to_status_id") java.lang.Long l9, @N8.c("possibly_sensitive") java.lang.Boolean bool, @N8.c("lat") java.lang.Double d9, @N8.c("long") java.lang.Double d10, @N8.c("place_id") java.lang.String str2, @N8.c("display_coordinates") java.lang.Boolean bool2, @N8.c("trim_user") java.lang.Boolean bool3, @N8.c("media_ids") java.lang.String str3);

    @N8.f("/1.1/statuses/user_timeline.json?tweet_mode=extended&include_cards=true&cards_platform=TwitterKit-13")
    L8.InterfaceC0500b<java.util.List<com.twitter.sdk.android.core.models.Tweet>> userTimeline(@N8.t("user_id") java.lang.Long l9, @N8.t("screen_name") java.lang.String str, @N8.t("count") java.lang.Integer num, @N8.t("since_id") java.lang.Long l10, @N8.t("max_id") java.lang.Long l11, @N8.t("trim_user") java.lang.Boolean bool, @N8.t("exclude_replies") java.lang.Boolean bool2, @N8.t("contributor_details") java.lang.Boolean bool3, @N8.t("include_rts") java.lang.Boolean bool4);
}
