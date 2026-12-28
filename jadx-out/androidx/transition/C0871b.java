package androidx.transition;

/* renamed from: androidx.transition.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C0871b extends androidx.transition.AbstractC0880k {

    /* renamed from: q1, reason: collision with root package name */
    private static final java.lang.String[] f11305q1 = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* renamed from: r1, reason: collision with root package name */
    private static final android.util.Property f11306r1 = new androidx.transition.C0871b.a(android.graphics.PointF.class, "topLeft");

    /* renamed from: s1, reason: collision with root package name */
    private static final android.util.Property f11307s1 = new androidx.transition.C0871b.C0193b(android.graphics.PointF.class, "bottomRight");

    /* renamed from: t1, reason: collision with root package name */
    private static final android.util.Property f11308t1 = new androidx.transition.C0871b.c(android.graphics.PointF.class, "bottomRight");

    /* renamed from: u1, reason: collision with root package name */
    private static final android.util.Property f11309u1 = new androidx.transition.C0871b.d(android.graphics.PointF.class, "topLeft");

    /* renamed from: v1, reason: collision with root package name */
    private static final android.util.Property f11310v1 = new androidx.transition.C0871b.e(android.graphics.PointF.class, "position");

    /* renamed from: w1, reason: collision with root package name */
    private static final androidx.transition.C0878i f11311w1 = new androidx.transition.C0878i();

    /* renamed from: p1, reason: collision with root package name */
    private boolean f11312p1 = false;

    /* renamed from: androidx.transition.b$a */
    class a extends android.util.Property {
        a(java.lang.Class cls, java.lang.String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public android.graphics.PointF get(androidx.transition.C0871b.i iVar) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(androidx.transition.C0871b.i iVar, android.graphics.PointF pointF) {
            iVar.c(pointF);
        }
    }

    /* renamed from: androidx.transition.b$b, reason: collision with other inner class name */
    class C0193b extends android.util.Property {
        C0193b(java.lang.Class cls, java.lang.String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public android.graphics.PointF get(androidx.transition.C0871b.i iVar) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(androidx.transition.C0871b.i iVar, android.graphics.PointF pointF) {
            iVar.a(pointF);
        }
    }

    /* renamed from: androidx.transition.b$c */
    class c extends android.util.Property {
        c(java.lang.Class cls, java.lang.String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public android.graphics.PointF get(android.view.View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(android.view.View view, android.graphics.PointF pointF) {
            androidx.transition.A.d(view, view.getLeft(), view.getTop(), java.lang.Math.round(pointF.x), java.lang.Math.round(pointF.y));
        }
    }

    /* renamed from: androidx.transition.b$d */
    class d extends android.util.Property {
        d(java.lang.Class cls, java.lang.String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public android.graphics.PointF get(android.view.View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(android.view.View view, android.graphics.PointF pointF) {
            androidx.transition.A.d(view, java.lang.Math.round(pointF.x), java.lang.Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    /* renamed from: androidx.transition.b$e */
    class e extends android.util.Property {
        e(java.lang.Class cls, java.lang.String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public android.graphics.PointF get(android.view.View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(android.view.View view, android.graphics.PointF pointF) {
            int round = java.lang.Math.round(pointF.x);
            int round2 = java.lang.Math.round(pointF.y);
            androidx.transition.A.d(view, round, round2, view.getWidth() + round, view.getHeight() + round2);
        }
    }

    /* renamed from: androidx.transition.b$f */
    class f extends android.animation.AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.transition.C0871b.i f11313a;
        private final androidx.transition.C0871b.i mViewBounds;

        f(androidx.transition.C0871b.i iVar) {
            this.f11313a = iVar;
            this.mViewBounds = iVar;
        }
    }

    /* renamed from: androidx.transition.b$g */
    private static class g extends android.animation.AnimatorListenerAdapter implements androidx.transition.AbstractC0880k.f {

        /* renamed from: a, reason: collision with root package name */
        private final android.view.View f11315a;

        /* renamed from: b, reason: collision with root package name */
        private final android.graphics.Rect f11316b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f11317c;

        /* renamed from: d, reason: collision with root package name */
        private final android.graphics.Rect f11318d;

        /* renamed from: e, reason: collision with root package name */
        private final boolean f11319e;

        /* renamed from: f, reason: collision with root package name */
        private final int f11320f;

        /* renamed from: g, reason: collision with root package name */
        private final int f11321g;

        /* renamed from: h, reason: collision with root package name */
        private final int f11322h;

        /* renamed from: i, reason: collision with root package name */
        private final int f11323i;

        /* renamed from: j, reason: collision with root package name */
        private final int f11324j;

        /* renamed from: k, reason: collision with root package name */
        private final int f11325k;

        /* renamed from: l, reason: collision with root package name */
        private final int f11326l;

        /* renamed from: m, reason: collision with root package name */
        private final int f11327m;

        /* renamed from: n, reason: collision with root package name */
        private boolean f11328n;

        g(android.view.View view, android.graphics.Rect rect, boolean z9, android.graphics.Rect rect2, boolean z10, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
            this.f11315a = view;
            this.f11316b = rect;
            this.f11317c = z9;
            this.f11318d = rect2;
            this.f11319e = z10;
            this.f11320f = i9;
            this.f11321g = i10;
            this.f11322h = i11;
            this.f11323i = i12;
            this.f11324j = i13;
            this.f11325k = i14;
            this.f11326l = i15;
            this.f11327m = i16;
        }

        @Override // androidx.transition.AbstractC0880k.f
        public void a(androidx.transition.AbstractC0880k abstractC0880k) {
        }

        @Override // androidx.transition.AbstractC0880k.f
        public void b(androidx.transition.AbstractC0880k abstractC0880k) {
            this.f11315a.setTag(androidx.transition.AbstractC0877h.f11360b, this.f11315a.getClipBounds());
            this.f11315a.setClipBounds(this.f11319e ? null : this.f11318d);
        }

        @Override // androidx.transition.AbstractC0880k.f
        public /* synthetic */ void c(androidx.transition.AbstractC0880k abstractC0880k, boolean z9) {
            androidx.transition.AbstractC0881l.a(this, abstractC0880k, z9);
        }

        @Override // androidx.transition.AbstractC0880k.f
        public void d(androidx.transition.AbstractC0880k abstractC0880k) {
        }

        @Override // androidx.transition.AbstractC0880k.f
        public void e(androidx.transition.AbstractC0880k abstractC0880k) {
            this.f11328n = true;
        }

        @Override // androidx.transition.AbstractC0880k.f
        public /* synthetic */ void f(androidx.transition.AbstractC0880k abstractC0880k, boolean z9) {
            androidx.transition.AbstractC0881l.b(this, abstractC0880k, z9);
        }

        @Override // androidx.transition.AbstractC0880k.f
        public void g(androidx.transition.AbstractC0880k abstractC0880k) {
            android.graphics.Rect rect = (android.graphics.Rect) this.f11315a.getTag(androidx.transition.AbstractC0877h.f11360b);
            this.f11315a.setTag(androidx.transition.AbstractC0877h.f11360b, null);
            this.f11315a.setClipBounds(rect);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(android.animation.Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(android.animation.Animator animator) {
            onAnimationStart(animator, false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(android.animation.Animator animator, boolean z9) {
            if (this.f11328n) {
                return;
            }
            android.graphics.Rect rect = null;
            if (z9) {
                if (!this.f11317c) {
                    rect = this.f11316b;
                }
            } else if (!this.f11319e) {
                rect = this.f11318d;
            }
            this.f11315a.setClipBounds(rect);
            if (z9) {
                androidx.transition.A.d(this.f11315a, this.f11320f, this.f11321g, this.f11322h, this.f11323i);
            } else {
                androidx.transition.A.d(this.f11315a, this.f11324j, this.f11325k, this.f11326l, this.f11327m);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(android.animation.Animator animator, boolean z9) {
            int max = java.lang.Math.max(this.f11322h - this.f11320f, this.f11326l - this.f11324j);
            int max2 = java.lang.Math.max(this.f11323i - this.f11321g, this.f11327m - this.f11325k);
            int i9 = z9 ? this.f11324j : this.f11320f;
            int i10 = z9 ? this.f11325k : this.f11321g;
            androidx.transition.A.d(this.f11315a, i9, i10, max + i9, max2 + i10);
            this.f11315a.setClipBounds(z9 ? this.f11318d : this.f11316b);
        }
    }

    /* renamed from: androidx.transition.b$h */
    private static class h extends androidx.transition.s {

        /* renamed from: a, reason: collision with root package name */
        boolean f11329a = false;

        /* renamed from: b, reason: collision with root package name */
        final android.view.ViewGroup f11330b;

        h(android.view.ViewGroup viewGroup) {
            this.f11330b = viewGroup;
        }

        @Override // androidx.transition.s, androidx.transition.AbstractC0880k.f
        public void b(androidx.transition.AbstractC0880k abstractC0880k) {
            androidx.transition.z.b(this.f11330b, false);
        }

        @Override // androidx.transition.AbstractC0880k.f
        public void d(androidx.transition.AbstractC0880k abstractC0880k) {
            if (!this.f11329a) {
                androidx.transition.z.b(this.f11330b, false);
            }
            abstractC0880k.b0(this);
        }

        @Override // androidx.transition.s, androidx.transition.AbstractC0880k.f
        public void e(androidx.transition.AbstractC0880k abstractC0880k) {
            androidx.transition.z.b(this.f11330b, false);
            this.f11329a = true;
        }

        @Override // androidx.transition.s, androidx.transition.AbstractC0880k.f
        public void g(androidx.transition.AbstractC0880k abstractC0880k) {
            androidx.transition.z.b(this.f11330b, true);
        }
    }

    /* renamed from: androidx.transition.b$i */
    private static class i {

        /* renamed from: a, reason: collision with root package name */
        private int f11331a;

        /* renamed from: b, reason: collision with root package name */
        private int f11332b;

        /* renamed from: c, reason: collision with root package name */
        private int f11333c;

        /* renamed from: d, reason: collision with root package name */
        private int f11334d;

        /* renamed from: e, reason: collision with root package name */
        private final android.view.View f11335e;

        /* renamed from: f, reason: collision with root package name */
        private int f11336f;

        /* renamed from: g, reason: collision with root package name */
        private int f11337g;

        i(android.view.View view) {
            this.f11335e = view;
        }

        private void b() {
            androidx.transition.A.d(this.f11335e, this.f11331a, this.f11332b, this.f11333c, this.f11334d);
            this.f11336f = 0;
            this.f11337g = 0;
        }

        void a(android.graphics.PointF pointF) {
            this.f11333c = java.lang.Math.round(pointF.x);
            this.f11334d = java.lang.Math.round(pointF.y);
            int i9 = this.f11337g + 1;
            this.f11337g = i9;
            if (this.f11336f == i9) {
                b();
            }
        }

        void c(android.graphics.PointF pointF) {
            this.f11331a = java.lang.Math.round(pointF.x);
            this.f11332b = java.lang.Math.round(pointF.y);
            int i9 = this.f11336f + 1;
            this.f11336f = i9;
            if (i9 == this.f11337g) {
                b();
            }
        }
    }

    private void o0(androidx.transition.x xVar) {
        android.view.View view = xVar.f11433b;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        xVar.f11432a.put("android:changeBounds:bounds", new android.graphics.Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        xVar.f11432a.put("android:changeBounds:parent", xVar.f11433b.getParent());
        if (this.f11312p1) {
            xVar.f11432a.put("android:changeBounds:clip", view.getClipBounds());
        }
    }

    @Override // androidx.transition.AbstractC0880k
    public java.lang.String[] N() {
        return f11305q1;
    }

    @Override // androidx.transition.AbstractC0880k
    public void g(androidx.transition.x xVar) {
        o0(xVar);
    }

    @Override // androidx.transition.AbstractC0880k
    public void k(androidx.transition.x xVar) {
        android.graphics.Rect rect;
        o0(xVar);
        if (!this.f11312p1 || (rect = (android.graphics.Rect) xVar.f11433b.getTag(androidx.transition.AbstractC0877h.f11360b)) == null) {
            return;
        }
        xVar.f11432a.put("android:changeBounds:clip", rect);
    }

    @Override // androidx.transition.AbstractC0880k
    public android.animation.Animator t(android.view.ViewGroup viewGroup, androidx.transition.x xVar, androidx.transition.x xVar2) {
        int i9;
        int i10;
        int i11;
        int i12;
        android.animation.ObjectAnimator a9;
        int i13;
        android.graphics.Rect rect;
        android.animation.ObjectAnimator objectAnimator;
        android.animation.Animator c9;
        if (xVar == null || xVar2 == null) {
            return null;
        }
        java.util.Map map = xVar.f11432a;
        java.util.Map map2 = xVar2.f11432a;
        android.view.ViewGroup viewGroup2 = (android.view.ViewGroup) map.get("android:changeBounds:parent");
        android.view.ViewGroup viewGroup3 = (android.view.ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        android.view.View view = xVar2.f11433b;
        android.graphics.Rect rect2 = (android.graphics.Rect) xVar.f11432a.get("android:changeBounds:bounds");
        android.graphics.Rect rect3 = (android.graphics.Rect) xVar2.f11432a.get("android:changeBounds:bounds");
        int i14 = rect2.left;
        int i15 = rect3.left;
        int i16 = rect2.top;
        int i17 = rect3.top;
        int i18 = rect2.right;
        int i19 = rect3.right;
        int i20 = rect2.bottom;
        int i21 = rect3.bottom;
        int i22 = i18 - i14;
        int i23 = i20 - i16;
        int i24 = i19 - i15;
        int i25 = i21 - i17;
        android.graphics.Rect rect4 = (android.graphics.Rect) xVar.f11432a.get("android:changeBounds:clip");
        android.graphics.Rect rect5 = (android.graphics.Rect) xVar2.f11432a.get("android:changeBounds:clip");
        if ((i22 == 0 || i23 == 0) && (i24 == 0 || i25 == 0)) {
            i9 = 0;
        } else {
            i9 = (i14 == i15 && i16 == i17) ? 0 : 1;
            if (i18 != i19 || i20 != i21) {
                i9++;
            }
        }
        if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
            i9++;
        }
        if (i9 <= 0) {
            return null;
        }
        if (this.f11312p1) {
            androidx.transition.A.d(view, i14, i16, java.lang.Math.max(i22, i24) + i14, i16 + java.lang.Math.max(i23, i25));
            if (i14 == i15 && i16 == i17) {
                a9 = null;
                i10 = i20;
                i11 = i21;
                i12 = i15;
            } else {
                i10 = i20;
                i11 = i21;
                i12 = i15;
                a9 = androidx.transition.AbstractC0875f.a(view, f11310v1, D().a(i14, i16, i15, i17));
            }
            boolean z9 = rect4 == null;
            if (z9) {
                i13 = 0;
                rect = new android.graphics.Rect(0, 0, i22, i23);
            } else {
                i13 = 0;
                rect = rect4;
            }
            boolean z10 = rect5 == null;
            android.graphics.Rect rect6 = z10 ? new android.graphics.Rect(i13, i13, i24, i25) : rect5;
            if (rect.equals(rect6)) {
                objectAnimator = null;
            } else {
                view.setClipBounds(rect);
                androidx.transition.C0878i c0878i = f11311w1;
                java.lang.Object[] objArr = new java.lang.Object[2];
                objArr[i13] = rect;
                objArr[1] = rect6;
                objectAnimator = android.animation.ObjectAnimator.ofObject(view, "clipBounds", c0878i, objArr);
                androidx.transition.C0871b.g gVar = new androidx.transition.C0871b.g(view, rect, z9, rect6, z10, i14, i16, i18, i10, i12, i17, i19, i11);
                objectAnimator.addListener(gVar);
                a(gVar);
            }
            c9 = androidx.transition.w.c(a9, objectAnimator);
        } else {
            androidx.transition.A.d(view, i14, i16, i18, i20);
            if (i9 != 2) {
                c9 = (i14 == i15 && i16 == i17) ? androidx.transition.AbstractC0875f.a(view, f11308t1, D().a(i18, i20, i19, i21)) : androidx.transition.AbstractC0875f.a(view, f11309u1, D().a(i14, i16, i15, i17));
            } else if (i22 == i24 && i23 == i25) {
                c9 = androidx.transition.AbstractC0875f.a(view, f11310v1, D().a(i14, i16, i15, i17));
            } else {
                androidx.transition.C0871b.i iVar = new androidx.transition.C0871b.i(view);
                android.animation.ObjectAnimator a10 = androidx.transition.AbstractC0875f.a(iVar, f11306r1, D().a(i14, i16, i15, i17));
                android.animation.ObjectAnimator a11 = androidx.transition.AbstractC0875f.a(iVar, f11307s1, D().a(i18, i20, i19, i21));
                android.animation.AnimatorSet animatorSet = new android.animation.AnimatorSet();
                animatorSet.playTogether(a10, a11);
                animatorSet.addListener(new androidx.transition.C0871b.f(iVar));
                c9 = animatorSet;
            }
        }
        if (view.getParent() instanceof android.view.ViewGroup) {
            android.view.ViewGroup viewGroup4 = (android.view.ViewGroup) view.getParent();
            androidx.transition.z.b(viewGroup4, true);
            G().a(new androidx.transition.C0871b.h(viewGroup4));
        }
        return c9;
    }
}
