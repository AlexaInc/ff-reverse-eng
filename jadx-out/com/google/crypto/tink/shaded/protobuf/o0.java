package com.google.crypto.tink.shaded.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
abstract class o0 {

    /* renamed from: a, reason: collision with root package name */
    private static final sun.misc.Unsafe f21646a = D();

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.Class f21647b = com.google.crypto.tink.shaded.protobuf.AbstractC1814d.b();

    /* renamed from: c, reason: collision with root package name */
    private static final boolean f21648c = o(java.lang.Long.TYPE);

    /* renamed from: d, reason: collision with root package name */
    private static final boolean f21649d = o(java.lang.Integer.TYPE);

    /* renamed from: e, reason: collision with root package name */
    private static final com.google.crypto.tink.shaded.protobuf.o0.e f21650e = B();

    /* renamed from: f, reason: collision with root package name */
    private static final boolean f21651f = T();

    /* renamed from: g, reason: collision with root package name */
    private static final boolean f21652g = S();

    /* renamed from: h, reason: collision with root package name */
    static final long f21653h;

    /* renamed from: i, reason: collision with root package name */
    private static final long f21654i;

    /* renamed from: j, reason: collision with root package name */
    private static final long f21655j;

    /* renamed from: k, reason: collision with root package name */
    private static final long f21656k;

    /* renamed from: l, reason: collision with root package name */
    private static final long f21657l;

    /* renamed from: m, reason: collision with root package name */
    private static final long f21658m;

    /* renamed from: n, reason: collision with root package name */
    private static final long f21659n;

    /* renamed from: o, reason: collision with root package name */
    private static final long f21660o;

    /* renamed from: p, reason: collision with root package name */
    private static final long f21661p;

    /* renamed from: q, reason: collision with root package name */
    private static final long f21662q;

    /* renamed from: r, reason: collision with root package name */
    private static final long f21663r;

    /* renamed from: s, reason: collision with root package name */
    private static final long f21664s;

    /* renamed from: t, reason: collision with root package name */
    private static final long f21665t;

    /* renamed from: u, reason: collision with root package name */
    private static final long f21666u;

    /* renamed from: v, reason: collision with root package name */
    private static final int f21667v;

    /* renamed from: w, reason: collision with root package name */
    static final boolean f21668w;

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

