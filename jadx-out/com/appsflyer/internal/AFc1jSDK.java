package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFc1jSDK {

    @org.jetbrains.annotations.NotNull
    private static final s7.InterfaceC3236i getMonetizationNetwork = s7.AbstractC3237j.a(com.appsflyer.internal.AFc1jSDK.AnonymousClass4.getMonetizationNetwork);

    @kotlin.Metadata
    /* renamed from: com.appsflyer.internal.AFc1jSDK$4, reason: invalid class name */
    static final class AnonymousClass4 extends G7.n implements kotlin.jvm.functions.Function0<java.util.concurrent.ExecutorService> {
        public static final com.appsflyer.internal.AFc1jSDK.AnonymousClass4 getMonetizationNetwork = new com.appsflyer.internal.AFc1jSDK.AnonymousClass4();

        AnonymousClass4() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: getMonetizationNetwork, reason: merged with bridge method [inline-methods] */
        public final java.util.concurrent.ExecutorService invoke() {
            return java.util.concurrent.Executors.newSingleThreadExecutor();
        }
    }

    @org.jetbrains.annotations.NotNull
    public static final java.util.concurrent.ExecutorService AFAdRevenueData() {
        com.appsflyer.internal.AFc1kSDK aFc1kSDK = new com.appsflyer.internal.AFc1kSDK(1, 4, 30L, java.util.concurrent.TimeUnit.SECONDS, new java.util.concurrent.SynchronousQueue(), null, 32, null);
        aFc1kSDK.allowCoreThreadTimeOut(true);
        return aFc1kSDK;
    }

    @org.jetbrains.annotations.NotNull
    public static final java.util.concurrent.ExecutorService getCurrencyIso4217Code() {
        java.lang.Object value = getMonetizationNetwork.getValue();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(value, "");
        return (java.util.concurrent.ExecutorService) value;
    }

    @org.jetbrains.annotations.NotNull
    public static final java.util.concurrent.ScheduledExecutorService getMediationNetwork() {
        java.util.concurrent.ScheduledExecutorService newSingleThreadScheduledExecutor = java.util.concurrent.Executors.newSingleThreadScheduledExecutor();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(newSingleThreadScheduledExecutor, "");
        return newSingleThreadScheduledExecutor;
    }

    @org.jetbrains.annotations.NotNull
    public static final java.util.concurrent.ScheduledExecutorService getMonetizationNetwork() {
        java.util.concurrent.ScheduledExecutorService newScheduledThreadPool = java.util.concurrent.Executors.newScheduledThreadPool(1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(newScheduledThreadPool, "");
        return newScheduledThreadPool;
    }
}
