package V1;

import G7.G;
import V1.m;
import android.app.Activity;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Bundle;
import com.facebook.GraphRequest;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import n2.C2200A;
import n2.C2215b;
import n2.C2235w;
import n2.W;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class e {

    /* renamed from: c, reason: collision with root package name */
    private static SensorManager f2945c;

    /* renamed from: d, reason: collision with root package name */
    private static l f2946d;

    /* renamed from: e, reason: collision with root package name */
    private static String f2947e;

    /* renamed from: h, reason: collision with root package name */
    private static volatile boolean f2950h;

    /* renamed from: a, reason: collision with root package name */
    public static final e f2943a = new e();

    /* renamed from: b, reason: collision with root package name */
    private static final m f2944b = new m();

    /* renamed from: f, reason: collision with root package name */
    private static final AtomicBoolean f2948f = new AtomicBoolean(true);

    /* renamed from: g, reason: collision with root package name */
    private static final AtomicBoolean f2949g = new AtomicBoolean(false);

    private e() {
    }

    private final void c(final String str) {
        if (f2950h) {
            return;
        }
        f2950h = true;
        com.facebook.e.t().execute(new Runnable() { // from class: V1.d
            @Override // java.lang.Runnable
            public final void run() {
                e.d(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(String str) {
        Bundle bundle = new Bundle();
        C2215b e5 = C2215b.f22468f.e(com.facebook.e.l());
        JSONArray jSONArray = new JSONArray();
        String str2 = Build.MODEL;
        if (str2 == null) {
            str2 = "";
        }
        jSONArray.put(str2);
        if ((e5 != null ? e5.h() : null) != null) {
            jSONArray.put(e5.h());
        } else {
            jSONArray.put("");
        }
        jSONArray.put("0");
        jSONArray.put(a2.g.f() ? "1" : "0");
        Locale A5 = W.A();
        jSONArray.put(A5.getLanguage() + "_" + A5.getCountry());
        String jSONArray2 = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(jSONArray2, "toString(...)");
        bundle.putString("device_session_id", g());
        bundle.putString("extinfo", jSONArray2);
        GraphRequest.c cVar = GraphRequest.f11045n;
        G g5 = G.a;
        String format = String.format(Locale.US, "%s/app_indexing_session", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(locale, format, *args)");
        JSONObject c5 = cVar.B(null, format, bundle, null).k().c();
        AtomicBoolean atomicBoolean = f2949g;
        atomicBoolean.set(c5 != null && c5.optBoolean("is_app_indexing_enabled", false));
        if (atomicBoolean.get()) {
            l lVar = f2946d;
            if (lVar != null) {
                lVar.h();
            }
        } else {
            f2947e = null;
        }
        f2950h = false;
    }

    public static final void e() {
        f2948f.set(false);
    }

    public static final void f() {
        f2948f.set(true);
    }

    public static final String g() {
        if (f2947e == null) {
            f2947e = UUID.randomUUID().toString();
        }
        String str = f2947e;
        Intrinsics.d(str, "null cannot be cast to non-null type kotlin.String");
        return str;
    }

    public static final boolean h() {
        return f2949g.get();
    }

    private final boolean i() {
        return false;
    }

    public static final void j(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        g.f2952f.a().f(activity);
    }

    public static final void k(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (f2948f.get()) {
            g.f2952f.a().h(activity);
            l lVar = f2946d;
            if (lVar != null) {
                lVar.l();
            }
            SensorManager sensorManager = f2945c;
            if (sensorManager != null) {
                sensorManager.unregisterListener(f2944b);
            }
        }
    }

    public static final void l(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (f2948f.get()) {
            g.f2952f.a().e(activity);
            Context applicationContext = activity.getApplicationContext();
            final String m5 = com.facebook.e.m();
            final C2235w f5 = C2200A.f(m5);
            if ((f5 != null && f5.b()) || f2943a.i()) {
                SensorManager sensorManager = (SensorManager) applicationContext.getSystemService("sensor");
                if (sensorManager == null) {
                    return;
                }
                f2945c = sensorManager;
                Sensor defaultSensor = sensorManager.getDefaultSensor(1);
                l lVar = new l(activity);
                f2946d = lVar;
                m mVar = f2944b;
                mVar.a(new m.b() { // from class: V1.c
                    @Override // V1.m.b
                    public final void a() {
                        e.m(C2235w.this, m5);
                    }
                });
                sensorManager.registerListener(mVar, defaultSensor, 2);
                if (f5 != null && f5.b()) {
                    lVar.h();
                }
            }
            e eVar = f2943a;
            if (!eVar.i() || f2949g.get()) {
                return;
            }
            eVar.c(m5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(C2235w c2235w, String str) {
        Intrinsics.checkNotNullParameter(str, "$appId");
        boolean z5 = c2235w != null && c2235w.b();
        boolean s5 = com.facebook.e.s();
        if (z5 && s5) {
            f2943a.c(str);
        }
    }

    public static final void n(boolean z5) {
        f2949g.set(z5);
    }
}
