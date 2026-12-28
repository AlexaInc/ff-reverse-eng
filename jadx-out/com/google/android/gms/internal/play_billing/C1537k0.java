package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.k0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1537k0 extends com.google.android.gms.internal.play_billing.AbstractC1522h0 {

    /* renamed from: a, reason: collision with root package name */
    static final sun.misc.Unsafe f18591a;

    /* renamed from: b, reason: collision with root package name */
    static final long f18592b;

    /* renamed from: c, reason: collision with root package name */
    static final long f18593c;

    /* renamed from: d, reason: collision with root package name */
    static final long f18594d;

    /* renamed from: e, reason: collision with root package name */
    static final long f18595e;

    /* renamed from: f, reason: collision with root package name */
    static final long f18596f;

    static {
        sun.misc.Unsafe unsafe;
        try {
            try {
                unsafe = sun.misc.Unsafe.getUnsafe();
            } catch (java.security.PrivilegedActionException e9) {
                throw new java.lang.RuntimeException("Could not initialize intrinsics", e9.getCause());
            }
        } catch (java.lang.SecurityException unused) {
            unsafe = (sun.misc.Unsafe) java.security.AccessController.doPrivileged(new java.security.PrivilegedExceptionAction() { // from class: com.google.android.gms.internal.play_billing.q0
                @Override // java.security.PrivilegedExceptionAction
                public final java.lang.Object run() {
                    sun.misc.Unsafe unsafe2 = com.google.android.gms.internal.play_billing.C1537k0.f18591a;
                    for (java.lang.reflect.Field field : sun.misc.Unsafe.class.getDeclaredFields()) {
                        field.setAccessible(true);
                        java.lang.Object obj = field.get(null);
                        if (sun.misc.Unsafe.class.isInstance(obj)) {
                            return (sun.misc.Unsafe) sun.misc.Unsafe.class.cast(obj);
                        }
                    }
                    throw new java.lang.NoSuchFieldError("the Unsafe");
                }
            });
        }
        try {
            f18593c = unsafe.objectFieldOffset(com.google.android.gms.internal.play_billing.AbstractC1547m0.class.getDeclaredField("c"));
            f18592b = unsafe.objectFieldOffset(com.google.android.gms.internal.play_billing.AbstractC1547m0.class.getDeclaredField("b"));
            f18594d = unsafe.objectFieldOffset(com.google.android.gms.internal.play_billing.AbstractC1547m0.class.getDeclaredField("a"));
            f18595e = unsafe.objectFieldOffset(com.google.android.gms.internal.play_billing.C1542l0.class.getDeclaredField("a"));
            f18596f = unsafe.objectFieldOffset(com.google.android.gms.internal.play_billing.C1542l0.class.getDeclaredField("b"));
            f18591a = unsafe;
        } catch (java.lang.NoSuchFieldException e10) {
            throw new java.lang.RuntimeException(e10);
        }
    }

    /* synthetic */ C1537k0(com.google.android.gms.internal.play_billing.AbstractC1571r0 abstractC1571r0) {
        super(null);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1522h0
    final com.google.android.gms.internal.play_billing.C1507e0 a(com.google.android.gms.internal.play_billing.AbstractC1547m0 abstractC1547m0, com.google.android.gms.internal.play_billing.C1507e0 c1507e0) {
        com.google.android.gms.internal.play_billing.C1507e0 c1507e02;
        do {
            c1507e02 = abstractC1547m0.f18614b;
            if (c1507e0 == c1507e02) {
                break;
            }
        } while (!e(abstractC1547m0, c1507e02, c1507e0));
        return c1507e02;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1522h0
    final com.google.android.gms.internal.play_billing.C1542l0 b(com.google.android.gms.internal.play_billing.AbstractC1547m0 abstractC1547m0, com.google.android.gms.internal.play_billing.C1542l0 c1542l0) {
        com.google.android.gms.internal.play_billing.C1542l0 c1542l02;
        do {
            c1542l02 = abstractC1547m0.f18615c;
            if (c1542l0 == c1542l02) {
                break;
            }
        } while (!g(abstractC1547m0, c1542l02, c1542l0));
        return c1542l02;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1522h0
    final void c(com.google.android.gms.internal.play_billing.C1542l0 c1542l0, com.google.android.gms.internal.play_billing.C1542l0 c1542l02) {
        f18591a.putObject(c1542l0, f18596f, c1542l02);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.AbstractC1522h0
    public final void d(com.google.android.gms.internal.play_billing.C1542l0 c1542l0, java.lang.Thread thread) {
        f18591a.putObject(c1542l0, f18595e, thread);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1522h0
    final boolean e(com.google.android.gms.internal.play_billing.AbstractC1547m0 abstractC1547m0, com.google.android.gms.internal.play_billing.C1507e0 c1507e0, com.google.android.gms.internal.play_billing.C1507e0 c1507e02) {
        return com.google.android.gms.internal.play_billing.AbstractC1562p0.a(f18591a, abstractC1547m0, f18592b, c1507e0, c1507e02);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1522h0
    final boolean f(com.google.android.gms.internal.play_billing.AbstractC1547m0 abstractC1547m0, java.lang.Object obj, java.lang.Object obj2) {
        return com.google.android.gms.internal.play_billing.AbstractC1562p0.a(f18591a, abstractC1547m0, f18594d, obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1522h0
    final boolean g(com.google.android.gms.internal.play_billing.AbstractC1547m0 abstractC1547m0, com.google.android.gms.internal.play_billing.C1542l0 c1542l0, com.google.android.gms.internal.play_billing.C1542l0 c1542l02) {
        return com.google.android.gms.internal.play_billing.AbstractC1562p0.a(f18591a, abstractC1547m0, f18593c, c1542l0, c1542l02);
    }
}
