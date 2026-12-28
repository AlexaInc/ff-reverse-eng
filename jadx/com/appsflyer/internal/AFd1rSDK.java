package com.appsflyer.internal;

import com.FF.voiceengine.FFVoiceConst;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFd1rSDK {
    public static final String AFAdRevenueData(String str, String str2) {
        MessageDigest messageDigest = MessageDigest.getInstance(str2);
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        byte[] digest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(digest, "");
        String str3 = "";
        for (byte b5 : digest) {
            String format = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b5)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "");
            str3 = str3 + format;
        }
        return str3;
    }

    public static final Pair<Integer, Integer> getCurrencyIso4217Code(@NotNull String str) {
        String a5;
        String a6;
        String a7;
        String a8;
        String a9;
        String a10;
        Intrinsics.checkNotNullParameter(str, "");
        MatchResult g5 = new Regex("(\\d+).(\\d+).(\\d+)-(\\d+).(\\d+).(\\d+)").g(str);
        if (g5 != null) {
            MatchGroup matchGroup = g5.b().get(1);
            Integer intOrNull = (matchGroup == null || (a10 = matchGroup.a()) == null) ? null : StringsKt.toIntOrNull(a10);
            MatchGroup matchGroup2 = g5.b().get(2);
            Integer intOrNull2 = (matchGroup2 == null || (a9 = matchGroup2.a()) == null) ? null : StringsKt.toIntOrNull(a9);
            MatchGroup matchGroup3 = g5.b().get(3);
            Integer intOrNull3 = (matchGroup3 == null || (a8 = matchGroup3.a()) == null) ? null : StringsKt.toIntOrNull(a8);
            MatchGroup matchGroup4 = g5.b().get(4);
            Integer intOrNull4 = (matchGroup4 == null || (a7 = matchGroup4.a()) == null) ? null : StringsKt.toIntOrNull(a7);
            MatchGroup matchGroup5 = g5.b().get(5);
            Integer intOrNull5 = (matchGroup5 == null || (a6 = matchGroup5.a()) == null) ? null : StringsKt.toIntOrNull(a6);
            MatchGroup matchGroup6 = g5.b().get(6);
            Integer intOrNull6 = (matchGroup6 == null || (a5 = matchGroup6.a()) == null) ? null : StringsKt.toIntOrNull(a5);
            if (getMonetizationNetwork(intOrNull, intOrNull2, intOrNull3, intOrNull4, intOrNull5, intOrNull6)) {
                Intrinsics.c(intOrNull);
                int intValue = intOrNull.intValue() * 1000000;
                Intrinsics.c(intOrNull2);
                int intValue2 = intValue + (intOrNull2.intValue() * FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF);
                Intrinsics.c(intOrNull3);
                Integer valueOf = Integer.valueOf(intValue2 + intOrNull3.intValue());
                Intrinsics.c(intOrNull4);
                int intValue3 = intOrNull4.intValue() * 1000000;
                Intrinsics.c(intOrNull5);
                int intValue4 = intValue3 + (intOrNull5.intValue() * FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF);
                Intrinsics.c(intOrNull6);
                return s7.u.a(valueOf, Integer.valueOf(intValue4 + intOrNull6.intValue()));
            }
        }
        return null;
    }

    public static final Pair<Integer, Integer> getMonetizationNetwork(@NotNull String str) {
        String a5;
        String a6;
        String a7;
        Intrinsics.checkNotNullParameter(str, "");
        MatchResult g5 = new Regex("^(\\d+).(\\+)$|^(\\d+).(\\d+).(\\+)$").g(str);
        if (g5 != null) {
            MatchGroup matchGroup = g5.b().get(1);
            Integer intOrNull = (matchGroup == null || (a7 = matchGroup.a()) == null) ? null : StringsKt.toIntOrNull(a7);
            MatchGroup matchGroup2 = g5.b().get(3);
            Integer intOrNull2 = (matchGroup2 == null || (a6 = matchGroup2.a()) == null) ? null : StringsKt.toIntOrNull(a6);
            MatchGroup matchGroup3 = g5.b().get(4);
            Integer intOrNull3 = (matchGroup3 == null || (a5 = matchGroup3.a()) == null) ? null : StringsKt.toIntOrNull(a5);
            if (intOrNull != null) {
                return s7.u.a(Integer.valueOf(intOrNull.intValue() * 1000000), Integer.valueOf(((intOrNull.intValue() + 1) * 1000000) - 1));
            }
            if (intOrNull2 != null && intOrNull3 != null) {
                return s7.u.a(Integer.valueOf((intOrNull2.intValue() * 1000000) + (intOrNull3.intValue() * FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF)), Integer.valueOf(((intOrNull2.intValue() * 1000000) + ((intOrNull3.intValue() + 1) * FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF)) - 1));
            }
        }
        return null;
    }

    @NotNull
    public static final String getRevenue(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return "[Exception Manager]: " + str;
    }

    private static boolean getMonetizationNetwork(@NotNull Object... objArr) {
        Intrinsics.checkNotNullParameter(objArr, "");
        return !kotlin.collections.j.w(objArr, (Object) null);
    }
}
