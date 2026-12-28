package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AFe1lSDK<Result> implements java.lang.Comparable<com.appsflyer.internal.AFe1lSDK<?>>, java.util.concurrent.Callable<com.appsflyer.internal.AFe1uSDK> {
    private static final java.util.concurrent.atomic.AtomicInteger component4 = new java.util.concurrent.atomic.AtomicInteger();
    public com.appsflyer.internal.AFe1uSDK AFAdRevenueData;
    private final int areAllFieldsValid;
    private final java.lang.String component1;
    private long component2;
    private java.lang.Throwable component3;

    @androidx.annotation.NonNull
    public final com.appsflyer.internal.AFe1mSDK getCurrencyIso4217Code;

    @androidx.annotation.NonNull
    public final java.util.Set<com.appsflyer.internal.AFe1mSDK> getMediationNetwork;
    public volatile int getMonetizationNetwork;

    @androidx.annotation.NonNull
    public final java.util.Set<com.appsflyer.internal.AFe1mSDK> getRevenue;
    private boolean toString;

    public AFe1lSDK(@androidx.annotation.NonNull com.appsflyer.internal.AFe1mSDK aFe1mSDK, @androidx.annotation.NonNull com.appsflyer.internal.AFe1mSDK[] aFe1mSDKArr, java.lang.String str) {
        java.util.HashSet hashSet = new java.util.HashSet();
        this.getMediationNetwork = hashSet;
        this.getRevenue = new java.util.HashSet();
        int incrementAndGet = component4.incrementAndGet();
        this.areAllFieldsValid = incrementAndGet;
        this.toString = false;
        this.getMonetizationNetwork = 0;
        this.getCurrencyIso4217Code = aFe1mSDK;
        java.util.Collections.addAll(hashSet, aFe1mSDKArr);
        if (str != null) {
            this.component1 = str;
        } else {
            this.component1 = java.lang.String.valueOf(incrementAndGet);
        }
    }

    protected abstract boolean AFAdRevenueData();

    public final java.lang.Throwable component1() {
        return this.component3;
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: component3, reason: merged with bridge method [inline-methods] */
    public final com.appsflyer.internal.AFe1uSDK call() throws java.lang.Exception {
        android.net.TrafficStats.setThreadStatsTag(82339054);
        this.AFAdRevenueData = null;
        this.component3 = null;
        long currentTimeMillis = java.lang.System.currentTimeMillis();
        this.getMonetizationNetwork++;
        try {
            com.appsflyer.internal.AFe1uSDK mediationNetwork = getMediationNetwork();
            this.AFAdRevenueData = mediationNetwork;
            return mediationNetwork;
        } finally {
        }
    }

    protected final boolean component4() {
        return this.toString;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        com.appsflyer.internal.AFe1lSDK aFe1lSDK = (com.appsflyer.internal.AFe1lSDK) obj;
        if (this.getCurrencyIso4217Code != aFe1lSDK.getCurrencyIso4217Code) {
            return false;
        }
        return this.component1.equals(aFe1lSDK.component1);
    }

    protected abstract long getCurrencyIso4217Code();

    @androidx.annotation.NonNull
    protected abstract com.appsflyer.internal.AFe1uSDK getMediationNetwork() throws java.lang.Exception;

    protected void getMediationNetwork(java.lang.Throwable th) {
    }

    public void getMonetizationNetwork() {
        this.toString = true;
    }

    public void getRevenue() {
    }

    public final int hashCode() {
        return (this.getCurrencyIso4217Code.hashCode() * 31) + this.component1.hashCode();
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(this.getCurrencyIso4217Code);
        sb.append("-");
        sb.append(this.component1);
        java.lang.String obj = sb.toString();
        if (java.lang.String.valueOf(this.areAllFieldsValid).equals(this.component1)) {
            return obj;
        }
        java.lang.StringBuilder sb2 = new java.lang.StringBuilder();
        sb2.append(obj);
        sb2.append("-");
        sb2.append(this.areAllFieldsValid);
        return sb2.toString();
    }

    @Override // java.lang.Comparable
    /* renamed from: getRevenue, reason: merged with bridge method [inline-methods] */
    public final int compareTo(com.appsflyer.internal.AFe1lSDK<?> aFe1lSDK) {
        int i9 = this.getCurrencyIso4217Code.unregisterClient - aFe1lSDK.getCurrencyIso4217Code.unregisterClient;
        if (i9 != 0) {
            return i9;
        }
        if (this.component1.equals(aFe1lSDK.component1)) {
            return 0;
        }
        return this.areAllFieldsValid - aFe1lSDK.areAllFieldsValid;
    }
}
