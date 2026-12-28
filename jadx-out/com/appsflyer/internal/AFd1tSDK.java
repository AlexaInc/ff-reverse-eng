package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFd1tSDK {
    @org.jetbrains.annotations.NotNull
    public static final org.json.JSONArray AFAdRevenueData(@org.jetbrains.annotations.NotNull java.util.List<com.appsflyer.internal.AFc1cSDK> list) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "");
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.v(list, 10));
        java.util.Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((com.appsflyer.internal.AFc1cSDK) it.next()).AFAdRevenueData());
        }
        return new org.json.JSONArray((java.util.Collection) arrayList);
    }

    public static final boolean getMediationNetwork(@org.jetbrains.annotations.NotNull java.net.HttpURLConnection httpURLConnection) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(httpURLConnection, "");
        return httpURLConnection.getResponseCode() / 100 == 2;
    }
}
