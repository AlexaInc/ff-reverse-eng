package androidx.compose.runtime;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class a extends C.k {

    /* renamed from: b, reason: collision with root package name */
    private androidx.compose.runtime.a.C0150a f8371b;

    /* renamed from: androidx.compose.runtime.a$a, reason: collision with other inner class name */
    private static final class C0150a extends C.l {

        /* renamed from: c, reason: collision with root package name */
        private double f8372c;

        public C0150a(double d9) {
            this.f8372c = d9;
        }

        public final double e() {
            return this.f8372c;
        }
    }

    public a(double d9) {
        androidx.compose.runtime.a.C0150a c0150a = new androidx.compose.runtime.a.C0150a(d9);
        if (C.d.f202d.b()) {
            androidx.compose.runtime.a.C0150a c0150a2 = new androidx.compose.runtime.a.C0150a(d9);
            c0150a2.d(1);
            c0150a.c(c0150a2);
        }
        this.f8371b = c0150a;
    }

    @Override // C.j
    public C.l i() {
        return this.f8371b;
    }

    public double l() {
        return ((androidx.compose.runtime.a.C0150a) C.h.h(this.f8371b, this)).e();
    }

    public java.lang.String toString() {
        return "MutableDoubleState(value=" + ((androidx.compose.runtime.a.C0150a) C.h.c(this.f8371b)).e() + ")@" + hashCode();
    }
}
