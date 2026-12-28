package l5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class t extends com.google.crypto.tink.shaded.protobuf.AbstractC1833x implements com.google.crypto.tink.shaded.protobuf.P {
    private static final l5.t DEFAULT_INSTANCE;
    public static final int ENCRYPTED_KEYSET_FIELD_NUMBER = 2;
    public static final int KEYSET_INFO_FIELD_NUMBER = 3;
    private static volatile com.google.crypto.tink.shaded.protobuf.X PARSER;
    private com.google.crypto.tink.shaded.protobuf.AbstractC1818h encryptedKeyset_ = com.google.crypto.tink.shaded.protobuf.AbstractC1818h.f21582b;
    private l5.C2900D keysetInfo_;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f28690a;

        static {
            int[] iArr = new int[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.values().length];
            f28690a = iArr;
            try {
                iArr[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                f28690a[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.NEW_BUILDER.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                f28690a[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                f28690a[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                f28690a[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.GET_PARSER.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                f28690a[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                f28690a[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
        }
    }

    public static final class b extends com.google.crypto.tink.shaded.protobuf.AbstractC1833x.a implements com.google.crypto.tink.shaded.protobuf.P {
        /* synthetic */ b(l5.t.a aVar) {
            this();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.O.a
        public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.O buildPartial() {
            return super.d();
        }

        public /* bridge */ /* synthetic */ java.lang.Object clone() {
            return super.f();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.P
        public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.O getDefaultInstanceForType() {
            return super.j();
        }

        public l5.t.b s(com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h) {
            g();
            ((l5.t) this.f21787b).U(abstractC1818h);
            return this;
        }

        public l5.t.b t(l5.C2900D c2900d) {
            g();
            ((l5.t) this.f21787b).V(c2900d);
            return this;
        }

        private b() {
            super(l5.t.DEFAULT_INSTANCE);
        }
    }

    static {
        l5.t tVar = new l5.t();
        DEFAULT_INSTANCE = tVar;
        com.google.crypto.tink.shaded.protobuf.AbstractC1833x.K(l5.t.class, tVar);
    }

    private t() {
    }

    public static l5.t.b S() {
        return (l5.t.b) DEFAULT_INSTANCE.k();
    }

    public static l5.t T(java.io.InputStream inputStream, com.google.crypto.tink.shaded.protobuf.C1826p c1826p) {
        return (l5.t) com.google.crypto.tink.shaded.protobuf.AbstractC1833x.F(DEFAULT_INSTANCE, inputStream, c1826p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U(com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h) {
        abstractC1818h.getClass();
        this.encryptedKeyset_ = abstractC1818h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(l5.C2900D c2900d) {
        c2900d.getClass();
        this.keysetInfo_ = c2900d;
    }

    public com.google.crypto.tink.shaded.protobuf.AbstractC1818h R() {
        return this.encryptedKeyset_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.P
    public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.O getDefaultInstanceForType() {
        return super.q();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1833x
    protected final java.lang.Object n(com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d dVar, java.lang.Object obj, java.lang.Object obj2) {
        com.google.crypto.tink.shaded.protobuf.X x9;
        l5.t.a aVar = null;
        switch (l5.t.a.f28690a[dVar.ordinal()]) {
            case 1:
                return new l5.t();
            case 2:
                return new l5.t.b(aVar);
            case 3:
                return com.google.crypto.tink.shaded.protobuf.AbstractC1833x.C(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002\n\u0003\t", new java.lang.Object[]{"encryptedKeyset_", "keysetInfo_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.X x10 = PARSER;
                if (x10 != null) {
                    return x10;
                }
                synchronized (l5.t.class) {
                    try {
                        x9 = PARSER;
                        if (x9 == null) {
                            x9 = new com.google.crypto.tink.shaded.protobuf.AbstractC1833x.b(DEFAULT_INSTANCE);
                            PARSER = x9;
                        }
                    } catch (java.lang.Throwable th) {
                        throw th;
                    }
                }
                return x9;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new java.lang.UnsupportedOperationException();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.O
    public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.O.a newBuilderForType() {
        return super.B();
    }
}
