package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFd1rSDK {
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

    public static final kotlin.Pair<java.lang.Integer, java.lang.Integer> getCurrencyIso4217Code(@org.jetbrains.annotations.NotNull java.lang.String str) {
        java.lang.String a9;
        java.lang.String a10;
        java.lang.String a11;
        java.lang.String a12;
        java.lang.String a13;
        java.lang.String a14;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        kotlin.text.MatchResult g9 = new kotlin.text.Regex("(\\d+).(\\d+).(\\d+)-(\\d+).(\\d+).(\\d+)").g(str);
        if (g9 != null) {
            kotlin.text.MatchGroup matchGroup = g9.b().get(1);
            java.lang.Integer intOrNull = (matchGroup == null || (a14 = matchGroup.a()) == null) ? null : kotlin.text.StringsKt.toIntOrNull(a14);
            kotlin.text.MatchGroup matchGroup2 = g9.b().get(2);
            java.lang.Integer intOrNull2 = (matchGroup2 == null || (a13 = matchGroup2.a()) == null) ? null : kotlin.text.StringsKt.toIntOrNull(a13);
            kotlin.text.MatchGroup matchGroup3 = g9.b().get(3);
            java.lang.Integer intOrNull3 = (matchGroup3 == null || (a12 = matchGroup3.a()) == null) ? null : kotlin.text.StringsKt.toIntOrNull(a12);
            kotlin.text.MatchGroup matchGroup4 = g9.b().get(4);
            java.lang.Integer intOrNull4 = (matchGroup4 == null || (a11 = matchGroup4.a()) == null) ? null : kotlin.text.StringsKt.toIntOrNull(a11);
            kotlin.text.MatchGroup matchGroup5 = g9.b().get(5);
            java.lang.Integer intOrNull5 = (matchGroup5 == null || (a10 = matchGroup5.a()) == null) ? null : kotlin.text.StringsKt.toIntOrNull(a10);
            kotlin.text.MatchGroup matchGroup6 = g9.b().get(6);
            java.lang.Integer intOrNull6 = (matchGroup6 == null || (a9 = matchGroup6.a()) == null) ? null : kotlin.text.StringsKt.toIntOrNull(a9);
            if (getMonetizationNetwork(intOrNull, intOrNull2, intOrNull3, intOrNull4, intOrNull5, intOrNull6)) {
                kotlin.jvm.internal.Intrinsics.c(intOrNull);
                int intValue = intOrNull.intValue() * 1000000;
                kotlin.jvm.internal.Intrinsics.c(intOrNull2);
                int intValue2 = intValue + (intOrNull2.intValue() * com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF);
                kotlin.jvm.internal.Intrinsics.c(intOrNull3);
                java.lang.Integer valueOf = java.lang.Integer.valueOf(intValue2 + intOrNull3.intValue());
                kotlin.jvm.internal.Intrinsics.c(intOrNull4);
                int intValue3 = intOrNull4.intValue() * 1000000;
                kotlin.jvm.internal.Intrinsics.c(intOrNull5);
                int intValue4 = intValue3 + (intOrNull5.intValue() * com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF);
                kotlin.jvm.internal.Intrinsics.c(intOrNull6);
                return s7.AbstractC3248u.a(valueOf, java.lang.Integer.valueOf(intValue4 + intOrNull6.intValue()));
            }
        }
        return null;
    }

    public static final kotlin.Pair<java.lang.Integer, java.lang.Integer> getMonetizationNetwork(@org.jetbrains.annotations.NotNull java.lang.String str) {
        java.lang.String a9;
        java.lang.String a10;
        java.lang.String a11;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        kotlin.text.MatchResult g9 = new kotlin.text.Regex("^(\\d+).(\\+)$|^(\\d+).(\\d+).(\\+)$").g(str);
        if (g9 != null) {
            kotlin.text.MatchGroup matchGroup = g9.b().get(1);
            java.lang.Integer intOrNull = (matchGroup == null || (a11 = matchGroup.a()) == null) ? null : kotlin.text.StringsKt.toIntOrNull(a11);
            kotlin.text.MatchGroup matchGroup2 = g9.b().get(3);
            java.lang.Integer intOrNull2 = (matchGroup2 == null || (a10 = matchGroup2.a()) == null) ? null : kotlin.text.StringsKt.toIntOrNull(a10);
            kotlin.text.MatchGroup matchGroup3 = g9.b().get(4);
            java.lang.Integer intOrNull3 = (matchGroup3 == null || (a9 = matchGroup3.a()) == null) ? null : kotlin.text.StringsKt.toIntOrNull(a9);
            if (intOrNull != null) {
                return s7.AbstractC3248u.a(java.lang.Integer.valueOf(intOrNull.intValue() * 1000000), java.lang.Integer.valueOf(((intOrNull.intValue() + 1) * 1000000) - 1));
            }
            if (intOrNull2 != null && intOrNull3 != null) {
                return s7.AbstractC3248u.a(java.lang.Integer.valueOf((intOrNull2.intValue() * 1000000) + (intOrNull3.intValue() * com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF)), java.lang.Integer.valueOf(((intOrNull2.intValue() * 1000000) + ((intOrNull3.intValue() + 1) * com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF)) - 1));
            }
        }
        return null;
    }

    @org.jetbrains.annotations.NotNull
    public static final java.lang.String getRevenue(@org.jetbrains.annotations.NotNull java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        return "[Exception Manager]: " + str;
    }

    private static boolean getMonetizationNetwork(@org.jetbrains.annotations.NotNull java.lang.Object... objArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(objArr, "");
        return !kotlin.collections.AbstractC2701j.w(objArr, null);
    }
}
