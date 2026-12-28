package com.appsflyer.internal;

import android.adservices.measurement.MeasurementManager;
import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.OutcomeReceiver;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFe1rSDK;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFe1aSDK extends AFe1lSDK<Unit> {

    @NotNull
    public AFe1rSDK areAllFieldsValid;

    @NotNull
    public AFc1pSDK component1;

    @NotNull
    public AFg1rSDK component2;

    @NotNull
    public Executor component3;

    @NotNull
    public AFc1gSDK component4;

    @NotNull
    public AFf1cSDK copy;

    @NotNull
    public Function1<AFe1uSDK, Unit> toString;

    public static final class AFa1zSDK implements OutcomeReceiver<Object, Exception> {
        private /* synthetic */ G7.C getCurrencyIso4217Code;
        private /* synthetic */ AFe1aSDK getMediationNetwork;
        private /* synthetic */ CountDownLatch getMonetizationNetwork;

        AFa1zSDK(G7.C c5, CountDownLatch countDownLatch, AFe1aSDK aFe1aSDK) {
            this.getCurrencyIso4217Code = c5;
            this.getMonetizationNetwork = countDownLatch;
            this.getMediationNetwork = aFe1aSDK;
        }

        @Override // android.os.OutcomeReceiver
        public final /* synthetic */ void onError(Exception exc) {
            Exception exc2 = exc;
            Intrinsics.checkNotNullParameter(exc2, "");
            AFe1aSDK.AFAdRevenueData(exc2);
            this.getMonetizationNetwork.countDown();
        }

        @Override // android.os.OutcomeReceiver
        public final void onResult(@NotNull Object obj) {
            Intrinsics.checkNotNullParameter(obj, "");
            this.getCurrencyIso4217Code.a = AFe1uSDK.SUCCESS;
            AFLogger.INSTANCE.d(AFg1cSDK.PRIVACY_SANDBOX, "Privacy Sandbox trigger has been registered successfully. ", true);
            this.getMonetizationNetwork.countDown();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AFe1aSDK(@NotNull AFe1rSDK aFe1rSDK, @NotNull Executor executor, @NotNull AFc1pSDK aFc1pSDK, @NotNull AFc1gSDK aFc1gSDK, @NotNull AFg1rSDK aFg1rSDK, @NotNull AFf1cSDK aFf1cSDK, @NotNull Function1<? super AFe1uSDK, Unit> function1) {
        super(AFe1mSDK.REGISTER_TRIGGER, new AFe1mSDK[]{AFe1mSDK.RC_CDN, AFe1mSDK.FETCH_ADVERTISING_ID}, null);
        Intrinsics.checkNotNullParameter(aFe1rSDK, "");
        Intrinsics.checkNotNullParameter(executor, "");
        Intrinsics.checkNotNullParameter(aFc1pSDK, "");
        Intrinsics.checkNotNullParameter(aFc1gSDK, "");
        Intrinsics.checkNotNullParameter(aFg1rSDK, "");
        Intrinsics.checkNotNullParameter(aFf1cSDK, "");
        Intrinsics.checkNotNullParameter(function1, "");
        this.areAllFieldsValid = aFe1rSDK;
        this.component3 = executor;
        this.component1 = aFc1pSDK;
        this.component4 = aFc1gSDK;
        this.component2 = aFg1rSDK;
        this.copy = aFf1cSDK;
        this.toString = function1;
        if (aFe1rSDK instanceof AFe1rSDK.AFa1uSDK) {
            this.getMediationNetwork.add(AFe1mSDK.CONVERSION);
        }
        if (this.areAllFieldsValid instanceof AFe1rSDK.AFa1tSDK) {
            this.getRevenue.add(AFe1mSDK.CONVERSION);
        }
        if (this.areAllFieldsValid instanceof AFe1rSDK.AFa1ySDK) {
            this.getRevenue.add(AFe1mSDK.INAPP);
        }
    }

    @Override // com.appsflyer.internal.AFe1lSDK
    public final boolean AFAdRevenueData() {
        return false;
    }

    @Override // com.appsflyer.internal.AFe1lSDK
    public final long getCurrencyIso4217Code() {
        return 20000L;
    }

    @Override // com.appsflyer.internal.AFe1lSDK
    @SuppressLint({"NewApi"})
    @NotNull
    public final AFe1uSDK getMediationNetwork() {
        Object systemService;
        G7.C c5 = new G7.C();
        c5.a = AFe1uSDK.FAILURE;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        try {
            Context context = this.component4.getRevenue;
            if (context != null) {
                systemService = context.getSystemService((Class<Object>) androidx.privacysandbox.ads.adservices.measurement.e.a());
                MeasurementManager a5 = androidx.privacysandbox.ads.adservices.measurement.g.a(systemService);
                if (a5 != null) {
                    new AFj1eSDK(this.component1, null, 2, null);
                    Uri.Builder buildUpon = Uri.parse(AFj1eSDK.AFAdRevenueData()).buildUpon();
                    String component4 = this.component1.component4();
                    if (component4 == null) {
                        component4 = "";
                    }
                    Map m5 = kotlin.collections.F.m(new Pair[]{s7.u.a("event_name", this.areAllFieldsValid.getMediationNetwork), s7.u.a("app_id", this.component1.getRevenue.getRevenue.getPackageName()), s7.u.a("app_version", this.component1.n_().versionName), s7.u.a("sdk_version", AFc1pSDK.getCurrencyIso4217Code()), s7.u.a("api_version", AFc1pSDK.AFAdRevenueData()), s7.u.a("timestamp", String.valueOf(this.component2.getCurrencyIso4217Code())), s7.u.a("request_id", AFc1pSDK.getMonetizationNetwork()), s7.u.a("gaid", component4)});
                    String revenue = AFb1jSDK.getRevenue(this.component1.getMonetizationNetwork);
                    if (revenue != null) {
                        m5.put("appsflyer_id", revenue);
                    }
                    Long AFAdRevenueData = this.component2.AFAdRevenueData();
                    if (AFAdRevenueData != null) {
                        m5.put("install_time", String.valueOf(AFAdRevenueData.longValue()));
                    }
                    AFe1rSDK aFe1rSDK = this.areAllFieldsValid;
                    if (aFe1rSDK instanceof AFe1rSDK.AFa1ySDK) {
                        Float f5 = ((AFe1rSDK.AFa1ySDK) aFe1rSDK).getCurrencyIso4217Code;
                        if (f5 != null) {
                            m5.put("event_revenue", String.valueOf(f5.floatValue()));
                        }
                        Integer num = ((AFe1rSDK.AFa1ySDK) this.areAllFieldsValid).getRevenue;
                        if (num != null) {
                            m5.put("event_count", String.valueOf(num.intValue()));
                        }
                    }
                    for (Map.Entry entry : m5.entrySet()) {
                        buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                    }
                    Uri build = buildUpon.build();
                    Intrinsics.checkNotNullExpressionValue(build, "");
                    a5.registerTrigger(build, this.component3, R.s.a(new AFa1zSDK(c5, countDownLatch, this)));
                }
            }
            countDownLatch.await(4L, TimeUnit.SECONDS);
        } catch (InterruptedException unused) {
            c5.a = AFe1uSDK.TIMEOUT;
        } catch (Throwable th) {
            AFLogger.INSTANCE.e(AFg1cSDK.PRIVACY_SANDBOX, "Error occurred: " + th.getMessage(), th, false, false, false, true);
        }
        return (AFe1uSDK) c5.a;
    }

    @Override // com.appsflyer.internal.AFe1lSDK
    public final void getRevenue() {
        super.getRevenue();
        AFe1uSDK aFe1uSDK = this.AFAdRevenueData;
        if (aFe1uSDK != null) {
            this.toString.invoke(aFe1uSDK);
        }
    }

    public static final /* synthetic */ void AFAdRevenueData(Throwable th) {
        AFLogger.INSTANCE.e(AFg1cSDK.PRIVACY_SANDBOX, "Error occurred: " + th.getMessage(), th, false, false, false, true);
    }
}
