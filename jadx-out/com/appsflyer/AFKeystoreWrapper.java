package com.appsflyer;

/* loaded from: /home/user/ff_apk/classes.dex */
public class AFKeystoreWrapper {
    private android.content.Context getCurrencyIso4217Code;
    public java.security.KeyStore getRevenue;
    public final java.lang.Object getMediationNetwork = new java.lang.Object();
    public java.lang.String getMonetizationNetwork = "";
    public int AFAdRevenueData = 0;

    public AFKeystoreWrapper(android.content.Context context) {
        this.getCurrencyIso4217Code = context;
        com.appsflyer.AFLogger.afInfoLog("Initialising KeyStore..");
        try {
            java.security.KeyStore keyStore = java.security.KeyStore.getInstance("AndroidKeyStore");
            this.getRevenue = keyStore;
            keyStore.load(null);
        } catch (java.io.IOException | java.security.KeyStoreException | java.security.NoSuchAlgorithmException | java.security.cert.CertificateException e9) {
            com.appsflyer.AFLogger.afErrorLog("Couldn't load keystore instance of type: AndroidKeyStore", e9);
        }
    }

    public final java.lang.String AFAdRevenueData() {
        java.lang.String str;
        synchronized (this.getMediationNetwork) {
            str = this.getMonetizationNetwork;
        }
        return str;
    }

    public final int getCurrencyIso4217Code() {
        int i9;
        synchronized (this.getMediationNetwork) {
            i9 = this.AFAdRevenueData;
        }
        return i9;
    }

