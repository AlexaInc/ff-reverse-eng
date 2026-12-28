package androidx.datastore.preferences.protobuf;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class i0 {

    /* renamed from: a, reason: collision with root package name */
    private static final sun.misc.Unsafe f9520a = A();

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.Class f9521b = androidx.datastore.preferences.protobuf.AbstractC0813d.b();

    /* renamed from: c, reason: collision with root package name */
    private static final boolean f9522c = m(java.lang.Long.TYPE);

    /* renamed from: d, reason: collision with root package name */
    private static final boolean f9523d = m(java.lang.Integer.TYPE);

    /* renamed from: e, reason: collision with root package name */
    private static final androidx.datastore.preferences.protobuf.i0.e f9524e = y();

    /* renamed from: f, reason: collision with root package name */
    private static final boolean f9525f = Q();

    /* renamed from: g, reason: collision with root package name */
    private static final boolean f9526g = P();

    /* renamed from: h, reason: collision with root package name */
    static final long f9527h;

    /* renamed from: i, reason: collision with root package name */
    private static final long f9528i;

    /* renamed from: j, reason: collision with root package name */
    private static final long f9529j;

    /* renamed from: k, reason: collision with root package name */
    private static final long f9530k;

    /* renamed from: l, reason: collision with root package name */
    private static final long f9531l;

    /* renamed from: m, reason: collision with root package name */
    private static final long f9532m;

    /* renamed from: n, reason: collision with root package name */
    private static final long f9533n;

    /* renamed from: o, reason: collision with root package name */
    private static final long f9534o;

    /* renamed from: p, reason: collision with root package name */
    private static final long f9535p;

    /* renamed from: q, reason: collision with root package name */
    private static final long f9536q;

    /* renamed from: r, reason: collision with root package name */
    private static final long f9537r;

    /* renamed from: s, reason: collision with root package name */
    private static final long f9538s;

    /* renamed from: t, reason: collision with root package name */
    private static final long f9539t;

    /* renamed from: u, reason: collision with root package name */
    private static final long f9540u;

    /* renamed from: v, reason: collision with root package name */
    private static final int f9541v;

    /* renamed from: w, reason: collision with root package name */
    static final boolean f9542w;

    class a implements java.security.PrivilegedExceptionAction {
        a() {
        }

        @Override // java.security.PrivilegedExceptionAction
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public sun.misc.Unsafe run() {
            for (java.lang.reflect.Field field : sun.misc.Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                java.lang.Object obj = field.get(null);
                if (sun.misc.Unsafe.class.isInstance(obj)) {
                    return (sun.misc.Unsafe) sun.misc.Unsafe.class.cast(obj);
                }
            }
            return null;
        }
    }

    private static final class b extends androidx.datastore.preferences.protobuf.i0.e {
        b(sun.misc.Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public boolean c(java.lang.Object obj, long j9) {
            return androidx.datastore.preferences.protobuf.i0.f9542w ? androidx.datastore.preferences.protobuf.i0.q(obj, j9) : androidx.datastore.preferences.protobuf.i0.r(obj, j9);
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public double d(java.lang.Object obj, long j9) {
            return java.lang.Double.longBitsToDouble(g(obj, j9));
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public float e(java.lang.Object obj, long j9) {
            return java.lang.Float.intBitsToFloat(f(obj, j9));
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public void j(java.lang.Object obj, long j9, boolean z9) {
            if (androidx.datastore.preferences.protobuf.i0.f9542w) {
                androidx.datastore.preferences.protobuf.i0.F(obj, j9, z9);
            } else {
                androidx.datastore.preferences.protobuf.i0.G(obj, j9, z9);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public void k(java.lang.Object obj, long j9, byte b9) {
            if (androidx.datastore.preferences.protobuf.i0.f9542w) {
                androidx.datastore.preferences.protobuf.i0.I(obj, j9, b9);
            } else {
                androidx.datastore.preferences.protobuf.i0.J(obj, j9, b9);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public void l(java.lang.Object obj, long j9, double d9) {
            o(obj, j9, java.lang.Double.doubleToLongBits(d9));
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public void m(java.lang.Object obj, long j9, float f9) {
            n(obj, j9, java.lang.Float.floatToIntBits(f9));
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public boolean r() {
            return false;
        }
    }

    private static final class c extends androidx.datastore.preferences.protobuf.i0.e {
        c(sun.misc.Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public boolean c(java.lang.Object obj, long j9) {
            return androidx.datastore.preferences.protobuf.i0.f9542w ? androidx.datastore.preferences.protobuf.i0.q(obj, j9) : androidx.datastore.preferences.protobuf.i0.r(obj, j9);
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public double d(java.lang.Object obj, long j9) {
            return java.lang.Double.longBitsToDouble(g(obj, j9));
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public float e(java.lang.Object obj, long j9) {
            return java.lang.Float.intBitsToFloat(f(obj, j9));
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public void j(java.lang.Object obj, long j9, boolean z9) {
            if (androidx.datastore.preferences.protobuf.i0.f9542w) {
                androidx.datastore.preferences.protobuf.i0.F(obj, j9, z9);
            } else {
                androidx.datastore.preferences.protobuf.i0.G(obj, j9, z9);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public void k(java.lang.Object obj, long j9, byte b9) {
            if (androidx.datastore.preferences.protobuf.i0.f9542w) {
                androidx.datastore.preferences.protobuf.i0.I(obj, j9, b9);
            } else {
                androidx.datastore.preferences.protobuf.i0.J(obj, j9, b9);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public void l(java.lang.Object obj, long j9, double d9) {
            o(obj, j9, java.lang.Double.doubleToLongBits(d9));
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public void m(java.lang.Object obj, long j9, float f9) {
            n(obj, j9, java.lang.Float.floatToIntBits(f9));
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public boolean r() {
            return false;
        }
    }

    private static final class d extends androidx.datastore.preferences.protobuf.i0.e {
        d(sun.misc.Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public boolean c(java.lang.Object obj, long j9) {
            return this.f9543a.getBoolean(obj, j9);
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public double d(java.lang.Object obj, long j9) {
            return this.f9543a.getDouble(obj, j9);
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public float e(java.lang.Object obj, long j9) {
            return this.f9543a.getFloat(obj, j9);
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public void j(java.lang.Object obj, long j9, boolean z9) {
            this.f9543a.putBoolean(obj, j9, z9);
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public void k(java.lang.Object obj, long j9, byte b9) {
            this.f9543a.putByte(obj, j9, b9);
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public void l(java.lang.Object obj, long j9, double d9) {
            this.f9543a.putDouble(obj, j9, d9);
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public void m(java.lang.Object obj, long j9, float f9) {
            this.f9543a.putFloat(obj, j9, f9);
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public boolean q() {
            if (!super.q()) {
                return false;
            }
            try {
                java.lang.Class<?> cls = this.f9543a.getClass();
                java.lang.Class<?> cls2 = java.lang.Long.TYPE;
                cls.getMethod("getByte", java.lang.Object.class, cls2);
                cls.getMethod("putByte", java.lang.Object.class, cls2, java.lang.Byte.TYPE);
                cls.getMethod("getBoolean", java.lang.Object.class, cls2);
                cls.getMethod("putBoolean", java.lang.Object.class, cls2, java.lang.Boolean.TYPE);
                cls.getMethod("getFloat", java.lang.Object.class, cls2);
                cls.getMethod("putFloat", java.lang.Object.class, cls2, java.lang.Float.TYPE);
                cls.getMethod("getDouble", java.lang.Object.class, cls2);
                cls.getMethod("putDouble", java.lang.Object.class, cls2, java.lang.Double.TYPE);
                return true;
            } catch (java.lang.Throwable th) {
                androidx.datastore.preferences.protobuf.i0.D(th);
                return false;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.i0.e
        public boolean r() {
            if (!super.r()) {
                return false;
            }
            try {
                java.lang.Class<?> cls = this.f9543a.getClass();
                java.lang.Class<?> cls2 = java.lang.Long.TYPE;
                cls.getMethod("getByte", cls2);
                cls.getMethod("putByte", cls2, java.lang.Byte.TYPE);
                cls.getMethod("getInt", cls2);
                cls.getMethod("putInt", cls2, java.lang.Integer.TYPE);
                cls.getMethod("getLong", cls2);
                cls.getMethod("putLong", cls2, cls2);
                cls.getMethod("copyMemory", cls2, cls2, cls2);
                cls.getMethod("copyMemory", java.lang.Object.class, cls2, java.lang.Object.class, cls2, cls2);
                return true;
            } catch (java.lang.Throwable th) {
                androidx.datastore.preferences.protobuf.i0.D(th);
                return false;
            }
        }
    }

    private static abstract class e {

        /* renamed from: a, reason: collision with root package name */
        sun.misc.Unsafe f9543a;

        e(sun.misc.Unsafe unsafe) {
            this.f9543a = unsafe;
        }

        public final int a(java.lang.Class cls) {
            return this.f9543a.arrayBaseOffset(cls);
        }

        public final int b(java.lang.Class cls) {
            return this.f9543a.arrayIndexScale(cls);
        }

        public abstract boolean c(java.lang.Object obj, long j9);

        public abstract double d(java.lang.Object obj, long j9);

        public abstract float e(java.lang.Object obj, long j9);

        public final int f(java.lang.Object obj, long j9) {
            return this.f9543a.getInt(obj, j9);
        }

        public final long g(java.lang.Object obj, long j9) {
            return this.f9543a.getLong(obj, j9);
        }

        public final java.lang.Object h(java.lang.Object obj, long j9) {
            return this.f9543a.getObject(obj, j9);
        }

        public final long i(java.lang.reflect.Field field) {
            return this.f9543a.objectFieldOffset(field);
        }

        public abstract void j(java.lang.Object obj, long j9, boolean z9);

        public abstract void k(java.lang.Object obj, long j9, byte b9);

        public abstract void l(java.lang.Object obj, long j9, double d9);

        public abstract void m(java.lang.Object obj, long j9, float f9);

        public final void n(java.lang.Object obj, long j9, int i9) {
            this.f9543a.putInt(obj, j9, i9);
        }

        public final void o(java.lang.Object obj, long j9, long j10) {
            this.f9543a.putLong(obj, j9, j10);
        }

        public final void p(java.lang.Object obj, long j9, java.lang.Object obj2) {
            this.f9543a.putObject(obj, j9, obj2);
        }

        public boolean q() {
            sun.misc.Unsafe unsafe = this.f9543a;
            if (unsafe == null) {
                return false;
            }
            try {
                java.lang.Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", java.lang.reflect.Field.class);
                cls.getMethod("arrayBaseOffset", java.lang.Class.class);
                cls.getMethod("arrayIndexScale", java.lang.Class.class);
                java.lang.Class<?> cls2 = java.lang.Long.TYPE;
                cls.getMethod("getInt", java.lang.Object.class, cls2);
                cls.getMethod("putInt", java.lang.Object.class, cls2, java.lang.Integer.TYPE);
                cls.getMethod("getLong", java.lang.Object.class, cls2);
                cls.getMethod("putLong", java.lang.Object.class, cls2, cls2);
                cls.getMethod("getObject", java.lang.Object.class, cls2);
                cls.getMethod("putObject", java.lang.Object.class, cls2, java.lang.Object.class);
                return true;
            } catch (java.lang.Throwable th) {
                androidx.datastore.preferences.protobuf.i0.D(th);
                return false;
            }
        }

        public boolean r() {
            sun.misc.Unsafe unsafe = this.f9543a;
            if (unsafe == null) {
                return false;
            }
            try {
                java.lang.Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", java.lang.reflect.Field.class);
                cls.getMethod("getLong", java.lang.Object.class, java.lang.Long.TYPE);
                return androidx.datastore.preferences.protobuf.i0.l() != null;
            } catch (java.lang.Throwable th) {
                androidx.datastore.preferences.protobuf.i0.D(th);
                return false;
            }
        }
    }

    static {
        long j9 = j(byte[].class);
        f9527h = j9;
        f9528i = j(boolean[].class);
        f9529j = k(boolean[].class);
        f9530k = j(int[].class);
        f9531l = k(int[].class);
        f9532m = j(long[].class);
        f9533n = k(long[].class);
        f9534o = j(float[].class);
        f9535p = k(float[].class);
        f9536q = j(double[].class);
        f9537r = k(double[].class);
        f9538s = j(java.lang.Object[].class);
        f9539t = k(java.lang.Object[].class);
        f9540u = o(l());
        f9541v = (int) (j9 & 7);
        f9542w = java.nio.ByteOrder.nativeOrder() == java.nio.ByteOrder.BIG_ENDIAN;
    }

    static sun.misc.Unsafe A() {
        try {
            return (sun.misc.Unsafe) java.security.AccessController.doPrivileged(new androidx.datastore.preferences.protobuf.i0.a());
        } catch (java.lang.Throwable unused) {
            return null;
        }
    }

    static boolean B() {
        return f9526g;
    }

    static boolean C() {
        return f9525f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void D(java.lang.Throwable th) {
        java.util.logging.Logger.getLogger(androidx.datastore.preferences.protobuf.i0.class.getName()).log(java.util.logging.Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    static void E(java.lang.Object obj, long j9, boolean z9) {
        f9524e.j(obj, j9, z9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void F(java.lang.Object obj, long j9, boolean z9) {
        I(obj, j9, z9 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void G(java.lang.Object obj, long j9, boolean z9) {
        J(obj, j9, z9 ? (byte) 1 : (byte) 0);
    }

    static void H(byte[] bArr, long j9, byte b9) {
        f9524e.k(bArr, f9527h + j9, b9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void I(java.lang.Object obj, long j9, byte b9) {
        long j10 = (-4) & j9;
        int w9 = w(obj, j10);
        int i9 = ((~((int) j9)) & 3) << 3;
        M(obj, j10, ((255 & b9) << i9) | (w9 & (~(com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE << i9))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void J(java.lang.Object obj, long j9, byte b9) {
        long j10 = (-4) & j9;
        int i9 = (((int) j9) & 3) << 3;
        M(obj, j10, ((255 & b9) << i9) | (w(obj, j10) & (~(com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE << i9))));
    }

    static void K(java.lang.Object obj, long j9, double d9) {
        f9524e.l(obj, j9, d9);
    }

    static void L(java.lang.Object obj, long j9, float f9) {
        f9524e.m(obj, j9, f9);
    }

    static void M(java.lang.Object obj, long j9, int i9) {
        f9524e.n(obj, j9, i9);
    }

    static void N(java.lang.Object obj, long j9, long j10) {
        f9524e.o(obj, j9, j10);
    }

    static void O(java.lang.Object obj, long j9, java.lang.Object obj2) {
        f9524e.p(obj, j9, obj2);
    }

    private static boolean P() {
        androidx.datastore.preferences.protobuf.i0.e eVar = f9524e;
        if (eVar == null) {
            return false;
        }
        return eVar.q();
    }

    private static boolean Q() {
        androidx.datastore.preferences.protobuf.i0.e eVar = f9524e;
        if (eVar == null) {
            return false;
        }
        return eVar.r();
    }

    static java.lang.Object i(java.lang.Class cls) {
        try {
            return f9520a.allocateInstance(cls);
        } catch (java.lang.InstantiationException e9) {
            throw new java.lang.IllegalStateException(e9);
        }
    }

    private static int j(java.lang.Class cls) {
        if (f9526g) {
            return f9524e.a(cls);
        }
        return -1;
    }

    private static int k(java.lang.Class cls) {
        if (f9526g) {
            return f9524e.b(cls);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.lang.reflect.Field l() {
        java.lang.reflect.Field n9;
        if (androidx.datastore.preferences.protobuf.AbstractC0813d.c() && (n9 = n(java.nio.Buffer.class, "effectiveDirectAddress")) != null) {
            return n9;
        }
        java.lang.reflect.Field n10 = n(java.nio.Buffer.class, "address");
        if (n10 == null || n10.getType() != java.lang.Long.TYPE) {
            return null;
        }
        return n10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static boolean m(java.lang.Class cls) {
        if (!androidx.datastore.preferences.protobuf.AbstractC0813d.c()) {
            return false;
        }
        try {
            java.lang.Class cls2 = f9521b;
            java.lang.Class cls3 = java.lang.Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, java.lang.Long.TYPE, cls3);
            java.lang.Class cls4 = java.lang.Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, java.lang.Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (java.lang.Throwable unused) {
            return false;
        }
    }

    private static java.lang.reflect.Field n(java.lang.Class cls, java.lang.String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (java.lang.Throwable unused) {
            return null;
        }
    }

    private static long o(java.lang.reflect.Field field) {
        androidx.datastore.preferences.protobuf.i0.e eVar;
        if (field == null || (eVar = f9524e) == null) {
            return -1L;
        }
        return eVar.i(field);
    }

    static boolean p(java.lang.Object obj, long j9) {
        return f9524e.c(obj, j9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean q(java.lang.Object obj, long j9) {
        return s(obj, j9) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean r(java.lang.Object obj, long j9) {
        return t(obj, j9) != 0;
    }

    private static byte s(java.lang.Object obj, long j9) {
        return (byte) ((w(obj, (-4) & j9) >>> ((int) (((~j9) & 3) << 3))) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
    }

    private static byte t(java.lang.Object obj, long j9) {
        return (byte) ((w(obj, (-4) & j9) >>> ((int) ((j9 & 3) << 3))) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
    }

    static double u(java.lang.Object obj, long j9) {
        return f9524e.d(obj, j9);
    }

    static float v(java.lang.Object obj, long j9) {
        return f9524e.e(obj, j9);
    }

    static int w(java.lang.Object obj, long j9) {
        return f9524e.f(obj, j9);
    }

    static long x(java.lang.Object obj, long j9) {
        return f9524e.g(obj, j9);
    }

    private static androidx.datastore.preferences.protobuf.i0.e y() {
        sun.misc.Unsafe unsafe = f9520a;
        if (unsafe == null) {
            return null;
        }
        if (!androidx.datastore.preferences.protobuf.AbstractC0813d.c()) {
            return new androidx.datastore.preferences.protobuf.i0.d(unsafe);
        }
        if (f9522c) {
            return new androidx.datastore.preferences.protobuf.i0.c(unsafe);
        }
        if (f9523d) {
            return new androidx.datastore.preferences.protobuf.i0.b(unsafe);
        }
        return null;
    }

    static java.lang.Object z(java.lang.Object obj, long j9) {
        return f9524e.h(obj, j9);
    }
}
