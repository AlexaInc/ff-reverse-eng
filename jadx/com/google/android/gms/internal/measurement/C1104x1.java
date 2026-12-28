package com.google.android.gms.internal.measurement;

import java.util.concurrent.Callable;

/* renamed from: com.google.android.gms.internal.measurement.x1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1104x1 {

    /* renamed from: a, reason: collision with root package name */
    final C1110y f14930a;

    /* renamed from: b, reason: collision with root package name */
    final X1 f14931b;

    /* renamed from: c, reason: collision with root package name */
    final X1 f14932c;

    /* renamed from: d, reason: collision with root package name */
    final A3 f14933d;

    public C1104x1() {
        C1110y c1110y = new C1110y();
        this.f14930a = c1110y;
        X1 x12 = new X1(null, c1110y);
        this.f14932c = x12;
        this.f14931b = x12.a();
        A3 a32 = new A3();
        this.f14933d = a32;
        x12.g("require", new K7(a32));
        a32.a("internal.platform", new Callable() { // from class: com.google.android.gms.internal.measurement.c1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new M7();
            }
        });
        x12.g("runtime.counter", new C0977i(Double.valueOf(0.0d)));
    }

    public final InterfaceC1047q a(X1 x12, C1122z3... c1122z3Arr) {
        InterfaceC1047q interfaceC1047q = InterfaceC1047q.f14852r;
        for (C1122z3 c1122z3 : c1122z3Arr) {
            interfaceC1047q = Z2.a(c1122z3);
            AbstractC1113y2.c(this.f14932c);
            if ((interfaceC1047q instanceof r) || (interfaceC1047q instanceof C1039p)) {
                interfaceC1047q = this.f14930a.a(x12, interfaceC1047q);
            }
        }
        return interfaceC1047q;
    }
}
