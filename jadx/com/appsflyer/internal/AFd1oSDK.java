package com.appsflyer.internal;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFd1oSDK extends AFc1aSDK {

    @NotNull
    private final AFd1gSDK component4;
    private final boolean getMonetizationNetwork;

    @NotNull
    public AFc1pSDK getRevenue;

    public /* synthetic */ AFd1oSDK(AFc1pSDK aFc1pSDK, byte[] bArr, Map map, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(aFc1pSDK, bArr, (i6 & 4) != 0 ? null : map, (i6 & 8) != 0 ? 2000 : i5);
    }

    @Override // com.appsflyer.internal.AFc1aSDK
    @NotNull
    public final AFd1gSDK getCurrencyIso4217Code() {
        return this.component4;
    }

    @Override // com.appsflyer.internal.AFc1aSDK
    @NotNull
    public final String getMediationNetwork() {
        AFj1eSDK aFj1eSDK = new AFj1eSDK(this.getRevenue, null, 2, null);
        return aFj1eSDK.getRevenue(aFj1eSDK.getMonetizationNetwork.getCurrencyIso4217Code(AFj1eSDK.component3));
    }

    @Override // com.appsflyer.internal.AFc1aSDK
    public final boolean getMonetizationNetwork() {
        return this.getMonetizationNetwork;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AFd1oSDK(@NotNull AFc1pSDK aFc1pSDK, @NotNull byte[] bArr, Map<String, String> map, int i5) {
        super(bArr, map, i5);
        Intrinsics.checkNotNullParameter(aFc1pSDK, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        this.getRevenue = aFc1pSDK;
        this.component4 = AFd1gSDK.OCTET_STREAM;
    }

    @Override // com.appsflyer.internal.AFc1aSDK
    @NotNull
    public final String getCurrencyIso4217Code(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return "[RD]: " + str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AFd1oSDK(@NotNull AFc1pSDK aFc1pSDK, @NotNull byte[] bArr) {
        this(aFc1pSDK, bArr, null, 0, 12, null);
        Intrinsics.checkNotNullParameter(aFc1pSDK, "");
        Intrinsics.checkNotNullParameter(bArr, "");
    }
}
