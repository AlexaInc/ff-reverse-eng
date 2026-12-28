package i0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class f extends androidx.datastore.preferences.protobuf.AbstractC0828t implements androidx.datastore.preferences.protobuf.K {
    private static final i0.f DEFAULT_INSTANCE;
    private static volatile androidx.datastore.preferences.protobuf.S PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private androidx.datastore.preferences.protobuf.D preferences_ = androidx.datastore.preferences.protobuf.D.g();

    public static final class a extends androidx.datastore.preferences.protobuf.AbstractC0828t.a implements androidx.datastore.preferences.protobuf.K {
        /* synthetic */ a(i0.e eVar) {
            this();
        }

        public i0.f.a t(java.lang.String str, i0.h hVar) {
            str.getClass();
            hVar.getClass();
            j();
            ((i0.f) this.f9669b).M().put(str, hVar);
            return this;
        }

        private a() {
            super(i0.f.DEFAULT_INSTANCE);
        }
    }

    private static final class b {

        /* renamed from: a, reason: collision with root package name */
        static final androidx.datastore.preferences.protobuf.C f24800a = androidx.datastore.preferences.protobuf.C.d(androidx.datastore.preferences.protobuf.k0.b.f9564k, "", androidx.datastore.preferences.protobuf.k0.b.f9566v, i0.h.V());
    }

    static {
        i0.f fVar = new i0.f();
        DEFAULT_INSTANCE = fVar;
        androidx.datastore.preferences.protobuf.AbstractC0828t.H(i0.f.class, fVar);
    }

    private f() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public java.util.Map M() {
        return O();
    }

    private androidx.datastore.preferences.protobuf.D O() {
        if (!this.preferences_.p()) {
            this.preferences_ = this.preferences_.t();
        }
        return this.preferences_;
    }

    private androidx.datastore.preferences.protobuf.D P() {
        return this.preferences_;
    }

    public static i0.f.a Q() {
        return (i0.f.a) DEFAULT_INSTANCE.l();
    }

    public static i0.f R(java.io.InputStream inputStream) {
        return (i0.f) androidx.datastore.preferences.protobuf.AbstractC0828t.F(DEFAULT_INSTANCE, inputStream);
    }

    public java.util.Map N() {
        return j$.util.DesugarCollections.unmodifiableMap(P());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0828t
    protected final java.lang.Object o(androidx.datastore.preferences.protobuf.AbstractC0828t.d dVar, java.lang.Object obj, java.lang.Object obj2) {
        androidx.datastore.preferences.protobuf.S s9;
        i0.e eVar = null;
        switch (i0.e.f24799a[dVar.ordinal()]) {
            case 1:
                return new i0.f();
            case 2:
                return new i0.f.a(eVar);
            case 3:
                return androidx.datastore.preferences.protobuf.AbstractC0828t.D(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new java.lang.Object[]{"preferences_", i0.f.b.f24800a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                androidx.datastore.preferences.protobuf.S s10 = PARSER;
                if (s10 != null) {
                    return s10;
                }
                synchronized (i0.f.class) {
                    try {
                        s9 = PARSER;
                        if (s9 == null) {
                            s9 = new androidx.datastore.preferences.protobuf.AbstractC0828t.b(DEFAULT_INSTANCE);
                            PARSER = s9;
                        }
                    } catch (java.lang.Throwable th) {
                        throw th;
                    }
                }
                return s9;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new java.lang.UnsupportedOperationException();
        }
    }
}
