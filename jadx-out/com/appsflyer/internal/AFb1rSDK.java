package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFb1rSDK {
    public final java.util.Map<java.lang.String, java.lang.Object> getRevenue = new java.util.HashMap();
    public java.util.Map<java.lang.String, java.lang.Object> getCurrencyIso4217Code = new java.util.HashMap();

    public final void getMonetizationNetwork(java.util.Map<java.lang.String, java.lang.Object> map) {
        if (!this.getRevenue.isEmpty()) {
            map.put("partner_data", this.getRevenue);
        }
        if (this.getCurrencyIso4217Code.isEmpty()) {
            return;
        }
        com.appsflyer.internal.AFa1uSDK.getMonetizationNetwork(map).put("partner_data", this.getCurrencyIso4217Code);
        this.getCurrencyIso4217Code = new java.util.HashMap();
    }
}
