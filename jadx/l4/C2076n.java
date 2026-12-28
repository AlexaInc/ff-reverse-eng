package l4;

import java.util.HashMap;
import java.util.Map;

/* renamed from: l4.n, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2076n implements H5.b {

    /* renamed from: d, reason: collision with root package name */
    private static final G5.d f21486d = new G5.d() { // from class: l4.m
        public final void a(Object obj, Object obj2) {
            int i5 = C2076n.f21487e;
            throw new G5.b("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    };

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f21487e = 0;

    /* renamed from: a, reason: collision with root package name */
    private final Map f21488a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final Map f21489b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private final G5.d f21490c = f21486d;

    public final /* bridge */ /* synthetic */ H5.b a(Class cls, G5.d dVar) {
        this.f21488a.put(cls, dVar);
        this.f21489b.remove(cls);
        return this;
    }

    public final C2083o b() {
        return new C2083o(new HashMap(this.f21488a), new HashMap(this.f21489b), this.f21490c);
    }
}
