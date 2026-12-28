package w5;

/* renamed from: w5.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C3369a implements H5.a {

    /* renamed from: a, reason: collision with root package name */
    public static final H5.a f31889a = new w5.C3369a();

    /* renamed from: w5.a$a, reason: collision with other inner class name */
    private static final class C0397a implements G5.d {

        /* renamed from: a, reason: collision with root package name */
        static final w5.C3369a.C0397a f31890a = new w5.C3369a.C0397a();

        /* renamed from: b, reason: collision with root package name */
        private static final G5.c f31891b = G5.c.d("rolloutId");

        /* renamed from: c, reason: collision with root package name */
        private static final G5.c f31892c = G5.c.d("parameterKey");

        /* renamed from: d, reason: collision with root package name */
        private static final G5.c f31893d = G5.c.d("parameterValue");

        /* renamed from: e, reason: collision with root package name */
        private static final G5.c f31894e = G5.c.d("variantId");

        /* renamed from: f, reason: collision with root package name */
        private static final G5.c f31895f = G5.c.d("templateVersion");

        private C0397a() {
        }

        @Override // G5.d
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(w5.j jVar, G5.e eVar) {
            eVar.a(f31891b, jVar.e());
            eVar.a(f31892c, jVar.c());
            eVar.a(f31893d, jVar.d());
            eVar.a(f31894e, jVar.g());
            eVar.c(f31895f, jVar.f());
        }
    }

    private C3369a() {
    }

    @Override // H5.a
    public void a(H5.b bVar) {
        w5.C3369a.C0397a c0397a = w5.C3369a.C0397a.f31890a;
        bVar.a(w5.j.class, c0397a);
        bVar.a(w5.C3370b.class, c0397a);
    }
}
