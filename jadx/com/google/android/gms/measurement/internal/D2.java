package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class D2 {

    /* renamed from: a, reason: collision with root package name */
    private final String f15760a;

    /* renamed from: b, reason: collision with root package name */
    private final long f15761b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f15762c;

    /* renamed from: d, reason: collision with root package name */
    private long f15763d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ G2 f15764e;

    public D2(G2 g22, String str, long j5) {
        this.f15764e = g22;
        AbstractC2546k.f(str);
        this.f15760a = str;
        this.f15761b = j5;
    }

    public final long a() {
        if (!this.f15762c) {
            this.f15762c = true;
            G2 g22 = this.f15764e;
            this.f15763d = g22.p().getLong(this.f15760a, this.f15761b);
        }
        return this.f15763d;
    }

    public final void b(long j5) {
        SharedPreferences.Editor edit = this.f15764e.p().edit();
        edit.putLong(this.f15760a, j5);
        edit.apply();
        this.f15763d = j5;
    }
}
