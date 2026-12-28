package com.appsflyer.internal;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFd1qSDK extends com.appsflyer.internal.AFc1aSDK {

    @org.jetbrains.annotations.NotNull
    public static final com.appsflyer.internal.AFd1qSDK.AFa1vSDK AFa1vSDK = new com.appsflyer.internal.AFd1qSDK.AFa1vSDK(null);

    @org.jetbrains.annotations.NotNull
    public static java.lang.String getMonetizationNetwork = "https://%smonitorsdk.%s/remote-debug/exception-manager";

    @org.jetbrains.annotations.NotNull
    private final com.appsflyer.internal.AFd1gSDK getRevenue;

    @kotlin.Metadata
    public static final class AFa1vSDK {
        private AFa1vSDK() {
        }

        public /* synthetic */ AFa1vSDK(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFd1qSDK(@org.jetbrains.annotations.NotNull byte[] bArr, java.util.Map<java.lang.String, java.lang.String> map, int i9) {
        super(bArr, map, i9);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "");
        this.getRevenue = com.appsflyer.internal.AFd1gSDK.JSON;
    }

    @Override // com.appsflyer.internal.AFc1aSDK
    @org.jetbrains.annotations.NotNull
    public final com.appsflyer.internal.AFd1gSDK getCurrencyIso4217Code() {
        return this.getRevenue;
    }

    @Override // com.appsflyer.internal.AFc1aSDK
    @org.jetbrains.annotations.NotNull
    public final java.lang.String getMediationNetwork() {
        java.lang.String format = java.lang.String.format(getMonetizationNetwork, com.appsflyer.AppsFlyerLib.getInstance().getHostPrefix(), com.appsflyer.internal.AFa1uSDK.getMonetizationNetwork().getHostName());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "");
        return format;
    }

    @Override // com.appsflyer.internal.AFc1aSDK
    @org.jetbrains.annotations.NotNull
    public final java.lang.String getCurrencyIso4217Code(@org.jetbrains.annotations.NotNull java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        return com.appsflyer.internal.AFd1rSDK.getRevenue(str);
    }
}
