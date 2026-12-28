package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.k0;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C {

    /* renamed from: a, reason: collision with root package name */
    private final a f6420a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f6421b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f6422c;

    static class a {

        /* renamed from: a, reason: collision with root package name */
        public final k0.b f6423a;

        /* renamed from: b, reason: collision with root package name */
        public final Object f6424b;

        /* renamed from: c, reason: collision with root package name */
        public final k0.b f6425c;

        /* renamed from: d, reason: collision with root package name */
        public final Object f6426d;

        public a(k0.b bVar, Object obj, k0.b bVar2, Object obj2) {
            this.f6423a = bVar;
            this.f6424b = obj;
            this.f6425c = bVar2;
            this.f6426d = obj2;
        }
    }

    private C(k0.b bVar, Object obj, k0.b bVar2, Object obj2) {
        this.f6420a = new a(bVar, obj, bVar2, obj2);
        this.f6421b = obj;
        this.f6422c = obj2;
    }

    static int b(a aVar, Object obj, Object obj2) {
        return C0488q.b(aVar.f6423a, 1, obj) + C0488q.b(aVar.f6425c, 2, obj2);
    }

    public static C d(k0.b bVar, Object obj, k0.b bVar2, Object obj2) {
        return new C(bVar, obj, bVar2, obj2);
    }

    static void e(AbstractC0480i abstractC0480i, a aVar, Object obj, Object obj2) {
        C0488q.u(abstractC0480i, aVar.f6423a, 1, obj);
        C0488q.u(abstractC0480i, aVar.f6425c, 2, obj2);
    }

    public int a(int i5, Object obj, Object obj2) {
        return AbstractC0480i.O(i5) + AbstractC0480i.y(b(this.f6420a, obj, obj2));
    }

    a c() {
        return this.f6420a;
    }
}
