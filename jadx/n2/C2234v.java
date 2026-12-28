package n2;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.facebook.GraphRequest;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import n2.C2234v;
import o2.C2255a;
import o2.C2256b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: n2.v, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2234v {

    /* renamed from: a, reason: collision with root package name */
    public static final C2234v f22623a = new C2234v();

    /* renamed from: b, reason: collision with root package name */
    private static final String f22624b = G7.D.b(C2234v.class).b();

    /* renamed from: c, reason: collision with root package name */
    private static final AtomicBoolean f22625c = new AtomicBoolean(false);

    /* renamed from: d, reason: collision with root package name */
    private static final ConcurrentLinkedQueue f22626d = new ConcurrentLinkedQueue();

    /* renamed from: e, reason: collision with root package name */
    private static final Map f22627e = new ConcurrentHashMap();

    /* renamed from: f, reason: collision with root package name */
    private static Long f22628f;

    /* renamed from: g, reason: collision with root package name */
    private static C2256b f22629g;

    /* renamed from: n2.v$a */
    public interface a {
        void a();
    }

    private C2234v() {
    }

    private final JSONObject c(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("platform", "android");
        bundle.putString("sdk_version", com.facebook.e.B());
        bundle.putString("fields", "gatekeepers");
        GraphRequest.c cVar = GraphRequest.f11045n;
        G7.G g5 = G7.G.a;
        String format = String.format("app/%s", Arrays.copyOf(new Object[]{"mobile_sdk_gk"}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
        GraphRequest x5 = cVar.x(null, format, null);
        x5.H(bundle);
        JSONObject d5 = x5.k().d();
        return d5 == null ? new JSONObject() : d5;
    }

    public static final boolean d(String str, String str2, boolean z5) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(str, "name");
        Map e5 = f22623a.e(str2);
        return (e5.containsKey(str) && (bool = (Boolean) e5.get(str)) != null) ? bool.booleanValue() : z5;
    }

    private final boolean f(Long l5) {
        return l5 != null && System.currentTimeMillis() - l5.longValue() < 3600000;
    }

    public static final synchronized void h(a aVar) {
        synchronized (C2234v.class) {
            if (aVar != null) {
                try {
                    f22626d.add(aVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
            final String m5 = com.facebook.e.m();
            C2234v c2234v = f22623a;
            if (c2234v.f(f22628f) && f22627e.containsKey(m5)) {
                c2234v.k();
                return;
            }
            final Context l5 = com.facebook.e.l();
            G7.G g5 = G7.G.a;
            final String format = String.format("com.facebook.internal.APP_GATEKEEPERS.%s", Arrays.copyOf(new Object[]{m5}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
            if (l5 == null) {
                return;
            }
            JSONObject jSONObject = null;
            String string = l5.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).getString(format, null);
            if (!W.d0(string)) {
                try {
                    jSONObject = new JSONObject(string);
                } catch (JSONException e5) {
                    W.j0("FacebookSDK", e5);
                }
                if (jSONObject != null) {
                    j(m5, jSONObject);
                }
            }
            Executor t5 = com.facebook.e.t();
            if (t5 == null) {
                return;
            }
            if (f22625c.compareAndSet(false, true)) {
                t5.execute(new Runnable() { // from class: n2.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        C2234v.i(m5, l5, format);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(String str, Context context, String str2) {
        Intrinsics.checkNotNullParameter(str, "$applicationId");
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(str2, "$gateKeepersKey");
        C2234v c2234v = f22623a;
        JSONObject c5 = c2234v.c(str);
        if (c5.length() != 0) {
            j(str, c5);
            context.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(str2, c5.toString()).apply();
            f22628f = Long.valueOf(System.currentTimeMillis());
        }
        c2234v.k();
        f22625c.set(false);
    }

    public static final synchronized JSONObject j(String str, JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONArray optJSONArray;
        synchronized (C2234v.class) {
            try {
                Intrinsics.checkNotNullParameter(str, "applicationId");
                jSONObject2 = (JSONObject) f22627e.get(str);
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                JSONObject optJSONObject = (jSONObject == null || (optJSONArray = jSONObject.optJSONArray("data")) == null) ? null : optJSONArray.optJSONObject(0);
                if (optJSONObject == null) {
                    optJSONObject = new JSONObject();
                }
                JSONArray optJSONArray2 = optJSONObject.optJSONArray("gatekeepers");
                if (optJSONArray2 == null) {
                    optJSONArray2 = new JSONArray();
                }
                int length = optJSONArray2.length();
                for (int i5 = 0; i5 < length; i5++) {
                    try {
                        JSONObject jSONObject3 = optJSONArray2.getJSONObject(i5);
                        jSONObject2.put(jSONObject3.getString("key"), jSONObject3.getBoolean("value"));
                    } catch (JSONException e5) {
                        W.j0("FacebookSDK", e5);
                    }
                }
                f22627e.put(str, jSONObject2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return jSONObject2;
    }

    private final void k() {
        Handler handler = new Handler(Looper.getMainLooper());
        while (true) {
            ConcurrentLinkedQueue concurrentLinkedQueue = f22626d;
            if (concurrentLinkedQueue.isEmpty()) {
                return;
            }
            final a aVar = (a) concurrentLinkedQueue.poll();
            if (aVar != null) {
                handler.post(new Runnable() { // from class: n2.u
                    @Override // java.lang.Runnable
                    public final void run() {
                        C2234v.l(C2234v.a.this);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(a aVar) {
        aVar.a();
    }

    public static final JSONObject m(String str, boolean z5) {
        Intrinsics.checkNotNullParameter(str, "applicationId");
        if (!z5) {
            Map map = f22627e;
            if (map.containsKey(str)) {
                JSONObject jSONObject = (JSONObject) map.get(str);
                return jSONObject == null ? new JSONObject() : jSONObject;
            }
        }
        JSONObject c5 = f22623a.c(str);
        Context l5 = com.facebook.e.l();
        G7.G g5 = G7.G.a;
        String format = String.format("com.facebook.internal.APP_GATEKEEPERS.%s", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
        l5.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(format, c5.toString()).apply();
        return j(str, c5);
    }

    public final Map e(String str) {
        g();
        if (str != null) {
            Map map = f22627e;
            if (map.containsKey(str)) {
                C2256b c2256b = f22629g;
                List<C2255a> a5 = c2256b != null ? c2256b.a(str) : null;
                if (a5 != null) {
                    HashMap hashMap = new HashMap();
                    for (C2255a c2255a : a5) {
                        hashMap.put(c2255a.a(), Boolean.valueOf(c2255a.b()));
                    }
                    return hashMap;
                }
                HashMap hashMap2 = new HashMap();
                JSONObject jSONObject = (JSONObject) map.get(str);
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    Intrinsics.c(next);
                    hashMap2.put(next, Boolean.valueOf(jSONObject.optBoolean(next)));
                }
                C2256b c2256b2 = f22629g;
                if (c2256b2 == null) {
                    c2256b2 = new C2256b();
                }
                ArrayList arrayList = new ArrayList(hashMap2.size());
                for (Map.Entry entry : hashMap2.entrySet()) {
                    arrayList.add(new C2255a((String) entry.getKey(), ((Boolean) entry.getValue()).booleanValue()));
                }
                c2256b2.b(str, arrayList);
                f22629g = c2256b2;
                return hashMap2;
            }
        }
        return new HashMap();
    }

    public final void g() {
        h(null);
    }
}
