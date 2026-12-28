package com.appsflyer.internal;

import android.net.Uri;
import com.appsflyer.AFLogger;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFj1eSDK {

    @NotNull
    public static final String AFAdRevenueData;

    @NotNull
    public static final String areAllFieldsValid;

    @NotNull
    public static final String component1;

    @NotNull
    public static final String component2;

    @NotNull
    public static final String component3;

    @NotNull
    public static final String component4;

    @NotNull
    private static final String copydefault;

    @NotNull
    public static final String getCurrencyIso4217Code;

    @NotNull
    public static final String getMediationNetwork;

    @NotNull
    public static final AFa1vSDK getRevenue = new AFa1vSDK(null);

    @NotNull
    public final AFk1ySDK getMonetizationNetwork;

    @NotNull
    private final AFc1pSDK toString;

    @Metadata
    public static final class AFa1vSDK {
        private AFa1vSDK() {
        }

        public /* synthetic */ AFa1vSDK(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        String str = AFa1uSDK.AFAdRevenueData + "/androidevent?app_id=";
        copydefault = str;
        AFAdRevenueData = "https://%sattr.%s/api/v" + str;
        getCurrencyIso4217Code = "https://%sadrevenue.%s/api/v2/generic/v6.17.3/android?app_id=";
        getMediationNetwork = "https://%sconversions.%s/api/v" + str;
        component2 = "https://%slaunches.%s/api/v" + str;
        areAllFieldsValid = "https://%sinapps.%s/api/v" + str;
        component1 = "https://%sregister.%s/api/v" + str;
        component4 = "https://%svalidate.%s/api/v" + str;
        component3 = "https://%smonitorsdk.%s/api/remote-debug/v2.0?app_id=";
    }

    private AFj1eSDK(@NotNull AFc1pSDK aFc1pSDK, @NotNull AFk1ySDK aFk1ySDK) {
        Intrinsics.checkNotNullParameter(aFc1pSDK, "");
        Intrinsics.checkNotNullParameter(aFk1ySDK, "");
        this.toString = aFc1pSDK;
        this.getMonetizationNetwork = aFk1ySDK;
    }

    @NotNull
    public static String AFAdRevenueData() {
        return "https://privacy-sandbox.appsflyersdk.com/api/trigger";
    }

    public static String getMediationNetwork(String str, boolean z5) {
        return str + (!z5 ? "&buildnumber=6.17.3" : "");
    }

    @NotNull
    public final String getMonetizationNetwork(String str, String str2) {
        String packageName = this.toString.getRevenue.getRevenue.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "");
        String areAllFieldsValid2 = this.toString.areAllFieldsValid();
        if (areAllFieldsValid2 != null && !StringsKt.b0(areAllFieldsValid2)) {
            areAllFieldsValid2 = "-" + StringsKt.M0(areAllFieldsValid2).toString();
        }
        if (areAllFieldsValid2 == null) {
            areAllFieldsValid2 = "";
        }
        String obj = StringsKt.M0(areAllFieldsValid2).toString();
        Uri.Builder appendPath = Uri.parse(this.getMonetizationNetwork.getCurrencyIso4217Code("https://%sdlsdk.%s/v1.0/android/")).buildUpon().appendPath(packageName + obj);
        Intrinsics.checkNotNullExpressionValue(appendPath, "");
        if (str == null || str2 == null) {
            String str3 = str == null ? "devKey" : "timestamp";
            AFLogger.INSTANCE.e(AFg1cSDK.GENERAL, str3 + " is null at attempt to generate ddl event url", new IllegalStateException(str3 + " is null"), true, false, false, true);
        } else {
            appendPath.appendQueryParameter("af_sig", AFj1bSDK.getRevenue(str2 + str, str));
        }
        String obj2 = appendPath.appendQueryParameter("sdk_version", AFa1uSDK.AFAdRevenueData).build().toString();
        Intrinsics.checkNotNullExpressionValue(obj2, "");
        return obj2;
    }

    public final String getRevenue(String str) {
        return str + this.toString.getRevenue.getRevenue.getPackageName();
    }

    public /* synthetic */ AFj1eSDK(AFc1pSDK aFc1pSDK, AFk1ySDK aFk1ySDK, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(aFc1pSDK, (i5 & 2) != 0 ? new AFk1wSDK() : aFk1ySDK);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AFj1eSDK(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFc1pSDK r3) {
        /*
            r2 = this;
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r0 = 0
            r1 = 2
            r2.<init>(r3, r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFj1eSDK.<init>(com.appsflyer.internal.AFc1pSDK):void");
    }

    public final String getMonetizationNetwork(String str, boolean z5) {
        String str2;
        if (z5) {
            return str;
        }
        String areAllFieldsValid2 = this.toString.areAllFieldsValid();
        if (areAllFieldsValid2 != null) {
            str2 = "&channel=" + areAllFieldsValid2;
        } else {
            str2 = null;
        }
        if (str2 == null) {
            str2 = "";
        }
        return str + str2;
    }
}
