package W;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* renamed from: W.f0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0363f0 {

    /* renamed from: a, reason: collision with root package name */
    private final WeakReference f3109a;

    /* renamed from: W.f0$a */
    class a extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC0365g0 f3110a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f3111b;

        a(InterfaceC0365g0 interfaceC0365g0, View view) {
            this.f3110a = interfaceC0365g0;
            this.f3111b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f3110a.a(this.f3111b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3110a.b(this.f3111b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f3110a.c(this.f3111b);
        }
    }

    C0363f0(View view) {
        this.f3109a = new WeakReference(view);
    }

    private void h(View view, InterfaceC0365g0 interfaceC0365g0) {
        if (interfaceC0365g0 != null) {
            view.animate().setListener(new a(interfaceC0365g0, view));
        } else {
            view.animate().setListener(null);
        }
    }

    public C0363f0 b(float f5) {
        View view = (View) this.f3109a.get();
        if (view != null) {
            view.animate().alpha(f5);
        }
        return this;
    }

    public void c() {
        View view = (View) this.f3109a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public long d() {
        View view = (View) this.f3109a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    public C0363f0 e(long j5) {
        View view = (View) this.f3109a.get();
        if (view != null) {
            view.animate().setDuration(j5);
        }
        return this;
    }

    public C0363f0 f(Interpolator interpolator) {
        View view = (View) this.f3109a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    public C0363f0 g(InterfaceC0365g0 interfaceC0365g0) {
        View view = (View) this.f3109a.get();
        if (view != null) {
            h(view, interfaceC0365g0);
        }
        return this;
    }

    public C0363f0 i(long j5) {
        View view = (View) this.f3109a.get();
        if (view != null) {
            view.animate().setStartDelay(j5);
        }
        return this;
    }

    public C0363f0 j(final InterfaceC0369i0 interfaceC0369i0) {
        final View view = (View) this.f3109a.get();
        if (view != null) {
            view.animate().setUpdateListener(interfaceC0369i0 != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: W.e0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    InterfaceC0369i0.this.a(view);
                }
            } : null);
        }
        return this;
    }

    public void k() {
        View view = (View) this.f3109a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    public C0363f0 l(float f5) {
        View view = (View) this.f3109a.get();
        if (view != null) {
            view.animate().translationY(f5);
        }
        return this;
    }
}
