package e2;

import android.app.Activity;
import b2.f;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import n2.C2200A;
import n2.C2235w;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f18427a = new e();

    /* renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f18428b = new AtomicBoolean(false);

    /* renamed from: c, reason: collision with root package name */
    private static final Set f18429c = new LinkedHashSet();

    /* renamed from: d, reason: collision with root package name */
    private static final Set f18430d = new LinkedHashSet();

    private e() {
    }

    public static final synchronized void b() {
        synchronized (e.class) {
            com.facebook.e.t().execute(new Runnable() { // from class: e2.d
                @Override // java.lang.Runnable
                public final void run() {
                    e.c();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c() {
        AtomicBoolean atomicBoolean = f18428b;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        f18427a.d();
    }

    private final void d() {
        String n5;
        File l5;
        try {
            C2235w o5 = C2200A.o(com.facebook.e.m(), false);
            if (o5 != null && (n5 = o5.n()) != null) {
                g(n5);
                if ((!f18429c.isEmpty() || !f18430d.isEmpty()) && (l5 = b2.f.l(f.a.f8949b)) != null) {
                    C1463a.d(l5);
                    Activity l6 = a2.f.l();
                    if (l6 != null) {
                        h(l6);
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    public static final boolean e(String str) {
        Intrinsics.checkNotNullParameter(str, "event");
        return f18430d.contains(str);
    }

    public static final boolean f(String str) {
        Intrinsics.checkNotNullParameter(str, "event");
        return f18429c.contains(str);
    }

    public static final void h(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            if (f18428b.get() && C1463a.f() && (!f18429c.isEmpty() || !f18430d.isEmpty())) {
                g.f18432d.a(activity);
            } else {
                g.f18432d.b(activity);
            }
        } catch (Exception unused) {
        }
    }

    public final void g(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("production_events")) {
                JSONArray jSONArray = jSONObject.getJSONArray("production_events");
                int length = jSONArray.length();
                for (int i5 = 0; i5 < length; i5++) {
                    Set set = f18429c;
                    String string = jSONArray.getString(i5);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    set.add(string);
                }
            }
            if (jSONObject.has("eligible_for_prediction_events")) {
                JSONArray jSONArray2 = jSONObject.getJSONArray("eligible_for_prediction_events");
                int length2 = jSONArray2.length();
                for (int i6 = 0; i6 < length2; i6++) {
                    Set set2 = f18430d;
                    String string2 = jSONArray2.getString(i6);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    set2.add(string2);
                }
            }
        } catch (Exception unused) {
        }
    }
}
