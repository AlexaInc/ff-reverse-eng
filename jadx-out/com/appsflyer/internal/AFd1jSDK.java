package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFd1jSDK<ResponseBody> {
    private final com.appsflyer.internal.AFe1vSDK<ResponseBody> AFAdRevenueData;
    private final java.util.concurrent.ExecutorService getCurrencyIso4217Code;
    private final com.appsflyer.internal.AFd1fSDK getMediationNetwork;
    private final java.util.concurrent.atomic.AtomicBoolean getMonetizationNetwork = new java.util.concurrent.atomic.AtomicBoolean(false);
    public final com.appsflyer.internal.AFd1dSDK getRevenue;

    public AFd1jSDK(com.appsflyer.internal.AFd1dSDK aFd1dSDK, java.util.concurrent.ExecutorService executorService, com.appsflyer.internal.AFd1fSDK aFd1fSDK, com.appsflyer.internal.AFe1vSDK<ResponseBody> aFe1vSDK) {
        this.getRevenue = aFd1dSDK;
        this.getCurrencyIso4217Code = executorService;
        this.getMediationNetwork = aFd1fSDK;
        this.AFAdRevenueData = aFe1vSDK;
    }

    public final com.appsflyer.internal.AFe1xSDK<ResponseBody> AFAdRevenueData() throws java.io.IOException {
        if (this.getMonetizationNetwork.getAndSet(true)) {
            throw new java.lang.IllegalStateException("Http call is already executed");
        }
        com.appsflyer.internal.AFe1xSDK<java.lang.String> AFAdRevenueData = this.getMediationNetwork.AFAdRevenueData(this.getRevenue);
        try {
            return new com.appsflyer.internal.AFe1xSDK<>(this.AFAdRevenueData.getMonetizationNetwork(AFAdRevenueData.getBody()), AFAdRevenueData.getMediationNetwork, AFAdRevenueData.getMonetizationNetwork, AFAdRevenueData.getCurrencyIso4217Code, AFAdRevenueData.AFAdRevenueData);
        } catch (org.json.JSONException e9) {
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly("could not parse raw response - execute", e9);
            throw new com.appsflyer.internal.components.network.http.exceptions.ParsingException(e9.getMessage(), e9, AFAdRevenueData);
        }
    }
}
