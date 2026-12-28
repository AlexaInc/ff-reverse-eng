package i0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class g extends androidx.datastore.preferences.protobuf.AbstractC0828t implements androidx.datastore.preferences.protobuf.K {
    private static final i0.g DEFAULT_INSTANCE;
    private static volatile androidx.datastore.preferences.protobuf.S PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private androidx.datastore.preferences.protobuf.AbstractC0829u.b strings_ = androidx.datastore.preferences.protobuf.AbstractC0828t.p();

    public static final class a extends androidx.datastore.preferences.protobuf.AbstractC0828t.a implements androidx.datastore.preferences.protobuf.K {
        /* synthetic */ a(i0.e eVar) {
            this();
        }

        public i0.g.a t(java.lang.Iterable iterable) {
            j();
            ((i0.g) this.f9669b).M(iterable);
            return this;
        }

        private a() {
            super(i0.g.DEFAULT_INSTANCE);
        }
    }

    static {
        i0.g gVar = new i0.g();
        DEFAULT_INSTANCE = gVar;
        androidx.datastore.preferences.protobuf.AbstractC0828t.H(i0.g.class, gVar);
    }

    private g() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M(java.lang.Iterable iterable) {
        N();
        androidx.datastore.preferences.protobuf.AbstractC0810a.b(iterable, this.strings_);
    }

    private void N() {
        androidx.datastore.preferences.protobuf.AbstractC0829u.b bVar = this.strings_;
        if (bVar.isModifiable()) {
            return;
        }
        this.strings_ = androidx.datastore.preferences.protobuf.AbstractC0828t.B(bVar);
    }

    public static i0.g O() {
        return DEFAULT_INSTANCE;
    }

    public static i0.g.a Q() {
        return (i0.g.a) DEFAULT_INSTANCE.l();
    }

    public java.util.List P() {
        return this.strings_;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0828t
    protected final java.lang.Object o(androidx.datastore.preferences.protobuf.AbstractC0828t.d dVar, java.lang.Object obj, java.lang.Object obj2) {
        androidx.datastore.preferences.protobuf.S s9;
        i0.e eVar = null;
        switch (i0.e.f24799a[dVar.ordinal()]) {
            case 1:
                return new i0.g();
            case 2:
                return new i0.g.a(eVar);
            case 3:
                return androidx.datastore.preferences.protobuf.AbstractC0828t.D(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new java.lang.Object[]{"strings_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                androidx.datastore.preferences.protobuf.S s10 = PARSER;
                if (s10 != null) {
                    return s10;
                }
                synchronized (i0.g.class) {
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
