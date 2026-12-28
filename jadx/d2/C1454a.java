package d2;

import android.util.Log;
import com.facebook.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import n2.C2200A;
import n2.C2235w;
import n2.W;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: d2.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1454a {

    /* renamed from: b, reason: collision with root package name */
    private static boolean f18359b;

    /* renamed from: a, reason: collision with root package name */
    public static final C1454a f18358a = new C1454a();

    /* renamed from: c, reason: collision with root package name */
    private static final String f18360c = C1454a.class.getCanonicalName();

    /* renamed from: d, reason: collision with root package name */
    private static final List f18361d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    private static final Set f18362e = new CopyOnWriteArraySet();

    /* renamed from: d2.a$a, reason: collision with other inner class name */
    public static final class C0198a {

        /* renamed from: a, reason: collision with root package name */
        private String f18363a;

        /* renamed from: b, reason: collision with root package name */
        private Map f18364b;

        public C0198a(String str, Map map) {
            Intrinsics.checkNotNullParameter(str, "eventName");
            Intrinsics.checkNotNullParameter(map, "restrictiveParams");
            this.f18363a = str;
            this.f18364b = map;
        }

        public final String a() {
            return this.f18363a;
        }

        public final Map b() {
            return this.f18364b;
        }

        public final void c(Map map) {
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            this.f18364b = map;
        }
    }

    private C1454a() {
    }

    public static final void a() {
        f18359b = true;
        f18358a.c();
    }

    private final String b(String str, String str2) {
        try {
            ArrayList arrayList = new ArrayList(f18361d);
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                C0198a c0198a = (C0198a) obj;
                if (c0198a != null && Intrinsics.a(str, c0198a.a())) {
                    for (String str3 : c0198a.b().keySet()) {
                        if (Intrinsics.a(str2, str3)) {
                            return (String) c0198a.b().get(str3);
                        }
                    }
                }
            }
            return null;
        } catch (Exception e5) {
            Log.w(f18360c, "getMatchedRuleType failed", e5);
            return null;
        }
    }

    private final void c() {
        String j5;
        try {
            C2235w o5 = C2200A.o(e.m(), false);
            if (o5 == null || (j5 = o5.j()) == null || j5.length() == 0) {
                return;
            }
            JSONObject jSONObject = new JSONObject(j5);
            f18361d.clear();
            f18362e.clear();
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                if (jSONObject2 != null) {
                    JSONObject optJSONObject = jSONObject2.optJSONObject("restrictive_param");
                    Intrinsics.c(next);
                    C0198a c0198a = new C0198a(next, new HashMap());
                    if (optJSONObject != null) {
                        c0198a.c(W.o(optJSONObject));
                        f18361d.add(c0198a);
                    }
                    if (jSONObject2.has("process_event_name")) {
                        f18362e.add(c0198a.a());
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    private final boolean d(String str) {
        return f18362e.contains(str);
    }

    public static final String e(String str) {
        Intrinsics.checkNotNullParameter(str, "eventName");
        return (f18359b && f18358a.d(str)) ? "_removed_" : str;
    }

    public static final void f(Map map, String str) {
        Intrinsics.checkNotNullParameter(map, "parameters");
        Intrinsics.checkNotNullParameter(str, "eventName");
        if (f18359b) {
            HashMap hashMap = new HashMap();
            ArrayList arrayList = new ArrayList(map.keySet());
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                String str2 = (String) obj;
                String b5 = f18358a.b(str, str2);
                if (b5 != null) {
                    hashMap.put(str2, b5);
                    map.remove(str2);
                }
            }
            if (hashMap.isEmpty()) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry entry : hashMap.entrySet()) {
                    jSONObject.put((String) entry.getKey(), (String) entry.getValue());
                }
                map.put("_restrictedParams", jSONObject.toString());
            } catch (JSONException unused) {
            }
        }
    }
}
