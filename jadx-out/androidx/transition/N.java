package androidx.transition;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class N extends androidx.transition.AbstractC0880k {

    /* renamed from: q1, reason: collision with root package name */
    private static final java.lang.String[] f11286q1 = {"android:visibility:visibility", "android:visibility:parent"};

    /* renamed from: p1, reason: collision with root package name */
    private int f11287p1 = 3;

    private static class a extends android.animation.AnimatorListenerAdapter implements androidx.transition.AbstractC0880k.f {

        /* renamed from: a, reason: collision with root package name */
        private final android.view.View f11288a;

        /* renamed from: b, reason: collision with root package name */
        private final int f11289b;

        /* renamed from: c, reason: collision with root package name */
        private final android.view.ViewGroup f11290c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f11291d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f11292e;

        /* renamed from: f, reason: collision with root package name */
        boolean f11293f = false;

        a(android.view.View view, int i9, boolean z9) {
            this.f11288a = view;
            this.f11289b = i9;
            this.f11290c = (android.view.ViewGroup) view.getParent();
            this.f11291d = z9;
            i(true);
        }

        private void h() {
            if (!this.f11293f) {
                androidx.transition.A.f(this.f11288a, this.f11289b);
                android.view.ViewGroup viewGroup = this.f11290c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            i(false);
        }

        private void i(boolean z9) {
            android.view.ViewGroup viewGroup;
            if (!this.f11291d || this.f11292e == z9 || (viewGroup = this.f11290c) == null) {
                return;
            }
            this.f11292e = z9;
            androidx.transition.z.b(viewGroup, z9);
        }

        @Override // androidx.transition.AbstractC0880k.f
        public void a(androidx.transition.AbstractC0880k abstractC0880k) {
        }

        @Override // androidx.transition.AbstractC0880k.f
        public void b(androidx.transition.AbstractC0880k abstractC0880k) {
            i(false);
            if (this.f11293f) {
                return;
            }
            androidx.transition.A.f(this.f11288a, this.f11289b);
        }

        @Override // androidx.transition.AbstractC0880k.f
        public /* synthetic */ void c(androidx.transition.AbstractC0880k abstractC0880k, boolean z9) {
            androidx.transition.AbstractC0881l.a(this, abstractC0880k, z9);
        }

        @Override // androidx.transition.AbstractC0880k.f
        public void d(androidx.transition.AbstractC0880k abstractC0880k) {
            abstractC0880k.b0(this);
        }

        @Override // androidx.transition.AbstractC0880k.f
        public void e(androidx.transition.AbstractC0880k abstractC0880k) {
        }

        @Override // androidx.transition.AbstractC0880k.f
        public /* synthetic */ void f(androidx.transition.AbstractC0880k abstractC0880k, boolean z9) {
            androidx.transition.AbstractC0881l.b(this, abstractC0880k, z9);
        }

        @Override // androidx.transition.AbstractC0880k.f
        public void g(androidx.transition.AbstractC0880k abstractC0880k) {
            i(true);
            if (this.f11293f) {
                return;
            }
            androidx.transition.A.f(this.f11288a, 0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(android.animation.Animator animator) {
            this.f11293f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(android.animation.Animator animator) {
            h();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(android.animation.Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(android.animation.Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(android.animation.Animator animator, boolean z9) {
            if (z9) {
                return;
            }
            h();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(android.animation.Animator animator, boolean z9) {
            if (z9) {
                androidx.transition.A.f(this.f11288a, 0);
                android.view.ViewGroup viewGroup = this.f11290c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        }
    }

    private class b extends android.animation.AnimatorListenerAdapter implements androidx.transition.AbstractC0880k.f {

        /* renamed from: a, reason: collision with root package name */
        private final android.view.ViewGroup f11294a;

        /* renamed from: b, reason: collision with root package name */
        private final android.view.View f11295b;

        /* renamed from: c, reason: collision with root package name */
        private final android.view.View f11296c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f11297d = true;

        b(android.view.ViewGroup viewGroup, android.view.View view, android.view.View view2) {
            this.f11294a = viewGroup;
            this.f11295b = view;
            this.f11296c = view2;
        }

        private void h() {
            this.f11296c.setTag(androidx.transition.AbstractC0877h.f11359a, null);
            this.f11294a.getOverlay().remove(this.f11295b);
            this.f11297d = false;
        }

        @Override // androidx.transition.AbstractC0880k.f
        public void a(androidx.transition.AbstractC0880k abstractC0880k) {
        }

        @Override // androidx.transition.AbstractC0880k.f
        public void b(androidx.transition.AbstractC0880k abstractC0880k) {
        }

        @Override // androidx.transition.AbstractC0880k.f
        public /* synthetic */ void c(androidx.transition.AbstractC0880k abstractC0880k, boolean z9) {
            androidx.transition.AbstractC0881l.a(this, abstractC0880k, z9);
        }

        @Override // androidx.transition.AbstractC0880k.f
        public void d(androidx.transition.AbstractC0880k abstractC0880k) {
            abstractC0880k.b0(this);
        }

        @Override // androidx.transition.AbstractC0880k.f
        public void e(androidx.transition.AbstractC0880k abstractC0880k) {
            if (this.f11297d) {
                h();
            }
        }

        @Override // androidx.transition.AbstractC0880k.f
        public /* synthetic */ void f(androidx.transition.AbstractC0880k abstractC0880k, boolean z9) {
            androidx.transition.AbstractC0881l.b(this, abstractC0880k, z9);
        }

        @Override // androidx.transition.AbstractC0880k.f
        public void g(androidx.transition.AbstractC0880k abstractC0880k) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(android.animation.Animator animator) {
            h();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(android.animation.Animator animator) {
            this.f11294a.getOverlay().remove(this.f11295b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(android.animation.Animator animator) {
            if (this.f11295b.getParent() == null) {
                this.f11294a.getOverlay().add(this.f11295b);
            } else {
                androidx.transition.N.this.cancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(android.animation.Animator animator, boolean z9) {
            if (z9) {
                this.f11296c.setTag(androidx.transition.AbstractC0877h.f11359a, this.f11295b);
                this.f11294a.getOverlay().add(this.f11295b);
                this.f11297d = true;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(android.animation.Animator animator, boolean z9) {
            if (z9) {
                return;
            }
            h();
        }
    }

    private static class c {

        /* renamed from: a, reason: collision with root package name */
        boolean f11299a;

        /* renamed from: b, reason: collision with root package name */
        boolean f11300b;

        /* renamed from: c, reason: collision with root package name */
        int f11301c;

        /* renamed from: d, reason: collision with root package name */
        int f11302d;

        /* renamed from: e, reason: collision with root package name */
        android.view.ViewGroup f11303e;

        /* renamed from: f, reason: collision with root package name */
        android.view.ViewGroup f11304f;

        c() {
        }
    }

    private void o0(androidx.transition.x xVar) {
        xVar.f11432a.put("android:visibility:visibility", java.lang.Integer.valueOf(xVar.f11433b.getVisibility()));
        xVar.f11432a.put("android:visibility:parent", xVar.f11433b.getParent());
        int[] iArr = new int[2];
        xVar.f11433b.getLocationOnScreen(iArr);
        xVar.f11432a.put("android:visibility:screenLocation", iArr);
    }

    private androidx.transition.N.c p0(androidx.transition.x xVar, androidx.transition.x xVar2) {
        androidx.transition.N.c cVar = new androidx.transition.N.c();
        cVar.f11299a = false;
        cVar.f11300b = false;
        if (xVar == null || !xVar.f11432a.containsKey("android:visibility:visibility")) {
            cVar.f11301c = -1;
            cVar.f11303e = null;
        } else {
            cVar.f11301c = ((java.lang.Integer) xVar.f11432a.get("android:visibility:visibility")).intValue();
            cVar.f11303e = (android.view.ViewGroup) xVar.f11432a.get("android:visibility:parent");
        }
        if (xVar2 == null || !xVar2.f11432a.containsKey("android:visibility:visibility")) {
            cVar.f11302d = -1;
            cVar.f11304f = null;
        } else {
            cVar.f11302d = ((java.lang.Integer) xVar2.f11432a.get("android:visibility:visibility")).intValue();
            cVar.f11304f = (android.view.ViewGroup) xVar2.f11432a.get("android:visibility:parent");
        }
        if (xVar != null && xVar2 != null) {
            int i9 = cVar.f11301c;
            int i10 = cVar.f11302d;
            if (i9 != i10 || cVar.f11303e != cVar.f11304f) {
                if (i9 != i10) {
                    if (i9 == 0) {
                        cVar.f11300b = false;
                        cVar.f11299a = true;
                        return cVar;
                    }
                    if (i10 == 0) {
                        cVar.f11300b = true;
                        cVar.f11299a = true;
                        return cVar;
                    }
                } else {
                    if (cVar.f11304f == null) {
                        cVar.f11300b = false;
                        cVar.f11299a = true;
                        return cVar;
                    }
                    if (cVar.f11303e == null) {
                        cVar.f11300b = true;
                        cVar.f11299a = true;
                        return cVar;
                    }
                }
            }
        } else {
            if (xVar == null && cVar.f11302d == 0) {
                cVar.f11300b = true;
                cVar.f11299a = true;
                return cVar;
            }
            if (xVar2 == null && cVar.f11301c == 0) {
                cVar.f11300b = false;
                cVar.f11299a = true;
            }
        }
        return cVar;
    }

    @Override // androidx.transition.AbstractC0880k
    public java.lang.String[] N() {
        return f11286q1;
    }

    @Override // androidx.transition.AbstractC0880k
    public boolean P(androidx.transition.x xVar, androidx.transition.x xVar2) {
        if (xVar == null && xVar2 == null) {
            return false;
        }
        if (xVar != null && xVar2 != null && xVar2.f11432a.containsKey("android:visibility:visibility") != xVar.f11432a.containsKey("android:visibility:visibility")) {
            return false;
        }
        androidx.transition.N.c p02 = p0(xVar, xVar2);
        return p02.f11299a && (p02.f11301c == 0 || p02.f11302d == 0);
    }

    @Override // androidx.transition.AbstractC0880k
    public void g(androidx.transition.x xVar) {
        o0(xVar);
    }

    @Override // androidx.transition.AbstractC0880k
    public void k(androidx.transition.x xVar) {
        o0(xVar);
    }

    public abstract android.animation.Animator q0(android.view.ViewGroup viewGroup, android.view.View view, androidx.transition.x xVar, androidx.transition.x xVar2);

    public android.animation.Animator r0(android.view.ViewGroup viewGroup, androidx.transition.x xVar, int i9, androidx.transition.x xVar2, int i10) {
        if ((this.f11287p1 & 1) != 1 || xVar2 == null) {
            return null;
        }
        if (xVar == null) {
            android.view.View view = (android.view.View) xVar2.f11433b.getParent();
            if (p0(A(view, false), O(view, false)).f11299a) {
                return null;
            }
        }
        return q0(viewGroup, xVar2.f11433b, xVar, xVar2);
    }

    public abstract android.animation.Animator s0(android.view.ViewGroup viewGroup, android.view.View view, androidx.transition.x xVar, androidx.transition.x xVar2);

    @Override // androidx.transition.AbstractC0880k
    public android.animation.Animator t(android.view.ViewGroup viewGroup, androidx.transition.x xVar, androidx.transition.x xVar2) {
        androidx.transition.N.c p02 = p0(xVar, xVar2);
        if (!p02.f11299a) {
            return null;
        }
        if (p02.f11303e == null && p02.f11304f == null) {
            return null;
        }
        return p02.f11300b ? r0(viewGroup, xVar, p02.f11301c, xVar2, p02.f11302d) : t0(viewGroup, xVar, p02.f11301c, xVar2, p02.f11302d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0083, code lost:
    
        if (r9.f11374Z0 != false) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.animation.Animator t0(android.view.ViewGroup r10, androidx.transition.x r11, int r12, androidx.transition.x r13, int r14) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.N.t0(android.view.ViewGroup, androidx.transition.x, int, androidx.transition.x, int):android.animation.Animator");
    }

    public void u0(int i9) {
        if ((i9 & (-4)) != 0) {
            throw new java.lang.IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.f11287p1 = i9;
    }
}
