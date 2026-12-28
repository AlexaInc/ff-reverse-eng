package com.google.android.gms.internal.measurement;

import com.appff.haptic.base.Utils;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class V5 {

    /* renamed from: a, reason: collision with root package name */
    private static final Unsafe f14521a;

    /* renamed from: b, reason: collision with root package name */
    private static final Class f14522b;

    /* renamed from: c, reason: collision with root package name */
    private static final boolean f14523c;

    /* renamed from: d, reason: collision with root package name */
    private static final U5 f14524d;

    /* renamed from: e, reason: collision with root package name */
    private static final boolean f14525e;

    /* renamed from: f, reason: collision with root package name */
    private static final boolean f14526f;

    /* renamed from: g, reason: collision with root package name */
    static final long f14527g;

    /* renamed from: h, reason: collision with root package name */
    static final boolean f14528h;

    /* JADX WARN: Removed duplicated region for block: B:15:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006d  */
    static {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.V5.<clinit>():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    static boolean A(Class cls) {
        int i5 = AbstractC1067s4.f14882a;
        try {
            Class cls2 = f14522b;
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

    static boolean B(Object obj, long j5) {
        return f14524d.g(obj, j5);
    }

    static boolean C() {
        return f14526f;
    }

    static boolean D() {
        return f14525e;
    }

    private static int E(Class cls) {
        if (f14526f) {
            return f14524d.f14513a.arrayBaseOffset(cls);
        }
        return -1;
    }

    private static int a(Class cls) {
        if (f14526f) {
            return f14524d.f14513a.arrayIndexScale(cls);
        }
        return -1;
    }

    private static Field b() {
        int i5 = AbstractC1067s4.f14882a;
        Field c5 = c(Buffer.class, "effectiveDirectAddress");
        if (c5 != null) {
            return c5;
        }
        Field c6 = c(Buffer.class, "address");
        if (c6 == null || c6.getType() != Long.TYPE) {
            return null;
        }
        return c6;
    }

    private static Field c(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(Object obj, long j5, byte b5) {
        Unsafe unsafe = f14524d.f14513a;
        long j6 = (-4) & j5;
        int i5 = unsafe.getInt(obj, j6);
        int i6 = ((~((int) j5)) & 3) << 3;
        unsafe.putInt(obj, j6, ((255 & b5) << i6) | (i5 & (~(Utils.MAX_STRENGTH_VALUE << i6))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(Object obj, long j5, byte b5) {
        Unsafe unsafe = f14524d.f14513a;
        long j6 = (-4) & j5;
        int i5 = (((int) j5) & 3) << 3;
        unsafe.putInt(obj, j6, ((255 & b5) << i5) | (unsafe.getInt(obj, j6) & (~(Utils.MAX_STRENGTH_VALUE << i5))));
    }

    static double f(Object obj, long j5) {
        return f14524d.a(obj, j5);
    }

    static float g(Object obj, long j5) {
        return f14524d.b(obj, j5);
    }

    static int h(Object obj, long j5) {
        return f14524d.f14513a.getInt(obj, j5);
    }

    static long i(Object obj, long j5) {
        return f14524d.f14513a.getLong(obj, j5);
    }

    static Object j(Class cls) {
        try {
            return f14521a.allocateInstance(cls);
        } catch (InstantiationException e5) {
            throw new IllegalStateException(e5);
        }
    }

    static Object k(Object obj, long j5) {
        return f14524d.f14513a.getObject(obj, j5);
    }

    static Unsafe l() {
        try {
            return (Unsafe) AccessController.doPrivileged(new R5());
        } catch (Throwable unused) {
            return null;
        }
    }

    static /* bridge */ /* synthetic */ void m(Throwable th) {
        Logger.getLogger(V5.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
    }

    static void r(Object obj, long j5, boolean z5) {
        f14524d.c(obj, j5, z5);
    }

    static void s(byte[] bArr, long j5, byte b5) {
        f14524d.d(bArr, f14527g + j5, b5);
    }

    static void t(Object obj, long j5, double d5) {
        f14524d.e(obj, j5, d5);
    }

    static void u(Object obj, long j5, float f5) {
        f14524d.f(obj, j5, f5);
    }

    static void v(Object obj, long j5, int i5) {
        f14524d.f14513a.putInt(obj, j5, i5);
    }

    static void w(Object obj, long j5, long j6) {
        f14524d.f14513a.putLong(obj, j5, j6);
    }

    static void x(Object obj, long j5, Object obj2) {
        f14524d.f14513a.putObject(obj, j5, obj2);
    }

    static /* bridge */ /* synthetic */ boolean y(Object obj, long j5) {
        return ((byte) ((f14524d.f14513a.getInt(obj, (-4) & j5) >>> ((int) (((~j5) & 3) << 3))) & Utils.MAX_STRENGTH_VALUE)) != 0;
    }

    static /* bridge */ /* synthetic */ boolean z(Object obj, long j5) {
        return ((byte) ((f14524d.f14513a.getInt(obj, (-4) & j5) >>> ((int) ((j5 & 3) << 3))) & Utils.MAX_STRENGTH_VALUE)) != 0;
    }
}
