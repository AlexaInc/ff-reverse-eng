package androidx.datastore.preferences.protobuf;

import com.appff.haptic.base.Utils;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class i0 {

    /* renamed from: a, reason: collision with root package name */
    private static final Unsafe f6554a = A();

    /* renamed from: b, reason: collision with root package name */
    private static final Class f6555b = AbstractC0475d.b();

    /* renamed from: c, reason: collision with root package name */
    private static final boolean f6556c = m(Long.TYPE);

    /* renamed from: d, reason: collision with root package name */
    private static final boolean f6557d = m(Integer.TYPE);

    /* renamed from: e, reason: collision with root package name */
    private static final e f6558e = y();

    /* renamed from: f, reason: collision with root package name */
    private static final boolean f6559f = Q();

    /* renamed from: g, reason: collision with root package name */
    private static final boolean f6560g = P();

    /* renamed from: h, reason: collision with root package name */
    static final long f6561h;

    /* renamed from: i, reason: collision with root package name */
    private static final long f6562i;

    /* renamed from: j, reason: collision with root package name */
    private static final long f6563j;

    /* renamed from: k, reason: collision with root package name */
    private static final long f6564k;

    /* renamed from: l, reason: collision with root package name */
    private static final long f6565l;

    /* renamed from: m, reason: collision with root package name */
    private static final long f6566m;

    /* renamed from: n, reason: collision with root package name */
    private static final long f6567n;

    /* renamed from: o, reason: collision with root package name */
    private static final long f6568o;

    /* renamed from: p, reason: collision with root package name */
    private static final long f6569p;

    /* renamed from: q, reason: collision with root package name */
    private static final long f6570q;

    /* renamed from: r, reason: collision with root package name */
    private static final long f6571r;

    /* renamed from: s, reason: collision with root package name */
    private static final long f6572s;

    /* renamed from: t, reason: collision with root package name */
    private static final long f6573t;

    /* renamed from: u, reason: collision with root package name */
    private static final long f6574u;

    /* renamed from: v, reason: collision with root package name */
    private static final int f6575v;

    /* renamed from: w, reason: collision with root package name */
    static final boolean f6576w;

    class a implements PrivilegedExceptionAction {
        a() {
        }

        @Override // java.security.PrivilegedExceptionAction
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unsafe run() {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            return null;
        }
    }

    private static final class b extends e {
        b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public boolean c(Object obj, long j5) {
            return i0.f6576w ? i0.q(obj, j5) : i0.r(obj, j5);
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public double d(Object obj, long j5) {
            return Double.longBitsToDouble(g(obj, j5));
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public float e(Object obj, long j5) {
            return Float.intBitsToFloat(f(obj, j5));
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public void j(Object obj, long j5, boolean z5) {
            if (i0.f6576w) {
                i0.F(obj, j5, z5);
            } else {
                i0.G(obj, j5, z5);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public void k(Object obj, long j5, byte b5) {
            if (i0.f6576w) {
                i0.I(obj, j5, b5);
            } else {
                i0.J(obj, j5, b5);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public void l(Object obj, long j5, double d5) {
            o(obj, j5, Double.doubleToLongBits(d5));
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public void m(Object obj, long j5, float f5) {
            n(obj, j5, Float.floatToIntBits(f5));
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public boolean r() {
            return false;
        }
    }

    private static final class c extends e {
        c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public boolean c(Object obj, long j5) {
            return i0.f6576w ? i0.q(obj, j5) : i0.r(obj, j5);
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public double d(Object obj, long j5) {
            return Double.longBitsToDouble(g(obj, j5));
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public float e(Object obj, long j5) {
            return Float.intBitsToFloat(f(obj, j5));
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public void j(Object obj, long j5, boolean z5) {
            if (i0.f6576w) {
                i0.F(obj, j5, z5);
            } else {
                i0.G(obj, j5, z5);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public void k(Object obj, long j5, byte b5) {
            if (i0.f6576w) {
                i0.I(obj, j5, b5);
            } else {
                i0.J(obj, j5, b5);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public void l(Object obj, long j5, double d5) {
            o(obj, j5, Double.doubleToLongBits(d5));
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public void m(Object obj, long j5, float f5) {
            n(obj, j5, Float.floatToIntBits(f5));
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public boolean r() {
            return false;
        }
    }

    private static final class d extends e {
        d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public boolean c(Object obj, long j5) {
            return this.f6577a.getBoolean(obj, j5);
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public double d(Object obj, long j5) {
            return this.f6577a.getDouble(obj, j5);
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public float e(Object obj, long j5) {
            return this.f6577a.getFloat(obj, j5);
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public void j(Object obj, long j5, boolean z5) {
            this.f6577a.putBoolean(obj, j5, z5);
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public void k(Object obj, long j5, byte b5) {
            this.f6577a.putByte(obj, j5, b5);
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public void l(Object obj, long j5, double d5) {
            this.f6577a.putDouble(obj, j5, d5);
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public void m(Object obj, long j5, float f5) {
            this.f6577a.putFloat(obj, j5, f5);
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public boolean q() {
            if (!super.q()) {
                return false;
            }
            try {
                Class<?> cls = this.f6577a.getClass();
                Class<?> cls2 = Long.TYPE;
                cls.getMethod("getByte", Object.class, cls2);
                cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
                cls.getMethod("getBoolean", Object.class, cls2);
                cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
                cls.getMethod("getFloat", Object.class, cls2);
                cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
                cls.getMethod("getDouble", Object.class, cls2);
                cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
                return true;
            } catch (Throwable th) {
                i0.D(th);
                return false;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public boolean r() {
            if (!super.r()) {
                return false;
            }
            try {
                Class<?> cls = this.f6577a.getClass();
                Class<?> cls2 = Long.TYPE;
                cls.getMethod("getByte", cls2);
                cls.getMethod("putByte", cls2, Byte.TYPE);
                cls.getMethod("getInt", cls2);
                cls.getMethod("putInt", cls2, Integer.TYPE);
                cls.getMethod("getLong", cls2);
                cls.getMethod("putLong", cls2, cls2);
                cls.getMethod("copyMemory", cls2, cls2, cls2);
                cls.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                return true;
            } catch (Throwable th) {
                i0.D(th);
                return false;
            }
        }
    }

    private static abstract class e {

        /* renamed from: a, reason: collision with root package name */
        Unsafe f6577a;

        e(Unsafe unsafe) {
            this.f6577a = unsafe;
        }

        public final int a(Class cls) {
            return this.f6577a.arrayBaseOffset(cls);
        }

        public final int b(Class cls) {
            return this.f6577a.arrayIndexScale(cls);
        }

        public abstract boolean c(Object obj, long j5);

        public abstract double d(Object obj, long j5);

        public abstract float e(Object obj, long j5);

        public final int f(Object obj, long j5) {
            return this.f6577a.getInt(obj, j5);
        }

        public final long g(Object obj, long j5) {
            return this.f6577a.getLong(obj, j5);
        }

        public final Object h(Object obj, long j5) {
            return this.f6577a.getObject(obj, j5);
        }

        public final long i(Field field) {
            return this.f6577a.objectFieldOffset(field);
        }

        public abstract void j(Object obj, long j5, boolean z5);

        public abstract void k(Object obj, long j5, byte b5);

        public abstract void l(Object obj, long j5, double d5);

        public abstract void m(Object obj, long j5, float f5);

        public final void n(Object obj, long j5, int i5) {
            this.f6577a.putInt(obj, j5, i5);
        }

        public final void o(Object obj, long j5, long j6) {
            this.f6577a.putLong(obj, j5, j6);
        }

        public final void p(Object obj, long j5, Object obj2) {
            this.f6577a.putObject(obj, j5, obj2);
        }

        public boolean q() {
            Unsafe unsafe = this.f6577a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("arrayBaseOffset", Class.class);
                cls.getMethod("arrayIndexScale", Class.class);
                Class<?> cls2 = Long.TYPE;
                cls.getMethod("getInt", Object.class, cls2);
                cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
                cls.getMethod("getLong", Object.class, cls2);
                cls.getMethod("putLong", Object.class, cls2, cls2);
                cls.getMethod("getObject", Object.class, cls2);
                cls.getMethod("putObject", Object.class, cls2, Object.class);
                return true;
            } catch (Throwable th) {
                i0.D(th);
                return false;
            }
        }

        public boolean r() {
            Unsafe unsafe = this.f6577a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return i0.l() != null;
            } catch (Throwable th) {
                i0.D(th);
                return false;
            }
        }
    }

    static {
        long j5 = j(byte[].class);
        f6561h = j5;
        f6562i = j(boolean[].class);
        f6563j = k(boolean[].class);
        f6564k = j(int[].class);
        f6565l = k(int[].class);
        f6566m = j(long[].class);
        f6567n = k(long[].class);
        f6568o = j(float[].class);
        f6569p = k(float[].class);
        f6570q = j(double[].class);
        f6571r = k(double[].class);
        f6572s = j(Object[].class);
        f6573t = k(Object[].class);
        f6574u = o(l());
        f6575v = (int) (j5 & 7);
        f6576w = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    static Unsafe A() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    static boolean B() {
        return f6560g;
    }

    static boolean C() {
        return f6559f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void D(Throwable th) {
        Logger.getLogger(i0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    static void E(Object obj, long j5, boolean z5) {
        f6558e.j(obj, j5, z5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void F(Object obj, long j5, boolean z5) {
        I(obj, j5, z5 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void G(Object obj, long j5, boolean z5) {
        J(obj, j5, z5 ? (byte) 1 : (byte) 0);
    }

    static void H(byte[] bArr, long j5, byte b5) {
        f6558e.k(bArr, f6561h + j5, b5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void I(Object obj, long j5, byte b5) {
        long j6 = (-4) & j5;
        int w5 = w(obj, j6);
        int i5 = ((~((int) j5)) & 3) << 3;
        M(obj, j6, ((255 & b5) << i5) | (w5 & (~(Utils.MAX_STRENGTH_VALUE << i5))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void J(Object obj, long j5, byte b5) {
        long j6 = (-4) & j5;
        int i5 = (((int) j5) & 3) << 3;
        M(obj, j6, ((255 & b5) << i5) | (w(obj, j6) & (~(Utils.MAX_STRENGTH_VALUE << i5))));
    }

    static void K(Object obj, long j5, double d5) {
        f6558e.l(obj, j5, d5);
    }

    static void L(Object obj, long j5, float f5) {
        f6558e.m(obj, j5, f5);
    }

    static void M(Object obj, long j5, int i5) {
        f6558e.n(obj, j5, i5);
    }

    static void N(Object obj, long j5, long j6) {
        f6558e.o(obj, j5, j6);
    }

    static void O(Object obj, long j5, Object obj2) {
        f6558e.p(obj, j5, obj2);
    }

    private static boolean P() {
        e eVar = f6558e;
        if (eVar == null) {
            return false;
        }
        return eVar.q();
    }

    private static boolean Q() {
        e eVar = f6558e;
        if (eVar == null) {
            return false;
        }
        return eVar.r();
    }

    static Object i(Class cls) {
        try {
            return f6554a.allocateInstance(cls);
        } catch (InstantiationException e5) {
            throw new IllegalStateException(e5);
        }
    }

    private static int j(Class cls) {
        if (f6560g) {
            return f6558e.a(cls);
        }
        return -1;
    }

    private static int k(Class cls) {
        if (f6560g) {
            return f6558e.b(cls);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Field l() {
        Field n5;
        if (AbstractC0475d.c() && (n5 = n(Buffer.class, "effectiveDirectAddress")) != null) {
            return n5;
        }
        Field n6 = n(Buffer.class, "address");
        if (n6 == null || n6.getType() != Long.TYPE) {
            return null;
        }
        return n6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static boolean m(Class cls) {
        if (!AbstractC0475d.c()) {
            return false;
        }
        try {
            Class cls2 = f6555b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static Field n(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static long o(Field field) {
        e eVar;
        if (field == null || (eVar = f6558e) == null) {
            return -1L;
        }
        return eVar.i(field);
    }

    static boolean p(Object obj, long j5) {
        return f6558e.c(obj, j5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean q(Object obj, long j5) {
        return s(obj, j5) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean r(Object obj, long j5) {
        return t(obj, j5) != 0;
    }

    private static byte s(Object obj, long j5) {
        return (byte) ((w(obj, (-4) & j5) >>> ((int) (((~j5) & 3) << 3))) & Utils.MAX_STRENGTH_VALUE);
    }

    private static byte t(Object obj, long j5) {
        return (byte) ((w(obj, (-4) & j5) >>> ((int) ((j5 & 3) << 3))) & Utils.MAX_STRENGTH_VALUE);
    }

    static double u(Object obj, long j5) {
        return f6558e.d(obj, j5);
    }

    static float v(Object obj, long j5) {
        return f6558e.e(obj, j5);
    }

    static int w(Object obj, long j5) {
        return f6558e.f(obj, j5);
    }

    static long x(Object obj, long j5) {
        return f6558e.g(obj, j5);
    }

    private static e y() {
        Unsafe unsafe = f6554a;
        if (unsafe == null) {
            return null;
        }
        if (!AbstractC0475d.c()) {
            return new d(unsafe);
        }
        if (f6556c) {
            return new c(unsafe);
        }
        if (f6557d) {
            return new b(unsafe);
        }
        return null;
    }

    static Object z(Object obj, long j5) {
        return f6558e.h(obj, j5);
    }
}
