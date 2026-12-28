package U1;

import R1.B;
import U1.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.F;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import n2.C2207H;
import n2.W;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s7.u;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f2722a = new e();

    /* renamed from: b, reason: collision with root package name */
    private static final Map f2723b;

    /* renamed from: c, reason: collision with root package name */
    public static final Map f2724c;

    /* renamed from: d, reason: collision with root package name */
    public static final Map f2725d;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* renamed from: b, reason: collision with root package name */
        public static final C0059a f2726b;

        /* renamed from: c, reason: collision with root package name */
        public static final a f2727c = new a("OPTIONS", 0, "data_processing_options");

        /* renamed from: d, reason: collision with root package name */
        public static final a f2728d = new a("COUNTRY", 1, "data_processing_options_country");

        /* renamed from: e, reason: collision with root package name */
        public static final a f2729e = new a("STATE", 2, "data_processing_options_state");

        /* renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ a[] f2730f;

        /* renamed from: g, reason: collision with root package name */
        private static final /* synthetic */ y7.a f2731g;

        /* renamed from: a, reason: collision with root package name */
        private final String f2732a;

        /* renamed from: U1.e$a$a, reason: collision with other inner class name */
        public static final class C0059a {
            public /* synthetic */ C0059a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final a a(String str) {
                Intrinsics.checkNotNullParameter(str, "rawValue");
                for (a aVar : a.values()) {
                    if (Intrinsics.a(aVar.b(), str)) {
                        return aVar;
                    }
                }
                return null;
            }

            private C0059a() {
            }
        }

        static {
            a[] a5 = a();
            f2730f = a5;
            f2731g = y7.b.a(a5);
            f2726b = new C0059a(null);
        }

        private a(String str, int i5, String str2) {
            this.f2732a = str2;
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{f2727c, f2728d, f2729e};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f2730f.clone();
        }

        public final String b() {
            return this.f2732a;
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private k f2733a;

        /* renamed from: b, reason: collision with root package name */
        private i f2734b;

        public b(k kVar, i iVar) {
            Intrinsics.checkNotNullParameter(iVar, "field");
            this.f2733a = kVar;
            this.f2734b = iVar;
        }

        public final i a() {
            return this.f2734b;
        }

        public final k b() {
            return this.f2733a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f2733a == bVar.f2733a && this.f2734b == bVar.f2734b;
        }

        public int hashCode() {
            k kVar = this.f2733a;
            return ((kVar == null ? 0 : kVar.hashCode()) * 31) + this.f2734b.hashCode();
        }

        public String toString() {
            return "SectionCustomEventFieldMapping(section=" + this.f2733a + ", field=" + this.f2734b + ")";
        }
    }

    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        private k f2735a;

        /* renamed from: b, reason: collision with root package name */
        private l f2736b;

        public c(k kVar, l lVar) {
            Intrinsics.checkNotNullParameter(kVar, "section");
            this.f2735a = kVar;
            this.f2736b = lVar;
        }

        public final l a() {
            return this.f2736b;
        }

        public final k b() {
            return this.f2735a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f2735a == cVar.f2735a && this.f2736b == cVar.f2736b;
        }

        public int hashCode() {
            int hashCode = this.f2735a.hashCode() * 31;
            l lVar = this.f2736b;
            return hashCode + (lVar == null ? 0 : lVar.hashCode());
        }

        public String toString() {
            return "SectionFieldMapping(section=" + this.f2735a + ", field=" + this.f2736b + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        public static final a f2737a;

        /* renamed from: b, reason: collision with root package name */
        public static final d f2738b = new d("ARRAY", 0);

        /* renamed from: c, reason: collision with root package name */
        public static final d f2739c = new d("BOOL", 1);

        /* renamed from: d, reason: collision with root package name */
        public static final d f2740d = new d("INT", 2);

        /* renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ d[] f2741e;

        /* renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ y7.a f2742f;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final d a(String str) {
                Intrinsics.checkNotNullParameter(str, "rawValue");
                if (Intrinsics.a(str, U1.b.f2714v.b())) {
                    return d.f2738b;
                }
                if (Intrinsics.a(str, U1.b.f2702Z.b())) {
                    return d.f2738b;
                }
                if (Intrinsics.a(str, m.f2832f.b())) {
                    return d.f2738b;
                }
                if (Intrinsics.a(str, m.f2833g.b())) {
                    return d.f2738b;
                }
                if (Intrinsics.a(str, a.f2727c.b())) {
                    return d.f2738b;
                }
                if (Intrinsics.a(str, U1.b.f2710i.b())) {
                    return d.f2739c;
                }
                if (Intrinsics.a(str, U1.b.f2711j.b())) {
                    return d.f2739c;
                }
                if (Intrinsics.a(str, m.f2829c.b())) {
                    return d.f2740d;
                }
                return null;
            }

            private a() {
            }
        }

        static {
            d[] a5 = a();
            f2741e = a5;
            f2742f = y7.b.a(a5);
            f2737a = new a(null);
        }

        private d(String str, int i5) {
        }

        private static final /* synthetic */ d[] a() {
            return new d[]{f2738b, f2739c, f2740d};
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) f2741e.clone();
        }
    }

    /* renamed from: U1.e$e, reason: collision with other inner class name */
    public /* synthetic */ class C0060e {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2743a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f2744b;

        /* renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f2745c;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.f2738b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.f2739c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.f2740d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f2743a = iArr;
            int[] iArr2 = new int[k.values().length];
            try {
                iArr2[k.f2797c.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[k.f2796b.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f2744b = iArr2;
            int[] iArr3 = new int[U1.a.values().length];
            try {
                iArr3[U1.a.f2693b.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[U1.a.f2694c.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            f2745c = iArr3;
        }
    }

    static {
        U1.b bVar = U1.b.f2704c;
        k kVar = k.f2796b;
        Pair a5 = u.a(bVar, new c(kVar, l.f2807b));
        Pair a6 = u.a(U1.b.f2705d, new c(kVar, l.f2808c));
        Pair a7 = u.a(U1.b.f2706e, new c(kVar, l.f2809d));
        Pair a8 = u.a(U1.b.f2707f, new c(kVar, l.f2810e));
        Pair a9 = u.a(U1.b.f2708g, new c(kVar, l.f2811f));
        U1.b bVar2 = U1.b.f2710i;
        k kVar2 = k.f2797c;
        f2723b = F.l(new Pair[]{a5, a6, a7, a8, a9, u.a(bVar2, new c(kVar2, l.f2813h)), u.a(U1.b.f2711j, new c(kVar2, l.f2814i)), u.a(U1.b.f2712k, new c(kVar2, l.f2815j)), u.a(U1.b.f2713l, new c(kVar2, l.f2816k)), u.a(U1.b.f2714v, new c(kVar2, l.f2817l)), u.a(U1.b.f2715w, new c(kVar2, l.f2818v)), u.a(U1.b.f2716x, new c(kVar2, l.f2819w)), u.a(U1.b.f2717y, new c(kVar2, l.f2820x)), u.a(U1.b.f2699X, new c(kVar2, l.f2821y)), u.a(U1.b.f2701Y, new c(kVar2, l.f2804X)), u.a(U1.b.f2702Z, new c(kVar2, l.f2805Y)), u.a(U1.b.f2709h, new c(kVar, null))});
        Pair a10 = u.a(m.f2829c, new b(null, i.f2764c));
        Pair a11 = u.a(m.f2830d, new b(null, i.f2765d));
        m mVar = m.f2831e;
        k kVar3 = k.f2798d;
        f2724c = F.l(new Pair[]{a10, a11, u.a(mVar, new b(kVar3, i.f2763b)), u.a(m.f2832f, new b(kVar3, i.f2766e)), u.a(m.f2833g, new b(kVar3, i.f2767f)), u.a(m.f2834h, new b(kVar3, i.f2768g)), u.a(m.f2827Z, new b(kVar3, i.f2761Y)), u.a(m.f2835i, new b(kVar3, i.f2769h)), u.a(m.f2836j, new b(kVar3, i.f2770i)), u.a(m.f2837k, new b(kVar3, i.f2771j)), u.a(m.f2838l, new b(kVar3, i.f2772k)), u.a(m.f2839v, new b(kVar3, i.f2773l)), u.a(m.f2840w, new b(kVar3, i.f2774v)), u.a(m.f2841x, new b(kVar3, i.f2775w)), u.a(m.f2842y, new b(kVar3, i.f2776x)), u.a(m.f2824X, new b(kVar3, i.f2777y)), u.a(m.f2826Y, new b(kVar3, i.f2760X))});
        f2725d = F.l(new Pair[]{u.a("fb_mobile_achievement_unlocked", j.f2780b), u.a("fb_mobile_activate_app", j.f2781c), u.a("fb_mobile_add_payment_info", j.f2782d), u.a("fb_mobile_add_to_cart", j.f2783e), u.a("fb_mobile_add_to_wishlist", j.f2784f), u.a("fb_mobile_complete_registration", j.f2785g), u.a("fb_mobile_content_view", j.f2786h), u.a("fb_mobile_initiated_checkout", j.f2787i), u.a("fb_mobile_level_achieved", j.f2788j), u.a("fb_mobile_purchase", j.f2789k), u.a("fb_mobile_rate", j.f2790l), u.a("fb_mobile_search", j.f2791v), u.a("fb_mobile_spent_credits", j.f2792w), u.a("fb_mobile_tutorial_completion", j.f2793x)});
    }

    private e() {
    }

    private final List b(Map map, List list) {
        if (list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Map map2 = (Map) it.next();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(map);
            linkedHashMap.putAll(map2);
            arrayList.add(linkedHashMap);
        }
        return arrayList;
    }

    private final List c(Map map, Object obj) {
        if (obj == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(map);
        linkedHashMap.put(i.f2765d.b(), n.f2847e.b());
        linkedHashMap.put(i.f2764c.b(), obj);
        return CollectionsKt.e(linkedHashMap);
    }

    private final U1.a f(Map map, Map map2, Map map3, ArrayList arrayList, Map map4) {
        Object obj = map.get(n.f2844b.b());
        a.C0058a c0058a = U1.a.f2692a;
        Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.String");
        U1.a a5 = c0058a.a((String) obj);
        if (a5 != U1.a.f2695d) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                U1.b a6 = U1.b.f2703b.a(str);
                if (a6 != null) {
                    f2722a.g(map2, map3, a6, value);
                } else {
                    boolean a7 = Intrinsics.a(str, k.f2799e.b());
                    boolean z5 = value instanceof String;
                    if (a5 == U1.a.f2694c && a7 && z5) {
                        Intrinsics.d(value, "null cannot be cast to non-null type kotlin.String");
                        ArrayList k5 = k((String) value);
                        if (k5 != null) {
                            arrayList.addAll(k5);
                        }
                    } else if (a.f2726b.a(str) != null) {
                        map4.put(str, value);
                    }
                }
            }
        }
        return a5;
    }

    private final void h(Map map, U1.b bVar, Object obj) {
        l a5;
        String b5;
        c cVar = (c) f2723b.get(bVar);
        if (cVar == null || (a5 = cVar.a()) == null || (b5 = a5.b()) == null) {
            return;
        }
        map.put(b5, obj);
    }

    private final void i(Map map, U1.b bVar, Object obj) {
        l a5;
        String b5;
        if (bVar == U1.b.f2709h) {
            try {
                Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.String");
                map.putAll(W.n(new JSONObject((String) obj)));
                return;
            } catch (JSONException e5) {
                C2207H.f22397e.c(B.f2210e, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", obj, e5);
                return;
            }
        }
        c cVar = (c) f2723b.get(bVar);
        if (cVar == null || (a5 = cVar.a()) == null || (b5 = a5.b()) == null) {
            return;
        }
        map.put(b5, obj);
    }

    private final String j(String str) {
        String b5;
        Map map = f2725d;
        if (!map.containsKey(str)) {
            return str;
        }
        j jVar = (j) map.get(str);
        return (jVar == null || (b5 = jVar.b()) == null) ? "" : b5;
    }

    public static final ArrayList k(String str) {
        Intrinsics.checkNotNullParameter(str, "appEvents");
        ArrayList arrayList = new ArrayList();
        try {
            Iterator it = W.m(new JSONArray(str)).iterator();
            while (it.hasNext()) {
                arrayList.add(W.n(new JSONObject((String) it.next())));
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                Map map = (Map) obj;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (String str2 : map.keySet()) {
                    m a5 = m.f2828b.a(str2);
                    b bVar = (b) f2724c.get(a5);
                    if (a5 != null && bVar != null) {
                        k b5 = bVar.b();
                        if (b5 == null) {
                            try {
                                String b6 = bVar.a().b();
                                if (a5 == m.f2830d && ((String) map.get(str2)) != null) {
                                    e eVar = f2722a;
                                    Object obj2 = map.get(str2);
                                    Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
                                    linkedHashMap2.put(b6, eVar.j((String) obj2));
                                } else if (a5 == m.f2829c && ((Integer) map.get(str2)) != null) {
                                    Object obj3 = map.get(str2);
                                    Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.Any");
                                    Object l5 = l(str2, obj3);
                                    Intrinsics.d(l5, "null cannot be cast to non-null type kotlin.Any");
                                    linkedHashMap2.put(b6, l5);
                                }
                            } catch (ClassCastException e5) {
                                C2207H.f22397e.c(B.f2210e, "AppEventsConversionsAPITransformer", "\n transformEvents ClassCastException: \n %s ", s7.a.b(e5));
                            }
                        } else if (b5 == k.f2798d) {
                            String b7 = bVar.a().b();
                            Object obj4 = map.get(str2);
                            Intrinsics.d(obj4, "null cannot be cast to non-null type kotlin.Any");
                            Object l6 = l(str2, obj4);
                            Intrinsics.d(l6, "null cannot be cast to non-null type kotlin.Any");
                            linkedHashMap.put(b7, l6);
                        }
                    }
                }
                if (!linkedHashMap.isEmpty()) {
                    linkedHashMap2.put(k.f2798d.b(), linkedHashMap);
                }
                arrayList2.add(linkedHashMap2);
            }
            return arrayList2;
        } catch (JSONException e6) {
            C2207H.f22397e.c(B.f2210e, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", str, e6);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.util.Map] */
    public static final Object l(String str, Object obj) {
        Intrinsics.checkNotNullParameter(str, "field");
        Intrinsics.checkNotNullParameter(obj, "value");
        d a5 = d.f2737a.a(str);
        String str2 = obj instanceof String ? (String) obj : null;
        if (a5 == null || str2 == null) {
            return obj;
        }
        int i5 = C0060e.f2743a[a5.ordinal()];
        if (i5 != 1) {
            if (i5 != 2) {
                if (i5 == 3) {
                    return StringsKt.toIntOrNull(obj.toString());
                }
                throw new s7.n();
            }
            Integer intOrNull = StringsKt.toIntOrNull(str2.toString());
            if (intOrNull != null) {
                return Boolean.valueOf(intOrNull.intValue() != 0);
            }
            return null;
        }
        try {
            List<??> m5 = W.m(new JSONArray(str2));
            ArrayList arrayList = new ArrayList();
            for (?? r42 : m5) {
                try {
                    try {
                        r42 = W.n(new JSONObject((String) r42));
                    } catch (JSONException unused) {
                    }
                } catch (JSONException unused2) {
                    r42 = W.m(new JSONArray((String) r42));
                }
                arrayList.add(r42);
            }
            return arrayList;
        } catch (JSONException e5) {
            C2207H.f22397e.c(B.f2210e, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", obj, e5);
            return Unit.a;
        }
    }

    public final List a(U1.a aVar, Map map, Map map2, Map map3, List list, Object obj) {
        Intrinsics.checkNotNullParameter(aVar, "eventType");
        Intrinsics.checkNotNullParameter(map, "userData");
        Intrinsics.checkNotNullParameter(map2, "appData");
        Intrinsics.checkNotNullParameter(map3, "restOfData");
        Intrinsics.checkNotNullParameter(list, "customEvents");
        Map d5 = d(map, map2, map3);
        int i5 = C0060e.f2745c[aVar.ordinal()];
        if (i5 == 1) {
            return c(d5, obj);
        }
        if (i5 != 2) {
            return null;
        }
        return b(d5, list);
    }

    public final Map d(Map map, Map map2, Map map3) {
        Intrinsics.checkNotNullParameter(map, "userData");
        Intrinsics.checkNotNullParameter(map2, "appData");
        Intrinsics.checkNotNullParameter(map3, "restOfData");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(n.f2845c.b(), n.f2846d.b());
        linkedHashMap.put(k.f2796b.b(), map);
        linkedHashMap.put(k.f2797c.b(), map2);
        linkedHashMap.putAll(map3);
        return linkedHashMap;
    }

    public final List e(Map map) {
        Intrinsics.checkNotNullParameter(map, "parameters");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        U1.a f5 = f(map, linkedHashMap, linkedHashMap2, arrayList, linkedHashMap3);
        if (f5 == U1.a.f2695d) {
            return null;
        }
        return a(f5, linkedHashMap, linkedHashMap2, linkedHashMap3, arrayList, map.get(n.f2848f.b()));
    }

    public final void g(Map map, Map map2, U1.b bVar, Object obj) {
        k b5;
        Intrinsics.checkNotNullParameter(map, "userData");
        Intrinsics.checkNotNullParameter(map2, "appData");
        Intrinsics.checkNotNullParameter(bVar, "field");
        Intrinsics.checkNotNullParameter(obj, "value");
        c cVar = (c) f2723b.get(bVar);
        if (cVar == null || (b5 = cVar.b()) == null) {
            return;
        }
        int i5 = C0060e.f2744b[b5.ordinal()];
        if (i5 == 1) {
            h(map2, bVar, obj);
        } else {
            if (i5 != 2) {
                return;
            }
            i(map, bVar, obj);
        }
    }
}
