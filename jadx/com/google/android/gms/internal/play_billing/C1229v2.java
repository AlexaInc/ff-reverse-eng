package com.google.android.gms.internal.play_billing;

import sun.misc.Unsafe;

/* renamed from: com.google.android.gms.internal.play_billing.v2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1229v2 extends AbstractC1237x2 {
    C1229v2(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1237x2
    public final double a(Object obj, long j5) {
        return Double.longBitsToDouble(this.f15589a.getLong(obj, j5));
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1237x2
    public final float b(Object obj, long j5) {
        return Float.intBitsToFloat(this.f15589a.getInt(obj, j5));
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1237x2
    public final void c(Object obj, long j5, boolean z5) {
        if (AbstractC1241y2.f15602h) {
            AbstractC1241y2.d(obj, j5, r3 ? (byte) 1 : (byte) 0);
        } else {
            AbstractC1241y2.e(obj, j5, r3 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1237x2
    public final void d(Object obj, long j5, byte b5) {
        if (AbstractC1241y2.f15602h) {
            AbstractC1241y2.d(obj, j5, b5);
        } else {
            AbstractC1241y2.e(obj, j5, b5);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1237x2
    public final void e(Object obj, long j5, double d5) {
        this.f15589a.putLong(obj, j5, Double.doubleToLongBits(d5));
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1237x2
    public final void f(Object obj, long j5, float f5) {
        this.f15589a.putInt(obj, j5, Float.floatToIntBits(f5));
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1237x2
    public final boolean g(Object obj, long j5) {
        return AbstractC1241y2.f15602h ? AbstractC1241y2.y(obj, j5) : AbstractC1241y2.z(obj, j5);
    }
}
