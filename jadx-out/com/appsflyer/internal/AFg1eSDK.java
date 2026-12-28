package com.appsflyer.internal;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFg1eSDK extends com.appsflyer.internal.AFh1ySDK {

    @org.jetbrains.annotations.NotNull
    public static final com.appsflyer.internal.AFg1eSDK.AFa1zSDK AFa1zSDK = new com.appsflyer.internal.AFg1eSDK.AFa1zSDK(null);

    public /* synthetic */ class AFa1ySDK {
        public static final /* synthetic */ int[] AFAdRevenueData;

        static {
            int[] iArr = new int[com.appsflyer.AFLogger.LogLevel.values().length];
            try {
                iArr[com.appsflyer.AFLogger.LogLevel.DEBUG.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.appsflyer.AFLogger.LogLevel.INFO.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.appsflyer.AFLogger.LogLevel.WARNING.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[com.appsflyer.AFLogger.LogLevel.VERBOSE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                iArr[com.appsflyer.AFLogger.LogLevel.ERROR.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                iArr[com.appsflyer.AFLogger.LogLevel.NONE.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            AFAdRevenueData = iArr;
        }
    }

    @kotlin.Metadata
    public static final class AFa1zSDK {
        private AFa1zSDK() {
        }

        public /* synthetic */ AFa1zSDK(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static boolean getMediationNetwork(com.appsflyer.AFLogger.LogLevel logLevel) {
        return logLevel.getLevel() <= com.appsflyer.AppsFlyerProperties.getInstance().getLogLevel();
    }

    private final void getMonetizationNetwork(com.appsflyer.AFLogger.LogLevel logLevel, com.appsflyer.internal.AFg1cSDK aFg1cSDK, java.lang.String str, java.lang.Throwable th) {
        if (getMediationNetwork(logLevel)) {
            java.lang.String revenue = getRevenue(str, aFg1cSDK);
            int i9 = com.appsflyer.internal.AFg1eSDK.AFa1ySDK.AFAdRevenueData[logLevel.ordinal()];
            if (i9 == 1) {
                android.util.Log.d("AppsFlyer_6.17.3", revenue);
                return;
            }
            if (i9 == 2) {
                android.util.Log.i("AppsFlyer_6.17.3", revenue);
                return;
            }
            if (i9 == 3) {
                android.util.Log.w("AppsFlyer_6.17.3", revenue);
            } else if (i9 == 4) {
                android.util.Log.v("AppsFlyer_6.17.3", revenue);
            } else {
                if (i9 != 5) {
                    return;
                }
                android.util.Log.e("AppsFlyer_6.17.3", revenue, th);
            }
        }
    }

    @Override // com.appsflyer.internal.AFh1ySDK
    public final void d(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1cSDK aFg1cSDK, @org.jetbrains.annotations.NotNull java.lang.String str, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        getMonetizationNetwork(com.appsflyer.AFLogger.LogLevel.DEBUG, aFg1cSDK, str, null);
    }

    @Override // com.appsflyer.internal.AFh1ySDK
    public final void e(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1cSDK aFg1cSDK, @org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull java.lang.Throwable th, boolean z9, boolean z10, boolean z11, boolean z12) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(th, "");
        if (z10) {
            getMonetizationNetwork(com.appsflyer.AFLogger.LogLevel.ERROR, aFg1cSDK, str, th);
        } else if (z9) {
            getMonetizationNetwork(com.appsflyer.AFLogger.LogLevel.DEBUG, aFg1cSDK, str, null);
        }
    }

    @Override // com.appsflyer.internal.AFh1ySDK
    public final void force(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1cSDK aFg1cSDK, @org.jetbrains.annotations.NotNull java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        if (com.appsflyer.AppsFlyerProperties.getInstance().isLogsDisabledCompletely()) {
            return;
        }
        android.util.Log.d("AppsFlyer_6.17.3", withTag$SDK_prodRelease(str, aFg1cSDK));
    }

    @Override // com.appsflyer.internal.AFh1ySDK
    public final boolean getShouldExtendMsg() {
        return com.appsflyer.AFLogger.LogLevel.VERBOSE.getLevel() <= com.appsflyer.AppsFlyerProperties.getInstance().getLogLevel();
    }

    @Override // com.appsflyer.internal.AFh1ySDK
    public final void i(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1cSDK aFg1cSDK, @org.jetbrains.annotations.NotNull java.lang.String str, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        getMonetizationNetwork(com.appsflyer.AFLogger.LogLevel.INFO, aFg1cSDK, str, null);
    }

    @Override // com.appsflyer.internal.AFh1ySDK
    public final void v(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1cSDK aFg1cSDK, @org.jetbrains.annotations.NotNull java.lang.String str, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        getMonetizationNetwork(com.appsflyer.AFLogger.LogLevel.VERBOSE, aFg1cSDK, str, null);
    }

    @Override // com.appsflyer.internal.AFh1ySDK
    public final void w(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1cSDK aFg1cSDK, @org.jetbrains.annotations.NotNull java.lang.String str, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFg1cSDK, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        getMonetizationNetwork(com.appsflyer.AFLogger.LogLevel.WARNING, aFg1cSDK, str, null);
    }
}
