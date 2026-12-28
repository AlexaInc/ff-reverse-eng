package com.appsflyer.internal;

import android.text.TextUtils;
import com.FF.voiceengine.FFVoiceConst;
import com.appsflyer.AppsFlyerLib;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFd1hSDK extends AFd1dSDK {

    @NotNull
    public static final AFa1tSDK AFa1tSDK = new AFa1tSDK(null);

    @Metadata
    public static final class AFa1tSDK {
        private AFa1tSDK() {
        }

        public static String AFAdRevenueData(@NotNull String str, @NotNull String str2, String str3, @NotNull String str4, @NotNull String str5) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str4, "");
            Intrinsics.checkNotNullParameter(str5, "");
            return AFj1bSDK.getRevenue(TextUtils.join("\u2063", new String[]{str5, str3, str + str2}), str4);
        }

        static String getMediationNetwork(String str, String str2, String str3) {
            return String.format(AFd1lSDK.getRevenue, AppsFlyerLib.getInstance().getHostPrefix(), AFa1uSDK.getMonetizationNetwork().getHostName()) + str + str3 + "?device_id=" + str2;
        }

        public /* synthetic */ AFa1tSDK(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* synthetic */ AFd1hSDK(String str, Map map, byte[] bArr, String str2, boolean z5, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, map, (i5 & 4) != 0 ? null : bArr, (i5 & 8) != 0 ? "GET" : str2, (i5 & 16) != 0 ? false : z5);
    }

    @NotNull
    public static final AFd1hSDK AFAdRevenueData(@NotNull String str, String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        String mediationNetwork = AFa1tSDK.getMediationNetwork(str, str2, str3);
        String valueOf = String.valueOf(System.currentTimeMillis());
        AFd1hSDK aFd1hSDK = new AFd1hSDK(mediationNetwork, kotlin.collections.F.l(new Pair[]{s7.u.a("Connection", "close"), s7.u.a("af_request_epoch_ms", valueOf), s7.u.a("af_sig", AFa1tSDK.AFAdRevenueData(str, str3, str2, str4, valueOf))}), null, null, false, 28, null);
        aFd1hSDK.component3 = FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER;
        return aFd1hSDK;
    }

    private AFd1hSDK(String str, Map<String, String> map, byte[] bArr, String str2, boolean z5) {
        super(str, bArr, str2, map, z5);
    }
}
