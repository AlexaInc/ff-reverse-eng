package androidx.transition;

/* renamed from: androidx.transition.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C0872c extends androidx.transition.N {

    /* renamed from: androidx.transition.c$a */
    private static class a extends android.animation.AnimatorListenerAdapter implements androidx.transition.AbstractC0880k.f {

        /* renamed from: a, reason: collision with root package name */
        private final android.view.View f11338a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f11339b = false;

        a(android.view.View view) {
            this.f11338a = view;
        }

        @Override // androidx.transition.AbstractC0880k.f
        public void a(androidx.transition.AbstractC0880k abstractC0880k) {
        }

        @Override // androidx.transition.AbstractC0880k.f
        public void b(androidx.transition.AbstractC0880k abstractC0880k) {
            this.f11338a.setTag(androidx.transition.AbstractC0877h.f11362d, java.lang.Float.valueOf(this.f11338a.getVisibility() == 0 ? androidx.transition.A.b(this.f11338a) : 0.0f));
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
        }

        @Override // androidx.transition.AbstractC0880k.f
        public void f(androidx.transition.AbstractC0880k abstractC0880k, boolean z9) {
        }

        @Override // androidx.transition.AbstractC0880k.f
        public void g(androidx.transition.AbstractC0880k abstractC0880k) {
            this.f11338a.setTag(androidx.transition.AbstractC0877h.f11362d, null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(android.animation.Animator animator) {
            androidx.transition.A.e(this.f11338a, 1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(android.animation.Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(android.animation.Animator animator) {
            if (this.f11338a.hasOverlappingRendering() && this.f11338a.getLayerType() == 0) {
                this.f11339b = true;
                this.f11338a.setLayerType(2, null);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(android.animation.Animator animator, boolean z9) {
            if (this.f11339b) {
                this.f11338a.setLayerType(0, null);
            }
            if (z9) {
                return;
            }
            androidx.transition.A.e(this.f11338a, 1.0f);
            androidx.transition.A.a(this.f11338a);
        }
    }

    public C0872c(int i9) {
        u0(i9);
    }

    private android.animation.Animator v0(android.view.View view, float f9, float f10) {
        if (f9 == f10) {
            return null;
        }
        androidx.transition.A.e(view, f9);
        android.animation.ObjectAnimator ofFloat = android.animation.ObjectAnimator.ofFloat(view, (android.util.Property<android.view.View, java.lang.Float>) androidx.transition.A.f11275b, f10);
        androidx.transition.C0872c.a aVar = new androidx.transition.C0872c.a(view);
        ofFloat.addListener(aVar);
        G().a(aVar);
        return ofFloat;
    }

    private static float w0(androidx.transition.x xVar, float f9) {
        java.lang.Float f10;
        return (xVar == null || (f10 = (java.lang.Float) xVar.f11432a.get("android:fade:transitionAlpha")) == null) ? f9 : f10.floatValue();
    }

    @Override // androidx.transition.N, androidx.transition.AbstractC0880k
    public void k(androidx.transition.x xVar) {
        super.k(xVar);
        java.lang.Float f9 = (java.lang.Float) xVar.f11433b.getTag(androidx.transition.AbstractC0877h.f11362d);
        if (f9 == null) {
            f9 = xVar.f11433b.getVisibility() == 0 ? java.lang.Float.valueOf(androidx.transition.A.b(xVar.f11433b)) : java.lang.Float.valueOf(0.0f);
        }
        xVar.f11432a.put("android:fade:transitionAlpha", f9);
    }

    @Override // androidx.transition.N
    public android.animation.Animator q0(android.view.ViewGroup viewGroup, android.view.View view, androidx.transition.x xVar, androidx.transition.x xVar2) {
        androidx.transition.A.c(view);
        return v0(view, w0(xVar, 0.0f), 1.0f);
    }

    @Override // androidx.transition.N
    public android.animation.Animator s0(android.view.ViewGroup viewGroup, android.view.View view, androidx.transition.x xVar, androidx.transition.x xVar2) {
        androidx.transition.A.c(view);
        android.animation.Animator v02 = v0(view, w0(xVar, 1.0f), 0.0f);
        if (v02 == null) {
            androidx.transition.A.e(view, w0(xVar2, 1.0f));
        }
        return v02;
    }

    public C0872c() {
    }
}
