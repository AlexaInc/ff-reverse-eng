package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFf1ySDK extends AFe1eSDK<String> {

    @NotNull
    public AFh1iSDK areAllFieldsValid;

    @NotNull
    private final AFc1pSDK copy;

    @NotNull
    private final AFc1gSDK copydefault;

    @NotNull
    private final AFi1jSDK equals;

    @NotNull
    private final AFg1rSDK hashCode;

    public /* synthetic */ AFf1ySDK(AFi1jSDK aFi1jSDK, AFc1pSDK aFc1pSDK, AFc1bSDK aFc1bSDK, AFg1rSDK aFg1rSDK, AFc1gSDK aFc1gSDK, AFh1iSDK aFh1iSDK, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(aFi1jSDK, aFc1pSDK, aFc1bSDK, aFg1rSDK, aFc1gSDK, (i5 & 32) != 0 ? new AFh1iSDK() : aFh1iSDK);
    }

    @Override // com.appsflyer.internal.AFe1eSDK, com.appsflyer.internal.AFe1lSDK
    public final boolean AFAdRevenueData() {
        return false;
    }

    @Override // com.appsflyer.internal.AFe1eSDK
    protected final AppsFlyerRequestListener areAllFieldsValid() {
        return null;
    }

    @Override // com.appsflyer.internal.AFe1eSDK
    protected final boolean copydefault() {
        return false;
    }

    @Override // com.appsflyer.internal.AFe1eSDK, com.appsflyer.internal.AFe1lSDK
    public final long getCurrencyIso4217Code() {
        return TimeUnit.MINUTES.toMillis(1L);
    }

    @Override // com.appsflyer.internal.AFe1eSDK
    protected final AFd1jSDK<String> getRevenue(@NotNull String str) {
        AFd1dSDK aFd1dSDK;
        String str2;
        LinkedHashMap linkedHashMap;
        Intrinsics.checkNotNullParameter(str, "");
        AFh1iSDK aFh1iSDK = this.areAllFieldsValid;
        Map<String, Object> map = aFh1iSDK.getCurrencyIso4217Code;
        Intrinsics.checkNotNullExpressionValue(map, "");
        map.put("app_id", this.copy.getRevenue.getRevenue.getPackageName());
        map.put("sdk_version", AFc1pSDK.getCurrencyIso4217Code());
        map.put("app_version_name", this.copy.n_().versionName);
        this.hashCode.getMediationNetwork(map);
        try {
            AFi1iSDK revenue = this.equals.getRevenue();
            if (revenue != null) {
                linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("pia_timestamp", Long.valueOf(revenue.getRevenue));
                linkedHashMap2.put("ttr_millis", Long.valueOf(revenue.getCurrencyIso4217Code));
                String str3 = revenue.getMonetizationNetwork;
                if (str3 != null) {
                    linkedHashMap2.put("pia_token", str3);
                }
                String str4 = revenue.getMediationNetwork;
                if (str4 != null) {
                    linkedHashMap2.put("error_code", str4);
                }
                linkedHashMap.put("pia", linkedHashMap2);
            } else {
                linkedHashMap = null;
            }
            if (linkedHashMap != null) {
                aFh1iSDK.getMonetizationNetwork(linkedHashMap);
            }
            if (!this.equals.getMediationNetwork()) {
                Map<String, Object> map2 = aFh1iSDK.getCurrencyIso4217Code;
                Intrinsics.checkNotNullExpressionValue(map2, "");
                AFj1aSDK.AFAdRevenueData(map2).put("pia_disabled", Boolean.TRUE);
            }
        } catch (Throwable th) {
            AFh1ySDK.e$default(AFLogger.INSTANCE, AFg1cSDK.PLAY_INTEGRITY_API, "Error while adding PIA data to payload", th, true, false, false, false, 96, null);
        }
        AFd1jSDK<String> AFAdRevenueData = ((AFe1eSDK) this).component1.AFAdRevenueData(this.areAllFieldsValid, ((AFe1eSDK) this).component2.getMediationNetwork(), this.copydefault);
        Map<String, Object> map3 = this.areAllFieldsValid.getCurrencyIso4217Code;
        Intrinsics.checkNotNullExpressionValue(map3, "");
        if (AFAdRevenueData != null && (aFd1dSDK = AFAdRevenueData.getRevenue) != null && (str2 = aFd1dSDK.getRevenue) != null) {
            JSONObject jSONObject = new JSONObject(map3);
            if (jSONObject.has("pia")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("pia");
                if (jSONObject2.has("pia_token")) {
                    jSONObject2.put("pia_token", AFg1bSDK.getMonetizationNetwork(jSONObject2.getString("pia_token")));
                }
            }
            AFg1bSDK.getMediationNetwork(toString() + ": preparing data: ", jSONObject);
            AFd1mSDK aFd1mSDK = this.component4;
            String jSONObject3 = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(jSONObject3, "");
            aFd1mSDK.getMonetizationNetwork(str2, jSONObject3);
        }
        return AFAdRevenueData;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private AFf1ySDK(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFi1jSDK r5, @org.jetbrains.annotations.NotNull com.appsflyer.internal.AFc1pSDK r6, @org.jetbrains.annotations.NotNull com.appsflyer.internal.AFc1bSDK r7, @org.jetbrains.annotations.NotNull com.appsflyer.internal.AFg1rSDK r8, @org.jetbrains.annotations.NotNull com.appsflyer.internal.AFc1gSDK r9, @org.jetbrains.annotations.NotNull com.appsflyer.internal.AFh1iSDK r10) {
        /*
            r4 = this;
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.appsflyer.internal.AFe1mSDK r0 = com.appsflyer.internal.AFe1mSDK.PLAY_INTEGRITY_API
            com.appsflyer.internal.AFe1mSDK r1 = com.appsflyer.internal.AFe1mSDK.CONVERSION
            r2 = 1
            com.appsflyer.internal.AFe1mSDK[] r2 = new com.appsflyer.internal.AFe1mSDK[r2]
            r3 = 0
            r2[r3] = r1
            java.lang.String r3 = "PIA"
            r4.<init>(r0, r2, r7, r3)
            r4.equals = r5
            r4.copy = r6
            r4.hashCode = r8
            r4.copydefault = r9
            r4.areAllFieldsValid = r10
            java.util.Set<com.appsflyer.internal.AFe1mSDK> r5 = r4.getMediationNetwork
            r5.add(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFf1ySDK.<init>(com.appsflyer.internal.AFi1jSDK, com.appsflyer.internal.AFc1pSDK, com.appsflyer.internal.AFc1bSDK, com.appsflyer.internal.AFg1rSDK, com.appsflyer.internal.AFc1gSDK, com.appsflyer.internal.AFh1iSDK):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AFf1ySDK(@NotNull AFi1jSDK aFi1jSDK, @NotNull AFc1pSDK aFc1pSDK, @NotNull AFc1bSDK aFc1bSDK, @NotNull AFg1rSDK aFg1rSDK, @NotNull AFc1gSDK aFc1gSDK) {
        this(aFi1jSDK, aFc1pSDK, aFc1bSDK, aFg1rSDK, aFc1gSDK, null, 32, null);
        Intrinsics.checkNotNullParameter(aFi1jSDK, "");
        Intrinsics.checkNotNullParameter(aFc1pSDK, "");
        Intrinsics.checkNotNullParameter(aFc1bSDK, "");
        Intrinsics.checkNotNullParameter(aFg1rSDK, "");
        Intrinsics.checkNotNullParameter(aFc1gSDK, "");
    }
}
