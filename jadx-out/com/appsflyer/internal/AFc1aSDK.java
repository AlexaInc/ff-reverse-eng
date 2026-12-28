package com.appsflyer.internal;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AFc1aSDK {
    public java.util.Map<java.lang.String, java.lang.String> AFAdRevenueData;
    public int getCurrencyIso4217Code;

    @org.jetbrains.annotations.NotNull
    public byte[] getMediationNetwork;
    private final boolean getMonetizationNetwork;

    public AFc1aSDK(@org.jetbrains.annotations.NotNull byte[] bArr, java.util.Map<java.lang.String, java.lang.String> map, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "");
        this.getMediationNetwork = bArr;
        this.AFAdRevenueData = map;
        this.getCurrencyIso4217Code = i9;
        this.getMonetizationNetwork = true;
    }

    private static java.lang.String AFAdRevenueData(java.net.HttpURLConnection httpURLConnection) throws java.io.IOException {
        java.io.InputStream errorStream;
        try {
            errorStream = httpURLConnection.getInputStream();
        } catch (java.lang.Throwable th) {
            com.appsflyer.AFLogger aFLogger = com.appsflyer.AFLogger.INSTANCE;
            com.appsflyer.internal.AFg1cSDK aFg1cSDK = com.appsflyer.internal.AFg1cSDK.HTTP_CLIENT;
            java.lang.String message = th.getMessage();
            com.appsflyer.internal.AFh1ySDK.e$default(aFLogger, aFg1cSDK, message == null ? "" : message, th, false, false, false, false, 96, null);
            errorStream = httpURLConnection.getErrorStream();
        }
        if (errorStream == null) {
            return "";
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(errorStream, "");
        java.io.BufferedReader bufferedReader = new java.io.BufferedReader(new java.io.InputStreamReader(errorStream, kotlin.text.Charsets.UTF_8), 8192);
        java.lang.String V8 = kotlin.collections.CollectionsKt.V(C7.m.f(bufferedReader), null, null, null, 0, null, null, 63, null);
        bufferedReader.close();
        return V8 == null ? "" : V8;
    }

    @org.jetbrains.annotations.NotNull
    public abstract com.appsflyer.internal.AFd1gSDK getCurrencyIso4217Code();

    @org.jetbrains.annotations.NotNull
    public abstract java.lang.String getCurrencyIso4217Code(@org.jetbrains.annotations.NotNull java.lang.String str);

    @org.jetbrains.annotations.NotNull
    public abstract java.lang.String getMediationNetwork();

    public boolean getMonetizationNetwork() {
        return this.getMonetizationNetwork;
    }

    public final boolean getRevenue() {
        long currentTimeMillis = java.lang.System.currentTimeMillis();
        java.net.HttpURLConnection httpURLConnection = null;
        try {
            java.lang.String mediationNetwork = getMediationNetwork();
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mediationNetwork, "");
            java.net.URLConnection openConnection = new java.net.URL(mediationNetwork).openConnection();
            kotlin.jvm.internal.Intrinsics.d(openConnection, "");
            java.net.HttpURLConnection httpURLConnection2 = (java.net.HttpURLConnection) openConnection;
            try {
                boolean revenue = getRevenue(httpURLConnection2, currentTimeMillis);
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                return revenue;
            } catch (java.lang.Throwable th) {
                th = th;
                httpURLConnection = httpURLConnection2;
                try {
                    java.lang.String str = "error: " + th + "\n\ttook " + (java.lang.System.currentTimeMillis() - currentTimeMillis) + "ms\n\t" + th.getMessage();
                    java.lang.String currencyIso4217Code = getCurrencyIso4217Code("HTTP: [" + (httpURLConnection != null ? httpURLConnection.hashCode() : 0) + "] " + str);
                    if (getMonetizationNetwork()) {
                        com.appsflyer.AFLogger.afRDLog(currencyIso4217Code);
                    } else {
                        com.appsflyer.AFLogger.afVerboseLog(currencyIso4217Code);
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return false;
                } catch (java.lang.Throwable th2) {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th2;
                }
            }
        } catch (java.lang.Throwable th3) {
            th = th3;
        }
    }

    private final boolean getRevenue(java.net.HttpURLConnection httpURLConnection, long j9) {
        httpURLConnection.setRequestMethod("POST");
        java.lang.StringBuilder sb = new java.lang.StringBuilder(httpURLConnection.getRequestMethod() + ":" + httpURLConnection.getURL());
        sb.append("\n length: ");
        sb.append(new java.lang.String(this.getMediationNetwork, kotlin.text.Charsets.UTF_8).length());
        java.util.Map<java.lang.String, java.lang.String> map = this.AFAdRevenueData;
        if (map != null) {
            for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : map.entrySet()) {
                sb.append("\n ");
                sb.append(entry.getKey());
                sb.append(": ");
                sb.append(entry.getValue());
            }
        }
        java.lang.String currencyIso4217Code = getCurrencyIso4217Code("HTTP: [" + httpURLConnection.hashCode() + "] " + ((java.lang.Object) sb));
        if (getMonetizationNetwork()) {
            com.appsflyer.AFLogger.afRDLog(currencyIso4217Code);
        } else {
            com.appsflyer.AFLogger.afVerboseLog(currencyIso4217Code);
        }
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setReadTimeout(this.getCurrencyIso4217Code);
        httpURLConnection.setConnectTimeout(this.getCurrencyIso4217Code);
        httpURLConnection.addRequestProperty("Content-Type", getCurrencyIso4217Code().getCurrencyIso4217Code);
        java.util.Map<java.lang.String, java.lang.String> map2 = this.AFAdRevenueData;
        if (map2 != null) {
            for (java.util.Map.Entry<java.lang.String, java.lang.String> entry2 : map2.entrySet()) {
                httpURLConnection.addRequestProperty(entry2.getKey(), entry2.getValue());
            }
        }
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setRequestProperty("Content-Length", java.lang.String.valueOf(this.getMediationNetwork.length));
        java.io.OutputStream outputStream = httpURLConnection.getOutputStream();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(outputStream, "");
        java.io.BufferedOutputStream bufferedOutputStream = outputStream instanceof java.io.BufferedOutputStream ? (java.io.BufferedOutputStream) outputStream : new java.io.BufferedOutputStream(outputStream, 8192);
        bufferedOutputStream.write(this.getMediationNetwork);
        bufferedOutputStream.close();
        java.lang.String AFAdRevenueData = AFAdRevenueData(httpURLConnection);
        long currentTimeMillis = java.lang.System.currentTimeMillis() - j9;
        java.lang.String str = "response code:" + httpURLConnection.getResponseCode() + " " + httpURLConnection.getResponseMessage() + "\n\tbody:" + AFAdRevenueData + "\n\ttook " + currentTimeMillis + "ms";
        java.lang.String currencyIso4217Code2 = getCurrencyIso4217Code("HTTP: [" + httpURLConnection.hashCode() + "] " + str);
        if (getMonetizationNetwork()) {
            com.appsflyer.AFLogger.afRDLog(currencyIso4217Code2);
        } else {
            com.appsflyer.AFLogger.afVerboseLog(currencyIso4217Code2);
        }
        return com.appsflyer.internal.AFd1tSDK.getMediationNetwork(httpURLConnection);
    }
}
