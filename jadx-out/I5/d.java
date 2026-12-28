package I5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class d implements H5.b {

    /* renamed from: e, reason: collision with root package name */
    private static final G5.d f1619e = new G5.d() { // from class: I5.a
        @Override // G5.d
        public final void a(java.lang.Object obj, java.lang.Object obj2) {
            I5.d.c(obj, (G5.e) obj2);
        }
    };

    /* renamed from: f, reason: collision with root package name */
    private static final G5.f f1620f = new G5.f() { // from class: I5.b
        @Override // G5.f
        public final void a(java.lang.Object obj, java.lang.Object obj2) {
            ((G5.g) obj2).f((java.lang.String) obj);
        }
    };

    /* renamed from: g, reason: collision with root package name */
    private static final G5.f f1621g = new G5.f() { // from class: I5.c
        @Override // G5.f
        public final void a(java.lang.Object obj, java.lang.Object obj2) {
            ((G5.g) obj2).g(((java.lang.Boolean) obj).booleanValue());
        }
    };

    /* renamed from: h, reason: collision with root package name */
    private static final I5.d.b f1622h = new I5.d.b(null);

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Map f1623a = new java.util.HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Map f1624b = new java.util.HashMap();

    /* renamed from: c, reason: collision with root package name */
    private G5.d f1625c = f1619e;

    /* renamed from: d, reason: collision with root package name */
    private boolean f1626d = false;

    class a implements G5.a {
        a() {
        }

        @Override // G5.a
        public void a(java.lang.Object obj, java.io.Writer writer) {
            I5.e eVar = new I5.e(writer, I5.d.this.f1623a, I5.d.this.f1624b, I5.d.this.f1625c, I5.d.this.f1626d);
            eVar.k(obj, false);
            eVar.u();
        }

        @Override // G5.a
        public java.lang.String encode(java.lang.Object obj) {
            java.io.StringWriter stringWriter = new java.io.StringWriter();
            try {
                a(obj, stringWriter);
            } catch (java.io.IOException unused) {
            }
            return stringWriter.toString();
        }
    }

    private static final class b implements G5.f {

        /* renamed from: a, reason: collision with root package name */
        private static final java.text.DateFormat f1628a;

        static {
            java.text.SimpleDateFormat simpleDateFormat = new java.text.SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", java.util.Locale.US);
            f1628a = simpleDateFormat;
            simpleDateFormat.setTimeZone(j$.util.DesugarTimeZone.getTimeZone("UTC"));
        }

        private b() {
        }

        @Override // G5.f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(java.util.Date date, G5.g gVar) {
            gVar.f(f1628a.format(date));
        }

        /* synthetic */ b(I5.d.a aVar) {
            this();
        }
    }

    public d() {
        m(java.lang.String.class, f1620f);
        m(java.lang.Boolean.class, f1621g);
        m(java.util.Date.class, f1622h);
    }

    public static /* synthetic */ void c(java.lang.Object obj, G5.e eVar) {
        throw new G5.b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    public G5.a i() {
        return new I5.d.a();
    }

    public I5.d j(H5.a aVar) {
        aVar.a(this);
        return this;
    }

    public I5.d k(boolean z9) {
        this.f1626d = z9;
        return this;
    }

    @Override // H5.b
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public I5.d a(java.lang.Class cls, G5.d dVar) {
        this.f1623a.put(cls, dVar);
        this.f1624b.remove(cls);
        return this;
    }

    public I5.d m(java.lang.Class cls, G5.f fVar) {
        this.f1624b.put(cls, fVar);
        this.f1623a.remove(cls);
        return this;
    }
}
