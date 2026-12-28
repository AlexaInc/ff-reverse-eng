package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC0472a;
import androidx.datastore.preferences.protobuf.AbstractC0491u;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* renamed from: androidx.datastore.preferences.protobuf.t, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0490t extends AbstractC0472a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC0490t> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected g0 unknownFields = g0.c();

    /* renamed from: androidx.datastore.preferences.protobuf.t$a */
    public static abstract class a extends AbstractC0472a.AbstractC0098a {

        /* renamed from: a, reason: collision with root package name */
        private final AbstractC0490t f6702a;

        /* renamed from: b, reason: collision with root package name */
        protected AbstractC0490t f6703b;

        protected a(AbstractC0490t abstractC0490t) {
            this.f6702a = abstractC0490t;
            if (abstractC0490t.y()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.f6703b = s();
        }

        private static void q(Object obj, Object obj2) {
            U.a().d(obj).mergeFrom(obj, obj2);
        }

        private AbstractC0490t s() {
            return this.f6702a.E();
        }

        public final AbstractC0490t f() {
            AbstractC0490t buildPartial = buildPartial();
            if (buildPartial.w()) {
                return buildPartial;
            }
            throw AbstractC0472a.AbstractC0098a.d(buildPartial);
        }

        @Override // androidx.datastore.preferences.protobuf.J.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public AbstractC0490t buildPartial() {
            if (!this.f6703b.y()) {
                return this.f6703b;
            }
            this.f6703b.z();
            return this.f6703b;
        }

        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a newBuilderForType = getDefaultInstanceForType().newBuilderForType();
            newBuilderForType.f6703b = buildPartial();
            return newBuilderForType;
        }

        protected final void j() {
            if (this.f6703b.y()) {
                return;
            }
            k();
        }

        protected void k() {
            AbstractC0490t s5 = s();
            q(s5, this.f6703b);
            this.f6703b = s5;
        }

        @Override // androidx.datastore.preferences.protobuf.K
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public AbstractC0490t getDefaultInstanceForType() {
            return this.f6702a;
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.t$b */
    protected static class b extends AbstractC0473b {

        /* renamed from: b, reason: collision with root package name */
        private final AbstractC0490t f6704b;

        public b(AbstractC0490t abstractC0490t) {
            this.f6704b = abstractC0490t;
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.t$c */
    public static class c extends AbstractC0482k {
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

    protected static AbstractC0491u.b B(AbstractC0491u.b bVar) {
        int size = bVar.size();
        return bVar.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
    }

    protected static Object D(J j5, String str, Object[] objArr) {
        return new W(j5, str, objArr);
    }

    protected static AbstractC0490t F(AbstractC0490t abstractC0490t, InputStream inputStream) {
        return g(G(abstractC0490t, AbstractC0478g.g(inputStream), C0484m.b()));
    }

    static AbstractC0490t G(AbstractC0490t abstractC0490t, AbstractC0478g abstractC0478g, C0484m c0484m) {
        AbstractC0490t E5 = abstractC0490t.E();
        try {
            Y d5 = U.a().d(E5);
            d5.a(E5, C0479h.f(abstractC0478g), c0484m);
            d5.makeImmutable(E5);
            return E5;
        } catch (e0 e5) {
            throw e5.a().k(E5);
        } catch (C0492v e6) {
            e = e6;
            if (e.a()) {
                e = new C0492v(e);
            }
            throw e.k(E5);
        } catch (IOException e7) {
            if (e7.getCause() instanceof C0492v) {
                throw ((C0492v) e7.getCause());
            }
            throw new C0492v(e7).k(E5);
        } catch (RuntimeException e8) {
            if (e8.getCause() instanceof C0492v) {
                throw ((C0492v) e8.getCause());
            }
            throw e8;
        }
    }

    protected static void H(Class cls, AbstractC0490t abstractC0490t) {
        abstractC0490t.A();
        defaultInstanceMap.put(cls, abstractC0490t);
    }

    private static AbstractC0490t g(AbstractC0490t abstractC0490t) {
        if (abstractC0490t == null || abstractC0490t.w()) {
            return abstractC0490t;
        }
        throw abstractC0490t.d().a().k(abstractC0490t);
    }

    private int k(Y y5) {
        return y5 == null ? U.a().d(this).getSerializedSize(this) : y5.getSerializedSize(this);
    }

    protected static AbstractC0491u.b p() {
        return V.d();
    }

    static AbstractC0490t q(Class cls) {
        AbstractC0490t abstractC0490t = defaultInstanceMap.get(cls);
        if (abstractC0490t == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC0490t = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e5) {
                throw new IllegalStateException("Class initialization cannot fail.", e5);
            }
        }
        if (abstractC0490t != null) {
            return abstractC0490t;
        }
        AbstractC0490t defaultInstanceForType = ((AbstractC0490t) i0.i(cls)).getDefaultInstanceForType();
        if (defaultInstanceForType == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, defaultInstanceForType);
        return defaultInstanceForType;
    }

    static Object v(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e5) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e5);
        } catch (InvocationTargetException e6) {
            Throwable cause = e6.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static final boolean x(AbstractC0490t abstractC0490t, boolean z5) {
        byte byteValue = ((Byte) abstractC0490t.m(d.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean isInitialized = U.a().d(abstractC0490t).isInitialized(abstractC0490t);
        if (z5) {
            abstractC0490t.n(d.SET_MEMOIZED_IS_INITIALIZED, isInitialized ? abstractC0490t : null);
        }
        return isInitialized;
    }

    void A() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    @Override // androidx.datastore.preferences.protobuf.J
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final a newBuilderForType() {
        return (a) m(d.NEW_BUILDER);
    }

    AbstractC0490t E() {
        return (AbstractC0490t) m(d.NEW_MUTABLE_INSTANCE);
    }

    void I(int i5) {
        this.memoizedHashCode = i5;
    }

    void J(int i5) {
        if (i5 >= 0) {
            this.memoizedSerializedSize = (i5 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i5);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.J
    public void a(AbstractC0480i abstractC0480i) {
        U.a().d(this).b(this, C0481j.g(abstractC0480i));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0472a
    int c(Y y5) {
        if (!y()) {
            if (t() != Integer.MAX_VALUE) {
                return t();
            }
            int k5 = k(y5);
            J(k5);
            return k5;
        }
        int k6 = k(y5);
        if (k6 >= 0) {
            return k6;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + k6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return U.a().d(this).equals(this, (AbstractC0490t) obj);
        }
        return false;
    }

    Object f() {
        return m(d.BUILD_MESSAGE_INFO);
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
        J(Integer.MAX_VALUE);
    }

    int j() {
        return U.a().d(this).hashCode(this);
    }

    protected final a l() {
        return (a) m(d.NEW_BUILDER);
    }

    protected Object m(d dVar) {
        return o(dVar, null, null);
    }

    protected Object n(d dVar, Object obj) {
        return o(dVar, obj, null);
    }

    protected abstract Object o(d dVar, Object obj, Object obj2);

    @Override // androidx.datastore.preferences.protobuf.K
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public final AbstractC0490t getDefaultInstanceForType() {
        return (AbstractC0490t) m(d.GET_DEFAULT_INSTANCE);
    }

    int s() {
        return this.memoizedHashCode;
    }

    int t() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    public String toString() {
        return L.f(this, super.toString());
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
        U.a().d(this).makeImmutable(this);
        A();
    }
}
