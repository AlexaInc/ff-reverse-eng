package com.google.android.material.appbar;

import W.X;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class e extends g {

    /* renamed from: d, reason: collision with root package name */
    private Runnable f16915d;

    /* renamed from: e, reason: collision with root package name */
    OverScroller f16916e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f16917f;

    /* renamed from: g, reason: collision with root package name */
    private int f16918g;

    /* renamed from: h, reason: collision with root package name */
    private int f16919h;

    /* renamed from: i, reason: collision with root package name */
    private int f16920i;

    /* renamed from: j, reason: collision with root package name */
    private VelocityTracker f16921j;

    private class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final CoordinatorLayout f16922a;

        /* renamed from: b, reason: collision with root package name */
        private final View f16923b;

        a(CoordinatorLayout coordinatorLayout, View view) {
            this.f16922a = coordinatorLayout;
            this.f16923b = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.f16923b == null || (overScroller = e.this.f16916e) == null) {
                return;
            }
            if (!overScroller.computeScrollOffset()) {
                e.this.N(this.f16922a, this.f16923b);
                return;
            }
            e eVar = e.this;
            eVar.P(this.f16922a, this.f16923b, eVar.f16916e.getCurrY());
            X.g0(this.f16923b, this);
        }
    }

    public e() {
        this.f16918g = -1;
        this.f16920i = -1;
    }

    private void I() {
        if (this.f16921j == null) {
            this.f16921j = VelocityTracker.obtain();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007a  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean D(androidx.coordinatorlayout.widget.CoordinatorLayout r10, android.view.View r11, android.view.MotionEvent r12) {
        /*
            r9 = this;
            int r1 = r12.getActionMasked()
            r6 = -1
            r7 = 1
            r8 = 0
            if (r1 == r7) goto L4d
            r3 = 2
            if (r1 == r3) goto L2d
            r2 = 3
            if (r1 == r2) goto L71
            r2 = 6
            if (r1 == r2) goto L13
            goto L4b
        L13:
            int r1 = r12.getActionIndex()
            if (r1 != 0) goto L1b
            r1 = 1
            goto L1c
        L1b:
            r1 = 0
        L1c:
            int r2 = r12.getPointerId(r1)
            r9.f16918g = r2
            float r1 = r12.getY(r1)
            r2 = 1056964608(0x3f000000, float:0.5)
            float r1 = r1 + r2
            int r1 = (int) r1
            r9.f16919h = r1
            goto L4b
        L2d:
            int r1 = r9.f16918g
            int r1 = r12.findPointerIndex(r1)
            if (r1 != r6) goto L36
            return r8
        L36:
            float r1 = r12.getY(r1)
            int r1 = (int) r1
            int r3 = r9.f16919h
            int r3 = r3 - r1
            r9.f16919h = r1
            int r4 = r9.K(r11)
            r5 = 0
            r0 = r9
            r1 = r10
            r2 = r11
            r0.O(r1, r2, r3, r4, r5)
        L4b:
            r1 = 0
            goto L80
        L4d:
            android.view.VelocityTracker r1 = r9.f16921j
            if (r1 == 0) goto L71
            r1.addMovement(r12)
            android.view.VelocityTracker r1 = r9.f16921j
            r3 = 1000(0x3e8, float:1.401E-42)
            r1.computeCurrentVelocity(r3)
            android.view.VelocityTracker r1 = r9.f16921j
            int r3 = r9.f16918g
            float r5 = r1.getYVelocity(r3)
            int r1 = r9.L(r11)
            int r3 = -r1
            r4 = 0
            r0 = r9
            r1 = r10
            r2 = r11
            r0.J(r1, r2, r3, r4, r5)
            r1 = 1
            goto L72
        L71:
            r1 = 0
        L72:
            r9.f16917f = r8
            r9.f16918g = r6
            android.view.VelocityTracker r2 = r9.f16921j
            if (r2 == 0) goto L80
            r2.recycle()
            r2 = 0
            r9.f16921j = r2
        L80:
            android.view.VelocityTracker r2 = r9.f16921j
            if (r2 == 0) goto L87
            r2.addMovement(r12)
        L87:
            boolean r2 = r9.f16917f
            if (r2 != 0) goto L8f
            if (r1 == 0) goto L8e
            goto L8f
        L8e:
            return r8
        L8f:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.e.D(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    abstract boolean H(View view);

    final boolean J(CoordinatorLayout coordinatorLayout, View view, int i5, int i6, float f5) {
        Runnable runnable = this.f16915d;
        if (runnable != null) {
            view.removeCallbacks(runnable);
            this.f16915d = null;
        }
        if (this.f16916e == null) {
            this.f16916e = new OverScroller(view.getContext());
        }
        this.f16916e.fling(0, E(), 0, Math.round(f5), 0, 0, i5, i6);
        if (!this.f16916e.computeScrollOffset()) {
            N(coordinatorLayout, view);
            return false;
        }
        a aVar = new a(coordinatorLayout, view);
        this.f16915d = aVar;
        X.g0(view, aVar);
        return true;
    }

    abstract int K(View view);

    abstract int L(View view);

    abstract int M();

    abstract void N(CoordinatorLayout coordinatorLayout, View view);

    final int O(CoordinatorLayout coordinatorLayout, View view, int i5, int i6, int i7) {
        return Q(coordinatorLayout, view, M() - i5, i6, i7);
    }

    int P(CoordinatorLayout coordinatorLayout, View view, int i5) {
        return Q(coordinatorLayout, view, i5, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    abstract int Q(CoordinatorLayout coordinatorLayout, View view, int i5, int i6, int i7);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int findPointerIndex;
        if (this.f16920i < 0) {
            this.f16920i = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f16917f) {
            int i5 = this.f16918g;
            if (i5 == -1 || (findPointerIndex = motionEvent.findPointerIndex(i5)) == -1) {
                return false;
            }
            int y5 = (int) motionEvent.getY(findPointerIndex);
            if (Math.abs(y5 - this.f16919h) > this.f16920i) {
                this.f16919h = y5;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f16918g = -1;
            int x5 = (int) motionEvent.getX();
            int y6 = (int) motionEvent.getY();
            boolean z5 = H(view) && coordinatorLayout.B(view, x5, y6);
            this.f16917f = z5;
            if (z5) {
                this.f16919h = y6;
                this.f16918g = motionEvent.getPointerId(0);
                I();
                OverScroller overScroller = this.f16916e;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f16916e.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f16921j;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    public e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16918g = -1;
        this.f16920i = -1;
    }
}
