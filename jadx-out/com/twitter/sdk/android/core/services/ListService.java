package com.twitter.sdk.android.core.services;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface ListService {
    @N8.f("/1.1/lists/statuses.json?tweet_mode=extended&include_cards=true&cards_platform=TwitterKit-13")
    L8.InterfaceC0500b<java.util.List<com.twitter.sdk.android.core.models.Tweet>> statuses(@N8.t("list_id") java.lang.Long l9, @N8.t("slug") java.lang.String str, @N8.t("owner_screen_name") java.lang.String str2, @N8.t("owner_id") java.lang.Long l10, @N8.t("since_id") java.lang.Long l11, @N8.t("max_id") java.lang.Long l12, @N8.t("count") java.lang.Integer num, @N8.t("include_entities") java.lang.Boolean bool, @N8.t("include_rts") java.lang.Boolean bool2);
}
