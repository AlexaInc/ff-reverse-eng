package J5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Map f1859a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Map f1860b;

    /* renamed from: c, reason: collision with root package name */
    private final G5.d f1861c;

    public static final class a implements H5.b {

        /* renamed from: d, reason: collision with root package name */
        private static final G5.d f1862d = new G5.d() { // from class: J5.g
            @Override // G5.d
            public final void a(java.lang.Object obj, java.lang.Object obj2) {
                J5.h.a.b(obj, (G5.e) obj2);
            }
        };

        /* renamed from: a, reason: collision with root package name */
        private final java.util.Map f1863a = new java.util.HashMap();

        /* renamed from: b, reason: collision with root package name */
        private final java.util.Map f1864b = new java.util.HashMap();

        /* renamed from: c, reason: collision with root package name */
        private G5.d f1865c = f1862d;

        public static /* synthetic */ void b(java.lang.Object obj, G5.e eVar) {
            throw new G5.b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }

        public J5.h c() {
            return new J5.h(new java.util.HashMap(this.f1863a), new java.util.HashMap(this.f1864b), this.f1865c);
        }

        public J5.h.a d(H5.a aVar) {
            aVar.a(this);
            return this;
        }

        @Override // H5.b
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public J5.h.a a(java.lang.Class cls, G5.d dVar) {
            this.f1863a.put(cls, dVar);
            this.f1864b.remove(cls);
            return this;
        }
    }

    h(java.util.Map map, java.util.Map map2, G5.d dVar) {
        this.f1859a = map;
        this.f1860b = map2;
        this.f1861c = dVar;
    }

    public static J5.h.a a() {
        return new J5.h.a();
    }

    public void b(java.lang.Object obj, java.io.OutputStream outputStream) {
        new J5.f(outputStream, this.f1859a, this.f1860b, this.f1861c).t(obj);
    }

    public byte[] c(java.lang.Object obj) {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        try {
            b(obj, byteArrayOutputStream);
        } catch (java.io.IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
