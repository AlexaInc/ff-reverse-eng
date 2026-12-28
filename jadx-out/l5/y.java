package l5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class y extends com.google.crypto.tink.shaded.protobuf.AbstractC1833x implements com.google.crypto.tink.shaded.protobuf.P {
    private static final l5.y DEFAULT_INSTANCE;
    public static final int KEY_MATERIAL_TYPE_FIELD_NUMBER = 3;
    private static volatile com.google.crypto.tink.shaded.protobuf.X PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int keyMaterialType_;
    private java.lang.String typeUrl_ = "";
    private com.google.crypto.tink.shaded.protobuf.AbstractC1818h value_ = com.google.crypto.tink.shaded.protobuf.AbstractC1818h.f21582b;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f28704a;

        static {
            int[] iArr = new int[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.values().length];
            f28704a = iArr;
            try {
                iArr[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                f28704a[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.NEW_BUILDER.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                f28704a[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                f28704a[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                f28704a[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.GET_PARSER.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                f28704a[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                f28704a[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
        }
    }

    public static final class b extends com.google.crypto.tink.shaded.protobuf.AbstractC1833x.a implements com.google.crypto.tink.shaded.protobuf.P {
        /* synthetic */ b(l5.y.a aVar) {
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

        public l5.y.b s(l5.y.c cVar) {
            g();
            ((l5.y) this.f21787b).X(cVar);
            return this;
        }

        public l5.y.b t(java.lang.String str) {
            g();
            ((l5.y) this.f21787b).Y(str);
            return this;
        }

        public l5.y.b u(com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h) {
            g();
            ((l5.y) this.f21787b).Z(abstractC1818h);
            return this;
        }

        private b() {
            super(l5.y.DEFAULT_INSTANCE);
        }
    }

    public enum c implements com.google.crypto.tink.shaded.protobuf.AbstractC1835z.a {
        UNKNOWN_KEYMATERIAL(0),
        SYMMETRIC(1),
        ASYMMETRIC_PRIVATE(2),
        ASYMMETRIC_PUBLIC(3),
        REMOTE(4),
        UNRECOGNIZED(-1);


        /* renamed from: h, reason: collision with root package name */
        private static final com.google.crypto.tink.shaded.protobuf.AbstractC1835z.b f28711h = new l5.y.c.a();

        /* renamed from: a, reason: collision with root package name */
        private final int f28713a;

        class a implements com.google.crypto.tink.shaded.protobuf.AbstractC1835z.b {
            a() {
            }
        }

        c(int i9) {
            this.f28713a = i9;
        }

        public static l5.y.c a(int i9) {
            if (i9 == 0) {
                return UNKNOWN_KEYMATERIAL;
            }
            if (i9 == 1) {
                return SYMMETRIC;
            }
            if (i9 == 2) {
                return ASYMMETRIC_PRIVATE;
            }
            if (i9 == 3) {
                return ASYMMETRIC_PUBLIC;
            }
            if (i9 != 4) {
                return null;
            }
            return REMOTE;
        }

        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.f28713a;
            }
            throw new java.lang.IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
    }

    static {
        l5.y yVar = new l5.y();
        DEFAULT_INSTANCE = yVar;
        com.google.crypto.tink.shaded.protobuf.AbstractC1833x.K(l5.y.class, yVar);
    }

    private y() {
    }

    public static l5.y S() {
        return DEFAULT_INSTANCE;
    }

    public static l5.y.b W() {
        return (l5.y.b) DEFAULT_INSTANCE.k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X(l5.y.c cVar) {
        this.keyMaterialType_ = cVar.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y(java.lang.String str) {
        str.getClass();
        this.typeUrl_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z(com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h) {
        abstractC1818h.getClass();
        this.value_ = abstractC1818h;
    }

    public l5.y.c T() {
        l5.y.c a9 = l5.y.c.a(this.keyMaterialType_);
        return a9 == null ? l5.y.c.UNRECOGNIZED : a9;
    }

    public java.lang.String U() {
        return this.typeUrl_;
    }

    public com.google.crypto.tink.shaded.protobuf.AbstractC1818h V() {
        return this.value_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.P
    public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.O getDefaultInstanceForType() {
        return super.q();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1833x
    protected final java.lang.Object n(com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d dVar, java.lang.Object obj, java.lang.Object obj2) {
        com.google.crypto.tink.shaded.protobuf.X x9;
        l5.y.a aVar = null;
        switch (l5.y.a.f28704a[dVar.ordinal()]) {
            case 1:
                return new l5.y();
            case 2:
                return new l5.y.b(aVar);
            case 3:
                return com.google.crypto.tink.shaded.protobuf.AbstractC1833x.C(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new java.lang.Object[]{"typeUrl_", "value_", "keyMaterialType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.X x10 = PARSER;
                if (x10 != null) {
                    return x10;
                }
                synchronized (l5.y.class) {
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
