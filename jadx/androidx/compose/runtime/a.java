package androidx.compose.runtime;

import C.h;
import C.k;
import C.l;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class a extends k {

    /* renamed from: b, reason: collision with root package name */
    private C0086a f5428b;

    /* renamed from: androidx.compose.runtime.a$a, reason: collision with other inner class name */
    private static final class C0086a extends l {

        /* renamed from: c, reason: collision with root package name */
        private double f5429c;

        public C0086a(double d5) {
            this.f5429c = d5;
        }

        public final double e() {
            return this.f5429c;
        }
    }

    public a(double d5) {
        C0086a c0086a = new C0086a(d5);
        if (C.d.f127d.b()) {
            C0086a c0086a2 = new C0086a(d5);
            c0086a2.d(1);
            c0086a.c(c0086a2);
        }
        this.f5428b = c0086a;
    }

    @Override // C.j
    public l i() {
        return this.f5428b;
    }

    public double l() {
        return ((C0086a) h.h(this.f5428b, this)).e();
    }

    public String toString() {
        return "MutableDoubleState(value=" + ((C0086a) h.c(this.f5428b)).e() + ")@" + hashCode();
    }
}
