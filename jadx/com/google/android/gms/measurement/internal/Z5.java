package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class Z5 {

    /* renamed from: a, reason: collision with root package name */
    private final long f16101a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.internal.measurement.U2 f16102b;

    /* renamed from: c, reason: collision with root package name */
    private final String f16103c;

    /* renamed from: d, reason: collision with root package name */
    private final Map f16104d;

    /* renamed from: e, reason: collision with root package name */
    private final r4.a0 f16105e;

    /* renamed from: f, reason: collision with root package name */
    private final long f16106f;

    /* renamed from: g, reason: collision with root package name */
    private final long f16107g;

    /* renamed from: h, reason: collision with root package name */
    private final int f16108h;

    /* synthetic */ Z5(long j5, com.google.android.gms.internal.measurement.U2 u22, String str, Map map, r4.a0 a0Var, long j6, long j7, long j8, int i5, r4.n0 n0Var) {
        this.f16101a = j5;
        this.f16102b = u22;
        this.f16103c = str;
        this.f16104d = map;
        this.f16105e = a0Var;
        this.f16106f = j7;
        this.f16107g = j8;
        this.f16108h = i5;
    }

    public final int a() {
        return this.f16108h;
    }

    public final long b() {
        return this.f16107g;
    }

    public final long c() {
        return this.f16101a;
    }

    public final r4.a0 d() {
        return this.f16105e;
    }

    public final zzpa e() {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : this.f16104d.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        long j5 = this.f16101a;
        com.google.android.gms.internal.measurement.U2 u22 = this.f16102b;
        String str = this.f16103c;
        r4.a0 a0Var = this.f16105e;
        return new zzpa(j5, u22.g(), str, bundle, a0Var.a(), this.f16106f, "");
    }

    public final J5 f() {
        return new J5(this.f16103c, this.f16104d, this.f16105e, null);
    }

    public final com.google.android.gms.internal.measurement.U2 g() {
        return this.f16102b;
    }

    public final String h() {
        return this.f16103c;
    }
}
