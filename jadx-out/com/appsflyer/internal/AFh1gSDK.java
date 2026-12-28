package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFh1gSDK extends com.appsflyer.internal.AFh1jSDK {
    public final com.appsflyer.internal.AFe1mSDK toString;

    @java.lang.Deprecated
    public AFh1gSDK() {
        this.toString = null;
    }

    @Override // com.appsflyer.internal.AFh1jSDK
    public final com.appsflyer.internal.AFe1mSDK getCurrencyIso4217Code() {
        com.appsflyer.internal.AFe1mSDK aFe1mSDK = this.toString;
        return aFe1mSDK != null ? aFe1mSDK : com.appsflyer.internal.AFe1mSDK.CACHED_EVENT;
    }

    public AFh1gSDK(java.lang.String str, byte[] bArr, java.lang.String str2, com.appsflyer.internal.AFe1mSDK aFe1mSDK) {
        super(null, str, java.lang.Boolean.FALSE);
        this.getRevenue = str2;
        getMonetizationNetwork(bArr);
        this.toString = aFe1mSDK;
    }
}
