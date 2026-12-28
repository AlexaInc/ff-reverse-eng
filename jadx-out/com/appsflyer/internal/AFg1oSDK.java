package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFg1oSDK implements com.appsflyer.internal.AFg1vSDK {

    @org.jetbrains.annotations.NotNull
    private java.util.Map<java.lang.String, java.lang.String> getRevenue = new java.util.LinkedHashMap();

    @Override // com.appsflyer.internal.AFg1vSDK
    @org.jetbrains.annotations.NotNull
    public final java.util.Map<java.lang.String, java.lang.String> getMediationNetwork(@org.jetbrains.annotations.NotNull android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "");
        if (this.getRevenue.isEmpty()) {
            android.content.res.Resources resources = context.getResources();
            android.util.DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            int i9 = resources.getConfiguration().screenLayout & 15;
            this.getRevenue.put("xdp", java.lang.String.valueOf(displayMetrics.xdpi));
            this.getRevenue.put("ydp", java.lang.String.valueOf(displayMetrics.ydpi));
            this.getRevenue.put("x_px", java.lang.String.valueOf(displayMetrics.widthPixels));
            this.getRevenue.put("y_px", java.lang.String.valueOf(displayMetrics.heightPixels));
            this.getRevenue.put("d_dpi", java.lang.String.valueOf(displayMetrics.densityDpi));
            this.getRevenue.put("size", java.lang.String.valueOf(i9));
        }
        return this.getRevenue;
    }
}
