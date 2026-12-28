package com.appsflyer.internal;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFc1jSDK {

    @NotNull
    private static final s7.i getMonetizationNetwork = s7.j.a(AnonymousClass4.getMonetizationNetwork);

    @Metadata
    /* renamed from: com.appsflyer.internal.AFc1jSDK$4, reason: invalid class name */
    static final class AnonymousClass4 extends G7.n implements Function0<ExecutorService> {
        public static final AnonymousClass4 getMonetizationNetwork = new AnonymousClass4();

        AnonymousClass4() {
            super(0);
        }

        /* renamed from: getMonetizationNetwork, reason: merged with bridge method [inline-methods] */
        public final ExecutorService invoke() {
            return Executors.newSingleThreadExecutor();
        }
    }

    @NotNull
    public static final ExecutorService AFAdRevenueData() {
        AFc1kSDK aFc1kSDK = new AFc1kSDK(1, 4, 30L, TimeUnit.SECONDS, new SynchronousQueue(), null, 32, null);
        aFc1kSDK.allowCoreThreadTimeOut(true);
        return aFc1kSDK;
    }

    @NotNull
    public static final ExecutorService getCurrencyIso4217Code() {
        Object value = getMonetizationNetwork.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "");
        return (ExecutorService) value;
    }

    @NotNull
    public static final ScheduledExecutorService getMediationNetwork() {
        ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        Intrinsics.checkNotNullExpressionValue(newSingleThreadScheduledExecutor, "");
        return newSingleThreadScheduledExecutor;
    }

    @NotNull
    public static final ScheduledExecutorService getMonetizationNetwork() {
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1);
        Intrinsics.checkNotNullExpressionValue(newScheduledThreadPool, "");
        return newScheduledThreadPool;
    }
}
