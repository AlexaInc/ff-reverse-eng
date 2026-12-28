package com.google.android.material.appbar;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class e extends com.google.android.material.appbar.g {

    /* renamed from: d, reason: collision with root package name */
    private java.lang.Runnable f19998d;

    /* renamed from: e, reason: collision with root package name */
    android.widget.OverScroller f19999e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f20000f;

    /* renamed from: g, reason: collision with root package name */
    private int f20001g;

    /* renamed from: h, reason: collision with root package name */
    private int f20002h;

    /* renamed from: i, reason: collision with root package name */
    private int f20003i;

    /* renamed from: j, reason: collision with root package name */
    private android.view.VelocityTracker f20004j;

    private class a implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final androidx.coordinatorlayout.widget.CoordinatorLayout f20005a;

        /* renamed from: b, reason: collision with root package name */
        private final android.view.View f20006b;

        a(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view) {
            this.f20005a = coordinatorLayout;
            this.f20006b = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            android.widget.OverScroller overScroller;
            if (this.f20006b == null || (overScroller = com.google.android.material.appbar.e.this.f19999e) == null) {
                return;
            }
            if (!overScroller.computeScrollOffset()) {
                com.google.android.material.appbar.e.this.N(this.f20005a, this.f20006b);
                return;
            }
            com.google.android.material.appbar.e eVar = com.google.android.material.appbar.e.this;
            eVar.P(this.f20005a, this.f20006b, eVar.f19999e.getCurrY());
            W.X.g0(this.f20006b, this);
        }
    }

    public e() {
        this.f20001g = -1;
        this.f20003i = -1;
    }

    private void I() {
        if (this.f20004j == null) {
            this.f20004j = android.view.VelocityTracker.obtain();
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
            r9.f20001g = r2
            float r1 = r12.getY(r1)
            r2 = 1056964608(0x3f000000, float:0.5)
            float r1 = r1 + r2
            int r1 = (int) r1
            r9.f20002h = r1
            goto L4b
        L2d:
            int r1 = r9.f20001g
            int r1 = r12.findPointerIndex(r1)
            if (r1 != r6) goto L36
            return r8
        L36:
            float r1 = r12.getY(r1)
            int r1 = (int) r1
            int r3 = r9.f20002h
            int r3 = r3 - r1
            r9.f20002h = r1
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
            android.view.VelocityTracker r1 = r9.f20004j
            if (r1 == 0) goto L71
            r1.addMovement(r12)
            android.view.VelocityTracker r1 = r9.f20004j
            r3 = 1000(0x3e8, float:1.401E-42)
            r1.computeCurrentVelocity(r3)
            android.view.VelocityTracker r1 = r9.f20004j
            int r3 = r9.f20001g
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
            r9.f20000f = r8
            r9.f20001g = r6
            android.view.VelocityTracker r2 = r9.f20004j
            if (r2 == 0) goto L80
            r2.recycle()
            r2 = 0
            r9.f20004j = r2
        L80:
            android.view.VelocityTracker r2 = r9.f20004j
            if (r2 == 0) goto L87
            r2.addMovement(r12)
        L87:
            boolean r2 = r9.f20000f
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

    abstract boolean H(android.view.View view);

    final boolean J(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, int i9, int i10, float f9) {
        java.lang.Runnable runnable = this.f19998d;
        if (runnable != null) {
            view.removeCallbacks(runnable);
            this.f19998d = null;
        }
        if (this.f19999e == null) {
            this.f19999e = new android.widget.OverScroller(view.getContext());
        }
        this.f19999e.fling(0, E(), 0, java.lang.Math.round(f9), 0, 0, i9, i10);
        if (!this.f19999e.computeScrollOffset()) {
            N(coordinatorLayout, view);
            return false;
        }
        com.google.android.material.appbar.e.a aVar = new com.google.android.material.appbar.e.a(coordinatorLayout, view);
        this.f19998d = aVar;
        W.X.g0(view, aVar);
        return true;
    }

    abstract int K(android.view.View view);

    abstract int L(android.view.View view);

    abstract int M();

    abstract void N(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view);

    final int O(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, int i9, int i10, int i11) {
        return Q(coordinatorLayout, view, M() - i9, i10, i11);
    }

    int P(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, int i9) {
        return Q(coordinatorLayout, view, i9, Integer.MIN_VALUE, com.google.protobuf.Reader.READ_DONE);
    }

    abstract int Q(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, int i9, int i10, int i11);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.MotionEvent motionEvent) {
        int findPointerIndex;
        if (this.f20003i < 0) {
            this.f20003i = android.view.ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f20000f) {
            int i9 = this.f20001g;
            if (i9 == -1 || (findPointerIndex = motionEvent.findPointerIndex(i9)) == -1) {
                return false;
            }
            int y9 = (int) motionEvent.getY(findPointerIndex);
            if (java.lang.Math.abs(y9 - this.f20002h) > this.f20003i) {
                this.f20002h = y9;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f20001g = -1;
            int x9 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            boolean z9 = H(view) && coordinatorLayout.B(view, x9, y10);
            this.f20000f = z9;
            if (z9) {
                this.f20002h = y10;
                this.f20001g = motionEvent.getPointerId(0);
                I();
                android.widget.OverScroller overScroller = this.f19999e;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f19999e.abortAnimation();
                    return true;
                }
            }
        }
        android.view.VelocityTracker velocityTracker = this.f20004j;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    public e(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20001g = -1;
        this.f20003i = -1;
    }
}
