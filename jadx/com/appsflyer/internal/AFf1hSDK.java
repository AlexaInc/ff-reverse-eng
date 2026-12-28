package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s7.p;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFf1hSDK {

    @NotNull
    private final AFf1iSDK getCurrencyIso4217Code;

    @NotNull
    private final s7.i getMediationNetwork;

    @NotNull
    private final s7.i getMonetizationNetwork;

    @NotNull
    private final AFc1pSDK getRevenue;

    @NotNull
    public static final AFa1zSDK AFa1zSDK = new AFa1zSDK(null);
    private static final long AFAdRevenueData = TimeUnit.HOURS.toSeconds(24);

    @Metadata
    /* renamed from: com.appsflyer.internal.AFf1hSDK$1, reason: invalid class name */
    static final class AnonymousClass1 extends G7.n implements Function0<Boolean> {
        AnonymousClass1() {
            super(0);
        }

        @NotNull
        /* renamed from: AFAdRevenueData, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(Boolean.parseBoolean(AFf1hSDK.this.getRevenue.getMonetizationNetwork("com.appsflyer.rc.staging")));
        }
    }

    @Metadata
    /* renamed from: com.appsflyer.internal.AFf1hSDK$2, reason: invalid class name */
    static final class AnonymousClass2 extends G7.n implements Function0<Boolean> {
        AnonymousClass2() {
            super(0);
        }

        @NotNull
        /* renamed from: getMediationNetwork, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(Boolean.parseBoolean(AFf1hSDK.this.getRevenue.getMonetizationNetwork("com.appsflyer.rc.sandbox")));
        }
    }

    @Metadata
    public static final class AFa1zSDK {
        private AFa1zSDK() {
        }

        public /* synthetic */ AFa1zSDK(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public AFf1hSDK(@NotNull AFc1pSDK aFc1pSDK, @NotNull AFf1iSDK aFf1iSDK) {
        Intrinsics.checkNotNullParameter(aFc1pSDK, "");
        Intrinsics.checkNotNullParameter(aFf1iSDK, "");
        this.getRevenue = aFc1pSDK;
        this.getCurrencyIso4217Code = aFf1iSDK;
        this.getMediationNetwork = s7.j.a(new AnonymousClass2());
        this.getMonetizationNetwork = s7.j.a(new AnonymousClass1());
    }

    public final boolean AFAdRevenueData() {
        return ((Boolean) this.getMonetizationNetwork.getValue()).booleanValue();
    }

    public final boolean getCurrencyIso4217Code() {
        return ((Boolean) this.getMediationNetwork.getValue()).booleanValue();
    }

    public final long getMonetizationNetwork() {
        Object b5;
        String monetizationNetwork = this.getRevenue.getMonetizationNetwork("com.appsflyer.rc.cache.max-age-fallback");
        if (monetizationNetwork == null) {
            return AFAdRevenueData;
        }
        try {
            p.a aVar = s7.p.b;
            b5 = s7.p.b(Long.valueOf(Long.parseLong(monetizationNetwork)));
        } catch (Throwable th) {
            p.a aVar2 = s7.p.b;
            b5 = s7.p.b(s7.q.a(th));
        }
        Throwable d5 = s7.p.d(b5);
        if (d5 != null) {
            AFLogger.afErrorLog("Can't read maxAgeFallback from Manifest: " + d5.getMessage(), d5);
            b5 = Long.valueOf(AFAdRevenueData);
        }
        return ((Number) b5).longValue();
    }

    public final boolean getRevenue() {
        AFi1ySDK aFi1ySDK;
        AFi1wSDK aFi1wSDK = this.getCurrencyIso4217Code.AFAdRevenueData;
        if (aFi1wSDK == null) {
            AFh1ySDK.i$default(AFLogger.INSTANCE, AFg1cSDK.REMOTE_CONTROL, "active config is missing - fetching from CDN", false, 4, null);
            return true;
        }
        AFi1zSDK aFi1zSDK = aFi1wSDK.getMonetizationNetwork;
        boolean monetizationNetwork = (aFi1zSDK == null || (aFi1ySDK = aFi1zSDK.getMediationNetwork) == null) ? false : aFi1ySDK.getMonetizationNetwork();
        long currentTimeMillis = System.currentTimeMillis();
        AFf1iSDK aFf1iSDK = this.getCurrencyIso4217Code;
        return monetizationNetwork || currentTimeMillis - aFf1iSDK.getCurrencyIso4217Code > TimeUnit.SECONDS.toMillis(aFf1iSDK.getRevenue);
    }
}
