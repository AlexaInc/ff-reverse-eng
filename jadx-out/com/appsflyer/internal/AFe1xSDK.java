package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public class AFe1xSDK<Body> implements com.appsflyer.internal.components.network.http.ResponseNetwork<Body> {

    @androidx.annotation.NonNull
    public final com.appsflyer.internal.AFd1aSDK AFAdRevenueData;

    @androidx.annotation.NonNull
    final java.util.Map<java.lang.String, java.util.List<java.lang.String>> getCurrencyIso4217Code;
    final int getMediationNetwork;
    final boolean getMonetizationNetwork;

    @androidx.annotation.NonNull
    private final Body getRevenue;

    public AFe1xSDK(@androidx.annotation.NonNull Body body, int i9, boolean z9, java.util.Map<java.lang.String, java.util.List<java.lang.String>> map, @androidx.annotation.NonNull com.appsflyer.internal.AFd1aSDK aFd1aSDK) {
        this.getRevenue = body;
        this.getMediationNetwork = i9;
        this.getMonetizationNetwork = z9;
        this.getCurrencyIso4217Code = new java.util.HashMap(map);
        this.AFAdRevenueData = aFd1aSDK;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        com.appsflyer.internal.AFe1xSDK aFe1xSDK = (com.appsflyer.internal.AFe1xSDK) obj;
        if (this.getMediationNetwork == aFe1xSDK.getMediationNetwork && this.getMonetizationNetwork == aFe1xSDK.getMonetizationNetwork && this.getRevenue.equals(aFe1xSDK.getRevenue) && this.getCurrencyIso4217Code.equals(aFe1xSDK.getCurrencyIso4217Code)) {
            return this.AFAdRevenueData.equals(aFe1xSDK.AFAdRevenueData);
        }
        return false;
    }

    @Override // com.appsflyer.internal.components.network.http.ResponseNetwork
    @androidx.annotation.NonNull
    public Body getBody() {
        return this.getRevenue;
    }

    @Override // com.appsflyer.internal.components.network.http.ResponseNetwork
    public java.util.List<java.lang.String> getHeaderField(@androidx.annotation.NonNull java.lang.String str) {
        for (java.lang.String str2 : this.getCurrencyIso4217Code.keySet()) {
            if (str2 != null && str2.equalsIgnoreCase(str)) {
                return this.getCurrencyIso4217Code.get(str2);
            }
        }
        return null;
    }

    public final java.lang.String getMediationNetwork(@androidx.annotation.NonNull java.lang.String str) {
        java.util.List<java.lang.String> headerField = getHeaderField(str);
        if (headerField == null || headerField.isEmpty()) {
            return null;
        }
        java.util.Iterator<java.lang.String> it = headerField.iterator();
        java.lang.StringBuilder sb = new java.lang.StringBuilder(it.next());
        while (it.hasNext()) {
            sb.append(", ");
            sb.append(it.next());
        }
        return sb.toString();
    }

    @Override // com.appsflyer.internal.components.network.http.ResponseNetwork
    public int getStatusCode() {
        return this.getMediationNetwork;
    }

    public int hashCode() {
        return (((((((this.getRevenue.hashCode() * 31) + this.getMediationNetwork) * 31) + (this.getMonetizationNetwork ? 1 : 0)) * 31) + this.getCurrencyIso4217Code.hashCode()) * 31) + this.AFAdRevenueData.hashCode();
    }

    @Override // com.appsflyer.internal.components.network.http.ResponseNetwork
    public boolean isSuccessful() {
        return this.getMonetizationNetwork;
    }
}
