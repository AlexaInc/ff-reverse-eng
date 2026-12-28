package t2;

import G7.G;
import com.facebook.GraphRequest;
import com.facebook.h;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import n2.W;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p2.C2279k;

/* renamed from: t2.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2375e {

    /* renamed from: a, reason: collision with root package name */
    public static final C2375e f23087a = new C2375e();

    private C2375e() {
    }

    public static final void d() {
        if (com.facebook.e.p()) {
            h();
        }
    }

    public static final File[] e() {
        File f5 = C2279k.f();
        if (f5 == null) {
            return new File[0];
        }
        File[] listFiles = f5.listFiles(new FilenameFilter() { // from class: t2.d
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                boolean f6;
                f6 = C2375e.f(file, str);
                return f6;
            }
        });
        Intrinsics.checkNotNullExpressionValue(listFiles, "listFiles(...)");
        return listFiles;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(File file, String str) {
        Intrinsics.c(str);
        G g5 = G.a;
        String format = String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"error_log_"}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
        return new Regex(format).h(str);
    }

    public static final void g(String str) {
        try {
            new C2371a(str).e();
        } catch (Exception unused) {
        }
    }

    public static final void h() {
        if (W.a0()) {
            return;
        }
        File[] e5 = e();
        final ArrayList arrayList = new ArrayList();
        for (File file : e5) {
            C2371a c2371a = new C2371a(file);
            if (c2371a.d()) {
                arrayList.add(c2371a);
            }
        }
        CollectionsKt.y(arrayList, new Comparator() { // from class: t2.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int i5;
                i5 = C2375e.i((C2371a) obj, (C2371a) obj2);
                return i5;
            }
        });
        JSONArray jSONArray = new JSONArray();
        for (int i5 = 0; i5 < arrayList.size() && i5 < 1000; i5++) {
            jSONArray.put(arrayList.get(i5));
        }
        C2279k.s("error_reports", jSONArray, new GraphRequest.b() { // from class: t2.c
            @Override // com.facebook.GraphRequest.b
            public final void a(h hVar) {
                C2375e.j(arrayList, hVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int i(C2371a c2371a, C2371a c2371a2) {
        Intrinsics.c(c2371a2);
        return c2371a.b(c2371a2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(ArrayList arrayList, h hVar) {
        JSONObject d5;
        Intrinsics.checkNotNullParameter(arrayList, "$validReports");
        Intrinsics.checkNotNullParameter(hVar, "response");
        try {
            if (hVar.b() == null && (d5 = hVar.d()) != null && d5.getBoolean("success")) {
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList.get(i5);
                    i5++;
                    ((C2371a) obj).a();
                }
            }
        } catch (JSONException unused) {
        }
    }
}
