package e2;

import android.content.SharedPreferences;
import android.view.View;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.F;
import kotlin.jvm.internal.Intrinsics;
import n2.W;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b {

    /* renamed from: c, reason: collision with root package name */
    private static SharedPreferences f18423c;

    /* renamed from: a, reason: collision with root package name */
    public static final b f18421a = new b();

    /* renamed from: b, reason: collision with root package name */
    private static final Map f18422b = new LinkedHashMap();

    /* renamed from: d, reason: collision with root package name */
    private static final AtomicBoolean f18424d = new AtomicBoolean(false);

    private b() {
    }

    public static final void a(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "pathID");
        Intrinsics.checkNotNullParameter(str2, "predictedEvent");
        if (!f18424d.get()) {
            f18421a.c();
        }
        Map map = f18422b;
        map.put(str, str2);
        SharedPreferences sharedPreferences = f18423c;
        if (sharedPreferences == null) {
            Intrinsics.q("shardPreferences");
            sharedPreferences = null;
        }
        sharedPreferences.edit().putString("SUGGESTED_EVENTS_HISTORY", W.m0(F.t(map))).apply();
    }

    public static final String b(View view, String str) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(str, "text");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("text", str);
            JSONArray jSONArray = new JSONArray();
            while (view != null) {
                jSONArray.put(view.getClass().getSimpleName());
                view = W1.f.j(view);
            }
            jSONObject.put("classname", jSONArray);
        } catch (JSONException unused) {
        }
        return W.I0(jSONObject.toString());
    }

    private final void c() {
        AtomicBoolean atomicBoolean = f18424d;
        if (atomicBoolean.get()) {
            return;
        }
        SharedPreferences sharedPreferences = com.facebook.e.l().getSharedPreferences("com.facebook.internal.SUGGESTED_EVENTS_HISTORY", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        f18423c = sharedPreferences;
        Map map = f18422b;
        if (sharedPreferences == null) {
            Intrinsics.q("shardPreferences");
            sharedPreferences = null;
        }
        String string = sharedPreferences.getString("SUGGESTED_EVENTS_HISTORY", "");
        map.putAll(W.i0(string != null ? string : ""));
        atomicBoolean.set(true);
    }

    public static final String d(String str) {
        Intrinsics.checkNotNullParameter(str, "pathID");
        Map map = f18422b;
        if (map.containsKey(str)) {
            return (String) map.get(str);
        }
        return null;
    }
}
