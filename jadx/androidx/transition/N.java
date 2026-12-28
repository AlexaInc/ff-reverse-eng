package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.AbstractC0542k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class N extends AbstractC0542k {

    /* renamed from: q1, reason: collision with root package name */
    private static final String[] f8320q1 = {"android:visibility:visibility", "android:visibility:parent"};

    /* renamed from: p1, reason: collision with root package name */
    private int f8321p1 = 3;

    private static class a extends AnimatorListenerAdapter implements AbstractC0542k.f {

        /* renamed from: a, reason: collision with root package name */
        private final View f8322a;

        /* renamed from: b, reason: collision with root package name */
        private final int f8323b;

        /* renamed from: c, reason: collision with root package name */
        private final ViewGroup f8324c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f8325d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f8326e;

        /* renamed from: f, reason: collision with root package name */
        boolean f8327f = false;

        a(View view, int i5, boolean z5) {
            this.f8322a = view;
            this.f8323b = i5;
            this.f8324c = (ViewGroup) view.getParent();
            this.f8325d = z5;
            i(true);
        }

        private void h() {
            if (!this.f8327f) {
                A.f(this.f8322a, this.f8323b);
                ViewGroup viewGroup = this.f8324c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            i(false);
        }

        private void i(boolean z5) {
            ViewGroup viewGroup;
            if (!this.f8325d || this.f8326e == z5 || (viewGroup = this.f8324c) == null) {
                return;
            }
            this.f8326e = z5;
            z.b(viewGroup, z5);
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void a(AbstractC0542k abstractC0542k) {
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void b(AbstractC0542k abstractC0542k) {
            i(false);
            if (this.f8327f) {
                return;
            }
            A.f(this.f8322a, this.f8323b);
        }

        @Override // androidx.transition.AbstractC0542k.f
        public /* synthetic */ void c(AbstractC0542k abstractC0542k, boolean z5) {
            AbstractC0543l.a(this, abstractC0542k, z5);
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void d(AbstractC0542k abstractC0542k) {
            abstractC0542k.b0(this);
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void e(AbstractC0542k abstractC0542k) {
        }

        @Override // androidx.transition.AbstractC0542k.f
        public /* synthetic */ void f(AbstractC0542k abstractC0542k, boolean z5) {
            AbstractC0543l.b(this, abstractC0542k, z5);
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void g(AbstractC0542k abstractC0542k) {
            i(true);
            if (this.f8327f) {
                return;
            }
            A.f(this.f8322a, 0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f8327f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            h();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z5) {
            if (z5) {
                return;
            }
            h();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z5) {
            if (z5) {
                A.f(this.f8322a, 0);
                ViewGroup viewGroup = this.f8324c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        }
    }

    private class b extends AnimatorListenerAdapter implements AbstractC0542k.f {

        /* renamed from: a, reason: collision with root package name */
        private final ViewGroup f8328a;

        /* renamed from: b, reason: collision with root package name */
        private final View f8329b;

        /* renamed from: c, reason: collision with root package name */
        private final View f8330c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f8331d = true;

        b(ViewGroup viewGroup, View view, View view2) {
            this.f8328a = viewGroup;
            this.f8329b = view;
            this.f8330c = view2;
        }

        private void h() {
            this.f8330c.setTag(AbstractC0539h.f8393a, null);
            this.f8328a.getOverlay().remove(this.f8329b);
            this.f8331d = false;
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void a(AbstractC0542k abstractC0542k) {
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void b(AbstractC0542k abstractC0542k) {
        }

        @Override // androidx.transition.AbstractC0542k.f
        public /* synthetic */ void c(AbstractC0542k abstractC0542k, boolean z5) {
            AbstractC0543l.a(this, abstractC0542k, z5);
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void d(AbstractC0542k abstractC0542k) {
            abstractC0542k.b0(this);
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void e(AbstractC0542k abstractC0542k) {
            if (this.f8331d) {
                h();
            }
        }

        @Override // androidx.transition.AbstractC0542k.f
        public /* synthetic */ void f(AbstractC0542k abstractC0542k, boolean z5) {
            AbstractC0543l.b(this, abstractC0542k, z5);
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void g(AbstractC0542k abstractC0542k) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            h();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.f8328a.getOverlay().remove(this.f8329b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (this.f8329b.getParent() == null) {
                this.f8328a.getOverlay().add(this.f8329b);
            } else {
                N.this.cancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z5) {
            if (z5) {
                this.f8330c.setTag(AbstractC0539h.f8393a, this.f8329b);
                this.f8328a.getOverlay().add(this.f8329b);
                this.f8331d = true;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z5) {
            if (z5) {
                return;
            }
            h();
        }
    }

    private static class c {

        /* renamed from: a, reason: collision with root package name */
        boolean f8333a;

        /* renamed from: b, reason: collision with root package name */
        boolean f8334b;

        /* renamed from: c, reason: collision with root package name */
        int f8335c;

        /* renamed from: d, reason: collision with root package name */
        int f8336d;

        /* renamed from: e, reason: collision with root package name */
        ViewGroup f8337e;

        /* renamed from: f, reason: collision with root package name */
        ViewGroup f8338f;

        c() {
        }
    }

    private void o0(x xVar) {
        xVar.f8466a.put("android:visibility:visibility", Integer.valueOf(xVar.f8467b.getVisibility()));
        xVar.f8466a.put("android:visibility:parent", xVar.f8467b.getParent());
        int[] iArr = new int[2];
        xVar.f8467b.getLocationOnScreen(iArr);
        xVar.f8466a.put("android:visibility:screenLocation", iArr);
    }

    private c p0(x xVar, x xVar2) {
        c cVar = new c();
        cVar.f8333a = false;
        cVar.f8334b = false;
        if (xVar == null || !xVar.f8466a.containsKey("android:visibility:visibility")) {
            cVar.f8335c = -1;
            cVar.f8337e = null;
        } else {
            cVar.f8335c = ((Integer) xVar.f8466a.get("android:visibility:visibility")).intValue();
            cVar.f8337e = (ViewGroup) xVar.f8466a.get("android:visibility:parent");
        }
        if (xVar2 == null || !xVar2.f8466a.containsKey("android:visibility:visibility")) {
            cVar.f8336d = -1;
            cVar.f8338f = null;
        } else {
            cVar.f8336d = ((Integer) xVar2.f8466a.get("android:visibility:visibility")).intValue();
            cVar.f8338f = (ViewGroup) xVar2.f8466a.get("android:visibility:parent");
        }
        if (xVar != null && xVar2 != null) {
            int i5 = cVar.f8335c;
            int i6 = cVar.f8336d;
            if (i5 != i6 || cVar.f8337e != cVar.f8338f) {
                if (i5 != i6) {
                    if (i5 == 0) {
                        cVar.f8334b = false;
                        cVar.f8333a = true;
                        return cVar;
                    }
                    if (i6 == 0) {
                        cVar.f8334b = true;
                        cVar.f8333a = true;
                        return cVar;
                    }
                } else {
                    if (cVar.f8338f == null) {
                        cVar.f8334b = false;
                        cVar.f8333a = true;
                        return cVar;
                    }
                    if (cVar.f8337e == null) {
                        cVar.f8334b = true;
                        cVar.f8333a = true;
                        return cVar;
                    }
                }
            }
        } else {
            if (xVar == null && cVar.f8336d == 0) {
                cVar.f8334b = true;
                cVar.f8333a = true;
                return cVar;
            }
            if (xVar2 == null && cVar.f8335c == 0) {
                cVar.f8334b = false;
                cVar.f8333a = true;
            }
        }
        return cVar;
    }

    @Override // androidx.transition.AbstractC0542k
    public String[] N() {
        return f8320q1;
    }

    @Override // androidx.transition.AbstractC0542k
    public boolean P(x xVar, x xVar2) {
        if (xVar == null && xVar2 == null) {
            return false;
        }
        if (xVar != null && xVar2 != null && xVar2.f8466a.containsKey("android:visibility:visibility") != xVar.f8466a.containsKey("android:visibility:visibility")) {
            return false;
        }
        c p02 = p0(xVar, xVar2);
        return p02.f8333a && (p02.f8335c == 0 || p02.f8336d == 0);
    }

    @Override // androidx.transition.AbstractC0542k
    public void g(x xVar) {
        o0(xVar);
    }

    @Override // androidx.transition.AbstractC0542k
    public void k(x xVar) {
        o0(xVar);
    }

    public abstract Animator q0(ViewGroup viewGroup, View view, x xVar, x xVar2);

    public Animator r0(ViewGroup viewGroup, x xVar, int i5, x xVar2, int i6) {
        if ((this.f8321p1 & 1) != 1 || xVar2 == null) {
            return null;
        }
        if (xVar == null) {
            View view = (View) xVar2.f8467b.getParent();
            if (p0(A(view, false), O(view, false)).f8333a) {
                return null;
            }
        }
        return q0(viewGroup, xVar2.f8467b, xVar, xVar2);
    }

    public abstract Animator s0(ViewGroup viewGroup, View view, x xVar, x xVar2);

    @Override // androidx.transition.AbstractC0542k
    public Animator t(ViewGroup viewGroup, x xVar, x xVar2) {
        c p02 = p0(xVar, xVar2);
        if (!p02.f8333a) {
            return null;
        }
        if (p02.f8337e == null && p02.f8338f == null) {
            return null;
        }
        return p02.f8334b ? r0(viewGroup, xVar, p02.f8335c, xVar2, p02.f8336d) : t0(viewGroup, xVar, p02.f8335c, xVar2, p02.f8336d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0083, code lost:
    
        if (r9.f8408Z0 != false) goto L44;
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

    public void u0(int i5) {
        if ((i5 & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.f8321p1 = i5;
    }
}
