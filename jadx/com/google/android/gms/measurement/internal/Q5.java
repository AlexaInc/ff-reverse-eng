package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class Q5 implements Callable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ zzr f15909a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ W5 f15910b;

    Q5(W5 w5, zzr zzrVar) {
        this.f15909a = zzrVar;
        this.f15910b = w5;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        zzr zzrVar = this.f15909a;
        String str = (String) AbstractC2546k.l(zzrVar.f16749a);
        W5 w5 = this.f15910b;
        C1417y3 N02 = w5.N0(str);
        r4.I i5 = r4.I.ANALYTICS_STORAGE;
        if (N02.r(i5) && C1417y3.k(zzrVar.f16744X0, 100).r(i5)) {
            return w5.B0(zzrVar).d();
        }
        w5.b().v().a("Analytics storage consent denied. Returning null app instance id");
        return null;
    }
}
