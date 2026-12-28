package l5;

/* renamed from: l5.D, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C2900D extends com.google.crypto.tink.shaded.protobuf.AbstractC1833x implements com.google.crypto.tink.shaded.protobuf.P {
    private static final l5.C2900D DEFAULT_INSTANCE;
    public static final int KEY_INFO_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.X PARSER = null;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    private com.google.crypto.tink.shaded.protobuf.AbstractC1835z.d keyInfo_ = com.google.crypto.tink.shaded.protobuf.AbstractC1833x.o();
    private int primaryKeyId_;

    /* renamed from: l5.D$a */
    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f28654a;

        static {
            int[] iArr = new int[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.values().length];
            f28654a = iArr;
            try {
                iArr[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                f28654a[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.NEW_BUILDER.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                f28654a[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                f28654a[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                f28654a[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.GET_PARSER.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                f28654a[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                f28654a[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: l5.D$b */
    public static final class b extends com.google.crypto.tink.shaded.protobuf.AbstractC1833x.a implements com.google.crypto.tink.shaded.protobuf.P {
        /* synthetic */ b(l5.C2900D.a aVar) {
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

        public l5.C2900D.b s(l5.C2900D.c cVar) {
            g();
            ((l5.C2900D) this.f21787b).R(cVar);
            return this;
        }

        public l5.C2900D.b t(int i9) {
            g();
            ((l5.C2900D) this.f21787b).V(i9);
            return this;
        }

        private b() {
            super(l5.C2900D.DEFAULT_INSTANCE);
        }
    }

    /* renamed from: l5.D$c */
    public static final class c extends com.google.crypto.tink.shaded.protobuf.AbstractC1833x implements com.google.crypto.tink.shaded.protobuf.P {
        private static final l5.C2900D.c DEFAULT_INSTANCE;
        public static final int KEY_ID_FIELD_NUMBER = 3;
        public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 4;
        private static volatile com.google.crypto.tink.shaded.protobuf.X PARSER = null;
        public static final int STATUS_FIELD_NUMBER = 2;
        public static final int TYPE_URL_FIELD_NUMBER = 1;
        private int keyId_;
        private int outputPrefixType_;
        private int status_;
        private java.lang.String typeUrl_ = "";

        /* renamed from: l5.D$c$a */
        public static final class a extends com.google.crypto.tink.shaded.protobuf.AbstractC1833x.a implements com.google.crypto.tink.shaded.protobuf.P {
            /* synthetic */ a(l5.C2900D.a aVar) {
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

            public l5.C2900D.c.a s(int i9) {
                g();
                ((l5.C2900D.c) this.f21787b).V(i9);
                return this;
            }

            public l5.C2900D.c.a t(l5.EnumC2905I enumC2905I) {
                g();
                ((l5.C2900D.c) this.f21787b).W(enumC2905I);
                return this;
            }

            public l5.C2900D.c.a u(l5.z zVar) {
                g();
                ((l5.C2900D.c) this.f21787b).X(zVar);
                return this;
            }

            public l5.C2900D.c.a v(java.lang.String str) {
                g();
                ((l5.C2900D.c) this.f21787b).Y(str);
                return this;
            }

            private a() {
                super(l5.C2900D.c.DEFAULT_INSTANCE);
            }
        }

        static {
            l5.C2900D.c cVar = new l5.C2900D.c();
            DEFAULT_INSTANCE = cVar;
            com.google.crypto.tink.shaded.protobuf.AbstractC1833x.K(l5.C2900D.c.class, cVar);
        }

        private c() {
        }

        public static l5.C2900D.c.a U() {
            return (l5.C2900D.c.a) DEFAULT_INSTANCE.k();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void V(int i9) {
            this.keyId_ = i9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void W(l5.EnumC2905I enumC2905I) {
            this.outputPrefixType_ = enumC2905I.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void X(l5.z zVar) {
            this.status_ = zVar.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Y(java.lang.String str) {
            str.getClass();
            this.typeUrl_ = str;
        }

        public int T() {
            return this.keyId_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.P
        public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.O getDefaultInstanceForType() {
            return super.q();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1833x
        protected final java.lang.Object n(com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d dVar, java.lang.Object obj, java.lang.Object obj2) {
            com.google.crypto.tink.shaded.protobuf.X x9;
            l5.C2900D.a aVar = null;
            switch (l5.C2900D.a.f28654a[dVar.ordinal()]) {
                case 1:
                    return new l5.C2900D.c();
                case 2:
                    return new l5.C2900D.c.a(aVar);
                case 3:
                    return com.google.crypto.tink.shaded.protobuf.AbstractC1833x.C(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new java.lang.Object[]{"typeUrl_", "status_", "keyId_", "outputPrefixType_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    com.google.crypto.tink.shaded.protobuf.X x10 = PARSER;
                    if (x10 != null) {
                        return x10;
                    }
                    synchronized (l5.C2900D.c.class) {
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

    static {
        l5.C2900D c2900d = new l5.C2900D();
        DEFAULT_INSTANCE = c2900d;
        com.google.crypto.tink.shaded.protobuf.AbstractC1833x.K(l5.C2900D.class, c2900d);
    }

    private C2900D() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(l5.C2900D.c cVar) {
        cVar.getClass();
        S();
        this.keyInfo_.add(cVar);
    }

    private void S() {
        com.google.crypto.tink.shaded.protobuf.AbstractC1835z.d dVar = this.keyInfo_;
        if (dVar.isModifiable()) {
            return;
        }
        this.keyInfo_ = com.google.crypto.tink.shaded.protobuf.AbstractC1833x.A(dVar);
    }

    public static l5.C2900D.b U() {
        return (l5.C2900D.b) DEFAULT_INSTANCE.k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(int i9) {
        this.primaryKeyId_ = i9;
    }

    public l5.C2900D.c T(int i9) {
        return (l5.C2900D.c) this.keyInfo_.get(i9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.P
    public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.O getDefaultInstanceForType() {
        return super.q();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1833x
    protected final java.lang.Object n(com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d dVar, java.lang.Object obj, java.lang.Object obj2) {
        com.google.crypto.tink.shaded.protobuf.X x9;
        l5.C2900D.a aVar = null;
        switch (l5.C2900D.a.f28654a[dVar.ordinal()]) {
            case 1:
                return new l5.C2900D();
            case 2:
                return new l5.C2900D.b(aVar);
            case 3:
                return com.google.crypto.tink.shaded.protobuf.AbstractC1833x.C(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new java.lang.Object[]{"primaryKeyId_", "keyInfo_", l5.C2900D.c.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.X x10 = PARSER;
                if (x10 != null) {
                    return x10;
                }
                synchronized (l5.C2900D.class) {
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
