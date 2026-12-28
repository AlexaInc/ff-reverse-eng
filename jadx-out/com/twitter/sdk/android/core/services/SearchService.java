package com.twitter.sdk.android.core.services;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface SearchService {
    @N8.f("/1.1/search/tweets.json?tweet_mode=extended&include_cards=true&cards_platform=TwitterKit-13")
    L8.InterfaceC0500b<com.twitter.sdk.android.core.models.Search> tweets(@N8.t("q") java.lang.String str, @N8.t(encoded = true, value = "geocode") E6.a aVar, @N8.t("lang") java.lang.String str2, @N8.t("locale") java.lang.String str3, @N8.t("result_type") java.lang.String str4, @N8.t("count") java.lang.Integer num, @N8.t("until") java.lang.String str5, @N8.t("since_id") java.lang.Long l9, @N8.t("max_id") java.lang.Long l10, @N8.t("include_entities") java.lang.Boolean bool);
}
