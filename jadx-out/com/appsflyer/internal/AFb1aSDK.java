package com.appsflyer.internal;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public interface AFb1aSDK {

    @org.jetbrains.annotations.NotNull
    public static final com.appsflyer.internal.AFb1aSDK.AFa1uSDK AFa1uSDK = com.appsflyer.internal.AFb1aSDK.AFa1uSDK.getCurrencyIso4217Code;

    public static final class AFa1uSDK {
        static final /* synthetic */ com.appsflyer.internal.AFb1aSDK.AFa1uSDK getCurrencyIso4217Code = new com.appsflyer.internal.AFb1aSDK.AFa1uSDK();
        private static long AFAdRevenueData = 500;

        private AFa1uSDK() {
        }

        public static long getRevenue() {
            return AFAdRevenueData;
        }
    }

    public interface AFa1ySDK {
        void getMediationNetwork();

        void getMonetizationNetwork(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFh1rSDK aFh1rSDK);
    }

    void getCurrencyIso4217Code(@org.jetbrains.annotations.NotNull android.content.Context context, @org.jetbrains.annotations.NotNull com.appsflyer.internal.AFb1aSDK.AFa1ySDK aFa1ySDK);

    boolean getCurrencyIso4217Code();

    void getMonetizationNetwork();
}
