package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class B2 {

    /* renamed from: a, reason: collision with root package name */
    private final String f15724a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f15725b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f15726c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f15727d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ G2 f15728e;

    public B2(G2 g22, String str, boolean z5) {
        this.f15728e = g22;
        AbstractC2546k.f(str);
        this.f15724a = str;
        this.f15725b = z5;
    }

    public final void a(boolean z5) {
        SharedPreferences.Editor edit = this.f15728e.p().edit();
        edit.putBoolean(this.f15724a, z5);
        edit.apply();
        this.f15727d = z5;
    }

    public final boolean b() {
        if (!this.f15726c) {
            this.f15726c = true;
            G2 g22 = this.f15728e;
            this.f15727d = g22.p().getBoolean(this.f15724a, this.f15725b);
        }
        return this.f15727d;
    }
}
