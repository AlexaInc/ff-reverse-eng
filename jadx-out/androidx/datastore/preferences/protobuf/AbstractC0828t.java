package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.t, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC0828t extends androidx.datastore.preferences.protobuf.AbstractC0810a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static java.util.Map<java.lang.Object, androidx.datastore.preferences.protobuf.AbstractC0828t> defaultInstanceMap = new j$.util.concurrent.ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected androidx.datastore.preferences.protobuf.g0 unknownFields = androidx.datastore.preferences.protobuf.g0.c();

    /* renamed from: androidx.datastore.preferences.protobuf.t$a */
    public static abstract class a extends androidx.datastore.preferences.protobuf.AbstractC0810a.AbstractC0162a {

        /* renamed from: a, reason: collision with root package name */
        private final androidx.datastore.preferences.protobuf.AbstractC0828t f9668a;

        /* renamed from: b, reason: collision with root package name */
        protected androidx.datastore.preferences.protobuf.AbstractC0828t f9669b;

        protected a(androidx.datastore.preferences.protobuf.AbstractC0828t abstractC0828t) {
            this.f9668a = abstractC0828t;
            if (abstractC0828t.y()) {
                throw new java.lang.IllegalArgumentException("Default instance must be immutable.");
            }
            this.f9669b = s();
        }

        private static void q(java.lang.Object obj, java.lang.Object obj2) {
            androidx.datastore.preferences.protobuf.U.a().d(obj).mergeFrom(obj, obj2);
        }

        private androidx.datastore.preferences.protobuf.AbstractC0828t s() {
            return this.f9668a.E();
        }

        public final androidx.datastore.preferences.protobuf.AbstractC0828t f() {
            androidx.datastore.preferences.protobuf.AbstractC0828t buildPartial = buildPartial();
            if (buildPartial.w()) {
                return buildPartial;
            }
            throw androidx.datastore.preferences.protobuf.AbstractC0810a.AbstractC0162a.d(buildPartial);
        }

        @Override // androidx.datastore.preferences.protobuf.J.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public androidx.datastore.preferences.protobuf.AbstractC0828t buildPartial() {
            if (!this.f9669b.y()) {
                return this.f9669b;
            }
            this.f9669b.z();
            return this.f9669b;
        }

        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public androidx.datastore.preferences.protobuf.AbstractC0828t.a clone() {
            androidx.datastore.preferences.protobuf.AbstractC0828t.a newBuilderForType = getDefaultInstanceForType().newBuilderForType();
            newBuilderForType.f9669b = buildPartial();
            return newBuilderForType;
        }

        protected final void j() {
            if (this.f9669b.y()) {
                return;
            }
            k();
        }

        protected void k() {
            androidx.datastore.preferences.protobuf.AbstractC0828t s9 = s();
            q(s9, this.f9669b);
            this.f9669b = s9;
        }

        @Override // androidx.datastore.preferences.protobuf.K
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public androidx.datastore.preferences.protobuf.AbstractC0828t getDefaultInstanceForType() {
            return this.f9668a;
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.t$b */
    protected static class b extends androidx.datastore.preferences.protobuf.AbstractC0811b {

        /* renamed from: b, reason: collision with root package name */
        private final androidx.datastore.preferences.protobuf.AbstractC0828t f9670b;

        public b(androidx.datastore.preferences.protobuf.AbstractC0828t abstractC0828t) {
            this.f9670b = abstractC0828t;
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.t$c */
    public static class c extends androidx.datastore.preferences.protobuf.AbstractC0820k {
    }

    /* renamed from: androidx.datastore.preferences.protobuf.t$d */
    public enum d {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    protected static androidx.datastore.preferences.protobuf.AbstractC0829u.b B(androidx.datastore.preferences.protobuf.AbstractC0829u.b bVar) {
        int size = bVar.size();
        return bVar.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
    }

    protected static java.lang.Object D(androidx.datastore.preferences.protobuf.J j9, java.lang.String str, java.lang.Object[] objArr) {
        return new androidx.datastore.preferences.protobuf.W(j9, str, objArr);
    }

    protected static androidx.datastore.preferences.protobuf.AbstractC0828t F(androidx.datastore.preferences.protobuf.AbstractC0828t abstractC0828t, java.io.InputStream inputStream) {
        return g(G(abstractC0828t, androidx.datastore.preferences.protobuf.AbstractC0816g.g(inputStream), androidx.datastore.preferences.protobuf.C0822m.b()));
    }

    static androidx.datastore.preferences.protobuf.AbstractC0828t G(androidx.datastore.preferences.protobuf.AbstractC0828t abstractC0828t, androidx.datastore.preferences.protobuf.AbstractC0816g abstractC0816g, androidx.datastore.preferences.protobuf.C0822m c0822m) {
        androidx.datastore.preferences.protobuf.AbstractC0828t E9 = abstractC0828t.E();
        try {
            androidx.datastore.preferences.protobuf.Y d9 = androidx.datastore.preferences.protobuf.U.a().d(E9);
            d9.a(E9, androidx.datastore.preferences.protobuf.C0817h.f(abstractC0816g), c0822m);
            d9.makeImmutable(E9);
            return E9;
        } catch (androidx.datastore.preferences.protobuf.e0 e9) {
            throw e9.a().k(E9);
        } catch (androidx.datastore.preferences.protobuf.C0830v e10) {
            e = e10;
            if (e.a()) {
                e = new androidx.datastore.preferences.protobuf.C0830v(e);
            }
            throw e.k(E9);
        } catch (java.io.IOException e11) {
            if (e11.getCause() instanceof androidx.datastore.preferences.protobuf.C0830v) {
                throw ((androidx.datastore.preferences.protobuf.C0830v) e11.getCause());
            }
            throw new androidx.datastore.preferences.protobuf.C0830v(e11).k(E9);
        } catch (java.lang.RuntimeException e12) {
            if (e12.getCause() instanceof androidx.datastore.preferences.protobuf.C0830v) {
                throw ((androidx.datastore.preferences.protobuf.C0830v) e12.getCause());
            }
            throw e12;
        }
    }

    protected static void H(java.lang.Class cls, androidx.datastore.preferences.protobuf.AbstractC0828t abstractC0828t) {
        abstractC0828t.A();
        defaultInstanceMap.put(cls, abstractC0828t);
    }

    private static androidx.datastore.preferences.protobuf.AbstractC0828t g(androidx.datastore.preferences.protobuf.AbstractC0828t abstractC0828t) {
        if (abstractC0828t == null || abstractC0828t.w()) {
            return abstractC0828t;
        }
        throw abstractC0828t.d().a().k(abstractC0828t);
    }

    private int k(androidx.datastore.preferences.protobuf.Y y9) {
        return y9 == null ? androidx.datastore.preferences.protobuf.U.a().d(this).getSerializedSize(this) : y9.getSerializedSize(this);
    }

    protected static androidx.datastore.preferences.protobuf.AbstractC0829u.b p() {
        return androidx.datastore.preferences.protobuf.V.d();
    }

    static androidx.datastore.preferences.protobuf.AbstractC0828t q(java.lang.Class cls) {
        androidx.datastore.preferences.protobuf.AbstractC0828t abstractC0828t = defaultInstanceMap.get(cls);
        if (abstractC0828t == null) {
            try {
                java.lang.Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC0828t = defaultInstanceMap.get(cls);
            } catch (java.lang.ClassNotFoundException e9) {
                throw new java.lang.IllegalStateException("Class initialization cannot fail.", e9);
            }
        }
        if (abstractC0828t != null) {
            return abstractC0828t;
        }
        androidx.datastore.preferences.protobuf.AbstractC0828t defaultInstanceForType = ((androidx.datastore.preferences.protobuf.AbstractC0828t) androidx.datastore.preferences.protobuf.i0.i(cls)).getDefaultInstanceForType();
        if (defaultInstanceForType == null) {
            throw new java.lang.IllegalStateException();
        }
        defaultInstanceMap.put(cls, defaultInstanceForType);
        return defaultInstanceForType;
    }

    static java.lang.Object v(java.lang.reflect.Method method, java.lang.Object obj, java.lang.Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (java.lang.IllegalAccessException e9) {
            throw new java.lang.RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e9);
        } catch (java.lang.reflect.InvocationTargetException e10) {
            java.lang.Throwable cause = e10.getCause();
            if (cause instanceof java.lang.RuntimeException) {
                throw ((java.lang.RuntimeException) cause);
            }
            if (cause instanceof java.lang.Error) {
                throw ((java.lang.Error) cause);
            }
            throw new java.lang.RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static final boolean x(androidx.datastore.preferences.protobuf.AbstractC0828t abstractC0828t, boolean z9) {
        byte byteValue = ((java.lang.Byte) abstractC0828t.m(androidx.datastore.preferences.protobuf.AbstractC0828t.d.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean isInitialized = androidx.datastore.preferences.protobuf.U.a().d(abstractC0828t).isInitialized(abstractC0828t);
        if (z9) {
            abstractC0828t.n(androidx.datastore.preferences.protobuf.AbstractC0828t.d.SET_MEMOIZED_IS_INITIALIZED, isInitialized ? abstractC0828t : null);
        }
        return isInitialized;
    }

    void A() {
        this.memoizedSerializedSize &= com.google.protobuf.Reader.READ_DONE;
    }

    @Override // androidx.datastore.preferences.protobuf.J
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final androidx.datastore.preferences.protobuf.AbstractC0828t.a newBuilderForType() {
        return (androidx.datastore.preferences.protobuf.AbstractC0828t.a) m(androidx.datastore.preferences.protobuf.AbstractC0828t.d.NEW_BUILDER);
    }

    androidx.datastore.preferences.protobuf.AbstractC0828t E() {
        return (androidx.datastore.preferences.protobuf.AbstractC0828t) m(androidx.datastore.preferences.protobuf.AbstractC0828t.d.NEW_MUTABLE_INSTANCE);
    }

    void I(int i9) {
        this.memoizedHashCode = i9;
    }

    void J(int i9) {
        if (i9 >= 0) {
            this.memoizedSerializedSize = (i9 & com.google.protobuf.Reader.READ_DONE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        } else {
            throw new java.lang.IllegalStateException("serialized size must be non-negative, was " + i9);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.J
    public void a(androidx.datastore.preferences.protobuf.AbstractC0818i abstractC0818i) {
        androidx.datastore.preferences.protobuf.U.a().d(this).b(this, androidx.datastore.preferences.protobuf.C0819j.g(abstractC0818i));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0810a
    int c(androidx.datastore.preferences.protobuf.Y y9) {
        if (!y()) {
            if (t() != Integer.MAX_VALUE) {
                return t();
            }
            int k9 = k(y9);
            J(k9);
            return k9;
        }
        int k10 = k(y9);
        if (k10 >= 0) {
            return k10;
        }
        throw new java.lang.IllegalStateException("serialized size must be non-negative, was " + k10);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return androidx.datastore.preferences.protobuf.U.a().d(this).equals(this, (androidx.datastore.preferences.protobuf.AbstractC0828t) obj);
        }
        return false;
    }

    java.lang.Object f() {
        return m(androidx.datastore.preferences.protobuf.AbstractC0828t.d.BUILD_MESSAGE_INFO);
    }

    @Override // androidx.datastore.preferences.protobuf.J
    public int getSerializedSize() {
        return c(null);
    }

    void h() {
        this.memoizedHashCode = 0;
    }

    public int hashCode() {
        if (y()) {
            return j();
        }
        if (u()) {
            I(j());
        }
        return s();
    }

    void i() {
        J(com.google.protobuf.Reader.READ_DONE);
    }

    int j() {
        return androidx.datastore.preferences.protobuf.U.a().d(this).hashCode(this);
    }

    protected final androidx.datastore.preferences.protobuf.AbstractC0828t.a l() {
        return (androidx.datastore.preferences.protobuf.AbstractC0828t.a) m(androidx.datastore.preferences.protobuf.AbstractC0828t.d.NEW_BUILDER);
    }

    protected java.lang.Object m(androidx.datastore.preferences.protobuf.AbstractC0828t.d dVar) {
        return o(dVar, null, null);
    }

    protected java.lang.Object n(androidx.datastore.preferences.protobuf.AbstractC0828t.d dVar, java.lang.Object obj) {
        return o(dVar, obj, null);
    }

    protected abstract java.lang.Object o(androidx.datastore.preferences.protobuf.AbstractC0828t.d dVar, java.lang.Object obj, java.lang.Object obj2);

    @Override // androidx.datastore.preferences.protobuf.K
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public final androidx.datastore.preferences.protobuf.AbstractC0828t getDefaultInstanceForType() {
        return (androidx.datastore.preferences.protobuf.AbstractC0828t) m(androidx.datastore.preferences.protobuf.AbstractC0828t.d.GET_DEFAULT_INSTANCE);
    }

    int s() {
        return this.memoizedHashCode;
    }

    int t() {
        return this.memoizedSerializedSize & com.google.protobuf.Reader.READ_DONE;
    }

    public java.lang.String toString() {
        return androidx.datastore.preferences.protobuf.L.f(this, super.toString());
    }

    boolean u() {
        return s() == 0;
    }

    public final boolean w() {
        return x(this, true);
    }

    boolean y() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    protected void z() {
        androidx.datastore.preferences.protobuf.U.a().d(this).makeImmutable(this);
        A();
    }
}
