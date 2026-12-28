package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class a2 {

    /* renamed from: a, reason: collision with root package name */
    private static final java.util.logging.Logger f17037a = java.util.logging.Logger.getLogger(com.google.android.gms.internal.drive.a2.class.getName());

    /* renamed from: b, reason: collision with root package name */
    private static final sun.misc.Unsafe f17038b;

    /* renamed from: c, reason: collision with root package name */
    private static final java.lang.Class f17039c;

    /* renamed from: d, reason: collision with root package name */
    private static final boolean f17040d;

    /* renamed from: e, reason: collision with root package name */
    private static final boolean f17041e;

    /* renamed from: f, reason: collision with root package name */
    private static final com.google.android.gms.internal.drive.a2.d f17042f;

    /* renamed from: g, reason: collision with root package name */
    private static final boolean f17043g;

    /* renamed from: h, reason: collision with root package name */
    private static final boolean f17044h;

    /* renamed from: i, reason: collision with root package name */
    private static final long f17045i;

    /* renamed from: j, reason: collision with root package name */
    private static final long f17046j;

    /* renamed from: k, reason: collision with root package name */
    private static final long f17047k;

    /* renamed from: l, reason: collision with root package name */
    private static final long f17048l;

    /* renamed from: m, reason: collision with root package name */
    private static final long f17049m;

    /* renamed from: n, reason: collision with root package name */
    private static final long f17050n;

    /* renamed from: o, reason: collision with root package name */
    private static final long f17051o;

    /* renamed from: p, reason: collision with root package name */
    private static final long f17052p;

    /* renamed from: q, reason: collision with root package name */
    private static final long f17053q;

    /* renamed from: r, reason: collision with root package name */
    private static final long f17054r;

    /* renamed from: s, reason: collision with root package name */
    private static final long f17055s;

    /* renamed from: t, reason: collision with root package name */
    private static final long f17056t;

    /* renamed from: u, reason: collision with root package name */
    private static final long f17057u;

    /* renamed from: v, reason: collision with root package name */
    private static final long f17058v;

    /* renamed from: w, reason: collision with root package name */
    private static final int f17059w;

    /* renamed from: x, reason: collision with root package name */
    static final boolean f17060x;

    static final class a extends com.google.android.gms.internal.drive.a2.d {
        a(sun.misc.Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final void a(java.lang.Object obj, long j9, double d9) {
            d(obj, j9, java.lang.Double.doubleToLongBits(d9));
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final void b(java.lang.Object obj, long j9, float f9) {
            c(obj, j9, java.lang.Float.floatToIntBits(f9));
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final void e(java.lang.Object obj, long j9, boolean z9) {
            if (com.google.android.gms.internal.drive.a2.f17060x) {
                com.google.android.gms.internal.drive.a2.l(obj, j9, z9);
            } else {
                com.google.android.gms.internal.drive.a2.n(obj, j9, z9);
            }
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final void f(java.lang.Object obj, long j9, byte b9) {
            if (com.google.android.gms.internal.drive.a2.f17060x) {
                com.google.android.gms.internal.drive.a2.b(obj, j9, b9);
            } else {
                com.google.android.gms.internal.drive.a2.k(obj, j9, b9);
            }
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final boolean i(java.lang.Object obj, long j9) {
            return com.google.android.gms.internal.drive.a2.f17060x ? com.google.android.gms.internal.drive.a2.J(obj, j9) : com.google.android.gms.internal.drive.a2.K(obj, j9);
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final float j(java.lang.Object obj, long j9) {
            return java.lang.Float.intBitsToFloat(g(obj, j9));
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final double k(java.lang.Object obj, long j9) {
            return java.lang.Double.longBitsToDouble(h(obj, j9));
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final byte l(java.lang.Object obj, long j9) {
            return com.google.android.gms.internal.drive.a2.f17060x ? com.google.android.gms.internal.drive.a2.H(obj, j9) : com.google.android.gms.internal.drive.a2.I(obj, j9);
        }
    }

    static final class b extends com.google.android.gms.internal.drive.a2.d {
        b(sun.misc.Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final void a(java.lang.Object obj, long j9, double d9) {
            d(obj, j9, java.lang.Double.doubleToLongBits(d9));
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final void b(java.lang.Object obj, long j9, float f9) {
            c(obj, j9, java.lang.Float.floatToIntBits(f9));
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final void e(java.lang.Object obj, long j9, boolean z9) {
            if (com.google.android.gms.internal.drive.a2.f17060x) {
                com.google.android.gms.internal.drive.a2.l(obj, j9, z9);
            } else {
                com.google.android.gms.internal.drive.a2.n(obj, j9, z9);
            }
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final void f(java.lang.Object obj, long j9, byte b9) {
            if (com.google.android.gms.internal.drive.a2.f17060x) {
                com.google.android.gms.internal.drive.a2.b(obj, j9, b9);
            } else {
                com.google.android.gms.internal.drive.a2.k(obj, j9, b9);
            }
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final boolean i(java.lang.Object obj, long j9) {
            return com.google.android.gms.internal.drive.a2.f17060x ? com.google.android.gms.internal.drive.a2.J(obj, j9) : com.google.android.gms.internal.drive.a2.K(obj, j9);
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final float j(java.lang.Object obj, long j9) {
            return java.lang.Float.intBitsToFloat(g(obj, j9));
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final double k(java.lang.Object obj, long j9) {
            return java.lang.Double.longBitsToDouble(h(obj, j9));
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final byte l(java.lang.Object obj, long j9) {
            return com.google.android.gms.internal.drive.a2.f17060x ? com.google.android.gms.internal.drive.a2.H(obj, j9) : com.google.android.gms.internal.drive.a2.I(obj, j9);
        }
    }

    static final class c extends com.google.android.gms.internal.drive.a2.d {
        c(sun.misc.Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final void a(java.lang.Object obj, long j9, double d9) {
            this.f17061a.putDouble(obj, j9, d9);
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final void b(java.lang.Object obj, long j9, float f9) {
            this.f17061a.putFloat(obj, j9, f9);
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final void e(java.lang.Object obj, long j9, boolean z9) {
            this.f17061a.putBoolean(obj, j9, z9);
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final void f(java.lang.Object obj, long j9, byte b9) {
            this.f17061a.putByte(obj, j9, b9);
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final boolean i(java.lang.Object obj, long j9) {
            return this.f17061a.getBoolean(obj, j9);
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final float j(java.lang.Object obj, long j9) {
            return this.f17061a.getFloat(obj, j9);
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final double k(java.lang.Object obj, long j9) {
            return this.f17061a.getDouble(obj, j9);
        }

        @Override // com.google.android.gms.internal.drive.a2.d
        public final byte l(java.lang.Object obj, long j9) {
            return this.f17061a.getByte(obj, j9);
        }
    }

    static abstract class d {

        /* renamed from: a, reason: collision with root package name */
        sun.misc.Unsafe f17061a;

        d(sun.misc.Unsafe unsafe) {
            this.f17061a = unsafe;
        }

        public abstract void a(java.lang.Object obj, long j9, double d9);

        public abstract void b(java.lang.Object obj, long j9, float f9);

        public final void c(java.lang.Object obj, long j9, int i9) {
            this.f17061a.putInt(obj, j9, i9);
        }

        public final void d(java.lang.Object obj, long j9, long j10) {
            this.f17061a.putLong(obj, j9, j10);
        }

        public abstract void e(java.lang.Object obj, long j9, boolean z9);

        public abstract void f(java.lang.Object obj, long j9, byte b9);

        public final int g(java.lang.Object obj, long j9) {
            return this.f17061a.getInt(obj, j9);
        }

        public final long h(java.lang.Object obj, long j9) {
            return this.f17061a.getLong(obj, j9);
        }

        public abstract boolean i(java.lang.Object obj, long j9);

        public abstract float j(java.lang.Object obj, long j9);

        public abstract double k(java.lang.Object obj, long j9);

        public abstract byte l(java.lang.Object obj, long j9);
    }

    static {
        sun.misc.Unsafe t9 = t();
        f17038b = t9;
        f17039c = com.google.android.gms.internal.drive.AbstractC1228n0.b();
        boolean C9 = C(java.lang.Long.TYPE);
        f17040d = C9;
        boolean C10 = C(java.lang.Integer.TYPE);
        f17041e = C10;
        com.google.android.gms.internal.drive.a2.d dVar = null;
        if (t9 != null) {
            if (!com.google.android.gms.internal.drive.AbstractC1228n0.a()) {
                dVar = new com.google.android.gms.internal.drive.a2.c(t9);
            } else if (C9) {
                dVar = new com.google.android.gms.internal.drive.a2.b(t9);
            } else if (C10) {
                dVar = new com.google.android.gms.internal.drive.a2.a(t9);
            }
        }
        f17042f = dVar;
        f17043g = v();
        f17044h = u();
        long y9 = y(byte[].class);
        f17045i = y9;
        f17046j = y(boolean[].class);
        f17047k = z(boolean[].class);
        f17048l = y(int[].class);
        f17049m = z(int[].class);
        f17050n = y(long[].class);
        f17051o = z(long[].class);
        f17052p = y(float[].class);
        f17053q = z(float[].class);
        f17054r = y(double[].class);
        f17055s = z(double[].class);
        f17056t = y(java.lang.Object[].class);
        f17057u = z(java.lang.Object[].class);
        java.lang.reflect.Field w9 = w();
        f17058v = (w9 == null || dVar == null) ? -1L : dVar.f17061a.objectFieldOffset(w9);
        f17059w = (int) (y9 & 7);
        f17060x = java.nio.ByteOrder.nativeOrder() == java.nio.ByteOrder.BIG_ENDIAN;
    }

    static int A(java.lang.Object obj, long j9) {
        return f17042f.g(obj, j9);
    }

    static long B(java.lang.Object obj, long j9) {
        return f17042f.h(obj, j9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean C(java.lang.Class cls) {
        if (!com.google.android.gms.internal.drive.AbstractC1228n0.a()) {
            return false;
        }
        try {
            java.lang.Class cls2 = f17039c;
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

    static boolean D(java.lang.Object obj, long j9) {
        return f17042f.i(obj, j9);
    }

    static float E(java.lang.Object obj, long j9) {
        return f17042f.j(obj, j9);
    }

    static double F(java.lang.Object obj, long j9) {
        return f17042f.k(obj, j9);
    }

    static java.lang.Object G(java.lang.Object obj, long j9) {
        return f17042f.f17061a.getObject(obj, j9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte H(java.lang.Object obj, long j9) {
        return (byte) (A(obj, (-4) & j9) >>> ((int) (((~j9) & 3) << 3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte I(java.lang.Object obj, long j9) {
        return (byte) (A(obj, (-4) & j9) >>> ((int) ((j9 & 3) << 3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean J(java.lang.Object obj, long j9) {
        return H(obj, j9) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean K(java.lang.Object obj, long j9) {
        return I(obj, j9) != 0;
    }

    static byte a(byte[] bArr, long j9) {
        return f17042f.l(bArr, f17045i + j9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(java.lang.Object obj, long j9, byte b9) {
        long j10 = (-4) & j9;
        int A9 = A(obj, j10);
        int i9 = ((~((int) j9)) & 3) << 3;
        e(obj, j10, ((255 & b9) << i9) | (A9 & (~(com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE << i9))));
    }

    static void c(java.lang.Object obj, long j9, double d9) {
        f17042f.a(obj, j9, d9);
    }

    static void d(java.lang.Object obj, long j9, float f9) {
        f17042f.b(obj, j9, f9);
    }

    static void e(java.lang.Object obj, long j9, int i9) {
        f17042f.c(obj, j9, i9);
    }

    static void f(java.lang.Object obj, long j9, long j10) {
        f17042f.d(obj, j9, j10);
    }

    static void g(java.lang.Object obj, long j9, java.lang.Object obj2) {
        f17042f.f17061a.putObject(obj, j9, obj2);
    }

    static void h(java.lang.Object obj, long j9, boolean z9) {
        f17042f.e(obj, j9, z9);
    }

    static void i(byte[] bArr, long j9, byte b9) {
        f17042f.f(bArr, f17045i + j9, b9);
    }

    private static java.lang.reflect.Field j(java.lang.Class cls, java.lang.String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (java.lang.Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void k(java.lang.Object obj, long j9, byte b9) {
        long j10 = (-4) & j9;
        int i9 = (((int) j9) & 3) << 3;
        e(obj, j10, ((255 & b9) << i9) | (A(obj, j10) & (~(com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE << i9))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void l(java.lang.Object obj, long j9, boolean z9) {
        b(obj, j9, z9 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void n(java.lang.Object obj, long j9, boolean z9) {
        k(obj, j9, z9 ? (byte) 1 : (byte) 0);
    }

    static boolean r() {
        return f17044h;
    }

    static boolean s() {
        return f17043g;
    }

    static sun.misc.Unsafe t() {
        try {
            return (sun.misc.Unsafe) java.security.AccessController.doPrivileged(new com.google.android.gms.internal.drive.b2());
        } catch (java.lang.Throwable unused) {
            return null;
        }
    }

    private static boolean u() {
        sun.misc.Unsafe unsafe = f17038b;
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
            if (com.google.android.gms.internal.drive.AbstractC1228n0.a()) {
                return true;
            }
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
            java.util.logging.Logger logger = f17037a;
            java.util.logging.Level level = java.util.logging.Level.WARNING;
            java.lang.String valueOf = java.lang.String.valueOf(th);
            java.lang.StringBuilder sb = new java.lang.StringBuilder(valueOf.length() + 71);
            sb.append("platform method missing - proto runtime falling back to safer methods: ");
            sb.append(valueOf);
            logger.logp(level, "com.google.protobuf.UnsafeUtil", "supportsUnsafeArrayOperations", sb.toString());
            return false;
        }
    }

    private static boolean v() {
        sun.misc.Unsafe unsafe = f17038b;
        if (unsafe == null) {
            return false;
        }
        try {
            java.lang.Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", java.lang.reflect.Field.class);
            java.lang.Class<?> cls2 = java.lang.Long.TYPE;
            cls.getMethod("getLong", java.lang.Object.class, cls2);
            if (w() == null) {
                return false;
            }
            if (com.google.android.gms.internal.drive.AbstractC1228n0.a()) {
                return true;
            }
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
            java.util.logging.Logger logger = f17037a;
            java.util.logging.Level level = java.util.logging.Level.WARNING;
            java.lang.String valueOf = java.lang.String.valueOf(th);
            java.lang.StringBuilder sb = new java.lang.StringBuilder(valueOf.length() + 71);
            sb.append("platform method missing - proto runtime falling back to safer methods: ");
            sb.append(valueOf);
            logger.logp(level, "com.google.protobuf.UnsafeUtil", "supportsUnsafeByteBufferOperations", sb.toString());
            return false;
        }
    }

    private static java.lang.reflect.Field w() {
        java.lang.reflect.Field j9;
        if (com.google.android.gms.internal.drive.AbstractC1228n0.a() && (j9 = j(java.nio.Buffer.class, "effectiveDirectAddress")) != null) {
            return j9;
        }
        java.lang.reflect.Field j10 = j(java.nio.Buffer.class, "address");
        if (j10 == null || j10.getType() != java.lang.Long.TYPE) {
            return null;
        }
        return j10;
    }

    static java.lang.Object x(java.lang.Class cls) {
        try {
            return f17038b.allocateInstance(cls);
        } catch (java.lang.InstantiationException e9) {
            throw new java.lang.IllegalStateException(e9);
        }
    }

    private static int y(java.lang.Class cls) {
        if (f17044h) {
            return f17042f.f17061a.arrayBaseOffset(cls);
        }
        return -1;
    }

    private static int z(java.lang.Class cls) {
        if (f17044h) {
            return f17042f.f17061a.arrayIndexScale(cls);
        }
        return -1;
    }
}
