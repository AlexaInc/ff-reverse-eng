package n2;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.GraphRequest;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import n2.C2200A;
import n2.C2228o;
import n2.C2235w;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: n2.A, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2200A {

    /* renamed from: a, reason: collision with root package name */
    public static final C2200A f22368a = new C2200A();

    /* renamed from: b, reason: collision with root package name */
    private static final String f22369b = C2200A.class.getSimpleName();

    /* renamed from: c, reason: collision with root package name */
    private static final List f22370c = CollectionsKt.n(new String[]{"supports_implicit_sdk_logging", "gdpv4_nux_content", "gdpv4_nux_enabled", "android_dialog_configs", "android_sdk_error_categories", "app_events_session_timeout", "app_events_feature_bitmask", "auto_event_mapping_android", "seamless_login", "smart_login_bookmark_icon_url", "smart_login_menu_icon_url", "restrictive_data_filter_params", "aam_rules", "suggested_events_setting", "protected_mode_rules"});

    /* renamed from: d, reason: collision with root package name */
    private static final Map f22371d = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    private static final AtomicReference f22372e = new AtomicReference(a.f22376a);

    /* renamed from: f, reason: collision with root package name */
    private static final ConcurrentLinkedQueue f22373f = new ConcurrentLinkedQueue();

    /* renamed from: g, reason: collision with root package name */
    private static boolean f22374g;

    /* renamed from: h, reason: collision with root package name */
    private static JSONArray f22375h;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: n2.A$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final a f22376a = new a("NOT_LOADED", 0);

        /* renamed from: b, reason: collision with root package name */
        public static final a f22377b = new a("LOADING", 1);

        /* renamed from: c, reason: collision with root package name */
        public static final a f22378c = new a("SUCCESS", 2);

        /* renamed from: d, reason: collision with root package name */
        public static final a f22379d = new a("ERROR", 3);

        /* renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ a[] f22380e;

        /* renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ y7.a f22381f;

        static {
            a[] a5 = a();
            f22380e = a5;
            f22381f = y7.b.a(a5);
        }

        private a(String str, int i5) {
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{f22376a, f22377b, f22378c, f22379d};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f22380e.clone();
        }
    }

    /* renamed from: n2.A$b */
    public interface b {
        void a();

        void b(C2235w c2235w);
    }

    private C2200A() {
    }

    public static final void d(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "callback");
        f22373f.add(bVar);
        g();
    }

    private final JSONObject e(String str) {
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(f22370c);
        bundle.putString("fields", TextUtils.join(",", arrayList));
        GraphRequest x5 = GraphRequest.f11045n.x(null, "app", null);
        x5.E(true);
        x5.H(bundle);
        JSONObject d5 = x5.k().d();
        return d5 == null ? new JSONObject() : d5;
    }

    public static final C2235w f(String str) {
        if (str != null) {
            return (C2235w) f22371d.get(str);
        }
        return null;
    }

    public static final void g() {
        final Context l5 = com.facebook.e.l();
        final String m5 = com.facebook.e.m();
        if (W.d0(m5)) {
            f22372e.set(a.f22379d);
            f22368a.l();
            return;
        }
        if (f22371d.containsKey(m5)) {
            f22372e.set(a.f22378c);
            f22368a.l();
            return;
        }
        AtomicReference atomicReference = f22372e;
        a aVar = a.f22376a;
        a aVar2 = a.f22377b;
        if (!k.b.a(atomicReference, aVar, aVar2) && !k.b.a(atomicReference, a.f22379d, aVar2)) {
            f22368a.l();
            return;
        }
        G7.G g5 = G7.G.a;
        final String format = String.format("com.facebook.internal.APP_SETTINGS.%s", Arrays.copyOf(new Object[]{m5}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
        com.facebook.e.t().execute(new Runnable() { // from class: n2.x
            @Override // java.lang.Runnable
            public final void run() {
                C2200A.h(l5, format, m5);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(Context context, String str, String str2) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(str, "$settingsKey");
        Intrinsics.checkNotNullParameter(str2, "$applicationId");
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.internal.preferences.APP_SETTINGS", 0);
        C2235w c2235w = null;
        String string = sharedPreferences.getString(str, null);
        if (!W.d0(string)) {
            if (string == null) {
                throw new IllegalStateException("Required value was null.");
            }
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException e5) {
                W.j0("FacebookSDK", e5);
                jSONObject = null;
            }
            if (jSONObject != null) {
                c2235w = f22368a.i(str2, jSONObject);
            }
        }
        C2200A c2200a = f22368a;
        JSONObject e6 = c2200a.e(str2);
        if (e6 != null) {
            c2200a.i(str2, e6);
            sharedPreferences.edit().putString(str, e6.toString()).apply();
        }
        if (c2235w != null) {
            String k5 = c2235w.k();
            if (!f22374g && k5 != null && k5.length() > 0) {
                f22374g = true;
                Log.w(f22369b, k5);
            }
        }
        C2234v.m(str2, true);
        a2.i.d();
        f22372e.set(f22371d.containsKey(str2) ? a.f22378c : a.f22379d);
        c2200a.l();
    }

    private final Map j(JSONObject jSONObject) {
        JSONArray optJSONArray;
        HashMap hashMap = new HashMap();
        if (jSONObject != null && (optJSONArray = jSONObject.optJSONArray("data")) != null) {
            int length = optJSONArray.length();
            for (int i5 = 0; i5 < length; i5++) {
                C2235w.b.a aVar = C2235w.b.f22652e;
                JSONObject optJSONObject = optJSONArray.optJSONObject(i5);
                Intrinsics.checkNotNullExpressionValue(optJSONObject, "optJSONObject(...)");
                C2235w.b a5 = aVar.a(optJSONObject);
                if (a5 != null) {
                    String a6 = a5.a();
                    Map map = (Map) hashMap.get(a6);
                    if (map == null) {
                        map = new HashMap();
                        hashMap.put(a6, map);
                    }
                    map.put(a5.b(), a5);
                }
            }
        }
        return hashMap;
    }

    private final JSONArray k(JSONObject jSONObject, String str) {
        if (jSONObject != null) {
            return jSONObject.optJSONArray(str);
        }
        return null;
    }

    private final synchronized void l() {
        a aVar = (a) f22372e.get();
        if (a.f22376a != aVar && a.f22377b != aVar) {
            final C2235w c2235w = (C2235w) f22371d.get(com.facebook.e.m());
            Handler handler = new Handler(Looper.getMainLooper());
            if (a.f22379d == aVar) {
                while (true) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = f22373f;
                    if (concurrentLinkedQueue.isEmpty()) {
                        return;
                    }
                    final b bVar = (b) concurrentLinkedQueue.poll();
                    handler.post(new Runnable() { // from class: n2.y
                        @Override // java.lang.Runnable
                        public final void run() {
                            C2200A.m(C2200A.b.this);
                        }
                    });
                }
            } else {
                while (true) {
                    ConcurrentLinkedQueue concurrentLinkedQueue2 = f22373f;
                    if (concurrentLinkedQueue2.isEmpty()) {
                        return;
                    }
                    final b bVar2 = (b) concurrentLinkedQueue2.poll();
                    handler.post(new Runnable() { // from class: n2.z
                        @Override // java.lang.Runnable
                        public final void run() {
                            C2200A.n(C2200A.b.this, c2235w);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(b bVar) {
        bVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(b bVar, C2235w c2235w) {
        bVar.b(c2235w);
    }

    public static final C2235w o(String str, boolean z5) {
        Intrinsics.checkNotNullParameter(str, "applicationId");
        if (!z5) {
            Map map = f22371d;
            if (map.containsKey(str)) {
                return (C2235w) map.get(str);
            }
        }
        C2200A c2200a = f22368a;
        JSONObject e5 = c2200a.e(str);
        if (e5 == null) {
            return null;
        }
        C2235w i5 = c2200a.i(str, e5);
        if (Intrinsics.a(str, com.facebook.e.m())) {
            f22372e.set(a.f22378c);
            c2200a.l();
        }
        return i5;
    }

    public final C2235w i(String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(str, "applicationId");
        Intrinsics.checkNotNullParameter(jSONObject, "settingsJSON");
        JSONArray optJSONArray = jSONObject.optJSONArray("android_sdk_error_categories");
        C2228o.a aVar = C2228o.f22561g;
        C2228o a5 = aVar.a(optJSONArray);
        if (a5 == null) {
            a5 = aVar.b();
        }
        C2228o c2228o = a5;
        int optInt = jSONObject.optInt("app_events_feature_bitmask", 0);
        boolean z5 = (optInt & 8) != 0;
        boolean z6 = (optInt & 16) != 0;
        boolean z7 = (optInt & 32) != 0;
        boolean z8 = (optInt & 256) != 0;
        boolean z9 = (optInt & 16384) != 0;
        JSONArray optJSONArray2 = jSONObject.optJSONArray("auto_event_mapping_android");
        f22375h = optJSONArray2;
        if (optJSONArray2 != null && C2204E.b()) {
            W1.e.c(optJSONArray2 != null ? optJSONArray2.toString() : null);
        }
        boolean optBoolean = jSONObject.optBoolean("supports_implicit_sdk_logging", false);
        String optString = jSONObject.optString("gdpv4_nux_content", "");
        Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
        boolean optBoolean2 = jSONObject.optBoolean("gdpv4_nux_enabled", false);
        int optInt2 = jSONObject.optInt("app_events_session_timeout", a2.j.a());
        EnumSet a6 = O.f22439b.a(jSONObject.optLong("seamless_login"));
        Map j5 = j(jSONObject.optJSONObject("android_dialog_configs"));
        String optString2 = jSONObject.optString("smart_login_bookmark_icon_url");
        Intrinsics.checkNotNullExpressionValue(optString2, "optString(...)");
        String optString3 = jSONObject.optString("smart_login_menu_icon_url");
        Intrinsics.checkNotNullExpressionValue(optString3, "optString(...)");
        String optString4 = jSONObject.optString("sdk_update_message");
        Intrinsics.checkNotNullExpressionValue(optString4, "optString(...)");
        C2235w c2235w = new C2235w(optBoolean, optString, optBoolean2, optInt2, a6, j5, z5, c2228o, optString2, optString3, z6, z7, optJSONArray2, optString4, z8, z9, jSONObject.optString("aam_rules"), jSONObject.optString("suggested_events_setting"), jSONObject.optString("restrictive_data_filter_params"), k(jSONObject.optJSONObject("protected_mode_rules"), "standard_params"), k(jSONObject.optJSONObject("protected_mode_rules"), "maca_rules"));
        f22371d.put(str, c2235w);
        return c2235w;
    }
}
