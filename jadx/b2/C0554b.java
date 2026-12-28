package b2;

import b2.f;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.F;
import kotlin.collections.L;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import s7.u;

/* renamed from: b2.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0554b {

    /* renamed from: m, reason: collision with root package name */
    public static final a f8930m = new a(null);

    /* renamed from: n, reason: collision with root package name */
    private static final Map f8931n = F.k(new Pair[]{u.a("embedding.weight", "embed.weight"), u.a("dense1.weight", "fc1.weight"), u.a("dense2.weight", "fc2.weight"), u.a("dense3.weight", "fc3.weight"), u.a("dense1.bias", "fc1.bias"), u.a("dense2.bias", "fc2.bias"), u.a("dense3.bias", "fc3.bias")});

    /* renamed from: a, reason: collision with root package name */
    private final C0553a f8932a;

    /* renamed from: b, reason: collision with root package name */
    private final C0553a f8933b;

    /* renamed from: c, reason: collision with root package name */
    private final C0553a f8934c;

    /* renamed from: d, reason: collision with root package name */
    private final C0553a f8935d;

    /* renamed from: e, reason: collision with root package name */
    private final C0553a f8936e;

    /* renamed from: f, reason: collision with root package name */
    private final C0553a f8937f;

    /* renamed from: g, reason: collision with root package name */
    private final C0553a f8938g;

    /* renamed from: h, reason: collision with root package name */
    private final C0553a f8939h;

    /* renamed from: i, reason: collision with root package name */
    private final C0553a f8940i;

    /* renamed from: j, reason: collision with root package name */
    private final C0553a f8941j;

    /* renamed from: k, reason: collision with root package name */
    private final C0553a f8942k;

    /* renamed from: l, reason: collision with root package name */
    private final Map f8943l;

    /* renamed from: b2.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Map b(File file) {
            Map c5 = j.c(file);
            if (c5 == null) {
                return null;
            }
            HashMap hashMap = new HashMap();
            Map map = C0554b.f8931n;
            for (Map.Entry entry : c5.entrySet()) {
                String str = (String) entry.getKey();
                if (map.containsKey(entry.getKey()) && (str = (String) map.get(entry.getKey())) == null) {
                    return null;
                }
                hashMap.put(str, entry.getValue());
            }
            return hashMap;
        }

        public final C0554b a(File file) {
            Intrinsics.checkNotNullParameter(file, "file");
            Map b5 = b(file);
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (b5 == null) {
                return null;
            }
            try {
                return new C0554b(b5, defaultConstructorMarker);
            } catch (Exception unused) {
                return null;
            }
        }

        private a() {
        }
    }

    public /* synthetic */ C0554b(Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(map);
    }

    public final C0553a b(C0553a c0553a, String[] strArr, String str) {
        Intrinsics.checkNotNullParameter(c0553a, "dense");
        Intrinsics.checkNotNullParameter(strArr, "texts");
        Intrinsics.checkNotNullParameter(str, "task");
        C0553a c5 = i.c(i.e(strArr, 128, this.f8932a), this.f8933b);
        i.a(c5, this.f8936e);
        i.i(c5);
        C0553a c6 = i.c(c5, this.f8934c);
        i.a(c6, this.f8937f);
        i.i(c6);
        C0553a g5 = i.g(c6, 2);
        C0553a c7 = i.c(g5, this.f8935d);
        i.a(c7, this.f8938g);
        i.i(c7);
        C0553a g6 = i.g(c5, c5.b(1));
        C0553a g7 = i.g(g5, g5.b(1));
        C0553a g8 = i.g(c7, c7.b(1));
        i.f(g6, 1);
        i.f(g7, 1);
        i.f(g8, 1);
        C0553a d5 = i.d(i.b(new C0553a[]{g6, g7, g8, c0553a}), this.f8939h, this.f8941j);
        i.i(d5);
        C0553a d6 = i.d(d5, this.f8940i, this.f8942k);
        i.i(d6);
        C0553a c0553a2 = (C0553a) this.f8943l.get(str + ".weight");
        C0553a c0553a3 = (C0553a) this.f8943l.get(str + ".bias");
        if (c0553a2 == null || c0553a3 == null) {
            return null;
        }
        C0553a d7 = i.d(d6, c0553a2, c0553a3);
        i.j(d7);
        return d7;
    }

    private C0554b(Map map) {
        Object obj = map.get("embed.weight");
        if (obj == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f8932a = (C0553a) obj;
        Object obj2 = map.get("convs.0.weight");
        if (obj2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f8933b = i.l((C0553a) obj2);
        Object obj3 = map.get("convs.1.weight");
        if (obj3 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f8934c = i.l((C0553a) obj3);
        Object obj4 = map.get("convs.2.weight");
        if (obj4 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f8935d = i.l((C0553a) obj4);
        Object obj5 = map.get("convs.0.bias");
        if (obj5 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f8936e = (C0553a) obj5;
        Object obj6 = map.get("convs.1.bias");
        if (obj6 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f8937f = (C0553a) obj6;
        Object obj7 = map.get("convs.2.bias");
        if (obj7 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f8938g = (C0553a) obj7;
        Object obj8 = map.get("fc1.weight");
        if (obj8 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f8939h = i.k((C0553a) obj8);
        Object obj9 = map.get("fc2.weight");
        if (obj9 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f8940i = i.k((C0553a) obj9);
        Object obj10 = map.get("fc1.bias");
        if (obj10 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f8941j = (C0553a) obj10;
        Object obj11 = map.get("fc2.bias");
        if (obj11 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f8942k = (C0553a) obj11;
        this.f8943l = new HashMap();
        for (String str : L.i(new String[]{f.a.f8948a.b(), f.a.f8949b.b()})) {
            String str2 = str + ".weight";
            String str3 = str + ".bias";
            C0553a c0553a = (C0553a) map.get(str2);
            C0553a c0553a2 = (C0553a) map.get(str3);
            if (c0553a != null) {
                this.f8943l.put(str2, i.k(c0553a));
            }
            if (c0553a2 != null) {
                this.f8943l.put(str3, c0553a2);
            }
        }
    }
}
