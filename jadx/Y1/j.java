package Y1;

import android.content.SharedPreferences;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class j {

    /* renamed from: b, reason: collision with root package name */
    private static SharedPreferences f3568b;

    /* renamed from: a, reason: collision with root package name */
    public static final j f3567a = new j();

    /* renamed from: c, reason: collision with root package name */
    private static final Set f3569c = new CopyOnWriteArraySet();

    /* renamed from: d, reason: collision with root package name */
    private static final Map f3570d = new ConcurrentHashMap();

    private j() {
    }

    public static final boolean d() {
        f3567a.g();
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        SharedPreferences sharedPreferences = f3568b;
        SharedPreferences sharedPreferences2 = null;
        if (sharedPreferences == null) {
            Intrinsics.q("sharedPreferences");
            sharedPreferences = null;
        }
        long j5 = sharedPreferences.getLong("LAST_QUERY_PURCHASE_HISTORY_TIME", 0L);
        if (j5 != 0 && currentTimeMillis - j5 < 86400) {
            return false;
        }
        SharedPreferences sharedPreferences3 = f3568b;
        if (sharedPreferences3 == null) {
            Intrinsics.q("sharedPreferences");
        } else {
            sharedPreferences2 = sharedPreferences3;
        }
        sharedPreferences2.edit().putLong("LAST_QUERY_PURCHASE_HISTORY_TIME", currentTimeMillis).apply();
        return true;
    }

    public static final void e(Map map, Map map2) {
        Intrinsics.checkNotNullParameter(map, "purchaseDetailsMap");
        Intrinsics.checkNotNullParameter(map2, "skuDetailsMap");
        j jVar = f3567a;
        jVar.g();
        jVar.f(jVar.c(jVar.a(map), map2));
    }

    private final void f(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (str != null && str2 != null) {
                a2.i.f(str, str2, false);
            }
        }
    }

    private final void g() {
        SharedPreferences sharedPreferences = com.facebook.e.l().getSharedPreferences("com.facebook.internal.SKU_DETAILS", 0);
        SharedPreferences sharedPreferences2 = com.facebook.e.l().getSharedPreferences("com.facebook.internal.PURCHASE", 0);
        if (sharedPreferences.contains("LAST_CLEARED_TIME")) {
            sharedPreferences.edit().clear().apply();
            sharedPreferences2.edit().clear().apply();
        }
        SharedPreferences sharedPreferences3 = com.facebook.e.l().getSharedPreferences("com.facebook.internal.iap.PRODUCT_DETAILS", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences3, "getSharedPreferences(...)");
        f3568b = sharedPreferences3;
        Set set = f3569c;
        if (sharedPreferences3 == null) {
            Intrinsics.q("sharedPreferences");
            sharedPreferences3 = null;
        }
        Set<String> stringSet = sharedPreferences3.getStringSet("PURCHASE_DETAILS_SET", new HashSet());
        if (stringSet == null) {
            stringSet = new HashSet<>();
        }
        set.addAll(stringSet);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            List split$default = StringsKt.split$default((String) it.next(), new String[]{";"}, false, 2, 2, (Object) null);
            f3570d.put(split$default.get(0), Long.valueOf(Long.parseLong((String) split$default.get(1))));
        }
        b();
    }

    public final Map a(Map map) {
        Intrinsics.checkNotNullParameter(map, "purchaseDetailsMap");
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        for (Map.Entry entry : F.t(map).entrySet()) {
            String str = (String) entry.getKey();
            JSONObject jSONObject = (JSONObject) entry.getValue();
            try {
                if (jSONObject.has("purchaseToken")) {
                    String string = jSONObject.getString("purchaseToken");
                    if (f3570d.containsKey(string)) {
                        map.remove(str);
                    } else {
                        f3569c.add(string + ";" + currentTimeMillis);
                    }
                }
            } catch (Exception unused) {
            }
        }
        SharedPreferences sharedPreferences = f3568b;
        if (sharedPreferences == null) {
            Intrinsics.q("sharedPreferences");
            sharedPreferences = null;
        }
        sharedPreferences.edit().putStringSet("PURCHASE_DETAILS_SET", f3569c).apply();
        return new HashMap(map);
    }

    public final void b() {
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        SharedPreferences sharedPreferences = f3568b;
        SharedPreferences sharedPreferences2 = null;
        if (sharedPreferences == null) {
            Intrinsics.q("sharedPreferences");
            sharedPreferences = null;
        }
        long j5 = sharedPreferences.getLong("LAST_CLEARED_TIME", 0L);
        if (j5 == 0) {
            SharedPreferences sharedPreferences3 = f3568b;
            if (sharedPreferences3 == null) {
                Intrinsics.q("sharedPreferences");
            } else {
                sharedPreferences2 = sharedPreferences3;
            }
            sharedPreferences2.edit().putLong("LAST_CLEARED_TIME", currentTimeMillis).apply();
            return;
        }
        if (currentTimeMillis - j5 > 604800) {
            for (Map.Entry entry : F.t(f3570d).entrySet()) {
                String str = (String) entry.getKey();
                long longValue = ((Number) entry.getValue()).longValue();
                if (currentTimeMillis - longValue > 86400) {
                    f3569c.remove(str + ";" + longValue);
                    f3570d.remove(str);
                }
            }
            SharedPreferences sharedPreferences4 = f3568b;
            if (sharedPreferences4 == null) {
                Intrinsics.q("sharedPreferences");
            } else {
                sharedPreferences2 = sharedPreferences4;
            }
            sharedPreferences2.edit().putStringSet("PURCHASE_DETAILS_SET", f3569c).putLong("LAST_CLEARED_TIME", currentTimeMillis).apply();
        }
    }

    public final Map c(Map map, Map map2) {
        Intrinsics.checkNotNullParameter(map, "purchaseDetailsMap");
        Intrinsics.checkNotNullParameter(map2, "skuDetailsMap");
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            JSONObject jSONObject = (JSONObject) entry.getValue();
            JSONObject jSONObject2 = (JSONObject) map2.get(str);
            if (jSONObject != null && jSONObject.has("purchaseTime")) {
                try {
                    if (currentTimeMillis - (jSONObject.getLong("purchaseTime") / 1000) <= 86400 && jSONObject2 != null) {
                        String jSONObject3 = jSONObject.toString();
                        Intrinsics.checkNotNullExpressionValue(jSONObject3, "toString(...)");
                        String jSONObject4 = jSONObject2.toString();
                        Intrinsics.checkNotNullExpressionValue(jSONObject4, "toString(...)");
                        linkedHashMap.put(jSONObject3, jSONObject4);
                    }
                } catch (Exception unused) {
                }
            }
        }
        return linkedHashMap;
    }
}
