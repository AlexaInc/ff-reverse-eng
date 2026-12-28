package androidx.lifecycle;

/* renamed from: androidx.lifecycle.y, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C0866y extends androidx.lifecycle.A {

    /* renamed from: l, reason: collision with root package name */
    private u.C3309b f10351l = new u.C3309b();

    /* renamed from: androidx.lifecycle.y$a */
    private static class a implements androidx.lifecycle.B {

        /* renamed from: a, reason: collision with root package name */
        final androidx.lifecycle.AbstractC0865x f10352a;

        /* renamed from: b, reason: collision with root package name */
        final androidx.lifecycle.B f10353b;

        /* renamed from: c, reason: collision with root package name */
        int f10354c = -1;

        a(androidx.lifecycle.AbstractC0865x abstractC0865x, androidx.lifecycle.B b9) {
            this.f10352a = abstractC0865x;
            this.f10353b = b9;
        }

        void a() {
            this.f10352a.j(this);
        }

        void b() {
            this.f10352a.n(this);
        }

        @Override // androidx.lifecycle.B
        public void d(java.lang.Object obj) {
            if (this.f10354c != this.f10352a.g()) {
                this.f10354c = this.f10352a.g();
                this.f10353b.d(obj);
            }
        }
    }

    @Override // androidx.lifecycle.AbstractC0865x
    protected void k() {
        java.util.Iterator it = this.f10351l.iterator();
        while (it.hasNext()) {
            ((androidx.lifecycle.C0866y.a) ((java.util.Map.Entry) it.next()).getValue()).a();
        }
    }

    @Override // androidx.lifecycle.AbstractC0865x
    protected void l() {
        java.util.Iterator it = this.f10351l.iterator();
        while (it.hasNext()) {
            ((androidx.lifecycle.C0866y.a) ((java.util.Map.Entry) it.next()).getValue()).b();
        }
    }

    public void p(androidx.lifecycle.AbstractC0865x abstractC0865x, androidx.lifecycle.B b9) {
        if (abstractC0865x == null) {
            throw new java.lang.NullPointerException("source cannot be null");
        }
        androidx.lifecycle.C0866y.a aVar = new androidx.lifecycle.C0866y.a(abstractC0865x, b9);
        androidx.lifecycle.C0866y.a aVar2 = (androidx.lifecycle.C0866y.a) this.f10351l.h(abstractC0865x, aVar);
        if (aVar2 != null && aVar2.f10353b != b9) {
            throw new java.lang.IllegalArgumentException("This source was already added with the different observer");
        }
        if (aVar2 == null && h()) {
            aVar.a();
        }
    }
}
