package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFd1fSDK {
    private final int AFAdRevenueData;

    public AFd1fSDK(int i9) {
        this.AFAdRevenueData = i9;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[SYNTHETIC] */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String getCurrencyIso4217Code(java.net.HttpURLConnection r11) throws java.io.IOException {
        /*
            java.lang.String r1 = ""
            r2 = 0
            java.io.InputStream r11 = r11.getInputStream()     // Catch: java.lang.Throwable -> L8 java.lang.Exception -> Ld
            goto L2b
        L8:
            r0 = move-exception
            r11 = r0
            r0 = r2
            goto L6a
        Ld:
            r0 = move-exception
            r6 = r0
            java.io.InputStream r11 = r11.getErrorStream()     // Catch: java.lang.Throwable -> L8
            com.appsflyer.AFLogger r3 = com.appsflyer.AFLogger.INSTANCE     // Catch: java.lang.Throwable -> L8
            com.appsflyer.internal.AFg1cSDK r4 = com.appsflyer.internal.AFg1cSDK.HTTP_CLIENT     // Catch: java.lang.Throwable -> L8
            java.lang.String r0 = r6.getMessage()     // Catch: java.lang.Throwable -> L8
            if (r0 == 0) goto L23
            java.lang.String r0 = r6.getMessage()     // Catch: java.lang.Throwable -> L8
            r5 = r0
            goto L24
        L23:
            r5 = r1
        L24:
            r9 = 0
            r10 = 0
            r7 = 0
            r8 = 0
            r3.e(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L8
        L2b:
            if (r11 != 0) goto L2e
            return r1
        L2e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8
            r0.<init>()     // Catch: java.lang.Throwable -> L8
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L8
            java.nio.charset.Charset r3 = java.nio.charset.Charset.defaultCharset()     // Catch: java.lang.Throwable -> L8
            r1.<init>(r11, r3)     // Catch: java.lang.Throwable -> L8
            java.io.BufferedReader r11 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L66
            r11.<init>(r1)     // Catch: java.lang.Throwable -> L66
            r2 = 1
        L42:
            java.lang.String r3 = r11.readLine()     // Catch: java.lang.Throwable -> L50
            if (r3 == 0) goto L5b
            if (r2 != 0) goto L56
            r2 = 10
            r0.append(r2)     // Catch: java.lang.Throwable -> L50
            goto L56
        L50:
            r0 = move-exception
            r2 = r0
            r0 = r11
            r11 = r2
        L54:
            r2 = r1
            goto L6a
        L56:
            r0.append(r3)     // Catch: java.lang.Throwable -> L50
            r2 = 0
            goto L42
        L5b:
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L50
            r1.close()
            r11.close()
            return r0
        L66:
            r0 = move-exception
            r11 = r0
            r0 = r2
            goto L54
        L6a:
            if (r2 == 0) goto L6f
            r2.close()
        L6f:
            if (r0 == 0) goto L74
            r0.close()
        L74:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFd1fSDK.getCurrencyIso4217Code(java.net.HttpURLConnection):java.lang.String");
    }

    public final com.appsflyer.internal.AFe1xSDK<java.lang.String> AFAdRevenueData(com.appsflyer.internal.AFd1dSDK aFd1dSDK) throws java.io.IOException {
        java.lang.Throwable th;
        java.net.HttpURLConnection httpURLConnection;
        java.io.BufferedOutputStream bufferedOutputStream;
        long currentTimeMillis = java.lang.System.currentTimeMillis();
        try {
            byte[] mediationNetwork = aFd1dSDK.getMediationNetwork();
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            sb.append(aFd1dSDK.getMonetizationNetwork);
            sb.append(":");
            sb.append(aFd1dSDK.getRevenue);
            java.lang.StringBuilder sb2 = new java.lang.StringBuilder(sb.toString());
            byte[] mediationNetwork2 = aFd1dSDK.getMediationNetwork();
            if (aFd1dSDK.AFAdRevenueData() && mediationNetwork2 != null) {
                try {
                    java.lang.String str = aFd1dSDK.getRevenue() ? "<encrypted>" : new java.lang.String(mediationNetwork2, java.nio.charset.Charset.defaultCharset());
                    sb2.append("\n payload: ");
                    sb2.append(str);
                } catch (java.lang.Throwable th2) {
                    httpURLConnection = null;
                    th = th2;
                    try {
                        com.appsflyer.internal.AFd1aSDK aFd1aSDK = new com.appsflyer.internal.AFd1aSDK(java.lang.System.currentTimeMillis() - currentTimeMillis);
                        java.lang.StringBuilder sb3 = new java.lang.StringBuilder("error: ");
                        sb3.append(th);
                        sb3.append("\n took ");
                        sb3.append(aFd1aSDK.getRevenue);
                        sb3.append("ms");
                        java.lang.String obj = sb3.toString();
                        com.appsflyer.AFLogger aFLogger = com.appsflyer.AFLogger.INSTANCE;
                        com.appsflyer.internal.AFg1cSDK aFg1cSDK = com.appsflyer.internal.AFg1cSDK.HTTP_CLIENT;
                        java.lang.StringBuilder sb4 = new java.lang.StringBuilder("[");
                        sb4.append(aFd1dSDK.hashCode());
                        sb4.append("] ");
                        sb4.append(obj);
                        aFLogger.e(aFg1cSDK, sb4.toString(), th, false, false, false);
                        throw new com.appsflyer.internal.components.network.http.exceptions.HttpException(th, aFd1aSDK);
                    } catch (java.lang.Throwable th3) {
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        throw th3;
                    }
                }
            }
            for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : aFd1dSDK.AFAdRevenueData.entrySet()) {
                sb2.append("\n ");
                sb2.append(entry.getKey());
                sb2.append(": ");
                sb2.append(entry.getValue());
            }
            java.lang.StringBuilder sb5 = new java.lang.StringBuilder("[");
            sb5.append(aFd1dSDK.hashCode());
            sb5.append("] ");
            sb5.append((java.lang.Object) sb2);
            com.appsflyer.AFLogger.INSTANCE.d(com.appsflyer.internal.AFg1cSDK.HTTP_CLIENT, sb5.toString());
            java.net.HttpURLConnection httpURLConnection2 = (java.net.HttpURLConnection) new java.net.URL(aFd1dSDK.getRevenue).openConnection();
            try {
                httpURLConnection2.setRequestMethod(aFd1dSDK.getMonetizationNetwork);
                if (aFd1dSDK.getCurrencyIso4217Code()) {
                    httpURLConnection2.setUseCaches(false);
                }
                if (!aFd1dSDK.component2()) {
                    httpURLConnection2.setInstanceFollowRedirects(false);
                }
                try {
                    int i9 = this.AFAdRevenueData;
                    int i10 = aFd1dSDK.component3;
                    if (i10 != -1) {
                        i9 = i10;
                    }
                    httpURLConnection2.setConnectTimeout(i9);
                    httpURLConnection2.setReadTimeout(i9);
                    httpURLConnection2.addRequestProperty("Content-Type", aFd1dSDK.getRevenue() ? "application/octet-stream" : "application/json");
                    for (java.util.Map.Entry<java.lang.String, java.lang.String> entry2 : aFd1dSDK.AFAdRevenueData.entrySet()) {
                        httpURLConnection2.setRequestProperty(entry2.getKey(), entry2.getValue());
                    }
                    if (mediationNetwork != null) {
                        httpURLConnection2.setDoOutput(true);
                        java.lang.StringBuilder sb6 = new java.lang.StringBuilder();
                        sb6.append(mediationNetwork.length);
                        httpURLConnection2.setRequestProperty("Content-Length", sb6.toString());
                        try {
                            java.io.BufferedOutputStream bufferedOutputStream2 = new java.io.BufferedOutputStream(httpURLConnection2.getOutputStream());
                            try {
                                bufferedOutputStream2.write(mediationNetwork);
                                bufferedOutputStream2.close();
                            } catch (java.lang.Throwable th4) {
                                th = th4;
                                bufferedOutputStream = bufferedOutputStream2;
                                if (bufferedOutputStream != null) {
                                    bufferedOutputStream.close();
                                }
                                throw th;
                            }
                        } catch (java.lang.Throwable th5) {
                            th = th5;
                            bufferedOutputStream = null;
                        }
                    }
                    boolean z9 = httpURLConnection2.getResponseCode() / 100 == 2;
                    java.lang.String currencyIso4217Code = aFd1dSDK.getMonetizationNetwork() ? getCurrencyIso4217Code(httpURLConnection2) : "";
                    com.appsflyer.internal.AFd1aSDK aFd1aSDK2 = new com.appsflyer.internal.AFd1aSDK(java.lang.System.currentTimeMillis() - currentTimeMillis);
                    java.lang.StringBuilder sb7 = new java.lang.StringBuilder("response code:");
                    sb7.append(httpURLConnection2.getResponseCode());
                    sb7.append(" ");
                    sb7.append(httpURLConnection2.getResponseMessage());
                    sb7.append("\n body:");
                    sb7.append(currencyIso4217Code);
                    sb7.append("\n took ");
                    sb7.append(aFd1aSDK2.getRevenue);
                    sb7.append("ms");
                    java.lang.String obj2 = sb7.toString();
                    com.appsflyer.AFLogger aFLogger2 = com.appsflyer.AFLogger.INSTANCE;
                    com.appsflyer.internal.AFg1cSDK aFg1cSDK2 = com.appsflyer.internal.AFg1cSDK.HTTP_CLIENT;
                    java.lang.StringBuilder sb8 = new java.lang.StringBuilder("[");
                    sb8.append(aFd1dSDK.hashCode());
                    sb8.append("] ");
                    sb8.append(obj2);
                    aFLogger2.d(aFg1cSDK2, sb8.toString());
                    java.util.HashMap hashMap = new java.util.HashMap(httpURLConnection2.getHeaderFields());
                    hashMap.remove(null);
                    com.appsflyer.internal.AFe1xSDK<java.lang.String> aFe1xSDK = new com.appsflyer.internal.AFe1xSDK<>(currencyIso4217Code, httpURLConnection2.getResponseCode(), z9, hashMap, aFd1aSDK2);
                    httpURLConnection2.disconnect();
                    return aFe1xSDK;
                } catch (java.lang.Throwable th6) {
                    th = th6;
                    th = th;
                    httpURLConnection = httpURLConnection2;
                    com.appsflyer.internal.AFd1aSDK aFd1aSDK3 = new com.appsflyer.internal.AFd1aSDK(java.lang.System.currentTimeMillis() - currentTimeMillis);
                    java.lang.StringBuilder sb32 = new java.lang.StringBuilder("error: ");
                    sb32.append(th);
                    sb32.append("\n took ");
                    sb32.append(aFd1aSDK3.getRevenue);
                    sb32.append("ms");
                    java.lang.String obj3 = sb32.toString();
                    com.appsflyer.AFLogger aFLogger3 = com.appsflyer.AFLogger.INSTANCE;
                    com.appsflyer.internal.AFg1cSDK aFg1cSDK3 = com.appsflyer.internal.AFg1cSDK.HTTP_CLIENT;
                    java.lang.StringBuilder sb42 = new java.lang.StringBuilder("[");
                    sb42.append(aFd1dSDK.hashCode());
                    sb42.append("] ");
                    sb42.append(obj3);
                    aFLogger3.e(aFg1cSDK3, sb42.toString(), th, false, false, false);
                    throw new com.appsflyer.internal.components.network.http.exceptions.HttpException(th, aFd1aSDK3);
                }
            } catch (java.lang.Throwable th7) {
                th = th7;
            }
        } catch (java.lang.Throwable th8) {
            th = th8;
            httpURLConnection = null;
        }
    }
}
