package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.w2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1593w2 extends com.google.android.gms.internal.play_billing.AbstractC1597x2 {
    C1593w2(sun.misc.Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1597x2
    public final double a(java.lang.Object obj, long j9) {
        return java.lang.Double.longBitsToDouble(this.f18672a.getLong(obj, j9));
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1597x2
    public final float b(java.lang.Object obj, long j9) {
        return java.lang.Float.intBitsToFloat(this.f18672a.getInt(obj, j9));
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1597x2
    public final void c(java.lang.Object obj, long j9, boolean z9) {
        if (com.google.android.gms.internal.play_billing.AbstractC1601y2.f18685h) {
            com.google.android.gms.internal.play_billing.AbstractC1601y2.d(obj, j9, r3 ? (byte) 1 : (byte) 0);
        } else {
            com.google.android.gms.internal.play_billing.AbstractC1601y2.e(obj, j9, r3 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1597x2
    public final void d(java.lang.Object obj, long j9, byte b9) {
        if (com.google.android.gms.internal.play_billing.AbstractC1601y2.f18685h) {
            com.google.android.gms.internal.play_billing.AbstractC1601y2.d(obj, j9, b9);
        } else {
            com.google.android.gms.internal.play_billing.AbstractC1601y2.e(obj, j9, b9);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1597x2
    public final void e(java.lang.Object obj, long j9, double d9) {
        this.f18672a.putLong(obj, j9, java.lang.Double.doubleToLongBits(d9));
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1597x2
    public final void f(java.lang.Object obj, long j9, float f9) {
        this.f18672a.putInt(obj, j9, java.lang.Float.floatToIntBits(f9));
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1597x2
    public final boolean g(java.lang.Object obj, long j9) {
        return com.google.android.gms.internal.play_billing.AbstractC1601y2.f18685h ? com.google.android.gms.internal.play_billing.AbstractC1601y2.y(obj, j9) : com.google.android.gms.internal.play_billing.AbstractC1601y2.z(obj, j9);
    }
}
