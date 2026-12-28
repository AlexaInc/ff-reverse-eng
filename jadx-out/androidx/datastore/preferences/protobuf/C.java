package androidx.datastore.preferences.protobuf;

/* loaded from: /home/user/ff_apk/classes.dex */
public class C {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.datastore.preferences.protobuf.C.a f9386a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Object f9387b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Object f9388c;

    static class a {

        /* renamed from: a, reason: collision with root package name */
        public final androidx.datastore.preferences.protobuf.k0.b f9389a;

        /* renamed from: b, reason: collision with root package name */
        public final java.lang.Object f9390b;

        /* renamed from: c, reason: collision with root package name */
        public final androidx.datastore.preferences.protobuf.k0.b f9391c;

        /* renamed from: d, reason: collision with root package name */
        public final java.lang.Object f9392d;

        public a(androidx.datastore.preferences.protobuf.k0.b bVar, java.lang.Object obj, androidx.datastore.preferences.protobuf.k0.b bVar2, java.lang.Object obj2) {
            this.f9389a = bVar;
            this.f9390b = obj;
            this.f9391c = bVar2;
            this.f9392d = obj2;
        }
    }

    private C(androidx.datastore.preferences.protobuf.k0.b bVar, java.lang.Object obj, androidx.datastore.preferences.protobuf.k0.b bVar2, java.lang.Object obj2) {
        this.f9386a = new androidx.datastore.preferences.protobuf.C.a(bVar, obj, bVar2, obj2);
        this.f9387b = obj;
        this.f9388c = obj2;
    }

    static int b(androidx.datastore.preferences.protobuf.C.a aVar, java.lang.Object obj, java.lang.Object obj2) {
        return androidx.datastore.preferences.protobuf.C0826q.b(aVar.f9389a, 1, obj) + androidx.datastore.preferences.protobuf.C0826q.b(aVar.f9391c, 2, obj2);
    }

    public static androidx.datastore.preferences.protobuf.C d(androidx.datastore.preferences.protobuf.k0.b bVar, java.lang.Object obj, androidx.datastore.preferences.protobuf.k0.b bVar2, java.lang.Object obj2) {
        return new androidx.datastore.preferences.protobuf.C(bVar, obj, bVar2, obj2);
    }

    static void e(androidx.datastore.preferences.protobuf.AbstractC0818i abstractC0818i, androidx.datastore.preferences.protobuf.C.a aVar, java.lang.Object obj, java.lang.Object obj2) {
        androidx.datastore.preferences.protobuf.C0826q.u(abstractC0818i, aVar.f9389a, 1, obj);
        androidx.datastore.preferences.protobuf.C0826q.u(abstractC0818i, aVar.f9391c, 2, obj2);
    }

    public int a(int i9, java.lang.Object obj, java.lang.Object obj2) {
        return androidx.datastore.preferences.protobuf.AbstractC0818i.O(i9) + androidx.datastore.preferences.protobuf.AbstractC0818i.y(b(this.f9386a, obj, obj2));
    }

    androidx.datastore.preferences.protobuf.C.a c() {
        return this.f9386a;
    }
}
