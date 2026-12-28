package androidx.compose.runtime;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class b extends C.k {

    /* renamed from: b, reason: collision with root package name */
    private androidx.compose.runtime.b.a f8373b;

    private static final class a extends C.l {

        /* renamed from: c, reason: collision with root package name */
        private float f8374c;

        public a(float f9) {
            this.f8374c = f9;
        }

        public final float e() {
            return this.f8374c;
        }
    }

    public b(float f9) {
        androidx.compose.runtime.b.a aVar = new androidx.compose.runtime.b.a(f9);
        if (C.d.f202d.b()) {
            androidx.compose.runtime.b.a aVar2 = new androidx.compose.runtime.b.a(f9);
            aVar2.d(1);
            aVar.c(aVar2);
        }
        this.f8373b = aVar;
    }

    @Override // C.j
    public C.l i() {
        return this.f8373b;
    }

    public float l() {
        return ((androidx.compose.runtime.b.a) C.h.h(this.f8373b, this)).e();
    }

    public java.lang.String toString() {
        return "MutableFloatState(value=" + ((androidx.compose.runtime.b.a) C.h.c(this.f8373b)).e() + ")@" + hashCode();
    }
}
