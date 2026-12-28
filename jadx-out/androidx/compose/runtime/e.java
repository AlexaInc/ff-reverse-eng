package androidx.compose.runtime;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class e extends C.k {

    /* renamed from: b, reason: collision with root package name */
    private final A.i f8379b;

    /* renamed from: c, reason: collision with root package name */
    private androidx.compose.runtime.e.a f8380c;

    private static final class a extends C.l {

        /* renamed from: c, reason: collision with root package name */
        private java.lang.Object f8381c;

        public a(java.lang.Object obj) {
            this.f8381c = obj;
        }

        public final java.lang.Object e() {
            return this.f8381c;
        }
    }

    public e(java.lang.Object obj, A.i iVar) {
        this.f8379b = iVar;
        androidx.compose.runtime.e.a aVar = new androidx.compose.runtime.e.a(obj);
        if (C.d.f202d.b()) {
            androidx.compose.runtime.e.a aVar2 = new androidx.compose.runtime.e.a(obj);
            aVar2.d(1);
            aVar.c(aVar2);
        }
        this.f8380c = aVar;
    }

    @Override // C.j
    public C.l i() {
        return this.f8380c;
    }

    public A.i l() {
        return this.f8379b;
    }

    public java.lang.Object m() {
        return ((androidx.compose.runtime.e.a) C.h.h(this.f8380c, this)).e();
    }

    public java.lang.String toString() {
        return "MutableState(value=" + ((androidx.compose.runtime.e.a) C.h.c(this.f8380c)).e() + ")@" + hashCode();
    }
}
