package com.vk.id.internal.analytics;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class CustomAuthAnalyticsKt {

    @kotlin.Metadata
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.vk.id.OAuth.values().length];
            try {
                iArr[com.vk.id.OAuth.VK.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.vk.id.OAuth.MAIL.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.vk.id.OAuth.OK.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @org.jetbrains.annotations.NotNull
    public static final java.lang.String toAnalyticsParam(com.vk.id.OAuth oAuth) {
        int i9 = oAuth == null ? -1 : com.vk.id.internal.analytics.CustomAuthAnalyticsKt.WhenMappings.$EnumSwitchMapping$0[oAuth.ordinal()];
        if (i9 == -1) {
            return "";
        }
        if (i9 == 1) {
            return "vk";
        }
        if (i9 == 2) {
            return "mail_ru";
        }
        if (i9 == 3) {
            return "ok_ru";
        }
        throw new s7.C3241n();
    }
}
