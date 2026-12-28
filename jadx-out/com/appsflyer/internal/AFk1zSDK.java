package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFk1zSDK {
    public static final java.lang.String AFAdRevenueData(java.lang.String str, java.lang.String str2) {
        java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance(str2);
        byte[] bytes = str.getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "");
        byte[] digest = messageDigest.digest(bytes);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(digest, "");
        java.lang.String str3 = "";
        for (byte b9 : digest) {
            java.lang.String format = java.lang.String.format("%02x", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Byte.valueOf(b9)}, 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "");
            str3 = str3 + format;
        }
        return str3;
    }

    public static final int getMediationNetwork(@org.jetbrains.annotations.NotNull java.lang.String str) {
        java.lang.String a9;
        java.lang.Integer intOrNull;
        java.lang.String a10;
        java.lang.Integer intOrNull2;
        java.lang.String a11;
        java.lang.Integer intOrNull3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        kotlin.text.MatchResult g9 = new kotlin.text.Regex("(\\d+).(\\d+).(\\d+).*").g(str);
        if (g9 == null) {
            return -1;
        }
        kotlin.text.MatchGroup matchGroup = g9.b().get(1);
        int i9 = 0;
        int intValue = ((matchGroup == null || (a11 = matchGroup.a()) == null || (intOrNull3 = kotlin.text.StringsKt.toIntOrNull(a11)) == null) ? 0 : intOrNull3.intValue()) * 1000000;
        kotlin.text.MatchGroup matchGroup2 = g9.b().get(2);
        int intValue2 = intValue + (((matchGroup2 == null || (a10 = matchGroup2.a()) == null || (intOrNull2 = kotlin.text.StringsKt.toIntOrNull(a10)) == null) ? 0 : intOrNull2.intValue()) * com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF);
        kotlin.text.MatchGroup matchGroup3 = g9.b().get(3);
        if (matchGroup3 != null && (a9 = matchGroup3.a()) != null && (intOrNull = kotlin.text.StringsKt.toIntOrNull(a9)) != null) {
            i9 = intOrNull.intValue();
        }
        return intValue2 + i9;
    }
}