    public final void getMediationNetwork(java.lang.String str) {
        java.security.spec.AlgorithmParameterSpec build;
        android.security.keystore.KeyGenParameterSpec.Builder certificateSubject;
        android.security.keystore.KeyGenParameterSpec.Builder certificateSerialNumber;
        android.security.keystore.KeyGenParameterSpec.Builder certificateNotBefore;
        android.security.keystore.KeyGenParameterSpec.Builder certificateNotAfter;
        com.appsflyer.AFLogger.afInfoLog("Creating a new key with alias: ".concat(java.lang.String.valueOf(str)));
        try {
            java.util.Calendar calendar = java.util.Calendar.getInstance();
            java.util.Calendar calendar2 = java.util.Calendar.getInstance();
            calendar2.add(1, 5);
            synchronized (this.getMediationNetwork) {
                try {
                    if (this.getRevenue.containsAlias(str)) {
                        com.appsflyer.AFLogger.afInfoLog("Alias already exists: ".concat(java.lang.String.valueOf(str)));
                    } else {
                        if (android.os.Build.VERSION.SDK_INT >= 23) {
                            com.appsflyer.f.a();
                            certificateSubject = androidx.security.crypto.f.a(str, 3).setCertificateSubject(new javax.security.auth.x500.X500Principal("CN=AndroidSDK, O=AppsFlyer"));
                            certificateSerialNumber = certificateSubject.setCertificateSerialNumber(java.math.BigInteger.ONE);
                            certificateNotBefore = certificateSerialNumber.setCertificateNotBefore(calendar.getTime());
                            certificateNotAfter = certificateNotBefore.setCertificateNotAfter(calendar2.getTime());
                            build = certificateNotAfter.build();
                        } else {
                            build = !com.appsflyer.internal.AFj1iSDK.getMonetizationNetwork() ? new android.security.KeyPairGeneratorSpec.Builder(this.getCurrencyIso4217Code).setAlias(str).setSubject(new javax.security.auth.x500.X500Principal("CN=AndroidSDK, O=AppsFlyer")).setSerialNumber(java.math.BigInteger.ONE).setStartDate(calendar.getTime()).setEndDate(calendar2.getTime()).build() : null;
                        }
                        java.security.KeyPairGenerator keyPairGenerator = java.security.KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
                        keyPairGenerator.initialize(build);
                        keyPairGenerator.generateKeyPair();
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        } catch (java.lang.Throwable th2) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder("Exception ");
            sb.append(th2.getMessage());
            sb.append(" occurred");
            com.appsflyer.AFLogger.afErrorLog(sb.toString(), th2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0020, code lost:
    
        r1 = r3.split(",");
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0028, code lost:
    
        if (r1.length != 3) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x002a, code lost:
    
        com.appsflyer.AFLogger.afInfoLog("Found a matching AF key with alias:\n".concat(r3));
        r2 = true;
        r3 = r1[1].trim().split("=");
        r1 = r1[2].trim().split("=");
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004e, code lost:
    
        if (r3.length != 2) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0051, code lost:
    
        if (r1.length != 2) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0053, code lost:
    
        r6.getMonetizationNetwork = r3[1].trim();
        r6.AFAdRevenueData = java.lang.Integer.parseInt(r1[1].trim());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean getRevenue() {
        /*
            r6 = this;
            java.lang.Object r0 = r6.getMediationNetwork
            monitor-enter(r0)
            java.security.KeyStore r1 = r6.getRevenue     // Catch: java.lang.Throwable -> L83
            r2 = 0
            if (r1 == 0) goto L85
            java.util.Enumeration r1 = r1.aliases()     // Catch: java.lang.Throwable -> L68
        Lc:
            boolean r3 = r1.hasMoreElements()     // Catch: java.lang.Throwable -> L68
            if (r3 == 0) goto L85
            java.lang.Object r3 = r1.nextElement()     // Catch: java.lang.Throwable -> L68
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L68
            if (r3 == 0) goto Lc
            boolean r4 = getRevenue(r3)     // Catch: java.lang.Throwable -> L68
            if (r4 == 0) goto Lc
            java.lang.String r1 = ","
            java.lang.String[] r1 = r3.split(r1)     // Catch: java.lang.Throwable -> L68
            int r4 = r1.length     // Catch: java.lang.Throwable -> L68
            r5 = 3
            if (r4 != r5) goto L85
            java.lang.String r4 = "Found a matching AF key with alias:\n"
            java.lang.String r3 = r4.concat(r3)     // Catch: java.lang.Throwable -> L68
            com.appsflyer.AFLogger.afInfoLog(r3)     // Catch: java.lang.Throwable -> L68
            r2 = 1
            r3 = r1[r2]     // Catch: java.lang.Throwable -> L68
            java.lang.String r3 = r3.trim()     // Catch: java.lang.Throwable -> L68
            java.lang.String r4 = "="
            java.lang.String[] r3 = r3.split(r4)     // Catch: java.lang.Throwable -> L68
            r4 = 2
            r1 = r1[r4]     // Catch: java.lang.Throwable -> L68
            java.lang.String r1 = r1.trim()     // Catch: java.lang.Throwable -> L68
            java.lang.String r5 = "="
            java.lang.String[] r1 = r1.split(r5)     // Catch: java.lang.Throwable -> L68
            int r5 = r3.length     // Catch: java.lang.Throwable -> L68
            if (r5 != r4) goto L85
            int r5 = r1.length     // Catch: java.lang.Throwable -> L68
            if (r5 != r4) goto L85
            r3 = r3[r2]     // Catch: java.lang.Throwable -> L68
            java.lang.String r3 = r3.trim()     // Catch: java.lang.Throwable -> L68
            r6.getMonetizationNetwork = r3     // Catch: java.lang.Throwable -> L68
            r1 = r1[r2]     // Catch: java.lang.Throwable -> L68
            java.lang.String r1 = r1.trim()     // Catch: java.lang.Throwable -> L68
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.Throwable -> L68
            r6.AFAdRevenueData = r1     // Catch: java.lang.Throwable -> L68
            goto L85
        L68:
            r1 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L83
            java.lang.String r4 = "Couldn't list KeyStore Aliases: "
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L83
            java.lang.Class r4 = r1.getClass()     // Catch: java.lang.Throwable -> L83
            java.lang.String r4 = r4.getName()     // Catch: java.lang.Throwable -> L83
            r3.append(r4)     // Catch: java.lang.Throwable -> L83
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L83
            com.appsflyer.AFLogger.afErrorLog(r3, r1)     // Catch: java.lang.Throwable -> L83
            goto L85
        L83:
            r1 = move-exception
            goto L87
        L85:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L83
            return r2
        L87:
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.AFKeystoreWrapper.getRevenue():boolean");
    }

    private static boolean getRevenue(java.lang.String str) {
        return str.startsWith("com.appsflyer");
    }

    public final java.lang.String getMediationNetwork() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("com.appsflyer,");
        synchronized (this.getMediationNetwork) {
            sb.append("KSAppsFlyerId=");
            sb.append(this.getMonetizationNetwork);
            sb.append(",");
            sb.append("KSAppsFlyerRICounter=");
            sb.append(this.AFAdRevenueData);
        }
        return sb.toString();
    }
}
