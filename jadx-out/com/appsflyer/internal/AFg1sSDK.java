package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public interface AFg1sSDK {

    public static final class AFa1uSDK {
        final java.lang.String AFAdRevenueData;
        final float getRevenue;

        public AFa1uSDK(float f9, java.lang.String str) {
            this.getRevenue = f9;
            this.AFAdRevenueData = str;
        }

        public final boolean equals(java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof com.appsflyer.internal.AFg1sSDK.AFa1uSDK)) {
                return false;
            }
            com.appsflyer.internal.AFg1sSDK.AFa1uSDK aFa1uSDK = (com.appsflyer.internal.AFg1sSDK.AFa1uSDK) obj;
            return java.lang.Float.compare(this.getRevenue, aFa1uSDK.getRevenue) == 0 && kotlin.jvm.internal.Intrinsics.a(this.AFAdRevenueData, aFa1uSDK.AFAdRevenueData);
        }

        public final int hashCode() {
            int floatToIntBits = java.lang.Float.floatToIntBits(this.getRevenue) * 31;
            java.lang.String str = this.AFAdRevenueData;
            return floatToIntBits + (str == null ? 0 : str.hashCode());
        }

        @org.jetbrains.annotations.NotNull
        public final java.lang.String toString() {
            return "BatteryData(level=" + this.getRevenue + ", charging=" + this.AFAdRevenueData + ")";
        }
    }

    @org.jetbrains.annotations.NotNull
    com.appsflyer.internal.AFg1sSDK.AFa1uSDK AFAdRevenueData(@org.jetbrains.annotations.NotNull android.content.Context context);
}
