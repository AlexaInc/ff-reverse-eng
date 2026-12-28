package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.x, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC1833x extends com.google.crypto.tink.shaded.protobuf.AbstractC1811a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static java.util.Map<java.lang.Object, com.google.crypto.tink.shaded.protobuf.AbstractC1833x> defaultInstanceMap = new j$.util.concurrent.ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected com.google.crypto.tink.shaded.protobuf.l0 unknownFields = com.google.crypto.tink.shaded.protobuf.l0.c();

    /* renamed from: com.google.crypto.tink.shaded.protobuf.x$a */
    public static abstract class a extends com.google.crypto.tink.shaded.protobuf.AbstractC1811a.AbstractC0268a {

        /* renamed from: a, reason: collision with root package name */
        private final com.google.crypto.tink.shaded.protobuf.AbstractC1833x f21786a;

        /* renamed from: b, reason: collision with root package name */
        protected com.google.crypto.tink.shaded.protobuf.AbstractC1833x f21787b;

        protected a(com.google.crypto.tink.shaded.protobuf.AbstractC1833x abstractC1833x) {
            this.f21786a = abstractC1833x;
            if (abstractC1833x.x()) {
                throw new java.lang.IllegalArgumentException("Default instance must be immutable.");
            }
            this.f21787b = q();
        }

        private static void p(java.lang.Object obj, java.lang.Object obj2) {
            com.google.crypto.tink.shaded.protobuf.a0.a().d(obj).mergeFrom(obj, obj2);
        }

        private com.google.crypto.tink.shaded.protobuf.AbstractC1833x q() {
            return this.f21786a.D();
        }

        public final com.google.crypto.tink.shaded.protobuf.AbstractC1833x c() {
            com.google.crypto.tink.shaded.protobuf.AbstractC1833x d9 = d();
            if (d9.v()) {
                return d9;
            }
            throw com.google.crypto.tink.shaded.protobuf.AbstractC1811a.AbstractC0268a.b(d9);
        }

        public com.google.crypto.tink.shaded.protobuf.AbstractC1833x d() {
            if (!this.f21787b.x()) {
                return this.f21787b;
            }
            this.f21787b.y();
            return this.f21787b;
        }

        public com.google.crypto.tink.shaded.protobuf.AbstractC1833x.a f() {
            com.google.crypto.tink.shaded.protobuf.AbstractC1833x.a B9 = j().B();
            B9.f21787b = d();
            return B9;
        }

        protected final void g() {
            if (this.f21787b.x()) {
                return;
            }
            h();
        }

        protected void h() {
            com.google.crypto.tink.shaded.protobuf.AbstractC1833x q9 = q();
            p(q9, this.f21787b);
            this.f21787b = q9;
        }

        public com.google.crypto.tink.shaded.protobuf.AbstractC1833x j() {
            return this.f21786a;
        }

        public com.google.crypto.tink.shaded.protobuf.AbstractC1833x.a k(com.google.crypto.tink.shaded.protobuf.AbstractC1833x abstractC1833x) {
            if (j().equals(abstractC1833x)) {
                return this;
            }
            g();
            p(this.f21787b, abstractC1833x);
            return this;
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.x$b */
    protected static class b extends com.google.crypto.tink.shaded.protobuf.AbstractC1812b {

        /* renamed from: b, reason: collision with root package name */
        private final com.google.crypto.tink.shaded.protobuf.AbstractC1833x f21788b;

        public b(com.google.crypto.tink.shaded.protobuf.AbstractC1833x abstractC1833x) {
            this.f21788b = abstractC1833x;
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.x$c */
    public static class c extends com.google.crypto.tink.shaded.protobuf.AbstractC1824n {
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.x$d */
    public enum d {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    protected static com.google.crypto.tink.shaded.protobuf.AbstractC1835z.d A(com.google.crypto.tink.shaded.protobuf.AbstractC1835z.d dVar) {
        int size = dVar.size();
        return dVar.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
    }

    protected static java.lang.Object C(com.google.crypto.tink.shaded.protobuf.O o9, java.lang.String str, java.lang.Object[] objArr) {
        return new com.google.crypto.tink.shaded.protobuf.c0(o9, str, objArr);
    }

    protected static com.google.crypto.tink.shaded.protobuf.AbstractC1833x E(com.google.crypto.tink.shaded.protobuf.AbstractC1833x abstractC1833x, com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h, com.google.crypto.tink.shaded.protobuf.C1826p c1826p) {
        return f(H(abstractC1833x, abstractC1818h, c1826p));
    }

    protected static com.google.crypto.tink.shaded.protobuf.AbstractC1833x F(com.google.crypto.tink.shaded.protobuf.AbstractC1833x abstractC1833x, java.io.InputStream inputStream, com.google.crypto.tink.shaded.protobuf.C1826p c1826p) {
        return f(I(abstractC1833x, com.google.crypto.tink.shaded.protobuf.AbstractC1819i.f(inputStream), c1826p));
    }

    protected static com.google.crypto.tink.shaded.protobuf.AbstractC1833x G(com.google.crypto.tink.shaded.protobuf.AbstractC1833x abstractC1833x, byte[] bArr, com.google.crypto.tink.shaded.protobuf.C1826p c1826p) {
        return f(J(abstractC1833x, bArr, 0, bArr.length, c1826p));
    }

    private static com.google.crypto.tink.shaded.protobuf.AbstractC1833x H(com.google.crypto.tink.shaded.protobuf.AbstractC1833x abstractC1833x, com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h, com.google.crypto.tink.shaded.protobuf.C1826p c1826p) {
        com.google.crypto.tink.shaded.protobuf.AbstractC1819i p9 = abstractC1818h.p();
        com.google.crypto.tink.shaded.protobuf.AbstractC1833x I9 = I(abstractC1833x, p9, c1826p);
        try {
            p9.a(0);
            return I9;
        } catch (com.google.crypto.tink.shaded.protobuf.A e9) {
            throw e9.k(I9);
        }
    }

    static com.google.crypto.tink.shaded.protobuf.AbstractC1833x I(com.google.crypto.tink.shaded.protobuf.AbstractC1833x abstractC1833x, com.google.crypto.tink.shaded.protobuf.AbstractC1819i abstractC1819i, com.google.crypto.tink.shaded.protobuf.C1826p c1826p) {
        com.google.crypto.tink.shaded.protobuf.AbstractC1833x D9 = abstractC1833x.D();
        try {
            com.google.crypto.tink.shaded.protobuf.e0 d9 = com.google.crypto.tink.shaded.protobuf.a0.a().d(D9);
            d9.c(D9, com.google.crypto.tink.shaded.protobuf.C1820j.f(abstractC1819i), c1826p);
            d9.makeImmutable(D9);
            return D9;
        } catch (com.google.crypto.tink.shaded.protobuf.A e9) {
            e = e9;
            if (e.a()) {
                e = new com.google.crypto.tink.shaded.protobuf.A(e);
            }
            throw e.k(D9);
        } catch (com.google.crypto.tink.shaded.protobuf.j0 e10) {
            throw e10.a().k(D9);
        } catch (java.io.IOException e11) {
            if (e11.getCause() instanceof com.google.crypto.tink.shaded.protobuf.A) {
                throw ((com.google.crypto.tink.shaded.protobuf.A) e11.getCause());
            }
            throw new com.google.crypto.tink.shaded.protobuf.A(e11).k(D9);
        } catch (java.lang.RuntimeException e12) {
            if (e12.getCause() instanceof com.google.crypto.tink.shaded.protobuf.A) {
                throw ((com.google.crypto.tink.shaded.protobuf.A) e12.getCause());
            }
            throw e12;
        }
    }

    private static com.google.crypto.tink.shaded.protobuf.AbstractC1833x J(com.google.crypto.tink.shaded.protobuf.AbstractC1833x abstractC1833x, byte[] bArr, int i9, int i10, com.google.crypto.tink.shaded.protobuf.C1826p c1826p) {
        com.google.crypto.tink.shaded.protobuf.AbstractC1833x D9 = abstractC1833x.D();
        try {
            com.google.crypto.tink.shaded.protobuf.e0 d9 = com.google.crypto.tink.shaded.protobuf.a0.a().d(D9);
            d9.a(D9, bArr, i9, i9 + i10, new com.google.crypto.tink.shaded.protobuf.AbstractC1815e.a(c1826p));
            d9.makeImmutable(D9);
            return D9;
        } catch (com.google.crypto.tink.shaded.protobuf.A e9) {
            com.google.crypto.tink.shaded.protobuf.A a9 = e9;
            if (a9.a()) {
                a9 = new com.google.crypto.tink.shaded.protobuf.A(a9);
            }
            throw a9.k(D9);
        } catch (com.google.crypto.tink.shaded.protobuf.j0 e10) {
            throw e10.a().k(D9);
        } catch (java.io.IOException e11) {
            if (e11.getCause() instanceof com.google.crypto.tink.shaded.protobuf.A) {
                throw ((com.google.crypto.tink.shaded.protobuf.A) e11.getCause());
            }
            throw new com.google.crypto.tink.shaded.protobuf.A(e11).k(D9);
        } catch (java.lang.IndexOutOfBoundsException unused) {
            throw com.google.crypto.tink.shaded.protobuf.A.m().k(D9);
        }
    }

    protected static void K(java.lang.Class cls, com.google.crypto.tink.shaded.protobuf.AbstractC1833x abstractC1833x) {
        abstractC1833x.z();
        defaultInstanceMap.put(cls, abstractC1833x);
    }

    private static com.google.crypto.tink.shaded.protobuf.AbstractC1833x f(com.google.crypto.tink.shaded.protobuf.AbstractC1833x abstractC1833x) {
        if (abstractC1833x == null || abstractC1833x.v()) {
            return abstractC1833x;
        }
        throw abstractC1833x.d().a().k(abstractC1833x);
    }

    private int j(com.google.crypto.tink.shaded.protobuf.e0 e0Var) {
        return e0Var == null ? com.google.crypto.tink.shaded.protobuf.a0.a().d(this).getSerializedSize(this) : e0Var.getSerializedSize(this);
    }

    protected static com.google.crypto.tink.shaded.protobuf.AbstractC1835z.d o() {
        return com.google.crypto.tink.shaded.protobuf.b0.d();
    }

    static com.google.crypto.tink.shaded.protobuf.AbstractC1833x p(java.lang.Class cls) {
        com.google.crypto.tink.shaded.protobuf.AbstractC1833x abstractC1833x = defaultInstanceMap.get(cls);
        if (abstractC1833x == null) {
            try {
                java.lang.Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC1833x = defaultInstanceMap.get(cls);
            } catch (java.lang.ClassNotFoundException e9) {
                throw new java.lang.IllegalStateException("Class initialization cannot fail.", e9);
            }
        }
        if (abstractC1833x != null) {
            return abstractC1833x;
        }
        com.google.crypto.tink.shaded.protobuf.AbstractC1833x q9 = ((com.google.crypto.tink.shaded.protobuf.AbstractC1833x) com.google.crypto.tink.shaded.protobuf.o0.k(cls)).q();
        if (q9 == null) {
            throw new java.lang.IllegalStateException();
        }
        defaultInstanceMap.put(cls, q9);
        return q9;
    }

    static java.lang.Object u(java.lang.reflect.Method method, java.lang.Object obj, java.lang.Object... objArr) {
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

    protected static final boolean w(com.google.crypto.tink.shaded.protobuf.AbstractC1833x abstractC1833x, boolean z9) {
        byte byteValue = ((java.lang.Byte) abstractC1833x.l(com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean isInitialized = com.google.crypto.tink.shaded.protobuf.a0.a().d(abstractC1833x).isInitialized(abstractC1833x);
        if (z9) {
            abstractC1833x.m(com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.SET_MEMOIZED_IS_INITIALIZED, isInitialized ? abstractC1833x : null);
        }
        return isInitialized;
    }

    public final com.google.crypto.tink.shaded.protobuf.AbstractC1833x.a B() {
        return (com.google.crypto.tink.shaded.protobuf.AbstractC1833x.a) l(com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.NEW_BUILDER);
    }

    com.google.crypto.tink.shaded.protobuf.AbstractC1833x D() {
        return (com.google.crypto.tink.shaded.protobuf.AbstractC1833x) l(com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.NEW_MUTABLE_INSTANCE);
    }

    void L(int i9) {
        this.memoizedHashCode = i9;
    }

    void M(int i9) {
        if (i9 >= 0) {
            this.memoizedSerializedSize = (i9 & com.google.protobuf.Reader.READ_DONE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        } else {
            throw new java.lang.IllegalStateException("serialized size must be non-negative, was " + i9);
        }
    }

    public final com.google.crypto.tink.shaded.protobuf.AbstractC1833x.a N() {
        return ((com.google.crypto.tink.shaded.protobuf.AbstractC1833x.a) l(com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.NEW_BUILDER)).k(this);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.O
    public void a(com.google.crypto.tink.shaded.protobuf.AbstractC1821k abstractC1821k) {
        com.google.crypto.tink.shaded.protobuf.a0.a().d(this).b(this, com.google.crypto.tink.shaded.protobuf.C1822l.g(abstractC1821k));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1811a
    int b(com.google.crypto.tink.shaded.protobuf.e0 e0Var) {
        if (!x()) {
            if (s() != Integer.MAX_VALUE) {
                return s();
            }
            int j9 = j(e0Var);
            M(j9);
            return j9;
        }
        int j10 = j(e0Var);
        if (j10 >= 0) {
            return j10;
        }
        throw new java.lang.IllegalStateException("serialized size must be non-negative, was " + j10);
    }

    java.lang.Object e() {
        return l(com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.BUILD_MESSAGE_INFO);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return com.google.crypto.tink.shaded.protobuf.a0.a().d(this).equals(this, (com.google.crypto.tink.shaded.protobuf.AbstractC1833x) obj);
        }
        return false;
    }

    void g() {
        this.memoizedHashCode = 0;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.O
    public int getSerializedSize() {
        return b(null);
    }

    void h() {
        M(com.google.protobuf.Reader.READ_DONE);
    }

    public int hashCode() {
        if (x()) {
            return i();
        }
        if (t()) {
            L(i());
        }
        return r();
    }

    int i() {
        return com.google.crypto.tink.shaded.protobuf.a0.a().d(this).hashCode(this);
    }

    protected final com.google.crypto.tink.shaded.protobuf.AbstractC1833x.a k() {
        return (com.google.crypto.tink.shaded.protobuf.AbstractC1833x.a) l(com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.NEW_BUILDER);
    }

    protected java.lang.Object l(com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d dVar) {
        return n(dVar, null, null);
    }

    protected java.lang.Object m(com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d dVar, java.lang.Object obj) {
        return n(dVar, obj, null);
    }

    protected abstract java.lang.Object n(com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d dVar, java.lang.Object obj, java.lang.Object obj2);

    public final com.google.crypto.tink.shaded.protobuf.AbstractC1833x q() {
        return (com.google.crypto.tink.shaded.protobuf.AbstractC1833x) l(com.google.crypto.tink.shaded.protobuf.AbstractC1833x.d.GET_DEFAULT_INSTANCE);
    }

    int r() {
        return this.memoizedHashCode;
    }

    int s() {
        return this.memoizedSerializedSize & com.google.protobuf.Reader.READ_DONE;
    }

    boolean t() {
        return r() == 0;
    }

    public java.lang.String toString() {
        return com.google.crypto.tink.shaded.protobuf.Q.f(this, super.toString());
    }

    public final boolean v() {
        return w(this, true);
    }

    boolean x() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    protected void y() {
        com.google.crypto.tink.shaded.protobuf.a0.a().d(this).makeImmutable(this);
        z();
    }

    void z() {
        this.memoizedSerializedSize &= com.google.protobuf.Reader.READ_DONE;
    }
}
