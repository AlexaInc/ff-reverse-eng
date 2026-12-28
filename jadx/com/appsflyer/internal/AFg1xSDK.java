package com.appsflyer.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.appsflyer.AFLogger;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFg1xSDK {

    @NotNull
    private final String AFAdRevenueData;

    @NotNull
    private final Map<String, Object> getMediationNetwork;
    private final PackageManager getMonetizationNetwork;

    public AFg1xSDK(@NotNull AFc1gSDK aFc1gSDK, @NotNull AFc1pSDK aFc1pSDK) {
        Intrinsics.checkNotNullParameter(aFc1gSDK, "");
        Intrinsics.checkNotNullParameter(aFc1pSDK, "");
        this.getMediationNetwork = new LinkedHashMap();
        Context context = aFc1gSDK.getRevenue;
        this.getMonetizationNetwork = context != null ? context.getPackageManager() : null;
        String packageName = aFc1pSDK.getRevenue.getRevenue.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "");
        this.AFAdRevenueData = packageName;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000b, code lost:
    
        r0 = r2.getInstallSourceInfo(r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.Map<java.lang.String, java.lang.Object> AFAdRevenueData() {
        /*
            r12 = this;
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.lang.String r0 = r12.AFAdRevenueData     // Catch: java.lang.Throwable -> L27
            android.content.pm.PackageManager r2 = r12.getMonetizationNetwork     // Catch: java.lang.Throwable -> L27
            if (r2 == 0) goto L51
            android.content.pm.InstallSourceInfo r0 = com.appsflyer.internal.y.a(r2, r0)     // Catch: java.lang.Throwable -> L27
            if (r0 == 0) goto L51
            java.lang.String r2 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)     // Catch: java.lang.Throwable -> L27
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> L27
            r2.<init>()     // Catch: java.lang.Throwable -> L27
            java.lang.String r3 = "initiating_package"
            java.lang.String r4 = com.appsflyer.internal.z.a(r0)     // Catch: java.lang.Throwable -> L27
            if (r4 == 0) goto L2a
            r2.put(r3, r4)     // Catch: java.lang.Throwable -> L27
            goto L2a
        L27:
            r0 = move-exception
            r5 = r0
            goto L41
        L2a:
            java.lang.String r3 = "installing_package"
            java.lang.String r4 = com.appsflyer.internal.A.a(r0)     // Catch: java.lang.Throwable -> L27
            if (r4 == 0) goto L35
            r2.put(r3, r4)     // Catch: java.lang.Throwable -> L27
        L35:
            java.lang.String r3 = "originating_package"
            java.lang.String r0 = com.appsflyer.internal.B.a(r0)     // Catch: java.lang.Throwable -> L27
            if (r0 == 0) goto L40
            r2.put(r3, r0)     // Catch: java.lang.Throwable -> L27
        L40:
            return r2
        L41:
            com.appsflyer.AFLogger r2 = com.appsflyer.AFLogger.INSTANCE
            com.appsflyer.internal.AFg1cSDK r3 = com.appsflyer.internal.AFg1cSDK.DEVICE_DATA
            r10 = 16
            r11 = 0
            java.lang.String r4 = "Failed to get the app install source info"
            r6 = 1
            r7 = 0
            r8 = 1
            r9 = 1
            com.appsflyer.internal.AFh1ySDK.e$default(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
        L51:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1xSDK.AFAdRevenueData():java.util.Map");
    }

    @NotNull
    public final Map<String, Object> getCurrencyIso4217Code() {
        String installerPackageName;
        if (this.getMediationNetwork.isEmpty()) {
            try {
                PackageManager packageManager = this.getMonetizationNetwork;
                if (packageManager != null && (installerPackageName = packageManager.getInstallerPackageName(this.AFAdRevenueData)) != null) {
                    this.getMediationNetwork.put("installer_package", installerPackageName);
                }
            } catch (Exception e5) {
                AFLogger.afErrorLog("Exception while getting the app's installer package. ", e5);
            }
            if (Build.VERSION.SDK_INT >= 30) {
                this.getMediationNetwork.put("install_source_info", AFAdRevenueData());
            }
        }
        return this.getMediationNetwork;
    }
}
