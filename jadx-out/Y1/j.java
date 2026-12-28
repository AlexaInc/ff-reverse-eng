package Y1;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class j {

    /* renamed from: b, reason: collision with root package name */
    private static android.content.SharedPreferences f5822b;

    /* renamed from: a, reason: collision with root package name */
    public static final Y1.j f5821a = new Y1.j();

    /* renamed from: c, reason: collision with root package name */
    private static final java.util.Set f5823c = new java.util.concurrent.CopyOnWriteArraySet();

    /* renamed from: d, reason: collision with root package name */
    private static final java.util.Map f5824d = new j$.util.concurrent.ConcurrentHashMap();

    private j() {
    }

    public static final boolean d() {
        f5821a.g();
        long currentTimeMillis = java.lang.System.currentTimeMillis() / 1000;
        android.content.SharedPreferences sharedPreferences = f5822b;
        android.content.SharedPreferences sharedPreferences2 = null;
        if (sharedPreferences == null) {
            kotlin.jvm.internal.Intrinsics.q("sharedPreferences");
            sharedPreferences = null;
        }
        long j9 = sharedPreferences.getLong("LAST_QUERY_PURCHASE_HISTORY_TIME", 0L);
        if (j9 != 0 && currentTimeMillis - j9 < 86400) {
            return false;
        }
        android.content.SharedPreferences sharedPreferences3 = f5822b;
        if (sharedPreferences3 == null) {
            kotlin.jvm.internal.Intrinsics.q("sharedPreferences");
        } else {
            sharedPreferences2 = sharedPreferences3;
        }
        sharedPreferences2.edit().putLong("LAST_QUERY_PURCHASE_HISTORY_TIME", currentTimeMillis).apply();
        return true;
    }

    public static final void e(java.util.Map purchaseDetailsMap, java.util.Map skuDetailsMap) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(purchaseDetailsMap, "purchaseDetailsMap");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(skuDetailsMap, "skuDetailsMap");
        Y1.j jVar = f5821a;
        jVar.g();
        jVar.f(jVar.c(jVar.a(purchaseDetailsMap), skuDetailsMap));
    }

    private final void f(java.util.Map map) {
        for (java.util.Map.Entry entry : map.entrySet()) {
            java.lang.String str = (java.lang.String) entry.getKey();
            java.lang.String str2 = (java.lang.String) entry.getValue();
            if (str != null && str2 != null) {
                a2.i.f(str, str2, false);
            }
        }
    }

    private final void g() {
        android.content.SharedPreferences sharedPreferences = com.facebook.e.l().getSharedPreferences("com.facebook.internal.SKU_DETAILS", 0);
        android.content.SharedPreferences sharedPreferences2 = com.facebook.e.l().getSharedPreferences("com.facebook.internal.PURCHASE", 0);
        if (sharedPreferences.contains("LAST_CLEARED_TIME")) {
            sharedPreferences.edit().clear().apply();
            sharedPreferences2.edit().clear().apply();
        }
        android.content.SharedPreferences sharedPreferences3 = com.facebook.e.l().getSharedPreferences("com.facebook.internal.iap.PRODUCT_DETAILS", 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sharedPreferences3, "getSharedPreferences(...)");
        f5822b = sharedPreferences3;
        java.util.Set set = f5823c;
        if (sharedPreferences3 == null) {
            kotlin.jvm.internal.Intrinsics.q("sharedPreferences");
            sharedPreferences3 = null;
        }
        java.util.Set<java.lang.String> stringSet = sharedPreferences3.getStringSet("PURCHASE_DETAILS_SET", new java.util.HashSet());
        if (stringSet == null) {
            stringSet = new java.util.HashSet<>();
        }
        set.addAll(stringSet);
        java.util.Iterator it = set.iterator();
        while (it.hasNext()) {
            java.util.List split$default = kotlin.text.StringsKt.split$default((java.lang.String) it.next(), new java.lang.String[]{";"}, false, 2, 2, null);
            f5824d.put(split$default.get(0), java.lang.Long.valueOf(java.lang.Long.parseLong((java.lang.String) split$default.get(1))));
        }
        b();
    }

    public final java.util.Map a(java.util.Map purchaseDetailsMap) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(purchaseDetailsMap, "purchaseDetailsMap");
        long currentTimeMillis = java.lang.System.currentTimeMillis() / 1000;
        for (java.util.Map.Entry entry : kotlin.collections.F.t(purchaseDetailsMap).entrySet()) {
            java.lang.String str = (java.lang.String) entry.getKey();
            org.json.JSONObject jSONObject = (org.json.JSONObject) entry.getValue();
            try {
                if (jSONObject.has("purchaseToken")) {
                    java.lang.String string = jSONObject.getString("purchaseToken");
                    if (f5824d.containsKey(string)) {
                        purchaseDetailsMap.remove(str);
                    } else {
                        f5823c.add(string + ";" + currentTimeMillis);
                    }
                }
            } catch (java.lang.Exception unused) {
            }
        }
        android.content.SharedPreferences sharedPreferences = f5822b;
        if (sharedPreferences == null) {
            kotlin.jvm.internal.Intrinsics.q("sharedPreferences");
            sharedPreferences = null;
        }
        sharedPreferences.edit().putStringSet("PURCHASE_DETAILS_SET", f5823c).apply();
        return new java.util.HashMap(purchaseDetailsMap);
    }

    public final void b() {
        long currentTimeMillis = java.lang.System.currentTimeMillis() / 1000;
        android.content.SharedPreferences sharedPreferences = f5822b;
        android.content.SharedPreferences sharedPreferences2 = null;
        if (sharedPreferences == null) {
            kotlin.jvm.internal.Intrinsics.q("sharedPreferences");
            sharedPreferences = null;
        }
        long j9 = sharedPreferences.getLong("LAST_CLEARED_TIME", 0L);
        if (j9 == 0) {
            android.content.SharedPreferences sharedPreferences3 = f5822b;
            if (sharedPreferences3 == null) {
                kotlin.jvm.internal.Intrinsics.q("sharedPreferences");
            } else {
                sharedPreferences2 = sharedPreferences3;
            }
            sharedPreferences2.edit().putLong("LAST_CLEARED_TIME", currentTimeMillis).apply();
            return;
        }
        if (currentTimeMillis - j9 > 604800) {
            for (java.util.Map.Entry entry : kotlin.collections.F.t(f5824d).entrySet()) {
                java.lang.String str = (java.lang.String) entry.getKey();
                long longValue = ((java.lang.Number) entry.getValue()).longValue();
                if (currentTimeMillis - longValue > 86400) {
                    f5823c.remove(str + ";" + longValue);
                    f5824d.remove(str);
                }
            }
            android.content.SharedPreferences sharedPreferences4 = f5822b;
            if (sharedPreferences4 == null) {
                kotlin.jvm.internal.Intrinsics.q("sharedPreferences");
            } else {
                sharedPreferences2 = sharedPreferences4;
            }
            sharedPreferences2.edit().putStringSet("PURCHASE_DETAILS_SET", f5823c).putLong("LAST_CLEARED_TIME", currentTimeMillis).apply();
        }
    }

    public final java.util.Map c(java.util.Map purchaseDetailsMap, java.util.Map skuDetailsMap) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(purchaseDetailsMap, "purchaseDetailsMap");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(skuDetailsMap, "skuDetailsMap");
        long currentTimeMillis = java.lang.System.currentTimeMillis() / 1000;
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        for (java.util.Map.Entry entry : purchaseDetailsMap.entrySet()) {
            java.lang.String str = (java.lang.String) entry.getKey();
            org.json.JSONObject jSONObject = (org.json.JSONObject) entry.getValue();
            org.json.JSONObject jSONObject2 = (org.json.JSONObject) skuDetailsMap.get(str);
            if (jSONObject != null && jSONObject.has("purchaseTime")) {
                try {
                    if (currentTimeMillis - (jSONObject.getLong("purchaseTime") / 1000) <= 86400 && jSONObject2 != null) {
                        java.lang.String jSONObject3 = jSONObject.toString();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(jSONObject3, "toString(...)");
                        java.lang.String jSONObject4 = jSONObject2.toString();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(jSONObject4, "toString(...)");
                        linkedHashMap.put(jSONObject3, jSONObject4);
                    }
                } catch (java.lang.Exception unused) {
                }
            }
        }
        return linkedHashMap;
    }
}
