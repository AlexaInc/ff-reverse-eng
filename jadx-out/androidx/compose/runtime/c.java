package androidx.compose.runtime;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class c extends C.k {

    /* renamed from: b, reason: collision with root package name */
    private androidx.compose.runtime.c.a f8375b;

    private static final class a extends C.l {

        /* renamed from: c, reason: collision with root package name */
        private int f8376c;

        public a(int i9) {
            this.f8376c = i9;
        }

        public final int e() {
            return this.f8376c;
        }
    }

    public c(int i9) {
        androidx.compose.runtime.c.a aVar = new androidx.compose.runtime.c.a(i9);
        if (C.d.f202d.b()) {
            androidx.compose.runtime.c.a aVar2 = new androidx.compose.runtime.c.a(i9);
            aVar2.d(1);
            aVar.c(aVar2);
        }
        this.f8375b = aVar;
    }

    @Override // C.j
    public C.l i() {
        return this.f8375b;
    }

    public int l() {
        return ((androidx.compose.runtime.c.a) C.h.h(this.f8375b, this)).e();
    }

    public java.lang.String toString() {
        return "MutableIntState(value=" + ((androidx.compose.runtime.c.a) C.h.c(this.f8375b)).e() + ")@" + hashCode();
    }
}
