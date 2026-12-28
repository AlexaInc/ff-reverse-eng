package r2;

import android.util.Log;
import com.facebook.GraphRequest;
import com.facebook.e;
import com.facebook.h;
import java.io.File;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.E;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.d;
import n2.W;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p2.C2270b;
import p2.C2271c;
import p2.C2279k;
import r2.c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c implements Thread.UncaughtExceptionHandler {

    /* renamed from: b, reason: collision with root package name */
    public static final a f22898b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final String f22899c = c.class.getCanonicalName();

    /* renamed from: d, reason: collision with root package name */
    private static c f22900d;

    /* renamed from: a, reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f22901a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void d() {
            if (W.a0()) {
                return;
            }
            File[] p5 = C2279k.p();
            ArrayList arrayList = new ArrayList(p5.length);
            for (File file : p5) {
                arrayList.add(C2271c.a.d(file));
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                if (((C2271c) obj).f()) {
                    arrayList2.add(obj);
                }
            }
            final List i02 = CollectionsKt.i0(arrayList2, new Comparator() { // from class: r2.a
                @Override // java.util.Comparator
                public final int compare(Object obj2, Object obj3) {
                    int e5;
                    e5 = c.a.e((C2271c) obj2, (C2271c) obj3);
                    return e5;
                }
            });
            JSONArray jSONArray = new JSONArray();
            E it = d.k(0, Math.min(i02.size(), 5)).iterator();
            while (it.hasNext()) {
                jSONArray.put(i02.get(it.a()));
            }
            C2279k.s("crash_reports", jSONArray, new GraphRequest.b() { // from class: r2.b
                @Override // com.facebook.GraphRequest.b
                public final void a(h hVar) {
                    c.a.f(i02, hVar);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int e(C2271c c2271c, C2271c c2271c2) {
            Intrinsics.c(c2271c2);
            return c2271c.b(c2271c2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void f(List list, h hVar) {
            JSONObject d5;
            Intrinsics.checkNotNullParameter(list, "$validReports");
            Intrinsics.checkNotNullParameter(hVar, "response");
            try {
                if (hVar.b() == null && (d5 = hVar.d()) != null && d5.getBoolean("success")) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((C2271c) it.next()).a();
                    }
                }
            } catch (JSONException unused) {
            }
        }

        public final synchronized void c() {
            try {
                if (e.p()) {
                    d();
                }
                if (c.f22900d != null) {
                    Log.w(c.f22899c, "Already enabled!");
                } else {
                    c.f22900d = new c(Thread.getDefaultUncaughtExceptionHandler(), null);
                    Thread.setDefaultUncaughtExceptionHandler(c.f22900d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        private a() {
        }
    }

    public /* synthetic */ c(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, DefaultConstructorMarker defaultConstructorMarker) {
        this(uncaughtExceptionHandler);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        Intrinsics.checkNotNullParameter(thread, "t");
        Intrinsics.checkNotNullParameter(th, "e");
        if (C2279k.j(th)) {
            C2270b.c(th);
            C2271c.a.b(th, C2271c.EnumC0247c.f22813d).g();
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f22901a;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }

    private c(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f22901a = uncaughtExceptionHandler;
    }
}
