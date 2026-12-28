package com.appsflyer.internal;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFb1sSDK {

    @org.jetbrains.annotations.NotNull
    private final com.appsflyer.internal.AFh1jSDK AFAdRevenueData;

    public AFb1sSDK(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFh1jSDK aFh1jSDK) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFh1jSDK, "");
        this.AFAdRevenueData = aFh1jSDK;
    }

    public final void afInfoLog() {
        try {
            java.util.Map map = com.appsflyer.internal.AFa1jSDK.unregisterClient;
            java.lang.Object obj = map.get(-1660327767);
            if (obj == null) {
                obj = ((java.lang.Class) com.appsflyer.internal.AFa1jSDK.AFAdRevenueData(88 - android.view.View.MeasureSpec.getMode(0), (char) (1 - (android.os.SystemClock.elapsedRealtime() > 0L ? 1 : (android.os.SystemClock.elapsedRealtime() == 0L ? 0 : -1))), 35 - android.os.Process.getGidForName(""))).getDeclaredConstructor(null);
                map.put(-1660327767, obj);
            }
            java.lang.Object newInstance = ((java.lang.reflect.Constructor) obj).newInstance(null);
            java.lang.Object[] objArr = {this.AFAdRevenueData};
            java.lang.Object obj2 = map.get(290011790);
            if (obj2 == null) {
                obj2 = ((java.lang.Class) com.appsflyer.internal.AFa1jSDK.AFAdRevenueData((android.view.ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (android.view.ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 87, (char) android.widget.ExpandableListView.getPackedPositionGroup(0L), (android.view.ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (android.view.ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 35)).getMethod("getMonetizationNetwork", com.appsflyer.internal.AFh1jSDK.class);
                map.put(290011790, obj2);
            }
            ((java.lang.reflect.Method) obj2).invoke(newInstance, objArr);
        } catch (java.lang.Throwable th) {
            java.lang.Throwable cause = th.getCause();
            if (cause == null) {
                throw th;
            }
            throw cause;
        }
    }
}
