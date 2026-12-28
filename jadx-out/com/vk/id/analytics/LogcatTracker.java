package com.vk.id.analytics;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class LogcatTracker implements com.vk.id.analytics.VKIDAnalytics.Tracker {

    @org.jetbrains.annotations.NotNull
    private final java.lang.String tag;

    public LogcatTracker(@org.jetbrains.annotations.NotNull java.lang.String tag) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tag, "tag");
        this.tag = tag;
    }

    @Override // com.vk.id.analytics.VKIDAnalytics.Tracker
    public void trackEvent(java.lang.String str, @org.jetbrains.annotations.NotNull java.lang.String name, @org.jetbrains.annotations.NotNull com.vk.id.analytics.VKIDAnalytics.EventParam... params) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(params, "params");
        int length = params.length;
        java.lang.String str2 = "{ ";
        boolean z9 = true;
        int i9 = 0;
        while (i9 < length) {
            com.vk.id.analytics.VKIDAnalytics.EventParam eventParam = params[i9];
            if (!z9) {
                str2 = str2 + ", ";
            }
            str2 = str2 + eventParam.getName();
            if (eventParam.getStrValue() != null) {
                str2 = (str2 + ": ") + eventParam.getStrValue();
            }
            if (eventParam.getIntValue() != null) {
                str2 = (str2 + ": ") + eventParam.getIntValue();
            }
            i9++;
            z9 = false;
        }
        java.lang.String str3 = str2 + " }";
        java.lang.String str4 = str == null ? "Anonymous: " : "Personalized: ";
        android.util.Log.d(this.tag, str4 + " " + name + " " + str3);
    }

    public /* synthetic */ LogcatTracker(java.lang.String str, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? "VKID Analytics" : str);
    }
}
