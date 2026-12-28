package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class U5 {

    /* renamed from: a, reason: collision with root package name */
    final Unsafe f14513a;

    U5(Unsafe unsafe) {
        this.f14513a = unsafe;
    }

    public abstract double a(Object obj, long j5);

    public abstract float b(Object obj, long j5);

    public abstract void c(Object obj, long j5, boolean z5);

    public abstract void d(Object obj, long j5, byte b5);

    public abstract void e(Object obj, long j5, double d5);

    public abstract void f(Object obj, long j5, float f5);

    public abstract boolean g(Object obj, long j5);
}