    private static final class b extends com.google.crypto.tink.shaded.protobuf.o0.e {
        b(sun.misc.Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public boolean c(java.lang.Object obj, long j9) {
            return com.google.crypto.tink.shaded.protobuf.o0.f21668w ? com.google.crypto.tink.shaded.protobuf.o0.s(obj, j9) : com.google.crypto.tink.shaded.protobuf.o0.t(obj, j9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public byte d(java.lang.Object obj, long j9) {
            return com.google.crypto.tink.shaded.protobuf.o0.f21668w ? com.google.crypto.tink.shaded.protobuf.o0.v(obj, j9) : com.google.crypto.tink.shaded.protobuf.o0.w(obj, j9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public double e(java.lang.Object obj, long j9) {
            return java.lang.Double.longBitsToDouble(h(obj, j9));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public float f(java.lang.Object obj, long j9) {
            return java.lang.Float.intBitsToFloat(g(obj, j9));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public void k(java.lang.Object obj, long j9, boolean z9) {
            if (com.google.crypto.tink.shaded.protobuf.o0.f21668w) {
                com.google.crypto.tink.shaded.protobuf.o0.I(obj, j9, z9);
            } else {
                com.google.crypto.tink.shaded.protobuf.o0.J(obj, j9, z9);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public void l(java.lang.Object obj, long j9, byte b9) {
            if (com.google.crypto.tink.shaded.protobuf.o0.f21668w) {
                com.google.crypto.tink.shaded.protobuf.o0.L(obj, j9, b9);
            } else {
                com.google.crypto.tink.shaded.protobuf.o0.M(obj, j9, b9);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public void m(java.lang.Object obj, long j9, double d9) {
            p(obj, j9, java.lang.Double.doubleToLongBits(d9));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public void n(java.lang.Object obj, long j9, float f9) {
            o(obj, j9, java.lang.Float.floatToIntBits(f9));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public boolean s() {
            return false;
        }
    }

    private static final class c extends com.google.crypto.tink.shaded.protobuf.o0.e {
        c(sun.misc.Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public boolean c(java.lang.Object obj, long j9) {
            return com.google.crypto.tink.shaded.protobuf.o0.f21668w ? com.google.crypto.tink.shaded.protobuf.o0.s(obj, j9) : com.google.crypto.tink.shaded.protobuf.o0.t(obj, j9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public byte d(java.lang.Object obj, long j9) {
            return com.google.crypto.tink.shaded.protobuf.o0.f21668w ? com.google.crypto.tink.shaded.protobuf.o0.v(obj, j9) : com.google.crypto.tink.shaded.protobuf.o0.w(obj, j9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public double e(java.lang.Object obj, long j9) {
            return java.lang.Double.longBitsToDouble(h(obj, j9));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public float f(java.lang.Object obj, long j9) {
            return java.lang.Float.intBitsToFloat(g(obj, j9));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public void k(java.lang.Object obj, long j9, boolean z9) {
            if (com.google.crypto.tink.shaded.protobuf.o0.f21668w) {
                com.google.crypto.tink.shaded.protobuf.o0.I(obj, j9, z9);
            } else {
                com.google.crypto.tink.shaded.protobuf.o0.J(obj, j9, z9);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public void l(java.lang.Object obj, long j9, byte b9) {
            if (com.google.crypto.tink.shaded.protobuf.o0.f21668w) {
                com.google.crypto.tink.shaded.protobuf.o0.L(obj, j9, b9);
            } else {
                com.google.crypto.tink.shaded.protobuf.o0.M(obj, j9, b9);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public void m(java.lang.Object obj, long j9, double d9) {
            p(obj, j9, java.lang.Double.doubleToLongBits(d9));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public void n(java.lang.Object obj, long j9, float f9) {
            o(obj, j9, java.lang.Float.floatToIntBits(f9));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public boolean s() {
            return false;
        }
    }

    private static final class d extends com.google.crypto.tink.shaded.protobuf.o0.e {
        d(sun.misc.Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public boolean c(java.lang.Object obj, long j9) {
            return this.f21669a.getBoolean(obj, j9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public byte d(java.lang.Object obj, long j9) {
            return this.f21669a.getByte(obj, j9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public double e(java.lang.Object obj, long j9) {
            return this.f21669a.getDouble(obj, j9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public float f(java.lang.Object obj, long j9) {
            return this.f21669a.getFloat(obj, j9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public void k(java.lang.Object obj, long j9, boolean z9) {
            this.f21669a.putBoolean(obj, j9, z9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public void l(java.lang.Object obj, long j9, byte b9) {
            this.f21669a.putByte(obj, j9, b9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public void m(java.lang.Object obj, long j9, double d9) {
            this.f21669a.putDouble(obj, j9, d9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public void n(java.lang.Object obj, long j9, float f9) {
            this.f21669a.putFloat(obj, j9, f9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public boolean r() {
            if (!super.r()) {
                return false;
            }
            try {
                java.lang.Class<?> cls = this.f21669a.getClass();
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
                com.google.crypto.tink.shaded.protobuf.o0.G(th);
                return false;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.o0.e
        public boolean s() {
            if (!super.s()) {
                return false;
            }
            try {
                java.lang.Class<?> cls = this.f21669a.getClass();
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
                com.google.crypto.tink.shaded.protobuf.o0.G(th);
                return false;
            }
        }
    }

    private static abstract class e {

        /* renamed from: a, reason: collision with root package name */
        sun.misc.Unsafe f21669a;

        e(sun.misc.Unsafe unsafe) {
            this.f21669a = unsafe;
        }

        public final int a(java.lang.Class cls) {
            return this.f21669a.arrayBaseOffset(cls);
        }

        public final int b(java.lang.Class cls) {
            return this.f21669a.arrayIndexScale(cls);
        }

        public abstract boolean c(java.lang.Object obj, long j9);

        public abstract byte d(java.lang.Object obj, long j9);

        public abstract double e(java.lang.Object obj, long j9);

        public abstract float f(java.lang.Object obj, long j9);

        public final int g(java.lang.Object obj, long j9) {
            return this.f21669a.getInt(obj, j9);
        }

        public final long h(java.lang.Object obj, long j9) {
            return this.f21669a.getLong(obj, j9);
        }

        public final java.lang.Object i(java.lang.Object obj, long j9) {
            return this.f21669a.getObject(obj, j9);
        }

        public final long j(java.lang.reflect.Field field) {
            return this.f21669a.objectFieldOffset(field);
        }

        public abstract void k(java.lang.Object obj, long j9, boolean z9);

        public abstract void l(java.lang.Object obj, long j9, byte b9);

        public abstract void m(java.lang.Object obj, long j9, double d9);

        public abstract void n(java.lang.Object obj, long j9, float f9);

        public final void o(java.lang.Object obj, long j9, int i9) {
            this.f21669a.putInt(obj, j9, i9);
        }

        public final void p(java.lang.Object obj, long j9, long j10) {
            this.f21669a.putLong(obj, j9, j10);
        }

        public final void q(java.lang.Object obj, long j9, java.lang.Object obj2) {
            this.f21669a.putObject(obj, j9, obj2);
        }

        public boolean r() {
            sun.misc.Unsafe unsafe = this.f21669a;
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
                com.google.crypto.tink.shaded.protobuf.o0.G(th);
                return false;
            }
        }

        public boolean s() {
            sun.misc.Unsafe unsafe = this.f21669a;
            if (unsafe == null) {
                return false;
            }
            try {
                java.lang.Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", java.lang.reflect.Field.class);
                cls.getMethod("getLong", java.lang.Object.class, java.lang.Long.TYPE);
                return com.google.crypto.tink.shaded.protobuf.o0.n() != null;
            } catch (java.lang.Throwable th) {
                com.google.crypto.tink.shaded.protobuf.o0.G(th);
                return false;
            }
        }
    }

    static {
        long l9 = l(byte[].class);
        f21653h = l9;
        f21654i = l(boolean[].class);
        f21655j = m(boolean[].class);
        f21656k = l(int[].class);
        f21657l = m(int[].class);
        f21658m = l(long[].class);
        f21659n = m(long[].class);
        f21660o = l(float[].class);
        f21661p = m(float[].class);
        f21662q = l(double[].class);
        f21663r = m(double[].class);
        f21664s = l(java.lang.Object[].class);
        f21665t = m(java.lang.Object[].class);
        f21666u = q(n());
        f21667v = (int) (l9 & 7);
        f21668w = java.nio.ByteOrder.nativeOrder() == java.nio.ByteOrder.BIG_ENDIAN;
    }

    static long A(java.lang.Object obj, long j9) {
        return f21650e.h(obj, j9);
    }

    private static com.google.crypto.tink.shaded.protobuf.o0.e B() {
        sun.misc.Unsafe unsafe = f21646a;
        if (unsafe == null) {
            return null;
        }
        if (!com.google.crypto.tink.shaded.protobuf.AbstractC1814d.c()) {
            return new com.google.crypto.tink.shaded.protobuf.o0.d(unsafe);
        }
        if (f21648c) {
            return new com.google.crypto.tink.shaded.protobuf.o0.c(unsafe);
        }
        if (f21649d) {
            return new com.google.crypto.tink.shaded.protobuf.o0.b(unsafe);
        }
        return null;
    }

    static java.lang.Object C(java.lang.Object obj, long j9) {
        return f21650e.i(obj, j9);
    }

    static sun.misc.Unsafe D() {
        try {
            return (sun.misc.Unsafe) java.security.AccessController.doPrivileged(new com.google.crypto.tink.shaded.protobuf.o0.a());
        } catch (java.lang.Throwable unused) {
            return null;
        }
    }

    static boolean E() {
        return f21652g;
    }

    static boolean F() {
        return f21651f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void G(java.lang.Throwable th) {
        java.util.logging.Logger.getLogger(com.google.crypto.tink.shaded.protobuf.o0.class.getName()).log(java.util.logging.Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    static void H(java.lang.Object obj, long j9, boolean z9) {
        f21650e.k(obj, j9, z9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void I(java.lang.Object obj, long j9, boolean z9) {
        L(obj, j9, z9 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void J(java.lang.Object obj, long j9, boolean z9) {
        M(obj, j9, z9 ? (byte) 1 : (byte) 0);
    }

    static void K(byte[] bArr, long j9, byte b9) {
        f21650e.l(bArr, f21653h + j9, b9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void L(java.lang.Object obj, long j9, byte b9) {
        long j10 = (-4) & j9;
        int z9 = z(obj, j10);
        int i9 = ((~((int) j9)) & 3) << 3;
        P(obj, j10, ((255 & b9) << i9) | (z9 & (~(com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE << i9))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void M(java.lang.Object obj, long j9, byte b9) {
        long j10 = (-4) & j9;
        int i9 = (((int) j9) & 3) << 3;
        P(obj, j10, ((255 & b9) << i9) | (z(obj, j10) & (~(com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE << i9))));
    }

    static void N(java.lang.Object obj, long j9, double d9) {
        f21650e.m(obj, j9, d9);
    }

    static void O(java.lang.Object obj, long j9, float f9) {
        f21650e.n(obj, j9, f9);
    }

    static void P(java.lang.Object obj, long j9, int i9) {
        f21650e.o(obj, j9, i9);
    }

    static void Q(java.lang.Object obj, long j9, long j10) {
        f21650e.p(obj, j9, j10);
    }

    static void R(java.lang.Object obj, long j9, java.lang.Object obj2) {
        f21650e.q(obj, j9, obj2);
    }

    private static boolean S() {
        com.google.crypto.tink.shaded.protobuf.o0.e eVar = f21650e;
        if (eVar == null) {
            return false;
        }
        return eVar.r();
    }

    private static boolean T() {
        com.google.crypto.tink.shaded.protobuf.o0.e eVar = f21650e;
        if (eVar == null) {
            return false;
        }
        return eVar.s();
    }

    static java.lang.Object k(java.lang.Class cls) {
        try {
            return f21646a.allocateInstance(cls);
        } catch (java.lang.InstantiationException e9) {
            throw new java.lang.IllegalStateException(e9);
        }
    }

    private static int l(java.lang.Class cls) {
        if (f21652g) {
            return f21650e.a(cls);
        }
        return -1;
    }

    private static int m(java.lang.Class cls) {
        if (f21652g) {
            return f21650e.b(cls);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.lang.reflect.Field n() {
        java.lang.reflect.Field p9;
        if (com.google.crypto.tink.shaded.protobuf.AbstractC1814d.c() && (p9 = p(java.nio.Buffer.class, "effectiveDirectAddress")) != null) {
            return p9;
        }
        java.lang.reflect.Field p10 = p(java.nio.Buffer.class, "address");
        if (p10 == null || p10.getType() != java.lang.Long.TYPE) {
            return null;
        }
        return p10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static boolean o(java.lang.Class cls) {
        if (!com.google.crypto.tink.shaded.protobuf.AbstractC1814d.c()) {
            return false;
        }
        try {
            java.lang.Class cls2 = f21647b;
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

    private static java.lang.reflect.Field p(java.lang.Class cls, java.lang.String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (java.lang.Throwable unused) {
            return null;
        }
    }

    private static long q(java.lang.reflect.Field field) {
        com.google.crypto.tink.shaded.protobuf.o0.e eVar;
        if (field == null || (eVar = f21650e) == null) {
            return -1L;
        }
        return eVar.j(field);
    }

    static boolean r(java.lang.Object obj, long j9) {
        return f21650e.c(obj, j9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean s(java.lang.Object obj, long j9) {
        return v(obj, j9) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean t(java.lang.Object obj, long j9) {
        return w(obj, j9) != 0;
    }

    static byte u(byte[] bArr, long j9) {
        return f21650e.d(bArr, f21653h + j9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte v(java.lang.Object obj, long j9) {
        return (byte) ((z(obj, (-4) & j9) >>> ((int) (((~j9) & 3) << 3))) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte w(java.lang.Object obj, long j9) {
        return (byte) ((z(obj, (-4) & j9) >>> ((int) ((j9 & 3) << 3))) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
    }

    static double x(java.lang.Object obj, long j9) {
        return f21650e.e(obj, j9);
    }

    static float y(java.lang.Object obj, long j9) {
        return f21650e.f(obj, j9);
    }

    static int z(java.lang.Object obj, long j9) {
        return f21650e.g(obj, j9);
    }
}
