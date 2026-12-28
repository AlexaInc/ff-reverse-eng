package androidx.lifecycle;

import java.util.Iterator;
import java.util.Map;
import u.C2403b;

/* renamed from: androidx.lifecycle.y, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0528y extends A {

    /* renamed from: l, reason: collision with root package name */
    private C2403b f7385l = new C2403b();

    /* renamed from: androidx.lifecycle.y$a */
    private static class a implements B {

        /* renamed from: a, reason: collision with root package name */
        final AbstractC0527x f7386a;

        /* renamed from: b, reason: collision with root package name */
        final B f7387b;

        /* renamed from: c, reason: collision with root package name */
        int f7388c = -1;

        a(AbstractC0527x abstractC0527x, B b5) {
            this.f7386a = abstractC0527x;
            this.f7387b = b5;
        }

        void a() {
            this.f7386a.j(this);
        }

        void b() {
            this.f7386a.n(this);
        }

        @Override // androidx.lifecycle.B
        public void d(Object obj) {
            if (this.f7388c != this.f7386a.g()) {
                this.f7388c = this.f7386a.g();
                this.f7387b.d(obj);
            }
        }
    }

    @Override // androidx.lifecycle.AbstractC0527x
    protected void k() {
        Iterator it = this.f7385l.iterator();
        while (it.hasNext()) {
            ((a) ((Map.Entry) it.next()).getValue()).a();
        }
    }

    @Override // androidx.lifecycle.AbstractC0527x
    protected void l() {
        Iterator it = this.f7385l.iterator();
        while (it.hasNext()) {
            ((a) ((Map.Entry) it.next()).getValue()).b();
        }
    }

    public void p(AbstractC0527x abstractC0527x, B b5) {
        if (abstractC0527x == null) {
            throw new NullPointerException("source cannot be null");
        }
        a aVar = new a(abstractC0527x, b5);
        a aVar2 = (a) this.f7385l.h(abstractC0527x, aVar);
        if (aVar2 != null && aVar2.f7387b != b5) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        }
        if (aVar2 == null && h()) {
            aVar.a();
        }
    }
}
