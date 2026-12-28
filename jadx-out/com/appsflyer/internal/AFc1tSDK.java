package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFc1tSDK {
    public com.appsflyer.internal.AFe1mSDK AFAdRevenueData;
    public java.lang.String getCurrencyIso4217Code;
    public java.lang.String getMediationNetwork;
    private byte[] getMonetizationNetwork;
    java.lang.String getRevenue;

    public AFc1tSDK(java.lang.String str, byte[] bArr, java.lang.String str2, com.appsflyer.internal.AFe1mSDK aFe1mSDK) {
        this.getCurrencyIso4217Code = str;
        this.getMonetizationNetwork = bArr;
        this.getRevenue = str2;
        this.AFAdRevenueData = aFe1mSDK;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && com.appsflyer.internal.AFc1tSDK.class == obj.getClass()) {
            com.appsflyer.internal.AFc1tSDK aFc1tSDK = (com.appsflyer.internal.AFc1tSDK) obj;
            java.lang.String str = this.getRevenue;
            if (str == null ? aFc1tSDK.getRevenue != null : !str.equals(aFc1tSDK.getRevenue)) {
                return false;
            }
            if (!java.util.Arrays.equals(this.getMonetizationNetwork, aFc1tSDK.getMonetizationNetwork)) {
                return false;
            }
            java.lang.String str2 = this.getCurrencyIso4217Code;
            if (str2 == null ? aFc1tSDK.getCurrencyIso4217Code != null : !str2.equals(aFc1tSDK.getCurrencyIso4217Code)) {
                return false;
            }
            java.lang.String str3 = this.getMediationNetwork;
            if (str3 == null ? aFc1tSDK.getMediationNetwork != null : !str3.equals(aFc1tSDK.getMediationNetwork)) {
                return false;
            }
            if (this.AFAdRevenueData == aFc1tSDK.AFAdRevenueData) {
                return true;
            }
        }
        return false;
    }

    public final byte[] getMonetizationNetwork() {
        return this.getMonetizationNetwork;
    }

    public final int hashCode() {
        java.lang.String str = this.getRevenue;
        int hashCode = (((str != null ? str.hashCode() : 0) * 31) + java.util.Arrays.hashCode(this.getMonetizationNetwork)) * 31;
        java.lang.String str2 = this.getCurrencyIso4217Code;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        java.lang.String str3 = this.getMediationNetwork;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        com.appsflyer.internal.AFe1mSDK aFe1mSDK = this.AFAdRevenueData;
        return hashCode3 + (aFe1mSDK != null ? aFe1mSDK.hashCode() : 0);
    }

    public AFc1tSDK(char[] cArr) {
        java.util.Scanner scanner = new java.util.Scanner(new java.lang.String(cArr));
        while (scanner.hasNextLine()) {
            java.lang.String nextLine = scanner.nextLine();
            if (nextLine.startsWith("url=")) {
                this.getCurrencyIso4217Code = nextLine.substring(4).trim();
            } else if (nextLine.startsWith("version=")) {
                this.getRevenue = nextLine.substring(8).trim();
            } else if (nextLine.startsWith("data=")) {
                this.getMonetizationNetwork = android.util.Base64.decode(nextLine.substring(5).trim(), 2);
            } else if (nextLine.startsWith("type=")) {
                java.lang.String trim = nextLine.substring(5).trim();
                try {
                    this.AFAdRevenueData = com.appsflyer.internal.AFe1mSDK.valueOf(trim);
                } catch (java.lang.Exception e9) {
                    com.appsflyer.AFLogger.afErrorLog("CACHE: Unknown task type: ".concat(java.lang.String.valueOf(trim)), e9);
                }
            }
        }
        scanner.close();
    }
}
