package com.google.android.gms.internal.play_billing;

import com.appff.haptic.base.Utils;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* renamed from: com.google.android.gms.internal.play_billing.y2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class AbstractC1241y2 {

    /* renamed from: a, reason: collision with root package name */
    private static final Unsafe f15595a;

    /* renamed from: b, reason: collision with root package name */
    private static final Class f15596b;

    /* renamed from: c, reason: collision with root package name */
    private static final boolean f15597c;

    /* renamed from: d, reason: collision with root package name */
    private static final AbstractC1237x2 f15598d;

    /* renamed from: e, reason: collision with root package name */
    private static final boolean f15599e;

    /* renamed from: f, reason: collision with root package name */
    private static final boolean f15600f;

    /* renamed from: g, reason: collision with root package name */
    static final long f15601g;

    /* renamed from: h, reason: collision with root package name */
    static final boolean f15602h;

    /* JADX WARN: Removed duplicated region for block: B:15:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006d  */
    static {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.AbstractC1241y2.<clinit>():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    static boolean A(Class cls) {
        int i5 = Y0.f15437a;
        try {
            Class cls2 = f15596b;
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
        return f15598d.g(obj, j5);
    }

    static boolean C() {
        return f15600f;
    }

    static boolean D() {
        return f15599e;
    }

    private static int E(Class cls) {
        if (f15600f) {
            return f15598d.f15589a.arrayBaseOffset(cls);
        }
        return -1;
    }

    private static int a(Class cls) {
        if (f15600f) {
            return f15598d.f15589a.arrayIndexScale(cls);
        }
        return -1;
    }

    private static Field b() {
        int i5 = Y0.f15437a;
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
        Unsafe unsafe = f15598d.f15589a;
        long j6 = (-4) & j5;
        int i5 = unsafe.getInt(obj, j6);
        int i6 = ((~((int) j5)) & 3) << 3;
        unsafe.putInt(obj, j6, ((255 & b5) << i6) | (i5 & (~(Utils.MAX_STRENGTH_VALUE << i6))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(Object obj, long j5, byte b5) {
        Unsafe unsafe = f15598d.f15589a;
        long j6 = (-4) & j5;
        int i5 = (((int) j5) & 3) << 3;
        unsafe.putInt(obj, j6, ((255 & b5) << i5) | (unsafe.getInt(obj, j6) & (~(Utils.MAX_STRENGTH_VALUE << i5))));
    }

    static double f(Object obj, long j5) {
        return f15598d.a(obj, j5);
    }

    static float g(Object obj, long j5) {
        return f15598d.b(obj, j5);
    }

    static int h(Object obj, long j5) {
        return f15598d.f15589a.getInt(obj, j5);
    }

    static long i(Object obj, long j5) {
        return f15598d.f15589a.getLong(obj, j5);
    }

    static Object j(Class cls) {
        try {
            return f15595a.allocateInstance(cls);
        } catch (InstantiationException e5) {
            throw new IllegalStateException(e5);
        }
    }

    static Object k(Object obj, long j5) {
        return f15598d.f15589a.getObject(obj, j5);
    }

    static Unsafe l() {
        try {
            return (Unsafe) AccessController.doPrivileged(new C1225u2());
        } catch (Throwable unused) {
            return null;
        }
    }

    static /* bridge */ /* synthetic */ void m(Throwable th) {
        Logger.getLogger(AbstractC1241y2.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
    }

    static void r(Object obj, long j5, boolean z5) {
        f15598d.c(obj, j5, z5);
    }

    static void s(byte[] bArr, long j5, byte b5) {
        f15598d.d(bArr, f15601g + j5, b5);
    }

    static void t(Object obj, long j5, double d5) {
        f15598d.e(obj, j5, d5);
    }

    static void u(Object obj, long j5, float f5) {
        f15598d.f(obj, j5, f5);
    }

    static void v(Object obj, long j5, int i5) {
        f15598d.f15589a.putInt(obj, j5, i5);
    }

    static void w(Object obj, long j5, long j6) {
        f15598d.f15589a.putLong(obj, j5, j6);
    }

    static void x(Object obj, long j5, Object obj2) {
        f15598d.f15589a.putObject(obj, j5, obj2);
    }

    static /* bridge */ /* synthetic */ boolean y(Object obj, long j5) {
        return ((byte) ((f15598d.f15589a.getInt(obj, (-4) & j5) >>> ((int) (((~j5) & 3) << 3))) & Utils.MAX_STRENGTH_VALUE)) != 0;
    }

    static /* bridge */ /* synthetic */ boolean z(Object obj, long j5) {
        return ((byte) ((f15598d.f15589a.getInt(obj, (-4) & j5) >>> ((int) ((j5 & 3) << 3))) & Utils.MAX_STRENGTH_VALUE)) != 0;
    }
}
