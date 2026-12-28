package com.appsflyer.internal;

import com.appsflyer.AppsFlyerLib;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFd1qSDK extends AFc1aSDK {

    @NotNull
    public static final AFa1vSDK AFa1vSDK = new AFa1vSDK(null);

    @NotNull
    public static String getMonetizationNetwork = "https://%smonitorsdk.%s/remote-debug/exception-manager";

    @NotNull
    private final AFd1gSDK getRevenue;

    @Metadata
    public static final class AFa1vSDK {
        private AFa1vSDK() {
        }

        public /* synthetic */ AFa1vSDK(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFd1qSDK(@NotNull byte[] bArr, Map<String, String> map, int i5) {
        super(bArr, map, i5);
        Intrinsics.checkNotNullParameter(bArr, "");
        this.getRevenue = AFd1gSDK.JSON;
    }

    @Override // com.appsflyer.internal.AFc1aSDK
    @NotNull
    public final AFd1gSDK getCurrencyIso4217Code() {
        return this.getRevenue;
    }

    @Override // com.appsflyer.internal.AFc1aSDK
    @NotNull
    public final String getMediationNetwork() {
        String format = String.format(getMonetizationNetwork, AppsFlyerLib.getInstance().getHostPrefix(), AFa1uSDK.getMonetizationNetwork().getHostName());
        Intrinsics.checkNotNullExpressionValue(format, "");
        return format;
    }

    @Override // com.appsflyer.internal.AFc1aSDK
    @NotNull
    public final String getCurrencyIso4217Code(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return AFd1rSDK.getRevenue(str);
    }
}
