package com.google.android.gms.measurement;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.C1342n4;
import com.google.android.gms.measurement.internal.X2;
import java.util.List;
import java.util.Map;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class a extends c {

    /* renamed from: a, reason: collision with root package name */
    private final X2 f15699a;

    /* renamed from: b, reason: collision with root package name */
    private final C1342n4 f15700b;

    public a(X2 x22) {
        super(null);
        AbstractC2546k.l(x22);
        this.f15699a = x22;
        this.f15700b = x22.K();
    }

    @Override // com.google.android.gms.measurement.internal.zzlx
    public final int a(String str) {
        this.f15700b.j0(str);
        return 25;
    }

    @Override // com.google.android.gms.measurement.internal.zzlx
    public final List b(String str, String str2) {
        return this.f15700b.t0(str, str2);
    }

    @Override // com.google.android.gms.measurement.internal.zzlx
    public final Map c(String str, String str2, boolean z5) {
        return this.f15700b.u0(str, str2, z5);
    }

    @Override // com.google.android.gms.measurement.internal.zzlx
    public final String d() {
        return this.f15700b.p0();
    }

    @Override // com.google.android.gms.measurement.internal.zzlx
    public final void e(Bundle bundle) {
        this.f15700b.R(bundle);
    }

    @Override // com.google.android.gms.measurement.internal.zzlx
    public final void f(String str, String str2, Bundle bundle) {
        this.f15700b.C(str, str2, bundle);
    }

    @Override // com.google.android.gms.measurement.internal.zzlx
    public final String g() {
        return this.f15700b.q0();
    }

    @Override // com.google.android.gms.measurement.internal.zzlx
    public final String h() {
        return this.f15700b.r0();
    }

    @Override // com.google.android.gms.measurement.internal.zzlx
    public final void i(String str) {
        X2 x22 = this.f15699a;
        x22.A().l(str, x22.d().c());
    }

    @Override // com.google.android.gms.measurement.internal.zzlx
    public final void j(String str, String str2, Bundle bundle) {
        this.f15699a.K().x(str, str2, bundle);
    }

    @Override // com.google.android.gms.measurement.internal.zzlx
    public final void k(String str) {
        X2 x22 = this.f15699a;
        x22.A().m(str, x22.d().c());
    }

    @Override // com.google.android.gms.measurement.internal.zzlx
    public final String n() {
        return this.f15700b.p0();
    }

    @Override // com.google.android.gms.measurement.internal.zzlx
    public final long zzb() {
        return this.f15699a.Q().C0();
    }
}
