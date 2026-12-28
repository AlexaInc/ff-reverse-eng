package l5;

/* renamed from: l5.C, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C2899C extends com.google.crypto.tink.shaded.protobuf.AbstractC1833x implements com.google.crypto.tink.shaded.protobuf.P {
    private static final l5.C2899C DEFAULT_INSTANCE;
    public static final int KEY_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.X PARSER = null;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    private com.google.crypto.tink.shaded.protobuf.AbstractC1835z.d key_ = com.google.crypto.tink.shaded.protobuf.AbstractC1833x.o();
    private int primaryKeyId_;

    /* renamed from: l5.C$a */
    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f28653a;

        static {
            int[] iArr = new int[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.values().length];
            f28653a = iArr;
            try {
                iArr[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                f28653a[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.NEW_BUILDER.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                f28653a[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                f28653a[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                f28653a[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.GET_PARSER.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                f28653a[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                f28653a[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: l5.C$b */
    public static final class b extends com.google.crypto.tink.shaded.protobuf.AbstractC1833x.a implements com.google.crypto.tink.shaded.protobuf.P {
        /* synthetic */ b(l5.C2899C.a aVar) {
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

        public l5.C2899C.b s(l5.C2899C.c cVar) {
            g();
            ((l5.C2899C) this.f21787b).R(cVar);
            return this;
        }

        public l5.C2899C.c t(int i9) {
            return ((l5.C2899C) this.f21787b).T(i9);
        }

        public int u() {
            return ((l5.C2899C) this.f21787b).U();
        }

        public java.util.List v() {
            return j$.util.DesugarCollections.unmodifiableList(((l5.C2899C) this.f21787b).V());
        }

        public l5.C2899C.b w(int i9) {
            g();
            ((l5.C2899C) this.f21787b).a0(i9);
            return this;
        }

        private b() {
            super(l5.C2899C.DEFAULT_INSTANCE);
        }
    }

    /* renamed from: l5.C$c */
    public static final class c extends com.google.crypto.tink.shaded.protobuf.AbstractC1833x implements com.google.crypto.tink.shaded.protobuf.P {
        private static final l5.C2899C.c DEFAULT_INSTANCE;
        public static final int KEY_DATA_FIELD_NUMBER = 1;
        public static final int KEY_ID_FIELD_NUMBER = 3;
        public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 4;
        private static volatile com.google.crypto.tink.shaded.protobuf.X PARSER = null;
        public static final int STATUS_FIELD_NUMBER = 2;
        private l5.y keyData_;
        private int keyId_;
        private int outputPrefixType_;
        private int status_;

        /* renamed from: l5.C$c$a */
        public static final class a extends com.google.crypto.tink.shaded.protobuf.AbstractC1833x.a implements com.google.crypto.tink.shaded.protobuf.P {
            /* synthetic */ a(l5.C2899C.a aVar) {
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

            public l5.C2899C.c.a s(l5.y yVar) {
                g();
                ((l5.C2899C.c) this.f21787b).Z(yVar);
                return this;
            }

            public l5.C2899C.c.a t(int i9) {
                g();
                ((l5.C2899C.c) this.f21787b).a0(i9);
                return this;
            }

            public l5.C2899C.c.a u(l5.EnumC2905I enumC2905I) {
                g();
                ((l5.C2899C.c) this.f21787b).b0(enumC2905I);
                return this;
            }

            public l5.C2899C.c.a v(l5.z zVar) {
                g();
                ((l5.C2899C.c) this.f21787b).c0(zVar);
                return this;
            }

            private a() {
                super(l5.C2899C.c.DEFAULT_INSTANCE);
            }
        }

        static {
            l5.C2899C.c cVar = new l5.C2899C.c();
            DEFAULT_INSTANCE = cVar;
            com.google.crypto.tink.shaded.protobuf.AbstractC1833x.K(l5.C2899C.c.class, cVar);
        }

        private c() {
        }

        public static l5.C2899C.c.a Y() {
            return (l5.C2899C.c.a) DEFAULT_INSTANCE.k();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Z(l5.y yVar) {
            yVar.getClass();
            this.keyData_ = yVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a0(int i9) {
            this.keyId_ = i9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b0(l5.EnumC2905I enumC2905I) {
            this.outputPrefixType_ = enumC2905I.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c0(l5.z zVar) {
            this.status_ = zVar.getNumber();
        }

        public l5.y T() {
            l5.y yVar = this.keyData_;
            return yVar == null ? l5.y.S() : yVar;
        }

        public int U() {
            return this.keyId_;
        }

        public l5.EnumC2905I V() {
            l5.EnumC2905I a9 = l5.EnumC2905I.a(this.outputPrefixType_);
            return a9 == null ? l5.EnumC2905I.UNRECOGNIZED : a9;
        }

        public l5.z W() {
            l5.z a9 = l5.z.a(this.status_);
            return a9 == null ? l5.z.UNRECOGNIZED : a9;
        }

        public boolean X() {
            return this.keyData_ != null;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.P
        public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.O getDefaultInstanceForType() {
            return super.q();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1833x
        protected final java.lang.Object n(com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d dVar, java.lang.Object obj, java.lang.Object obj2) {
            com.google.crypto.tink.shaded.protobuf.X x9;
            l5.C2899C.a aVar = null;
            switch (l5.C2899C.a.f28653a[dVar.ordinal()]) {
                case 1:
                    return new l5.C2899C.c();
                case 2:
                    return new l5.C2899C.c.a(aVar);
                case 3:
                    return com.google.crypto.tink.shaded.protobuf.AbstractC1833x.C(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0002\f\u0003\u000b\u0004\f", new java.lang.Object[]{"keyData_", "status_", "keyId_", "outputPrefixType_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    com.google.crypto.tink.shaded.protobuf.X x10 = PARSER;
                    if (x10 != null) {
                        return x10;
                    }
                    synchronized (l5.C2899C.c.class) {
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
        l5.C2899C c2899c = new l5.C2899C();
        DEFAULT_INSTANCE = c2899c;
        com.google.crypto.tink.shaded.protobuf.AbstractC1833x.K(l5.C2899C.class, c2899c);
    }

    private C2899C() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(l5.C2899C.c cVar) {
        cVar.getClass();
        S();
        this.key_.add(cVar);
    }

    private void S() {
        com.google.crypto.tink.shaded.protobuf.AbstractC1835z.d dVar = this.key_;
        if (dVar.isModifiable()) {
            return;
        }
        this.key_ = com.google.crypto.tink.shaded.protobuf.AbstractC1833x.A(dVar);
    }

    public static l5.C2899C.b X() {
        return (l5.C2899C.b) DEFAULT_INSTANCE.k();
    }

    public static l5.C2899C Y(java.io.InputStream inputStream, com.google.crypto.tink.shaded.protobuf.C1826p c1826p) {
        return (l5.C2899C) com.google.crypto.tink.shaded.protobuf.AbstractC1833x.F(DEFAULT_INSTANCE, inputStream, c1826p);
    }

    public static l5.C2899C Z(byte[] bArr, com.google.crypto.tink.shaded.protobuf.C1826p c1826p) {
        return (l5.C2899C) com.google.crypto.tink.shaded.protobuf.AbstractC1833x.G(DEFAULT_INSTANCE, bArr, c1826p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(int i9) {
        this.primaryKeyId_ = i9;
    }

    public l5.C2899C.c T(int i9) {
        return (l5.C2899C.c) this.key_.get(i9);
    }

    public int U() {
        return this.key_.size();
    }

    public java.util.List V() {
        return this.key_;
    }

    public int W() {
        return this.primaryKeyId_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.P
    public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.O getDefaultInstanceForType() {
        return super.q();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1833x
    protected final java.lang.Object n(com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d dVar, java.lang.Object obj, java.lang.Object obj2) {
        com.google.crypto.tink.shaded.protobuf.X x9;
        l5.C2899C.a aVar = null;
        switch (l5.C2899C.a.f28653a[dVar.ordinal()]) {
            case 1:
                return new l5.C2899C();
            case 2:
                return new l5.C2899C.b(aVar);
            case 3:
                return com.google.crypto.tink.shaded.protobuf.AbstractC1833x.C(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new java.lang.Object[]{"primaryKeyId_", "key_", l5.C2899C.c.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.X x10 = PARSER;
                if (x10 != null) {
                    return x10;
                }
                synchronized (l5.C2899C.class) {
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
