package com.twitter.sdk.android.core.services;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface FavoriteService {
    @N8.o("/1.1/favorites/create.json?tweet_mode=extended&include_cards=true&cards_platform=TwitterKit-13")
    @N8.e
    L8.InterfaceC0500b<com.twitter.sdk.android.core.models.Tweet> create(@N8.c("id") java.lang.Long l9, @N8.c("include_entities") java.lang.Boolean bool);

    @N8.o("/1.1/favorites/destroy.json?tweet_mode=extended&include_cards=true&cards_platform=TwitterKit-13")
    @N8.e
    L8.InterfaceC0500b<com.twitter.sdk.android.core.models.Tweet> destroy(@N8.c("id") java.lang.Long l9, @N8.c("include_entities") java.lang.Boolean bool);

    @N8.f("/1.1/favorites/list.json?tweet_mode=extended&include_cards=true&cards_platform=TwitterKit-13")
    L8.InterfaceC0500b<java.util.List<com.twitter.sdk.android.core.models.Tweet>> list(@N8.t("user_id") java.lang.Long l9, @N8.t("screen_name") java.lang.String str, @N8.t("count") java.lang.Integer num, @N8.t("since_id") java.lang.String str2, @N8.t("max_id") java.lang.String str3, @N8.t("include_entities") java.lang.Boolean bool);
}
