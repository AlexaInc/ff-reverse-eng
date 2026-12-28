package com.twitter.sdk.android.core.services;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface CollectionService {
    @N8.f("/1.1/collections/entries.json?tweet_mode=extended&include_cards=true&cards_platform=TwitterKit-13")
    L8.InterfaceC0500b<com.twitter.sdk.android.core.models.TwitterCollection> collection(@N8.t("id") java.lang.String str, @N8.t("count") java.lang.Integer num, @N8.t("max_position") java.lang.Long l9, @N8.t("min_position") java.lang.Long l10);
}
