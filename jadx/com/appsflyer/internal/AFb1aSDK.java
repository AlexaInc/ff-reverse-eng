package com.appsflyer.internal;

import android.content.Context;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface AFb1aSDK {

    @NotNull
    public static final AFa1uSDK AFa1uSDK = AFa1uSDK.getCurrencyIso4217Code;

    public static final class AFa1uSDK {
        static final /* synthetic */ AFa1uSDK getCurrencyIso4217Code = new AFa1uSDK();
        private static long AFAdRevenueData = 500;

        private AFa1uSDK() {
        }

        public static long getRevenue() {
            return AFAdRevenueData;
        }
    }

    public interface AFa1ySDK {
        void getMediationNetwork();

        void getMonetizationNetwork(@NotNull AFh1rSDK aFh1rSDK);
    }

    void getCurrencyIso4217Code(@NotNull Context context, @NotNull AFa1ySDK aFa1ySDK);

    boolean getCurrencyIso4217Code();

    void getMonetizationNetwork();
}
