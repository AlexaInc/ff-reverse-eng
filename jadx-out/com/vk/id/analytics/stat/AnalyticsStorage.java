package com.vk.id.analytics.stat;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class AnalyticsStorage {

    @org.jetbrains.annotations.NotNull
    public static final com.vk.id.analytics.stat.AnalyticsStorage.Companion Companion = new com.vk.id.analytics.stat.AnalyticsStorage.Companion(null);
    private final android.content.SharedPreferences prefs;

    @kotlin.Metadata
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public AnalyticsStorage(@org.jetbrains.annotations.NotNull android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        this.prefs = android.preference.PreferenceManager.getDefaultSharedPreferences(context);
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getExternalDeviceId() {
        java.lang.String string = this.prefs.getString("KEY_EXTERNAL_DEVICE_ID", null);
        if (string != null) {
            return string;
        }
        java.lang.String uuid = java.util.UUID.randomUUID().toString();
        setExternalDeviceId(uuid);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(uuid, "run(...)");
        return uuid;
    }

    @android.annotation.SuppressLint({"ApplySharedPref", "UseKtx"})
    public final void setExternalDeviceId(@org.jetbrains.annotations.NotNull java.lang.String value) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
        this.prefs.edit().putString("KEY_EXTERNAL_DEVICE_ID", value).commit();
    }
}
