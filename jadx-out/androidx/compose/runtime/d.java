package androidx.compose.runtime;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class d extends C.k {

    /* renamed from: b, reason: collision with root package name */
    private androidx.compose.runtime.d.a f8377b;

    private static final class a extends C.l {

        /* renamed from: c, reason: collision with root package name */
        private long f8378c;

        public a(long j9) {
            this.f8378c = j9;
        }

        public final long e() {
            return this.f8378c;
        }
    }

    public d(long j9) {
        androidx.compose.runtime.d.a aVar = new androidx.compose.runtime.d.a(j9);
        if (C.d.f202d.b()) {
            androidx.compose.runtime.d.a aVar2 = new androidx.compose.runtime.d.a(j9);
            aVar2.d(1);
            aVar.c(aVar2);
        }
        this.f8377b = aVar;
    }

    @Override // C.j
    public C.l i() {
        return this.f8377b;
    }

    public long l() {
        return ((androidx.compose.runtime.d.a) C.h.h(this.f8377b, this)).e();
    }

    public java.lang.String toString() {
        return "MutableLongState(value=" + ((androidx.compose.runtime.d.a) C.h.c(this.f8377b)).e() + ")@" + hashCode();
    }
}
