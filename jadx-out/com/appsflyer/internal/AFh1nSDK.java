package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFh1nSDK extends com.appsflyer.internal.AFh1jSDK {
    public final java.util.Map<java.lang.String, java.lang.Object> copydefault;

    @androidx.annotation.NonNull
    public final com.appsflyer.AFAdRevenueData hashCode;

    public AFh1nSDK(@androidx.annotation.NonNull com.appsflyer.AFAdRevenueData aFAdRevenueData, java.util.Map<java.lang.String, java.lang.Object> map) {
        super("adrevenue_generic", null, java.lang.Boolean.TRUE);
        this.hashCode = aFAdRevenueData;
        this.copydefault = map;
    }

    @Override // com.appsflyer.internal.AFh1jSDK
    public final com.appsflyer.internal.AFe1mSDK getCurrencyIso4217Code() {
        return com.appsflyer.internal.AFe1mSDK.ADREVENUE;
    }
}
