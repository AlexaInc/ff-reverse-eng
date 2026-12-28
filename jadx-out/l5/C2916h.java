package l5;

/* renamed from: l5.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C2916h extends com.google.crypto.tink.shaded.protobuf.AbstractC1833x implements com.google.crypto.tink.shaded.protobuf.P {
    private static final l5.C2916h DEFAULT_INSTANCE;
    public static final int IV_SIZE_FIELD_NUMBER = 1;
    private static volatile com.google.crypto.tink.shaded.protobuf.X PARSER;
    private int ivSize_;

    /* renamed from: l5.h$a */
    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f28678a;

        static {
            int[] iArr = new int[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.values().length];
            f28678a = iArr;
            try {
                iArr[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                f28678a[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.NEW_BUILDER.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                f28678a[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                f28678a[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                f28678a[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.GET_PARSER.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                f28678a[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                f28678a[com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: l5.h$b */
    public static final class b extends com.google.crypto.tink.shaded.protobuf.AbstractC1833x.a implements com.google.crypto.tink.shaded.protobuf.P {
        /* synthetic */ b(l5.C2916h.a aVar) {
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

        public l5.C2916h.b s(int i9) {
            g();
            ((l5.C2916h) this.f21787b).T(i9);
            return this;
        }

        private b() {
            super(l5.C2916h.DEFAULT_INSTANCE);
        }
    }

    static {
        l5.C2916h c2916h = new l5.C2916h();
        DEFAULT_INSTANCE = c2916h;
        com.google.crypto.tink.shaded.protobuf.AbstractC1833x.K(l5.C2916h.class, c2916h);
    }

    private C2916h() {
    }

    public static l5.C2916h Q() {
        return DEFAULT_INSTANCE;
    }

    public static l5.C2916h.b S() {
        return (l5.C2916h.b) DEFAULT_INSTANCE.k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(int i9) {
        this.ivSize_ = i9;
    }

    public int R() {
        return this.ivSize_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.P
    public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.O getDefaultInstanceForType() {
        return super.q();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1833x
    protected final java.lang.Object n(com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d dVar, java.lang.Object obj, java.lang.Object obj2) {
        com.google.crypto.tink.shaded.protobuf.X x9;
        l5.C2916h.a aVar = null;
        switch (l5.C2916h.a.f28678a[dVar.ordinal()]) {
            case 1:
                return new l5.C2916h();
            case 2:
                return new l5.C2916h.b(aVar);
            case 3:
                return com.google.crypto.tink.shaded.protobuf.AbstractC1833x.C(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new java.lang.Object[]{"ivSize_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.X x10 = PARSER;
                if (x10 != null) {
                    return x10;
                }
                synchronized (l5.C2916h.class) {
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
