package com.appsflyer.internal;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFj1aSDK {

    @org.jetbrains.annotations.NotNull
    public static final com.appsflyer.internal.AFj1aSDK INSTANCE = new com.appsflyer.internal.AFj1aSDK();

    private AFj1aSDK() {
    }

    public static final void AFAdRevenueData(@org.jetbrains.annotations.NotNull java.util.concurrent.ScheduledExecutorService scheduledExecutorService, @org.jetbrains.annotations.NotNull java.lang.Runnable runnable, long j9, @org.jetbrains.annotations.NotNull java.util.concurrent.TimeUnit timeUnit) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(scheduledExecutorService, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(runnable, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(timeUnit, "");
        try {
            scheduledExecutorService.schedule(runnable, j9, timeUnit);
        } catch (java.util.concurrent.RejectedExecutionException e9) {
            com.appsflyer.AFLogger.afErrorLog("scheduleJob failed with RejectedExecutionException Exception", e9);
        } catch (java.lang.Throwable th) {
            com.appsflyer.AFLogger.afErrorLog("scheduleJob failed with Exception", th);
        }
    }

    @org.jetbrains.annotations.NotNull
    public static final java.util.Map<java.lang.String, java.lang.Object> AFAdRevenueData(@org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, java.lang.Object> map) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "");
        java.lang.Object obj = map.get("meta");
        java.util.Map<java.lang.String, java.lang.Object> map2 = kotlin.jvm.internal.a.h(obj) ? (java.util.Map) obj : null;
        if (map2 != null) {
            return map2;
        }
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        map.put("meta", linkedHashMap);
        return linkedHashMap;
    }
}
