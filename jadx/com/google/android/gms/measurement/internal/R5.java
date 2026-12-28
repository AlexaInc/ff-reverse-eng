package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class R5 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f15923a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f15924b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ Bundle f15925c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ S5 f15926d;

    R5(S5 s5, String str, String str2, Bundle bundle) {
        this.f15923a = str;
        this.f15924b = str2;
        this.f15925c = bundle;
        this.f15926d = s5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        W5 w5 = this.f15926d.f15938a;
        f6 g5 = w5.g();
        long a5 = w5.d().a();
        String str = this.f15923a;
        w5.y((zzbh) AbstractC2546k.l(g5.q(str, this.f15924b, this.f15925c, "auto", a5, false, true)), str);
    }
}
