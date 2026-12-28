package p2;

import G7.G;
import com.facebook.GraphRequest;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import n2.C2231s;
import n2.W;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p2.C2271c;

/* renamed from: p2.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2270b {

    /* renamed from: a, reason: collision with root package name */
    public static final C2270b f22799a = new C2270b();

    /* renamed from: b, reason: collision with root package name */
    private static boolean f22800b;

    private C2270b() {
    }

    public static final void b() {
        f22800b = true;
        if (com.facebook.e.p()) {
            f22799a.e();
        }
    }

    public static final void c(Throwable th) {
        if (!f22800b || d() || th == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        StackTraceElement[] stackTrace = th.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
        for (StackTraceElement stackTraceElement : stackTrace) {
            String className = stackTraceElement.getClassName();
            Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
            C2231s.b d5 = C2231s.d(className);
            if (d5 != C2231s.b.f22588c) {
                C2231s.c(d5);
                hashSet.add(d5.toString());
            }
        }
        if (!com.facebook.e.p() || hashSet.isEmpty()) {
            return;
        }
        C2271c.a.c(new JSONArray((Collection) hashSet)).g();
    }

    public static final boolean d() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(C2271c c2271c, com.facebook.h hVar) {
        JSONObject d5;
        Intrinsics.checkNotNullParameter(c2271c, "$instrumentData");
        Intrinsics.checkNotNullParameter(hVar, "response");
        try {
            if (hVar.b() == null && (d5 = hVar.d()) != null && d5.getBoolean("success")) {
                c2271c.a();
            }
        } catch (JSONException unused) {
        }
    }

    public final void e() {
        if (W.a0()) {
            return;
        }
        File[] n5 = C2279k.n();
        ArrayList arrayList = new ArrayList();
        for (File file : n5) {
            final C2271c d5 = C2271c.a.d(file);
            if (d5.f()) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("crash_shield", d5.toString());
                    GraphRequest.c cVar = GraphRequest.f11045n;
                    G g5 = G.a;
                    String format = String.format("%s/instruments", Arrays.copyOf(new Object[]{com.facebook.e.m()}, 1));
                    Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
                    arrayList.add(cVar.A(null, format, jSONObject, new GraphRequest.b() { // from class: p2.a
                        @Override // com.facebook.GraphRequest.b
                        public final void a(com.facebook.h hVar) {
                            C2270b.f(C2271c.this, hVar);
                        }
                    }));
                } catch (JSONException unused) {
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        new com.facebook.g(arrayList).h();
    }
}
