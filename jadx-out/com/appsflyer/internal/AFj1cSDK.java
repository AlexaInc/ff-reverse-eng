package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFj1cSDK {
    private static final java.util.List<java.lang.Object> AFAdRevenueData(org.json.JSONArray jSONArray) {
        kotlin.ranges.IntRange k9 = kotlin.ranges.d.k(0, jSONArray.length());
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.v(k9, 10));
        java.util.Iterator it = k9.iterator();
        while (it.hasNext()) {
            java.lang.Object obj = jSONArray.get(((kotlin.collections.E) it).a());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(obj, "");
            arrayList.add(AFAdRevenueData(obj));
        }
        return arrayList;
    }

    @org.jetbrains.annotations.NotNull
    public static final java.util.Map<java.lang.String, java.lang.Object> getRevenue(@org.jetbrains.annotations.NotNull org.json.JSONObject jSONObject) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(jSONObject, "");
        java.util.Iterator<java.lang.String> keys = jSONObject.keys();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(keys, "");
        kotlin.sequences.Sequence d9 = M7.i.d(keys);
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        for (java.lang.Object obj : d9) {
            java.lang.Object obj2 = jSONObject.get((java.lang.String) obj);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(obj2, "");
            linkedHashMap.put(obj, AFAdRevenueData(obj2));
        }
        return linkedHashMap;
    }

    private static final java.lang.Object AFAdRevenueData(java.lang.Object obj) {
        if (obj instanceof org.json.JSONArray) {
            return AFAdRevenueData((org.json.JSONArray) obj);
        }
        if (obj instanceof org.json.JSONObject) {
            return getRevenue((org.json.JSONObject) obj);
        }
        if (kotlin.jvm.internal.Intrinsics.a(obj, org.json.JSONObject.NULL)) {
            return null;
        }
        return obj;
    }
}
