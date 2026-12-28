package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AFb1vSDK<T> {
    private final java.lang.String[] AFAdRevenueData;
    public final android.content.Context getCurrencyIso4217Code;
    public final java.util.concurrent.Executor getMediationNetwork;
    public final java.util.concurrent.FutureTask<T> getMonetizationNetwork = new java.util.concurrent.FutureTask<>(new java.util.concurrent.Callable<T>() { // from class: com.appsflyer.internal.AFb1vSDK.1
        @Override // java.util.concurrent.Callable
        public final T call() {
            if (com.appsflyer.internal.AFb1vSDK.this.getMediationNetwork()) {
                return (T) com.appsflyer.internal.AFb1vSDK.this.getCurrencyIso4217Code();
            }
            return null;
        }
    });
    public final java.lang.String getRevenue;

    public AFb1vSDK(android.content.Context context, java.util.concurrent.Executor executor, java.lang.String str, java.lang.String... strArr) {
        this.getCurrencyIso4217Code = context;
        this.getRevenue = str;
        this.AFAdRevenueData = strArr;
        this.getMediationNetwork = executor;
    }

    protected abstract T getCurrencyIso4217Code();

    public final boolean getMediationNetwork() {
        try {
            android.content.pm.ProviderInfo resolveContentProvider = this.getCurrencyIso4217Code.getPackageManager().resolveContentProvider(this.getRevenue, 128);
            if (resolveContentProvider != null) {
                if (java.util.Arrays.asList(this.AFAdRevenueData).contains(com.appsflyer.internal.AFj1iSDK.N_(this.getCurrencyIso4217Code.getPackageManager(), ((android.content.pm.PackageItemInfo) resolveContentProvider).packageName))) {
                    return true;
                }
            }
            return false;
        } catch (android.content.pm.PackageManager.NameNotFoundException | java.security.NoSuchAlgorithmException | java.security.cert.CertificateException e9) {
            com.appsflyer.AFLogger.afErrorLog(e9.getMessage(), e9, false, true);
            return false;
        }
    }

    public T getRevenue() {
        try {
            return this.getMonetizationNetwork.get(500L, java.util.concurrent.TimeUnit.MILLISECONDS);
        } catch (java.lang.InterruptedException e9) {
            e = e9;
            com.appsflyer.AFLogger.afErrorLog(e.getMessage(), e, false, true);
            return null;
        } catch (java.util.concurrent.ExecutionException e10) {
            e = e10;
            com.appsflyer.AFLogger.afErrorLog(e.getMessage(), e, false, true);
            return null;
        } catch (java.util.concurrent.TimeoutException e11) {
            com.appsflyer.AFLogger.afErrorLog(e11.getMessage(), e11, false, false);
            return null;
        }
    }
}
