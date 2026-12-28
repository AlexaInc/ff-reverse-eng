package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.y2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
abstract class AbstractC1601y2 {

    /* renamed from: a, reason: collision with root package name */
    private static final sun.misc.Unsafe f18678a;

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.Class f18679b;

    /* renamed from: c, reason: collision with root package name */
    private static final boolean f18680c;

    /* renamed from: d, reason: collision with root package name */
    private static final com.google.android.gms.internal.play_billing.AbstractC1597x2 f18681d;

    /* renamed from: e, reason: collision with root package name */
    private static final boolean f18682e;

    /* renamed from: f, reason: collision with root package name */
    private static final boolean f18683f;

    /* renamed from: g, reason: collision with root package name */
    static final long f18684g;

    /* renamed from: h, reason: collision with root package name */
    static final boolean f18685h;

    /* JADX WARN: Removed duplicated region for block: B:15:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006d  */
    static {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.AbstractC1601y2.<clinit>():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    static boolean A(java.lang.Class cls) {
        int i9 = com.google.android.gms.internal.play_billing.Y0.f18520a;
        try {
            java.lang.Class cls2 = f18679b;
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

    static boolean B(java.lang.Object obj, long j9) {
        return f18681d.g(obj, j9);
    }

    static boolean C() {
        return f18683f;
    }

    static boolean D() {
        return f18682e;
    }

    private static int E(java.lang.Class cls) {
        if (f18683f) {
            return f18681d.f18672a.arrayBaseOffset(cls);
        }
        return -1;
    }

    private static int a(java.lang.Class cls) {
        if (f18683f) {
            return f18681d.f18672a.arrayIndexScale(cls);
        }
        return -1;
    }

    private static java.lang.reflect.Field b() {
        int i9 = com.google.android.gms.internal.play_billing.Y0.f18520a;
        java.lang.reflect.Field c9 = c(java.nio.Buffer.class, "effectiveDirectAddress");
        if (c9 != null) {
            return c9;
        }
        java.lang.reflect.Field c10 = c(java.nio.Buffer.class, "address");
        if (c10 == null || c10.getType() != java.lang.Long.TYPE) {
            return null;
        }
        return c10;
    }

    private static java.lang.reflect.Field c(java.lang.Class cls, java.lang.String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (java.lang.Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(java.lang.Object obj, long j9, byte b9) {
        sun.misc.Unsafe unsafe = f18681d.f18672a;
        long j10 = (-4) & j9;
        int i9 = unsafe.getInt(obj, j10);
        int i10 = ((~((int) j9)) & 3) << 3;
        unsafe.putInt(obj, j10, ((255 & b9) << i10) | (i9 & (~(com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE << i10))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(java.lang.Object obj, long j9, byte b9) {
        sun.misc.Unsafe unsafe = f18681d.f18672a;
        long j10 = (-4) & j9;
        int i9 = (((int) j9) & 3) << 3;
        unsafe.putInt(obj, j10, ((255 & b9) << i9) | (unsafe.getInt(obj, j10) & (~(com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE << i9))));
    }

    static double f(java.lang.Object obj, long j9) {
        return f18681d.a(obj, j9);
    }

    static float g(java.lang.Object obj, long j9) {
        return f18681d.b(obj, j9);
    }

    static int h(java.lang.Object obj, long j9) {
        return f18681d.f18672a.getInt(obj, j9);
    }

    static long i(java.lang.Object obj, long j9) {
        return f18681d.f18672a.getLong(obj, j9);
    }

    static java.lang.Object j(java.lang.Class cls) {
        try {
            return f18678a.allocateInstance(cls);
        } catch (java.lang.InstantiationException e9) {
            throw new java.lang.IllegalStateException(e9);
        }
    }

    static java.lang.Object k(java.lang.Object obj, long j9) {
        return f18681d.f18672a.getObject(obj, j9);
    }

    static sun.misc.Unsafe l() {
        try {
            return (sun.misc.Unsafe) java.security.AccessController.doPrivileged(new com.google.android.gms.internal.play_billing.C1585u2());
        } catch (java.lang.Throwable unused) {
            return null;
        }
    }

    static /* bridge */ /* synthetic */ void m(java.lang.Throwable th) {
        java.util.logging.Logger.getLogger(com.google.android.gms.internal.play_billing.AbstractC1601y2.class.getName()).logp(java.util.logging.Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
    }

    static void r(java.lang.Object obj, long j9, boolean z9) {
        f18681d.c(obj, j9, z9);
    }

    static void s(byte[] bArr, long j9, byte b9) {
        f18681d.d(bArr, f18684g + j9, b9);
    }

    static void t(java.lang.Object obj, long j9, double d9) {
        f18681d.e(obj, j9, d9);
    }

    static void u(java.lang.Object obj, long j9, float f9) {
        f18681d.f(obj, j9, f9);
    }

    static void v(java.lang.Object obj, long j9, int i9) {
        f18681d.f18672a.putInt(obj, j9, i9);
    }

    static void w(java.lang.Object obj, long j9, long j10) {
        f18681d.f18672a.putLong(obj, j9, j10);
    }

    static void x(java.lang.Object obj, long j9, java.lang.Object obj2) {
        f18681d.f18672a.putObject(obj, j9, obj2);
    }

    static /* bridge */ /* synthetic */ boolean y(java.lang.Object obj, long j9) {
        return ((byte) ((f18681d.f18672a.getInt(obj, (-4) & j9) >>> ((int) (((~j9) & 3) << 3))) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE)) != 0;
    }

    static /* bridge */ /* synthetic */ boolean z(java.lang.Object obj, long j9) {
        return ((byte) ((f18681d.f18672a.getInt(obj, (-4) & j9) >>> ((int) ((j9 & 3) << 3))) & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE)) != 0;
    }
}
