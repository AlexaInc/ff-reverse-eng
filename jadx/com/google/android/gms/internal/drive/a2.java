package com.google.android.gms.internal.drive;

import com.appff.haptic.base.Utils;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class a2 {

    /* renamed from: a, reason: collision with root package name */
    private static final Logger f13954a = Logger.getLogger(a2.class.getName());

    /* renamed from: b, reason: collision with root package name */
    private static final Unsafe f13955b;

    /* renamed from: c, reason: collision with root package name */
    private static final Class f13956c;

    /* renamed from: d, reason: collision with root package name */
    private static final boolean f13957d;

    /* renamed from: e, reason: collision with root package name */
    private static final boolean f13958e;

    /* renamed from: f, reason: collision with root package name */
    private static final d f13959f;

    /* renamed from: g, reason: collision with root package name */
    private static final boolean f13960g;

    /* renamed from: h, reason: collision with root package name */
    private static final boolean f13961h;

    /* renamed from: i, reason: collision with root package name */
    private static final long f13962i;

    /* renamed from: j, reason: collision with root package name */
    private static final long f13963j;

    /* renamed from: k, reason: collision with root package name */
    private static final long f13964k;

    /* renamed from: l, reason: collision with root package name */
    private static final long f13965l;

    /* renamed from: m, reason: collision with root package name */
    private static final long f13966m;

    /* renamed from: n, reason: collision with root package name */
    private static final long f13967n;

    /* renamed from: o, reason: collision with root package name */
    private static final long f13968o;

    /* renamed from: p, reason: collision with root package name */
    private static final long f13969p;

    /* renamed from: q, reason: collision with root package name */
    private static final long f13970q;

    /* renamed from: r, reason: collision with root package name */
    private static final long f13971r;

    /* renamed from: s, reason: collision with root package name */
    private static final long f13972s;

    /* renamed from: t, reason: collision with root package name */
    private static final long f13973t;

    /* renamed from: u, reason: collision with root package name */
    private static final long f13974u;

    /* renamed from: v, reason: collision with root package name */
    private static final long f13975v;

    /* renamed from: w, reason: collision with root package name */
    private static final int f13976w;

    /* renamed from: x, reason: collision with root package name */
    static final boolean f13977x;

    static final class a extends d {
        a(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final void a(Object obj, long j5, double d5) {
            d(obj, j5, Double.doubleToLongBits(d5));
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final void b(Object obj, long j5, float f5) {
            c(obj, j5, Float.floatToIntBits(f5));
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final void e(Object obj, long j5, boolean z5) {
            if (a2.f13977x) {
                a2.l(obj, j5, z5);
            } else {
                a2.n(obj, j5, z5);
            }
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final void f(Object obj, long j5, byte b5) {
            if (a2.f13977x) {
                a2.b(obj, j5, b5);
            } else {
                a2.k(obj, j5, b5);
            }
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final boolean i(Object obj, long j5) {
            return a2.f13977x ? a2.J(obj, j5) : a2.K(obj, j5);
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final float j(Object obj, long j5) {
            return Float.intBitsToFloat(g(obj, j5));
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final double k(Object obj, long j5) {
            return Double.longBitsToDouble(h(obj, j5));
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final byte l(Object obj, long j5) {
            return a2.f13977x ? a2.H(obj, j5) : a2.I(obj, j5);
        }
    }

    static final class b extends d {
        b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final void a(Object obj, long j5, double d5) {
            d(obj, j5, Double.doubleToLongBits(d5));
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final void b(Object obj, long j5, float f5) {
            c(obj, j5, Float.floatToIntBits(f5));
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final void e(Object obj, long j5, boolean z5) {
            if (a2.f13977x) {
                a2.l(obj, j5, z5);
            } else {
                a2.n(obj, j5, z5);
            }
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final void f(Object obj, long j5, byte b5) {
            if (a2.f13977x) {
                a2.b(obj, j5, b5);
            } else {
                a2.k(obj, j5, b5);
            }
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final boolean i(Object obj, long j5) {
            return a2.f13977x ? a2.J(obj, j5) : a2.K(obj, j5);
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final float j(Object obj, long j5) {
            return Float.intBitsToFloat(g(obj, j5));
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final double k(Object obj, long j5) {
            return Double.longBitsToDouble(h(obj, j5));
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final byte l(Object obj, long j5) {
            return a2.f13977x ? a2.H(obj, j5) : a2.I(obj, j5);
        }
    }

    static final class c extends d {
        c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final void a(Object obj, long j5, double d5) {
            this.f13978a.putDouble(obj, j5, d5);
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final void b(Object obj, long j5, float f5) {
            this.f13978a.putFloat(obj, j5, f5);
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final void e(Object obj, long j5, boolean z5) {
            this.f13978a.putBoolean(obj, j5, z5);
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final void f(Object obj, long j5, byte b5) {
            this.f13978a.putByte(obj, j5, b5);
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final boolean i(Object obj, long j5) {
            return this.f13978a.getBoolean(obj, j5);
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final float j(Object obj, long j5) {
            return this.f13978a.getFloat(obj, j5);
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final double k(Object obj, long j5) {
            return this.f13978a.getDouble(obj, j5);
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final byte l(Object obj, long j5) {
            return this.f13978a.getByte(obj, j5);
        }
    }

    static abstract class d {

        /* renamed from: a, reason: collision with root package name */
        Unsafe f13978a;

        d(Unsafe unsafe) {
            this.f13978a = unsafe;
        }

        public abstract void a(Object obj, long j5, double d5);

        public abstract void b(Object obj, long j5, float f5);

        public final void c(Object obj, long j5, int i5) {
            this.f13978a.putInt(obj, j5, i5);
        }

        public final void d(Object obj, long j5, long j6) {
            this.f13978a.putLong(obj, j5, j6);
        }

        public abstract void e(Object obj, long j5, boolean z5);

        public abstract void f(Object obj, long j5, byte b5);

        public final int g(Object obj, long j5) {
            return this.f13978a.getInt(obj, j5);
        }

        public final long h(Object obj, long j5) {
            return this.f13978a.getLong(obj, j5);
        }

        public abstract boolean i(Object obj, long j5);

        public abstract float j(Object obj, long j5);

        public abstract double k(Object obj, long j5);

        public abstract byte l(Object obj, long j5);
    }

    static {
        Unsafe t5 = t();
        f13955b = t5;
        f13956c = AbstractC0868n0.b();
        boolean C5 = C(Long.TYPE);
        f13957d = C5;
        boolean C6 = C(Integer.TYPE);
        f13958e = C6;
        d dVar = null;
        if (t5 != null) {
            if (!AbstractC0868n0.a()) {
                dVar = new c(t5);
            } else if (C5) {
                dVar = new b(t5);
            } else if (C6) {
                dVar = new a(t5);
            }
        }
        f13959f = dVar;
        f13960g = v();
        f13961h = u();
        long y5 = y(byte[].class);
        f13962i = y5;
        f13963j = y(boolean[].class);
        f13964k = z(boolean[].class);
        f13965l = y(int[].class);
        f13966m = z(int[].class);
        f13967n = y(long[].class);
        f13968o = z(long[].class);
        f13969p = y(float[].class);
        f13970q = z(float[].class);
        f13971r = y(double[].class);
        f13972s = z(double[].class);
        f13973t = y(Object[].class);
        f13974u = z(Object[].class);
        Field w5 = w();
        f13975v = (w5 == null || dVar == null) ? -1L : dVar.f13978a.objectFieldOffset(w5);
        f13976w = (int) (y5 & 7);
        f13977x = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    static int A(Object obj, long j5) {
        return f13959f.g(obj, j5);
    }

    static long B(Object obj, long j5) {
        return f13959f.h(obj, j5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean C(Class cls) {
        if (!AbstractC0868n0.a()) {
            return false;
        }
        try {
            Class cls2 = f13956c;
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

    static boolean D(Object obj, long j5) {
        return f13959f.i(obj, j5);
    }

    static float E(Object obj, long j5) {
        return f13959f.j(obj, j5);
    }

    static double F(Object obj, long j5) {
        return f13959f.k(obj, j5);
    }

    static Object G(Object obj, long j5) {
        return f13959f.f13978a.getObject(obj, j5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte H(Object obj, long j5) {
        return (byte) (A(obj, (-4) & j5) >>> ((int) (((~j5) & 3) << 3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte I(Object obj, long j5) {
        return (byte) (A(obj, (-4) & j5) >>> ((int) ((j5 & 3) << 3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean J(Object obj, long j5) {
        return H(obj, j5) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean K(Object obj, long j5) {
        return I(obj, j5) != 0;
    }

    static byte a(byte[] bArr, long j5) {
        return f13959f.l(bArr, f13962i + j5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Object obj, long j5, byte b5) {
        long j6 = (-4) & j5;
        int A5 = A(obj, j6);
        int i5 = ((~((int) j5)) & 3) << 3;
        e(obj, j6, ((255 & b5) << i5) | (A5 & (~(Utils.MAX_STRENGTH_VALUE << i5))));
    }

    static void c(Object obj, long j5, double d5) {
        f13959f.a(obj, j5, d5);
    }

    static void d(Object obj, long j5, float f5) {
        f13959f.b(obj, j5, f5);
    }

    static void e(Object obj, long j5, int i5) {
        f13959f.c(obj, j5, i5);
    }

    static void f(Object obj, long j5, long j6) {
        f13959f.d(obj, j5, j6);
    }

    static void g(Object obj, long j5, Object obj2) {
        f13959f.f13978a.putObject(obj, j5, obj2);
    }

    static void h(Object obj, long j5, boolean z5) {
        f13959f.e(obj, j5, z5);
    }

    static void i(byte[] bArr, long j5, byte b5) {
        f13959f.f(bArr, f13962i + j5, b5);
    }

    private static Field j(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void k(Object obj, long j5, byte b5) {
        long j6 = (-4) & j5;
        int i5 = (((int) j5) & 3) << 3;
        e(obj, j6, ((255 & b5) << i5) | (A(obj, j6) & (~(Utils.MAX_STRENGTH_VALUE << i5))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void l(Object obj, long j5, boolean z5) {
        b(obj, j5, z5 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void n(Object obj, long j5, boolean z5) {
        k(obj, j5, z5 ? (byte) 1 : (byte) 0);
    }

    static boolean r() {
        return f13961h;
    }

    static boolean s() {
        return f13960g;
    }

    static Unsafe t() {
        try {
            return (Unsafe) AccessController.doPrivileged(new b2());
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean u() {
        Unsafe unsafe = f13955b;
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
            if (AbstractC0868n0.a()) {
                return true;
            }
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
            Logger logger = f13954a;
            Level level = Level.WARNING;
            String valueOf = String.valueOf(th);
            StringBuilder sb = new StringBuilder(valueOf.length() + 71);
            sb.append("platform method missing - proto runtime falling back to safer methods: ");
            sb.append(valueOf);
            logger.logp(level, "com.google.protobuf.UnsafeUtil", "supportsUnsafeArrayOperations", sb.toString());
            return false;
        }
    }

    private static boolean v() {
        Unsafe unsafe = f13955b;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            Class<?> cls2 = Long.TYPE;
            cls.getMethod("getLong", Object.class, cls2);
            if (w() == null) {
                return false;
            }
            if (AbstractC0868n0.a()) {
                return true;
            }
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
            Logger logger = f13954a;
            Level level = Level.WARNING;
            String valueOf = String.valueOf(th);
            StringBuilder sb = new StringBuilder(valueOf.length() + 71);
            sb.append("platform method missing - proto runtime falling back to safer methods: ");
            sb.append(valueOf);
            logger.logp(level, "com.google.protobuf.UnsafeUtil", "supportsUnsafeByteBufferOperations", sb.toString());
            return false;
        }
    }

    private static Field w() {
        Field j5;
        if (AbstractC0868n0.a() && (j5 = j(Buffer.class, "effectiveDirectAddress")) != null) {
            return j5;
        }
        Field j6 = j(Buffer.class, "address");
        if (j6 == null || j6.getType() != Long.TYPE) {
            return null;
        }
        return j6;
    }

    static Object x(Class cls) {
        try {
            return f13955b.allocateInstance(cls);
        } catch (InstantiationException e5) {
            throw new IllegalStateException(e5);
        }
    }

    private static int y(Class cls) {
        if (f13961h) {
            return f13959f.f13978a.arrayBaseOffset(cls);
        }
        return -1;
    }

    private static int z(Class cls) {
        if (f13961h) {
            return f13959f.f13978a.arrayIndexScale(cls);
        }
        return -1;
    }
}
