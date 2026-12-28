package com.appsflyer.internal;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFa1gSDK {

    @org.jetbrains.annotations.NotNull
    public static final com.appsflyer.internal.AFa1gSDK.AFa1vSDK AFa1vSDK = new com.appsflyer.internal.AFa1gSDK.AFa1vSDK(null);

    @org.jetbrains.annotations.NotNull
    final java.util.Map<java.lang.String, java.lang.Object> AFAdRevenueData;
    final com.appsflyer.internal.AFa1hSDK getMediationNetwork;

    @kotlin.Metadata
    public static final class AFa1vSDK {
        private AFa1vSDK() {
        }

        @org.jetbrains.annotations.NotNull
        public static com.appsflyer.internal.AFa1gSDK AFAdRevenueData(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFa1hSDK aFa1hSDK) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFa1hSDK, "");
            return new com.appsflyer.internal.AFa1gSDK(new java.util.LinkedHashMap(), aFa1hSDK, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        public static com.appsflyer.internal.AFa1gSDK getMediationNetwork(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFh1jSDK aFh1jSDK) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFh1jSDK, "");
            java.util.Map<java.lang.String, java.lang.Object> map = aFh1jSDK.getCurrencyIso4217Code;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(map, "");
            return new com.appsflyer.internal.AFa1gSDK(map, null, 2, 0 == true ? 1 : 0);
        }

        public /* synthetic */ AFa1vSDK(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private AFa1gSDK(java.util.Map<java.lang.String, java.lang.Object> map, com.appsflyer.internal.AFa1hSDK aFa1hSDK) {
        this.AFAdRevenueData = map;
        this.getMediationNetwork = aFa1hSDK;
    }

    @org.jetbrains.annotations.NotNull
    public static final com.appsflyer.internal.AFa1gSDK AFAdRevenueData(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFh1jSDK aFh1jSDK) {
        return com.appsflyer.internal.AFa1gSDK.AFa1vSDK.getMediationNetwork(aFh1jSDK);
    }

    @org.jetbrains.annotations.NotNull
    public static final com.appsflyer.internal.AFa1gSDK getMonetizationNetwork(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFa1hSDK aFa1hSDK) {
        return com.appsflyer.internal.AFa1gSDK.AFa1vSDK.AFAdRevenueData(aFa1hSDK);
    }

    public final void getCurrencyIso4217Code(@org.jetbrains.annotations.NotNull java.lang.String str, java.lang.Object obj) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        this.AFAdRevenueData.put(str, obj);
        com.appsflyer.internal.AFa1hSDK aFa1hSDK = this.getMediationNetwork;
        if (aFa1hSDK != null) {
            aFa1hSDK.getMonetizationNetwork(this.AFAdRevenueData);
        }
    }

    public final boolean getCurrencyIso4217Code(@org.jetbrains.annotations.NotNull java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        return this.AFAdRevenueData.containsKey(str);
    }

    /* synthetic */ AFa1gSDK(java.util.Map map, com.appsflyer.internal.AFa1hSDK aFa1hSDK, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(map, (i9 & 2) != 0 ? null : aFa1hSDK);
    }

    public /* synthetic */ AFa1gSDK(java.util.Map map, com.appsflyer.internal.AFa1hSDK aFa1hSDK, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(map, aFa1hSDK);
    }
}
