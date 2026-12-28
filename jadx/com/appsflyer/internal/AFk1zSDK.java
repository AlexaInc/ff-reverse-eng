package com.appsflyer.internal;

import com.FF.voiceengine.FFVoiceConst;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFk1zSDK {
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

    public static final int getMediationNetwork(@NotNull String str) {
        String a5;
        Integer intOrNull;
        String a6;
        Integer intOrNull2;
        String a7;
        Integer intOrNull3;
        Intrinsics.checkNotNullParameter(str, "");
        MatchResult g5 = new Regex("(\\d+).(\\d+).(\\d+).*").g(str);
        if (g5 == null) {
            return -1;
        }
        MatchGroup matchGroup = g5.b().get(1);
        int i5 = 0;
        int intValue = ((matchGroup == null || (a7 = matchGroup.a()) == null || (intOrNull3 = StringsKt.toIntOrNull(a7)) == null) ? 0 : intOrNull3.intValue()) * 1000000;
        MatchGroup matchGroup2 = g5.b().get(2);
        int intValue2 = intValue + (((matchGroup2 == null || (a6 = matchGroup2.a()) == null || (intOrNull2 = StringsKt.toIntOrNull(a6)) == null) ? 0 : intOrNull2.intValue()) * FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF);
        MatchGroup matchGroup3 = g5.b().get(3);
        if (matchGroup3 != null && (a5 = matchGroup3.a()) != null && (intOrNull = StringsKt.toIntOrNull(a5)) != null) {
            i5 = intOrNull.intValue();
        }
        return intValue2 + i5;
    }
}
