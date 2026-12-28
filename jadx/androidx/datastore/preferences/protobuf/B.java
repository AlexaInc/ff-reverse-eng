package androidx.datastore.preferences.protobuf;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class B implements Z {

    /* renamed from: b, reason: collision with root package name */
    private static final I f6416b = new a();

    /* renamed from: a, reason: collision with root package name */
    private final I f6417a;

    class a implements I {
        a() {
        }

        @Override // androidx.datastore.preferences.protobuf.I
        public boolean isSupported(Class cls) {
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.I
        public H messageInfoFor(Class cls) {
            throw new IllegalStateException("This should never be called.");
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6418a;

        static {
            int[] iArr = new int[T.values().length];
            f6418a = iArr;
            try {
                iArr[T.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    private static class c implements I {

        /* renamed from: a, reason: collision with root package name */
        private I[] f6419a;

        c(I... iArr) {
            this.f6419a = iArr;
        }

        @Override // androidx.datastore.preferences.protobuf.I
        public boolean isSupported(Class cls) {
            for (I i5 : this.f6419a) {
                if (i5.isSupported(cls)) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.I
        public H messageInfoFor(Class cls) {
            for (I i5 : this.f6419a) {
                if (i5.isSupported(cls)) {
                    return i5.messageInfoFor(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }
    }

    public B() {
        this(b());
    }

    private static boolean a(H h5) {
        return b.f6418a[h5.getSyntax().ordinal()] != 1;
    }

    private static I b() {
        return new c(C0489s.a(), c());
    }

    private static I c() {
        if (U.f6462d) {
            return f6416b;
        }
        try {
            return (I) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return f6416b;
        }
    }

    private static Y d(Class cls, H h5) {
        if (e(cls)) {
            return M.G(cls, h5, Q.b(), A.b(), a0.K(), a(h5) ? AbstractC0487p.b() : null, G.b());
        }
        O a5 = Q.a();
        AbstractC0485n abstractC0485n = null;
        InterfaceC0495y a6 = A.a();
        f0 J5 = a0.J();
        if (a(h5)) {
            abstractC0485n = AbstractC0487p.a();
        }
        return M.G(cls, h5, a5, a6, J5, abstractC0485n, G.a());
    }

    private static boolean e(Class cls) {
        return U.f6462d || AbstractC0490t.class.isAssignableFrom(cls);
    }

    @Override // androidx.datastore.preferences.protobuf.Z
    public Y createSchema(Class cls) {
        a0.G(cls);
        H messageInfoFor = this.f6417a.messageInfoFor(cls);
        return messageInfoFor.isMessageSetWireFormat() ? e(cls) ? N.e(a0.K(), AbstractC0487p.b(), messageInfoFor.getDefaultInstance()) : N.e(a0.J(), AbstractC0487p.a(), messageInfoFor.getDefaultInstance()) : d(cls, messageInfoFor);
    }

    private B(I i5) {
        this.f6417a = (I) AbstractC0491u.b(i5, "messageInfoFactory");
    }
}
