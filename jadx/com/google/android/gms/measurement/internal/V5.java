package com.google.android.gms.measurement.internal;

import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class V5 {

    /* renamed from: a, reason: collision with root package name */
    private final W5 f15981a;

    /* renamed from: b, reason: collision with root package name */
    private int f15982b = 1;

    /* renamed from: c, reason: collision with root package name */
    private long f15983c = d();

    public V5(W5 w5) {
        this.f15981a = w5;
    }

    private final long d() {
        W5 w5 = this.f15981a;
        AbstractC2546k.l(w5);
        long longValue = ((Long) AbstractC1298h2.f16314v.a(null)).longValue();
        long longValue2 = ((Long) AbstractC1298h2.f16316w.a(null)).longValue();
        for (int i5 = 1; i5 < this.f15982b; i5++) {
            longValue += longValue;
            if (longValue >= longValue2) {
                break;
            }
        }
        return w5.d().a() + Math.min(longValue, longValue2);
    }

    public final void b() {
        this.f15982b++;
        this.f15983c = d();
    }

    public final boolean c() {
        return this.f15981a.d().a() >= this.f15983c;
    }
}
