package androidx.transition;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    private static androidx.transition.AbstractC0880k f11416a = new androidx.transition.C0870a();

    /* renamed from: b, reason: collision with root package name */
    private static java.lang.ThreadLocal f11417b = new java.lang.ThreadLocal();

    /* renamed from: c, reason: collision with root package name */
    static java.util.ArrayList f11418c = new java.util.ArrayList();

    private static class a implements android.view.View.OnAttachStateChangeListener, android.view.ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a, reason: collision with root package name */
        androidx.transition.AbstractC0880k f11419a;

        /* renamed from: b, reason: collision with root package name */
        android.view.ViewGroup f11420b;

        /* renamed from: androidx.transition.t$a$a, reason: collision with other inner class name */
        class C0195a extends androidx.transition.s {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ y.C3465a f11421a;

            C0195a(y.C3465a c3465a) {
                this.f11421a = c3465a;
            }

            @Override // androidx.transition.AbstractC0880k.f
            public void d(androidx.transition.AbstractC0880k abstractC0880k) {
                ((java.util.ArrayList) this.f11421a.get(androidx.transition.t.a.this.f11420b)).remove(abstractC0880k);
                abstractC0880k.b0(this);
            }
        }

        a(androidx.transition.AbstractC0880k abstractC0880k, android.view.ViewGroup viewGroup) {
            this.f11419a = abstractC0880k;
            this.f11420b = viewGroup;
        }

        private void a() {
            this.f11420b.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f11420b.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            a();
            if (!androidx.transition.t.f11418c.remove(this.f11420b)) {
                return true;
            }
            y.C3465a b9 = androidx.transition.t.b();
            java.util.ArrayList arrayList = (java.util.ArrayList) b9.get(this.f11420b);
            java.util.ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new java.util.ArrayList();
                b9.put(this.f11420b, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new java.util.ArrayList(arrayList);
            }
            arrayList.add(this.f11419a);
            this.f11419a.a(new androidx.transition.t.a.C0195a(b9));
            int i9 = 0;
            this.f11419a.p(this.f11420b, false);
            if (arrayList2 != null) {
                int size = arrayList2.size();
                while (i9 < size) {
                    java.lang.Object obj = arrayList2.get(i9);
                    i9++;
                    ((androidx.transition.AbstractC0880k) obj).d0(this.f11420b);
                }
            }
            this.f11419a.a0(this.f11420b);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(android.view.View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(android.view.View view) {
            a();
            androidx.transition.t.f11418c.remove(this.f11420b);
            java.util.ArrayList arrayList = (java.util.ArrayList) androidx.transition.t.b().get(this.f11420b);
            if (arrayList != null && arrayList.size() > 0) {
                int size = arrayList.size();
                int i9 = 0;
                while (i9 < size) {
                    java.lang.Object obj = arrayList.get(i9);
                    i9++;
                    ((androidx.transition.AbstractC0880k) obj).d0(this.f11420b);
                }
            }
            this.f11419a.q(true);
        }
    }

    public static void a(android.view.ViewGroup viewGroup, androidx.transition.AbstractC0880k abstractC0880k) {
        if (f11418c.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        f11418c.add(viewGroup);
        if (abstractC0880k == null) {
            abstractC0880k = f11416a;
        }
        androidx.transition.AbstractC0880k clone = abstractC0880k.clone();
        d(viewGroup, clone);
        androidx.transition.AbstractC0879j.b(viewGroup, null);
        c(viewGroup, clone);
    }

    static y.C3465a b() {
        y.C3465a c3465a;
        java.lang.ref.WeakReference weakReference = (java.lang.ref.WeakReference) f11417b.get();
        if (weakReference != null && (c3465a = (y.C3465a) weakReference.get()) != null) {
            return c3465a;
        }
        y.C3465a c3465a2 = new y.C3465a();
        f11417b.set(new java.lang.ref.WeakReference(c3465a2));
        return c3465a2;
    }

    private static void c(android.view.ViewGroup viewGroup, androidx.transition.AbstractC0880k abstractC0880k) {
        if (abstractC0880k == null || viewGroup == null) {
            return;
        }
        androidx.transition.t.a aVar = new androidx.transition.t.a(abstractC0880k, viewGroup);
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    private static void d(android.view.ViewGroup viewGroup, androidx.transition.AbstractC0880k abstractC0880k) {
        java.util.ArrayList arrayList = (java.util.ArrayList) b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            int size = arrayList.size();
            int i9 = 0;
            while (i9 < size) {
                java.lang.Object obj = arrayList.get(i9);
                i9++;
                ((androidx.transition.AbstractC0880k) obj).Z(viewGroup);
            }
        }
        if (abstractC0880k != null) {
            abstractC0880k.p(viewGroup, true);
        }
        androidx.transition.AbstractC0879j.a(viewGroup);
    }
}
