package androidx.lifecycle;

/* renamed from: androidx.lifecycle.t, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C0861t extends androidx.lifecycle.AbstractC0853k {

    /* renamed from: k, reason: collision with root package name */
    public static final androidx.lifecycle.C0861t.a f10316k = new androidx.lifecycle.C0861t.a(null);

    /* renamed from: b, reason: collision with root package name */
    private final boolean f10317b;

    /* renamed from: c, reason: collision with root package name */
    private u.C3308a f10318c;

    /* renamed from: d, reason: collision with root package name */
    private androidx.lifecycle.AbstractC0853k.b f10319d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.ref.WeakReference f10320e;

    /* renamed from: f, reason: collision with root package name */
    private int f10321f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f10322g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f10323h;

    /* renamed from: i, reason: collision with root package name */
    private java.util.ArrayList f10324i;

    /* renamed from: j, reason: collision with root package name */
    private final R7.r f10325j;

    /* renamed from: androidx.lifecycle.t$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final androidx.lifecycle.AbstractC0853k.b a(androidx.lifecycle.AbstractC0853k.b state1, androidx.lifecycle.AbstractC0853k.b bVar) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(state1, "state1");
            return (bVar == null || bVar.compareTo(state1) >= 0) ? state1 : bVar;
        }

        private a() {
        }
    }

    /* renamed from: androidx.lifecycle.t$b */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private androidx.lifecycle.AbstractC0853k.b f10326a;

        /* renamed from: b, reason: collision with root package name */
        private androidx.lifecycle.InterfaceC0857o f10327b;

        public b(androidx.lifecycle.InterfaceC0859q interfaceC0859q, androidx.lifecycle.AbstractC0853k.b initialState) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(initialState, "initialState");
            kotlin.jvm.internal.Intrinsics.c(interfaceC0859q);
            this.f10327b = androidx.lifecycle.C0864w.f(interfaceC0859q);
            this.f10326a = initialState;
        }

        public final void a(androidx.lifecycle.r rVar, androidx.lifecycle.AbstractC0853k.a event) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(event, "event");
            androidx.lifecycle.AbstractC0853k.b b9 = event.b();
            this.f10326a = androidx.lifecycle.C0861t.f10316k.a(this.f10326a, b9);
            androidx.lifecycle.InterfaceC0857o interfaceC0857o = this.f10327b;
            kotlin.jvm.internal.Intrinsics.c(rVar);
            interfaceC0857o.d(rVar, event);
            this.f10326a = b9;
        }

        public final androidx.lifecycle.AbstractC0853k.b b() {
            return this.f10326a;
        }
    }

    private C0861t(androidx.lifecycle.r rVar, boolean z9) {
        this.f10317b = z9;
        this.f10318c = new u.C3308a();
        androidx.lifecycle.AbstractC0853k.b bVar = androidx.lifecycle.AbstractC0853k.b.INITIALIZED;
        this.f10319d = bVar;
        this.f10324i = new java.util.ArrayList();
        this.f10320e = new java.lang.ref.WeakReference(rVar);
        this.f10325j = R7.x.a(bVar);
    }

    private final void e(androidx.lifecycle.r rVar) {
        java.util.Iterator b9 = this.f10318c.b();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(b9, "observerMap.descendingIterator()");
        while (b9.hasNext() && !this.f10323h) {
            java.util.Map.Entry entry = (java.util.Map.Entry) b9.next();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(entry, "next()");
            androidx.lifecycle.InterfaceC0859q interfaceC0859q = (androidx.lifecycle.InterfaceC0859q) entry.getKey();
            androidx.lifecycle.C0861t.b bVar = (androidx.lifecycle.C0861t.b) entry.getValue();
            while (bVar.b().compareTo(this.f10319d) > 0 && !this.f10323h && this.f10318c.contains(interfaceC0859q)) {
                androidx.lifecycle.AbstractC0853k.a a9 = androidx.lifecycle.AbstractC0853k.a.Companion.a(bVar.b());
                if (a9 == null) {
                    throw new java.lang.IllegalStateException("no event down from " + bVar.b());
                }
                m(a9.b());
                bVar.a(rVar, a9);
                l();
            }
        }
    }

    private final androidx.lifecycle.AbstractC0853k.b f(androidx.lifecycle.InterfaceC0859q interfaceC0859q) {
        androidx.lifecycle.C0861t.b bVar;
        java.util.Map.Entry k9 = this.f10318c.k(interfaceC0859q);
        androidx.lifecycle.AbstractC0853k.b bVar2 = null;
        androidx.lifecycle.AbstractC0853k.b b9 = (k9 == null || (bVar = (androidx.lifecycle.C0861t.b) k9.getValue()) == null) ? null : bVar.b();
        if (!this.f10324i.isEmpty()) {
            bVar2 = (androidx.lifecycle.AbstractC0853k.b) this.f10324i.get(r0.size() - 1);
        }
        androidx.lifecycle.C0861t.a aVar = f10316k;
        return aVar.a(aVar.a(this.f10319d, b9), bVar2);
    }

    private final void g(java.lang.String str) {
        if (!this.f10317b || androidx.lifecycle.AbstractC0862u.a()) {
            return;
        }
        throw new java.lang.IllegalStateException(("Method " + str + " must be called on the main thread").toString());
    }

    private final void h(androidx.lifecycle.r rVar) {
        u.C3309b.d e9 = this.f10318c.e();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(e9, "observerMap.iteratorWithAdditions()");
        while (e9.hasNext() && !this.f10323h) {
            java.util.Map.Entry entry = (java.util.Map.Entry) e9.next();
            androidx.lifecycle.InterfaceC0859q interfaceC0859q = (androidx.lifecycle.InterfaceC0859q) entry.getKey();
            androidx.lifecycle.C0861t.b bVar = (androidx.lifecycle.C0861t.b) entry.getValue();
            while (bVar.b().compareTo(this.f10319d) < 0 && !this.f10323h && this.f10318c.contains(interfaceC0859q)) {
                m(bVar.b());
                androidx.lifecycle.AbstractC0853k.a b9 = androidx.lifecycle.AbstractC0853k.a.Companion.b(bVar.b());
                if (b9 == null) {
                    throw new java.lang.IllegalStateException("no event up from " + bVar.b());
                }
                bVar.a(rVar, b9);
                l();
            }
        }
    }

    private final boolean j() {
        if (this.f10318c.size() == 0) {
            return true;
        }
        java.util.Map.Entry c9 = this.f10318c.c();
        kotlin.jvm.internal.Intrinsics.c(c9);
        androidx.lifecycle.AbstractC0853k.b b9 = ((androidx.lifecycle.C0861t.b) c9.getValue()).b();
        java.util.Map.Entry f9 = this.f10318c.f();
        kotlin.jvm.internal.Intrinsics.c(f9);
        androidx.lifecycle.AbstractC0853k.b b10 = ((androidx.lifecycle.C0861t.b) f9.getValue()).b();
        return b9 == b10 && this.f10319d == b10;
    }

    private final void k(androidx.lifecycle.AbstractC0853k.b bVar) {
        androidx.lifecycle.AbstractC0853k.b bVar2 = this.f10319d;
        if (bVar2 == bVar) {
            return;
        }
        if (bVar2 == androidx.lifecycle.AbstractC0853k.b.INITIALIZED && bVar == androidx.lifecycle.AbstractC0853k.b.DESTROYED) {
            throw new java.lang.IllegalStateException(("State must be at least CREATED to move to " + bVar + ", but was " + this.f10319d + " in component " + this.f10320e.get()).toString());
        }
        this.f10319d = bVar;
        if (this.f10322g || this.f10321f != 0) {
            this.f10323h = true;
            return;
        }
        this.f10322g = true;
        o();
        this.f10322g = false;
        if (this.f10319d == androidx.lifecycle.AbstractC0853k.b.DESTROYED) {
            this.f10318c = new u.C3308a();
        }
    }

    private final void l() {
        this.f10324i.remove(r0.size() - 1);
    }

    private final void m(androidx.lifecycle.AbstractC0853k.b bVar) {
        this.f10324i.add(bVar);
    }

    private final void o() {
        androidx.lifecycle.r rVar = (androidx.lifecycle.r) this.f10320e.get();
        if (rVar == null) {
            throw new java.lang.IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (!j()) {
            this.f10323h = false;
            androidx.lifecycle.AbstractC0853k.b bVar = this.f10319d;
            java.util.Map.Entry c9 = this.f10318c.c();
            kotlin.jvm.internal.Intrinsics.c(c9);
            if (bVar.compareTo(((androidx.lifecycle.C0861t.b) c9.getValue()).b()) < 0) {
                e(rVar);
            }
            java.util.Map.Entry f9 = this.f10318c.f();
            if (!this.f10323h && f9 != null && this.f10319d.compareTo(((androidx.lifecycle.C0861t.b) f9.getValue()).b()) > 0) {
                h(rVar);
            }
        }
        this.f10323h = false;
        this.f10325j.setValue(b());
    }

    @Override // androidx.lifecycle.AbstractC0853k
    public void a(androidx.lifecycle.InterfaceC0859q observer) {
        androidx.lifecycle.r rVar;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(observer, "observer");
        g("addObserver");
        androidx.lifecycle.AbstractC0853k.b bVar = this.f10319d;
        androidx.lifecycle.AbstractC0853k.b bVar2 = androidx.lifecycle.AbstractC0853k.b.DESTROYED;
        if (bVar != bVar2) {
            bVar2 = androidx.lifecycle.AbstractC0853k.b.INITIALIZED;
        }
        androidx.lifecycle.C0861t.b bVar3 = new androidx.lifecycle.C0861t.b(observer, bVar2);
        if (((androidx.lifecycle.C0861t.b) this.f10318c.h(observer, bVar3)) == null && (rVar = (androidx.lifecycle.r) this.f10320e.get()) != null) {
            boolean z9 = this.f10321f != 0 || this.f10322g;
            androidx.lifecycle.AbstractC0853k.b f9 = f(observer);
            this.f10321f++;
            while (bVar3.b().compareTo(f9) < 0 && this.f10318c.contains(observer)) {
                m(bVar3.b());
                androidx.lifecycle.AbstractC0853k.a b9 = androidx.lifecycle.AbstractC0853k.a.Companion.b(bVar3.b());
                if (b9 == null) {
                    throw new java.lang.IllegalStateException("no event up from " + bVar3.b());
                }
                bVar3.a(rVar, b9);
                l();
                f9 = f(observer);
            }
            if (!z9) {
                o();
            }
            this.f10321f--;
        }
    }

    @Override // androidx.lifecycle.AbstractC0853k
    public androidx.lifecycle.AbstractC0853k.b b() {
        return this.f10319d;
    }

    @Override // androidx.lifecycle.AbstractC0853k
    public void d(androidx.lifecycle.InterfaceC0859q observer) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(observer, "observer");
        g("removeObserver");
        this.f10318c.j(observer);
    }

    public void i(androidx.lifecycle.AbstractC0853k.a event) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(event, "event");
        g("handleLifecycleEvent");
        k(event.b());
    }

    public void n(androidx.lifecycle.AbstractC0853k.b state) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(state, "state");
        g("setCurrentState");
        k(state);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0861t(androidx.lifecycle.r provider) {
        this(provider, true);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(provider, "provider");
    }
}
