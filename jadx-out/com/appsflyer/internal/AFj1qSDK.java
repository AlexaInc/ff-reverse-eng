package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AFj1qSDK extends java.util.Observable {
    public final java.util.Map<java.lang.String, java.lang.Object> AFAdRevenueData = new java.util.HashMap();
    public com.appsflyer.internal.AFj1qSDK.AFa1vSDK areAllFieldsValid = com.appsflyer.internal.AFj1qSDK.AFa1vSDK.NOT_STARTED;
    long component1;
    public final java.lang.String component4;
    public final java.lang.String getCurrencyIso4217Code;
    final java.lang.Runnable getMonetizationNetwork;

    /* renamed from: com.appsflyer.internal.AFj1qSDK$1, reason: invalid class name */
    final class AnonymousClass1 implements java.util.Observer {
        AnonymousClass1() {
        }

        @Override // java.util.Observer
        public final void update(java.util.Observable observable, java.lang.Object obj) {
            com.appsflyer.internal.AFj1qSDK.this.getMonetizationNetwork.run();
        }
    }

    public enum AFa1vSDK {
        NOT_STARTED,
        STARTED,
        FINISHED
    }

    public AFj1qSDK(java.lang.String str, java.lang.String str2, java.lang.Runnable runnable) {
        this.getMonetizationNetwork = runnable;
        this.getCurrencyIso4217Code = str2;
        this.component4 = str;
    }

    protected void getCurrencyIso4217Code() {
        this.AFAdRevenueData.put("latency", java.lang.Long.valueOf(java.lang.System.currentTimeMillis() - this.component1));
    }

    public abstract void getCurrencyIso4217Code(android.content.Context context);

    public final void getMonetizationNetwork() {
        this.AFAdRevenueData.put("source", this.getCurrencyIso4217Code);
        this.AFAdRevenueData.put("type", this.component4);
        getCurrencyIso4217Code();
        this.areAllFieldsValid = com.appsflyer.internal.AFj1qSDK.AFa1vSDK.FINISHED;
        setChanged();
        notifyObservers();
    }
}
