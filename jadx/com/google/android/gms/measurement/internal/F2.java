package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class F2 {

    /* renamed from: a, reason: collision with root package name */
    private final String f15784a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f15785b;

    /* renamed from: c, reason: collision with root package name */
    private String f15786c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ G2 f15787d;

    public F2(G2 g22, String str, String str2) {
        this.f15787d = g22;
        AbstractC2546k.f(str);
        this.f15784a = str;
    }

    public final String a() {
        if (!this.f15785b) {
            this.f15785b = true;
            G2 g22 = this.f15787d;
            this.f15786c = g22.p().getString(this.f15784a, null);
        }
        return this.f15786c;
    }

    public final void b(String str) {
        SharedPreferences.Editor edit = this.f15787d.p().edit();
        edit.putString(this.f15784a, str);
        edit.apply();
        this.f15786c = str;
    }
}
