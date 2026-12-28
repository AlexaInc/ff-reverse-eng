package q2;

import com.facebook.GraphRequest;
import com.facebook.h;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt;
import kotlin.collections.E;
import kotlin.jvm.internal.Intrinsics;
import n2.W;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p2.C2271c;
import p2.C2279k;

/* renamed from: q2.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2296e {

    /* renamed from: a, reason: collision with root package name */
    public static final C2296e f22878a = new C2296e();

    /* renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f22879b = new AtomicBoolean(false);

    private C2296e() {
    }

    public static final synchronized void c() {
        synchronized (C2296e.class) {
            try {
                if (f22879b.getAndSet(true)) {
                    return;
                }
                if (com.facebook.e.p()) {
                    d();
                }
                C2293b.d();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void d() {
        if (W.a0()) {
            return;
        }
        File[] l5 = C2279k.l();
        ArrayList arrayList = new ArrayList(l5.length);
        for (File file : l5) {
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
        final List i02 = CollectionsKt.i0(arrayList2, new Comparator() { // from class: q2.c
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                int e5;
                e5 = C2296e.e((C2271c) obj2, (C2271c) obj3);
                return e5;
            }
        });
        JSONArray jSONArray = new JSONArray();
        E it = kotlin.ranges.d.k(0, Math.min(i02.size(), 5)).iterator();
        while (it.hasNext()) {
            jSONArray.put(i02.get(it.a()));
        }
        C2279k.s("anr_reports", jSONArray, new GraphRequest.b() { // from class: q2.d
            @Override // com.facebook.GraphRequest.b
            public final void a(h hVar) {
                C2296e.f(i02, hVar);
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
}
