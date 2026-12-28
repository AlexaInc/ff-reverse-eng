package W;

/* renamed from: W.f0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0671f0 {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.ref.WeakReference f5253a;

    /* renamed from: W.f0$a */
    class a extends android.animation.AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ W.InterfaceC0673g0 f5254a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ android.view.View f5255b;

        a(W.InterfaceC0673g0 interfaceC0673g0, android.view.View view) {
            this.f5254a = interfaceC0673g0;
            this.f5255b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(android.animation.Animator animator) {
            this.f5254a.a(this.f5255b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(android.animation.Animator animator) {
            this.f5254a.b(this.f5255b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(android.animation.Animator animator) {
            this.f5254a.c(this.f5255b);
        }
    }

    C0671f0(android.view.View view) {
        this.f5253a = new java.lang.ref.WeakReference(view);
    }

    private void h(android.view.View view, W.InterfaceC0673g0 interfaceC0673g0) {
        if (interfaceC0673g0 != null) {
            view.animate().setListener(new W.C0671f0.a(interfaceC0673g0, view));
        } else {
            view.animate().setListener(null);
        }
    }

    public W.C0671f0 b(float f9) {
        android.view.View view = (android.view.View) this.f5253a.get();
        if (view != null) {
            view.animate().alpha(f9);
        }
        return this;
    }

    public void c() {
        android.view.View view = (android.view.View) this.f5253a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public long d() {
        android.view.View view = (android.view.View) this.f5253a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    public W.C0671f0 e(long j9) {
        android.view.View view = (android.view.View) this.f5253a.get();
        if (view != null) {
            view.animate().setDuration(j9);
        }
        return this;
    }

    public W.C0671f0 f(android.view.animation.Interpolator interpolator) {
        android.view.View view = (android.view.View) this.f5253a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    public W.C0671f0 g(W.InterfaceC0673g0 interfaceC0673g0) {
        android.view.View view = (android.view.View) this.f5253a.get();
        if (view != null) {
            h(view, interfaceC0673g0);
        }
        return this;
    }

    public W.C0671f0 i(long j9) {
        android.view.View view = (android.view.View) this.f5253a.get();
        if (view != null) {
            view.animate().setStartDelay(j9);
        }
        return this;
    }

    public W.C0671f0 j(final W.InterfaceC0677i0 interfaceC0677i0) {
        final android.view.View view = (android.view.View) this.f5253a.get();
        if (view != null) {
            view.animate().setUpdateListener(interfaceC0677i0 != null ? new android.animation.ValueAnimator.AnimatorUpdateListener() { // from class: W.e0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
                    W.InterfaceC0677i0.this.a(view);
                }
            } : null);
        }
        return this;
    }

    public void k() {
        android.view.View view = (android.view.View) this.f5253a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    public W.C0671f0 l(float f9) {
        android.view.View view = (android.view.View) this.f5253a.get();
        if (view != null) {
            view.animate().translationY(f9);
        }
        return this;
    }
}
