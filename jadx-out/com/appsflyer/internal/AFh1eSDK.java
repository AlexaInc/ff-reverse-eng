package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFh1eSDK extends com.appsflyer.internal.AFh1jSDK {
    @Override // com.appsflyer.internal.AFh1jSDK
    public final boolean component3() {
        return true;
    }

    @Override // com.appsflyer.internal.AFh1jSDK
    public final com.appsflyer.internal.AFe1mSDK getCurrencyIso4217Code() {
        return this.component1 == 1 ? com.appsflyer.internal.AFe1mSDK.CONVERSION : com.appsflyer.internal.AFe1mSDK.LAUNCH;
    }
}
