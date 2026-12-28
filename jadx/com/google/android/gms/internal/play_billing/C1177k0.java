package com.google.android.gms.internal.play_billing;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* renamed from: com.google.android.gms.internal.play_billing.k0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1177k0 extends AbstractC1162h0 {

    /* renamed from: a, reason: collision with root package name */
    static final Unsafe f15508a;

    /* renamed from: b, reason: collision with root package name */
    static final long f15509b;

    /* renamed from: c, reason: collision with root package name */
    static final long f15510c;

    /* renamed from: d, reason: collision with root package name */
    static final long f15511d;

    /* renamed from: e, reason: collision with root package name */
    static final long f15512e;

    /* renamed from: f, reason: collision with root package name */
    static final long f15513f;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (PrivilegedActionException e5) {
                throw new RuntimeException("Could not initialize intrinsics", e5.getCause());
            }
        } catch (SecurityException unused) {
            unsafe = (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction() { // from class: com.google.android.gms.internal.play_billing.q0
                @Override // java.security.PrivilegedExceptionAction
                public final Object run() {
                    Unsafe unsafe2 = C1177k0.f15508a;
                    for (Field field : Unsafe.class.getDeclaredFields()) {
                        field.setAccessible(true);
                        Object obj = field.get(null);
                        if (Unsafe.class.isInstance(obj)) {
                            return (Unsafe) Unsafe.class.cast(obj);
                        }
                    }
                    throw new NoSuchFieldError("the Unsafe");
                }
            });
        }
        try {
            f15510c = unsafe.objectFieldOffset(AbstractC1187m0.class.getDeclaredField("c"));
            f15509b = unsafe.objectFieldOffset(AbstractC1187m0.class.getDeclaredField("b"));
            f15511d = unsafe.objectFieldOffset(AbstractC1187m0.class.getDeclaredField("a"));
            f15512e = unsafe.objectFieldOffset(C1182l0.class.getDeclaredField("a"));
            f15513f = unsafe.objectFieldOffset(C1182l0.class.getDeclaredField("b"));
            f15508a = unsafe;
        } catch (NoSuchFieldException e6) {
            throw new RuntimeException(e6);
        }
    }

    /* synthetic */ C1177k0(AbstractC1211r0 abstractC1211r0) {
        super(null);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1162h0
    final C1147e0 a(AbstractC1187m0 abstractC1187m0, C1147e0 c1147e0) {
        C1147e0 c1147e02;
        do {
            c1147e02 = abstractC1187m0.f15531b;
            if (c1147e0 == c1147e02) {
                break;
            }
        } while (!e(abstractC1187m0, c1147e02, c1147e0));
        return c1147e02;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1162h0
    final C1182l0 b(AbstractC1187m0 abstractC1187m0, C1182l0 c1182l0) {
        C1182l0 c1182l02;
        do {
            c1182l02 = abstractC1187m0.f15532c;
            if (c1182l0 == c1182l02) {
                break;
            }
        } while (!g(abstractC1187m0, c1182l02, c1182l0));
        return c1182l02;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1162h0
    final void c(C1182l0 c1182l0, C1182l0 c1182l02) {
        f15508a.putObject(c1182l0, f15513f, c1182l02);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.AbstractC1162h0
    public final void d(C1182l0 c1182l0, Thread thread) {
        f15508a.putObject(c1182l0, f15512e, thread);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1162h0
    final boolean e(AbstractC1187m0 abstractC1187m0, C1147e0 c1147e0, C1147e0 c1147e02) {
        return AbstractC1202p0.a(f15508a, abstractC1187m0, f15509b, c1147e0, c1147e02);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1162h0
    final boolean f(AbstractC1187m0 abstractC1187m0, Object obj, Object obj2) {
        return AbstractC1202p0.a(f15508a, abstractC1187m0, f15511d, obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1162h0
    final boolean g(AbstractC1187m0 abstractC1187m0, C1182l0 c1182l0, C1182l0 c1182l02) {
        return AbstractC1202p0.a(f15508a, abstractC1187m0, f15510c, c1182l0, c1182l02);
    }
}
