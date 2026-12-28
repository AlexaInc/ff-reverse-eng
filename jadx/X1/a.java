package X1;

import S1.C0336e;
import com.facebook.e;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import n2.C2200A;
import n2.C2235w;
import n2.W;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    private static boolean f3384b;

    /* renamed from: a, reason: collision with root package name */
    public static final a f3383a = new a();

    /* renamed from: c, reason: collision with root package name */
    private static final List f3385c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private static final Set f3386d = new HashSet();

    /* renamed from: X1.a$a, reason: collision with other inner class name */
    public static final class C0070a {

        /* renamed from: a, reason: collision with root package name */
        private String f3387a;

        /* renamed from: b, reason: collision with root package name */
        private List f3388b;

        public C0070a(String str, List list) {
            Intrinsics.checkNotNullParameter(str, "eventName");
            Intrinsics.checkNotNullParameter(list, "deprecateParams");
            this.f3387a = str;
            this.f3388b = list;
        }

        public final List a() {
            return this.f3388b;
        }

        public final String b() {
            return this.f3387a;
        }

        public final void c(List list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.f3388b = list;
        }
    }

    private a() {
    }

    public static final void a() {
        f3384b = true;
        f3383a.b();
    }

    private final synchronized void b() {
        C2235w o5;
        try {
            o5 = C2200A.o(e.m(), false);
        } catch (Exception unused) {
        } catch (Throwable th) {
            throw th;
        }
        if (o5 == null) {
            return;
        }
        String j5 = o5.j();
        if (j5 != null && j5.length() > 0) {
            JSONObject jSONObject = new JSONObject(j5);
            f3385c.clear();
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                if (jSONObject2 != null) {
                    if (jSONObject2.optBoolean("is_deprecated_event")) {
                        Set set = f3386d;
                        Intrinsics.c(next);
                        set.add(next);
                    } else {
                        JSONArray optJSONArray = jSONObject2.optJSONArray("deprecated_param");
                        Intrinsics.c(next);
                        C0070a c0070a = new C0070a(next, new ArrayList());
                        if (optJSONArray != null) {
                            c0070a.c(W.m(optJSONArray));
                        }
                        f3385c.add(c0070a);
                    }
                }
            }
        }
    }

    public static final void c(Map map, String str) {
        Intrinsics.checkNotNullParameter(map, "parameters");
        Intrinsics.checkNotNullParameter(str, "eventName");
        if (f3384b) {
            ArrayList arrayList = new ArrayList(map.keySet());
            ArrayList arrayList2 = new ArrayList(f3385c);
            int size = arrayList2.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList2.get(i5);
                i5++;
                C0070a c0070a = (C0070a) obj;
                if (Intrinsics.a(c0070a.b(), str)) {
                    int size2 = arrayList.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = arrayList.get(i6);
                        i6++;
                        String str2 = (String) obj2;
                        if (c0070a.a().contains(str2)) {
                            map.remove(str2);
                        }
                    }
                }
            }
        }
    }

    public static final void d(List list) {
        Intrinsics.checkNotNullParameter(list, "events");
        if (f3384b) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (f3386d.contains(((C0336e) it.next()).f())) {
                    it.remove();
                }
            }
        }
    }
}
