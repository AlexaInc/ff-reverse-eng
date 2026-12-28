package com.vk.id.internal.analytics;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class CustomAuthAnalytics {

    @org.jetbrains.annotations.NotNull
    public static final com.vk.id.internal.analytics.CustomAuthAnalytics INSTANCE = new com.vk.id.internal.analytics.CustomAuthAnalytics();

    private CustomAuthAnalytics() {
    }

    public final void customAuthError$vkid_release(@org.jetbrains.annotations.NotNull com.vk.id.StatParams statParams) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(statParams, "statParams");
        com.vk.id.analytics.VKIDAnalytics.Trackers.trackEvent("sdk_auth_error", new com.vk.id.analytics.VKIDAnalytics.EventParam("error", "sdk_auth_error", null, 4, null), new com.vk.id.analytics.VKIDAnalytics.EventParam("sdk_type", "vkid", null, 4, null), new com.vk.id.analytics.VKIDAnalytics.EventParam("unique_session_id", statParams.getSessionId(), null, 4, null), new com.vk.id.analytics.VKIDAnalytics.EventParam("from_custom_auth", "true", null, 4, null));
    }

    @org.jetbrains.annotations.NotNull
    public final com.vk.id.StatParams customAuthStart$vkid_release(@org.jetbrains.annotations.NotNull com.vk.id.auth.VKIDAuthParams params) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(params, "params");
        java.lang.String uuid = java.util.UUID.randomUUID().toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        com.vk.id.analytics.VKIDAnalytics.Trackers.trackEvent("custom_auth_start", new com.vk.id.analytics.VKIDAnalytics.EventParam("sdk_type", "vkid", null, 4, null), new com.vk.id.analytics.VKIDAnalytics.EventParam("unique_session_id", uuid, null, 4, null), new com.vk.id.analytics.VKIDAnalytics.EventParam("oauth_service", com.vk.id.internal.analytics.CustomAuthAnalyticsKt.toAnalyticsParam(params.getOAuth$vkid_release()), null, 4, null));
        return new com.vk.id.StatParams("from_custom_auth", uuid);
    }
}
