package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* renamed from: com.google.android.gms.internal.measurement.d0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0933d0 {

    /* renamed from: a, reason: collision with root package name */
    final C1104x1 f14599a;

    /* renamed from: b, reason: collision with root package name */
    X1 f14600b;

    /* renamed from: c, reason: collision with root package name */
    final C0923c f14601c;

    /* renamed from: d, reason: collision with root package name */
    private final N7 f14602d;

    public C0933d0() {
        C1104x1 c1104x1 = new C1104x1();
        this.f14599a = c1104x1;
        this.f14600b = c1104x1.f14931b.a();
        this.f14601c = new C0923c();
        this.f14602d = new N7();
        c1104x1.f14933d.a("internal.registerCallback", new Callable() { // from class: com.google.android.gms.internal.measurement.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C0933d0.b(C0933d0.this);
            }
        });
        c1104x1.f14933d.a("internal.eventLogger", new Callable() { // from class: com.google.android.gms.internal.measurement.B
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new C0919b4(C0933d0.this.f14601c);
            }
        });
    }

    public static /* synthetic */ AbstractC0986j b(C0933d0 c0933d0) {
        return new J7(c0933d0.f14602d);
    }

    public final C0923c a() {
        return this.f14601c;
    }

    public final void c(C1090v3 c1090v3) {
        AbstractC0986j abstractC0986j;
        try {
            C1104x1 c1104x1 = this.f14599a;
            this.f14600b = c1104x1.f14931b.a();
            if (c1104x1.a(this.f14600b, (C1122z3[]) c1090v3.H().toArray(new C1122z3[0])) instanceof C0968h) {
                throw new IllegalStateException("Program loading failed");
            }
            for (C1074t3 c1074t3 : c1090v3.F().I()) {
                List H5 = c1074t3.H();
                String G5 = c1074t3.G();
                Iterator it = H5.iterator();
                while (it.hasNext()) {
                    InterfaceC1047q a5 = c1104x1.a(this.f14600b, (C1122z3) it.next());
                    if (!(a5 instanceof C1022n)) {
                        throw new IllegalArgumentException("Invalid rule definition");
                    }
                    X1 x12 = this.f14600b;
                    if (x12.h(G5)) {
                        InterfaceC1047q d5 = x12.d(G5);
                        if (!(d5 instanceof AbstractC0986j)) {
                            throw new IllegalStateException("Invalid function name: ".concat(String.valueOf(G5)));
                        }
                        abstractC0986j = (AbstractC0986j) d5;
                    } else {
                        abstractC0986j = null;
                    }
                    if (abstractC0986j == null) {
                        throw new IllegalStateException("Rule function is undefined: ".concat(String.valueOf(G5)));
                    }
                    abstractC0986j.a(this.f14600b, Collections.singletonList(a5));
                }
            }
        } catch (Throwable th) {
            throw new D0(th);
        }
    }

    public final void d(String str, Callable callable) {
        this.f14599a.f14933d.a(str, callable);
    }

    public final boolean e(C0914b c0914b) {
        try {
            C0923c c0923c = this.f14601c;
            c0923c.d(c0914b);
            this.f14599a.f14932c.g("runtime.counter", new C0977i(Double.valueOf(0.0d)));
            this.f14602d.b(this.f14600b.a(), c0923c);
            if (g()) {
                return true;
            }
            return f();
        } catch (Throwable th) {
            throw new D0(th);
        }
    }

    public final boolean f() {
        return !this.f14601c.c().isEmpty();
    }

    public final boolean g() {
        C0923c c0923c = this.f14601c;
        return !c0923c.b().equals(c0923c.a());
    }
}
