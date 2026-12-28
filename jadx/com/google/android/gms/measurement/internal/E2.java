package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.util.Pair;
import r4.AbstractC2342q;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class E2 {

    /* renamed from: a, reason: collision with root package name */
    final String f15774a;

    /* renamed from: b, reason: collision with root package name */
    private final String f15775b;

    /* renamed from: c, reason: collision with root package name */
    private final String f15776c;

    /* renamed from: d, reason: collision with root package name */
    private final long f15777d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ G2 f15778e;

    /* synthetic */ E2(G2 g22, String str, long j5, AbstractC2342q abstractC2342q) {
        this.f15778e = g22;
        AbstractC2546k.f("health_monitor");
        AbstractC2546k.a(j5 > 0);
        this.f15774a = "health_monitor:start";
        this.f15775b = "health_monitor:count";
        this.f15776c = "health_monitor:value";
        this.f15777d = j5;
    }

    private final long c() {
        return this.f15778e.p().getLong(this.f15774a, 0L);
    }

    private final void d() {
        G2 g22 = this.f15778e;
        g22.h();
        long a5 = g22.f16617a.d().a();
        SharedPreferences.Editor edit = g22.p().edit();
        edit.remove(this.f15775b);
        edit.remove(this.f15776c);
        edit.putLong(this.f15774a, a5);
        edit.apply();
    }

    public final Pair a() {
        long abs;
        G2 g22 = this.f15778e;
        g22.h();
        g22.h();
        long c5 = c();
        if (c5 == 0) {
            d();
            abs = 0;
        } else {
            abs = Math.abs(c5 - g22.f16617a.d().a());
        }
        long j5 = this.f15777d;
        if (abs < j5) {
            return null;
        }
        if (abs > j5 + j5) {
            d();
            return null;
        }
        String string = g22.p().getString(this.f15776c, null);
        long j6 = g22.p().getLong(this.f15775b, 0L);
        d();
        return (string == null || j6 <= 0) ? G2.f15792B : new Pair(string, Long.valueOf(j6));
    }

    public final void b(String str, long j5) {
        G2 g22 = this.f15778e;
        g22.h();
        if (c() == 0) {
            d();
        }
        if (str == null) {
            str = "";
        }
        SharedPreferences p5 = g22.p();
        String str2 = this.f15775b;
        long j6 = p5.getLong(str2, 0L);
        if (j6 <= 0) {
            SharedPreferences.Editor edit = g22.p().edit();
            edit.putString(this.f15776c, str);
            edit.putLong(str2, 1L);
            edit.apply();
            return;
        }
        long nextLong = g22.f16617a.Q().x().nextLong() & Long.MAX_VALUE;
        long j7 = j6 + 1;
        long j8 = Long.MAX_VALUE / j7;
        SharedPreferences.Editor edit2 = g22.p().edit();
        if (nextLong < j8) {
            edit2.putString(this.f15776c, str);
        }
        edit2.putLong(str2, j7);
        edit2.apply();
    }
}
