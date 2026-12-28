package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class T5 extends U5 {
    T5(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.measurement.U5
    public final double a(Object obj, long j5) {
        return Double.longBitsToDouble(this.f14513a.getLong(obj, j5));
    }

    @Override // com.google.android.gms.internal.measurement.U5
    public final float b(Object obj, long j5) {
        return Float.intBitsToFloat(this.f14513a.getInt(obj, j5));
    }

    @Override // com.google.android.gms.internal.measurement.U5
    public final void c(Object obj, long j5, boolean z5) {
        if (V5.f14528h) {
            V5.d(obj, j5, r3 ? (byte) 1 : (byte) 0);
        } else {
            V5.e(obj, j5, r3 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.measurement.U5
    public final void d(Object obj, long j5, byte b5) {
        if (V5.f14528h) {
            V5.d(obj, j5, b5);
        } else {
            V5.e(obj, j5, b5);
        }
    }

    @Override // com.google.android.gms.internal.measurement.U5
    public final void e(Object obj, long j5, double d5) {
        this.f14513a.putLong(obj, j5, Double.doubleToLongBits(d5));
    }

    @Override // com.google.android.gms.internal.measurement.U5
    public final void f(Object obj, long j5, float f5) {
        this.f14513a.putInt(obj, j5, Float.floatToIntBits(f5));
    }

    @Override // com.google.android.gms.internal.measurement.U5
    public final boolean g(Object obj, long j5) {
        return V5.f14528h ? V5.y(obj, j5) : V5.z(obj, j5);
    }
}
