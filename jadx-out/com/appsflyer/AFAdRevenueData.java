package com.appsflyer;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFAdRevenueData {

    @org.jetbrains.annotations.NotNull
    private final java.lang.String currencyIso4217Code;

    @org.jetbrains.annotations.NotNull
    private final com.appsflyer.MediationNetwork mediationNetwork;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String monetizationNetwork;
    private final double revenue;

    public AFAdRevenueData(@org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull com.appsflyer.MediationNetwork mediationNetwork, @org.jetbrains.annotations.NotNull java.lang.String str2, double d9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mediationNetwork, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "");
        this.monetizationNetwork = str;
        this.mediationNetwork = mediationNetwork;
        this.currencyIso4217Code = str2;
        this.revenue = d9;
    }

    private final boolean AFAdRevenueData() {
        try {
            java.util.Currency.getInstance(this.currencyIso4217Code);
            return true;
        } catch (java.lang.Throwable unused) {
            com.appsflyer.internal.AFh1ySDK.w$default(com.appsflyer.AFLogger.INSTANCE, com.appsflyer.internal.AFg1cSDK.AD_REVENUE, "Currency is not ISO 4217 currency code", false, 4, null);
            return false;
        }
    }

    public static /* synthetic */ com.appsflyer.AFAdRevenueData copy$default(com.appsflyer.AFAdRevenueData aFAdRevenueData, java.lang.String str, com.appsflyer.MediationNetwork mediationNetwork, java.lang.String str2, double d9, int i9, java.lang.Object obj) {
        if ((i9 & 1) != 0) {
            str = aFAdRevenueData.monetizationNetwork;
        }
        if ((i9 & 2) != 0) {
            mediationNetwork = aFAdRevenueData.mediationNetwork;
        }
        if ((i9 & 4) != 0) {
            str2 = aFAdRevenueData.currencyIso4217Code;
        }
        if ((i9 & 8) != 0) {
            d9 = aFAdRevenueData.revenue;
        }
        java.lang.String str3 = str2;
        return aFAdRevenueData.copy(str, mediationNetwork, str3, d9);
    }

    public final boolean areAllFieldsValid() {
        return !kotlin.text.StringsKt.b0(this.monetizationNetwork) && AFAdRevenueData();
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component1() {
        return this.monetizationNetwork;
    }

    @org.jetbrains.annotations.NotNull
    public final com.appsflyer.MediationNetwork component2() {
        return this.mediationNetwork;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component3() {
        return this.currencyIso4217Code;
    }

    public final double component4() {
        return this.revenue;
    }

    @org.jetbrains.annotations.NotNull
    public final com.appsflyer.AFAdRevenueData copy(@org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull com.appsflyer.MediationNetwork mediationNetwork, @org.jetbrains.annotations.NotNull java.lang.String str2, double d9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mediationNetwork, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "");
        return new com.appsflyer.AFAdRevenueData(str, mediationNetwork, str2, d9);
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.appsflyer.AFAdRevenueData)) {
            return false;
        }
        com.appsflyer.AFAdRevenueData aFAdRevenueData = (com.appsflyer.AFAdRevenueData) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.monetizationNetwork, aFAdRevenueData.monetizationNetwork) && this.mediationNetwork == aFAdRevenueData.mediationNetwork && kotlin.jvm.internal.Intrinsics.a(this.currencyIso4217Code, aFAdRevenueData.currencyIso4217Code) && java.lang.Double.compare(this.revenue, aFAdRevenueData.revenue) == 0;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getCurrencyIso4217Code() {
        return this.currencyIso4217Code;
    }

    @org.jetbrains.annotations.NotNull
    public final com.appsflyer.MediationNetwork getMediationNetwork() {
        return this.mediationNetwork;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getMonetizationNetwork() {
        return this.monetizationNetwork;
    }

    public final double getRevenue() {
        return this.revenue;
    }

    public final int hashCode() {
        return (((((this.monetizationNetwork.hashCode() * 31) + this.mediationNetwork.hashCode()) * 31) + this.currencyIso4217Code.hashCode()) * 31) + com.appsflyer.a.a(this.revenue);
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String toString() {
        return "AFAdRevenueData(monetizationNetwork=" + this.monetizationNetwork + ", mediationNetwork=" + this.mediationNetwork + ", currencyIso4217Code=" + this.currencyIso4217Code + ", revenue=" + this.revenue + ")";
    }
}
