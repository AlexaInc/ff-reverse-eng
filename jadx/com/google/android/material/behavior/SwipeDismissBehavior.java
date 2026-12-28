package com.google.android.material.behavior;

import W.X;
import X.I;
import X.L;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import b0.C0550c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.c {

    /* renamed from: a, reason: collision with root package name */
    C0550c f16982a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f16983b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f16984c;

    /* renamed from: e, reason: collision with root package name */
    private boolean f16986e;

    /* renamed from: d, reason: collision with root package name */
    private float f16985d = 0.0f;

    /* renamed from: f, reason: collision with root package name */
    int f16987f = 2;

    /* renamed from: g, reason: collision with root package name */
    float f16988g = 0.5f;

    /* renamed from: h, reason: collision with root package name */
    float f16989h = 0.0f;

    /* renamed from: i, reason: collision with root package name */
    float f16990i = 0.5f;

    /* renamed from: j, reason: collision with root package name */
    private final C0550c.AbstractC0139c f16991j = new a();

    class a extends C0550c.AbstractC0139c {

        /* renamed from: a, reason: collision with root package name */
        private int f16992a;

        /* renamed from: b, reason: collision with root package name */
        private int f16993b = -1;

        a() {
        }

        private boolean n(View view, float f5) {
            if (f5 == 0.0f) {
                return Math.abs(view.getLeft() - this.f16992a) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.f16988g);
            }
            boolean z5 = X.C(view) == 1;
            int i5 = SwipeDismissBehavior.this.f16987f;
            if (i5 == 2) {
                return true;
            }
            if (i5 == 0) {
                return z5 ? f5 < 0.0f : f5 > 0.0f;
            }
            if (i5 == 1) {
                if (z5) {
                    return f5 > 0.0f;
                }
                if (f5 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        @Override // b0.C0550c.AbstractC0139c
        public int a(View view, int i5, int i6) {
            int width;
            int width2;
            int width3;
            boolean z5 = X.C(view) == 1;
            int i7 = SwipeDismissBehavior.this.f16987f;
            if (i7 == 0) {
                if (z5) {
                    width = this.f16992a - view.getWidth();
                    width2 = this.f16992a;
                } else {
                    width = this.f16992a;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i7 != 1) {
                width = this.f16992a - view.getWidth();
                width2 = view.getWidth() + this.f16992a;
            } else if (z5) {
                width = this.f16992a;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.f16992a - view.getWidth();
                width2 = this.f16992a;
            }
            return SwipeDismissBehavior.H(width, i5, width2);
        }

        @Override // b0.C0550c.AbstractC0139c
        public int b(View view, int i5, int i6) {
            return view.getTop();
        }

        @Override // b0.C0550c.AbstractC0139c
        public int d(View view) {
            return view.getWidth();
        }

        @Override // b0.C0550c.AbstractC0139c
        public void i(View view, int i5) {
            this.f16993b = i5;
            this.f16992a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                SwipeDismissBehavior.this.f16984c = true;
                parent.requestDisallowInterceptTouchEvent(true);
                SwipeDismissBehavior.this.f16984c = false;
            }
        }

        @Override // b0.C0550c.AbstractC0139c
        public void j(int i5) {
            SwipeDismissBehavior.this.getClass();
        }

        @Override // b0.C0550c.AbstractC0139c
        public void k(View view, int i5, int i6, int i7, int i8) {
            float width = view.getWidth() * SwipeDismissBehavior.this.f16989h;
            float width2 = view.getWidth() * SwipeDismissBehavior.this.f16990i;
            float abs = Math.abs(i5 - this.f16992a);
            if (abs <= width) {
                view.setAlpha(1.0f);
            } else if (abs >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.G(0.0f, 1.0f - SwipeDismissBehavior.J(width, width2, abs), 1.0f));
            }
        }

        @Override // b0.C0550c.AbstractC0139c
        public void l(View view, float f5, float f6) {
            int i5;
            boolean z5;
            this.f16993b = -1;
            int width = view.getWidth();
            if (n(view, f5)) {
                if (f5 >= 0.0f) {
                    int left = view.getLeft();
                    int i6 = this.f16992a;
                    if (left >= i6) {
                        i5 = i6 + width;
                        z5 = true;
                    }
                }
                i5 = this.f16992a - width;
                z5 = true;
            } else {
                i5 = this.f16992a;
                z5 = false;
            }
            if (SwipeDismissBehavior.this.f16982a.F(i5, view.getTop())) {
                X.g0(view, new c(view, z5));
            } else if (z5) {
                SwipeDismissBehavior.this.getClass();
            }
        }

        @Override // b0.C0550c.AbstractC0139c
        public boolean m(View view, int i5) {
            int i6 = this.f16993b;
            return (i6 == -1 || i6 == i5) && SwipeDismissBehavior.this.F(view);
        }
    }

    class b implements L {
        b() {
        }

        @Override // X.L
        public boolean a(View view, L.a aVar) {
            if (!SwipeDismissBehavior.this.F(view)) {
                return false;
            }
            boolean z5 = X.C(view) == 1;
            int i5 = SwipeDismissBehavior.this.f16987f;
            X.Y(view, (!(i5 == 0 && z5) && (i5 != 1 || z5)) ? view.getWidth() : -view.getWidth());
            view.setAlpha(0.0f);
            SwipeDismissBehavior.this.getClass();
            return true;
        }
    }

    private class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final View f16996a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f16997b;

        c(View view, boolean z5) {
            this.f16996a = view;
            this.f16997b = z5;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0550c c0550c = SwipeDismissBehavior.this.f16982a;
            if (c0550c != null && c0550c.k(true)) {
                X.g0(this.f16996a, this);
            } else if (this.f16997b) {
                SwipeDismissBehavior.this.getClass();
            }
        }
    }

    static float G(float f5, float f6, float f7) {
        return Math.min(Math.max(f5, f6), f7);
    }

    static int H(int i5, int i6, int i7) {
        return Math.min(Math.max(i5, i6), i7);
    }

    private void I(ViewGroup viewGroup) {
        if (this.f16982a == null) {
            this.f16982a = this.f16986e ? C0550c.l(viewGroup, this.f16985d, this.f16991j) : C0550c.m(viewGroup, this.f16991j);
        }
    }

    static float J(float f5, float f6, float f7) {
        return (f7 - f5) / (f6 - f5);
    }

    private void N(View view) {
        X.i0(view, 1048576);
        if (F(view)) {
            X.k0(view, I.a.f3369y, null, new b());
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (this.f16982a == null) {
            return false;
        }
        if (this.f16984c && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f16982a.z(motionEvent);
        return true;
    }

    public boolean F(View view) {
        return true;
    }

    public void K(float f5) {
        this.f16990i = G(0.0f, f5, 1.0f);
    }

    public void L(float f5) {
        this.f16989h = G(0.0f, f5, 1.0f);
    }

    public void M(int i5) {
        this.f16987f = i5;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z5 = this.f16983b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            z5 = coordinatorLayout.B(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f16983b = z5;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f16983b = false;
        }
        if (z5) {
            I(coordinatorLayout);
            if (!this.f16984c && this.f16982a.G(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i5) {
        boolean l5 = super.l(coordinatorLayout, view, i5);
        if (X.A(view) == 0) {
            X.x0(view, 1);
            N(view);
        }
        return l5;
    }
}
