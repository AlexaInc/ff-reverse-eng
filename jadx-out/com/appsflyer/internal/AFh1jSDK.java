package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AFh1jSDK {
    public java.util.Map<java.lang.String, java.lang.Object> AFAdRevenueData;
    public java.lang.String areAllFieldsValid;
    public int component1;
    public java.lang.String component2;
    public java.lang.String component3;
    public java.lang.String component4;
    private final boolean copy;
    public java.util.Map<java.lang.String, java.lang.Object> getCurrencyIso4217Code;
    public java.lang.String getMediationNetwork;
    public com.appsflyer.attribution.AppsFlyerRequestListener getMonetizationNetwork;
    public java.lang.String getRevenue;
    private byte[] hashCode;

    public AFh1jSDK() {
        this(null, null, null);
    }

    public static boolean getCurrencyIso4217Code(double d9) {
        if (d9 < 0.0d || d9 >= 1.0d) {
            return false;
        }
        if (d9 == 0.0d) {
            return true;
        }
        int i9 = (int) (1.0d / d9);
        if (i9 + 1 > 0) {
            return ((int) ((java.lang.Math.random() * ((double) i9)) + 1.0d)) != i9;
        }
        throw new java.lang.IllegalArgumentException("Unsupported max value");
    }

    public final byte[] AFAdRevenueData() {
        return this.hashCode;
    }

    public boolean areAllFieldsValid() {
        return true;
    }

    public boolean component1() {
        return true;
    }

    public boolean component3() {
        return false;
    }

    public abstract com.appsflyer.internal.AFe1mSDK getCurrencyIso4217Code();

    public final boolean getMediationNetwork() {
        return this.component4 == null && this.getRevenue == null;
    }

    public boolean getMonetizationNetwork() {
        return true;
    }

    public final boolean getRevenue() {
        return this.copy;
    }

    public AFh1jSDK(java.lang.String str, java.lang.String str2, java.lang.Boolean bool) {
        this.getCurrencyIso4217Code = new java.util.HashMap();
        this.component4 = str;
        this.component3 = str2;
        this.copy = bool != null ? bool.booleanValue() : true;
    }

    public final com.appsflyer.internal.AFh1jSDK getMonetizationNetwork(java.util.Map<java.lang.String, ?> map) {
        synchronized (map) {
            this.getCurrencyIso4217Code.putAll(map);
        }
        return this;
    }

    public final com.appsflyer.internal.AFh1jSDK getMonetizationNetwork(java.lang.String str, java.lang.Object obj) {
        synchronized (this.getCurrencyIso4217Code) {
            this.getCurrencyIso4217Code.put(str, obj);
        }
        return this;
    }

    public final com.appsflyer.internal.AFh1jSDK getMonetizationNetwork(int i9) {
        this.component1 = i9;
        synchronized (this.getCurrencyIso4217Code) {
            try {
                if (this.getCurrencyIso4217Code.containsKey("counter")) {
                    this.getCurrencyIso4217Code.put("counter", java.lang.Integer.toString(i9));
                }
                if (this.getCurrencyIso4217Code.containsKey("launch_counter")) {
                    this.getCurrencyIso4217Code.put("launch_counter", java.lang.Integer.toString(i9));
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return this;
    }

    public final com.appsflyer.internal.AFh1jSDK getMonetizationNetwork(byte[] bArr) {
        this.hashCode = bArr;
        return this;
    }
}
