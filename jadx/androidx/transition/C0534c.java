package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.AbstractC0542k;

/* renamed from: androidx.transition.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0534c extends N {

    /* renamed from: androidx.transition.c$a */
    private static class a extends AnimatorListenerAdapter implements AbstractC0542k.f {

        /* renamed from: a, reason: collision with root package name */
        private final View f8372a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f8373b = false;

        a(View view) {
            this.f8372a = view;
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void a(AbstractC0542k abstractC0542k) {
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void b(AbstractC0542k abstractC0542k) {
            this.f8372a.setTag(AbstractC0539h.f8396d, Float.valueOf(this.f8372a.getVisibility() == 0 ? A.b(this.f8372a) : 0.0f));
        }

        @Override // androidx.transition.AbstractC0542k.f
        public /* synthetic */ void c(AbstractC0542k abstractC0542k, boolean z5) {
            AbstractC0543l.a(this, abstractC0542k, z5);
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void d(AbstractC0542k abstractC0542k) {
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void e(AbstractC0542k abstractC0542k) {
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void f(AbstractC0542k abstractC0542k, boolean z5) {
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void g(AbstractC0542k abstractC0542k) {
            this.f8372a.setTag(AbstractC0539h.f8396d, null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            A.e(this.f8372a, 1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f8372a.hasOverlappingRendering() && this.f8372a.getLayerType() == 0) {
                this.f8373b = true;
                this.f8372a.setLayerType(2, null);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z5) {
            if (this.f8373b) {
                this.f8372a.setLayerType(0, null);
            }
            if (z5) {
                return;
            }
            A.e(this.f8372a, 1.0f);
            A.a(this.f8372a);
        }
    }

    public C0534c(int i5) {
        u0(i5);
    }

    private Animator v0(View view, float f5, float f6) {
        if (f5 == f6) {
            return null;
        }
        A.e(view, f5);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) A.f8309b, f6);
        a aVar = new a(view);
        ofFloat.addListener(aVar);
        G().a(aVar);
        return ofFloat;
    }

    private static float w0(x xVar, float f5) {
        Float f6;
        return (xVar == null || (f6 = (Float) xVar.f8466a.get("android:fade:transitionAlpha")) == null) ? f5 : f6.floatValue();
    }

    @Override // androidx.transition.N, androidx.transition.AbstractC0542k
    public void k(x xVar) {
        super.k(xVar);
        Float f5 = (Float) xVar.f8467b.getTag(AbstractC0539h.f8396d);
        if (f5 == null) {
            f5 = xVar.f8467b.getVisibility() == 0 ? Float.valueOf(A.b(xVar.f8467b)) : Float.valueOf(0.0f);
        }
        xVar.f8466a.put("android:fade:transitionAlpha", f5);
    }

    @Override // androidx.transition.N
    public Animator q0(ViewGroup viewGroup, View view, x xVar, x xVar2) {
        A.c(view);
        return v0(view, w0(xVar, 0.0f), 1.0f);
    }

    @Override // androidx.transition.N
    public Animator s0(ViewGroup viewGroup, View view, x xVar, x xVar2) {
        A.c(view);
        Animator v02 = v0(view, w0(xVar, 1.0f), 0.0f);
        if (v02 == null) {
            A.e(view, w0(xVar2, 1.0f));
        }
        return v02;
    }

    public C0534c() {
    }
}
