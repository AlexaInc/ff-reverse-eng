package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class H implements android.view.View.OnAttachStateChangeListener, android.view.View.OnTouchListener {

    /* renamed from: a, reason: collision with root package name */
    private final float f7813a;

    /* renamed from: b, reason: collision with root package name */
    private final int f7814b;

    /* renamed from: c, reason: collision with root package name */
    private final int f7815c;

    /* renamed from: d, reason: collision with root package name */
    final android.view.View f7816d;

    /* renamed from: e, reason: collision with root package name */
    private java.lang.Runnable f7817e;

    /* renamed from: f, reason: collision with root package name */
    private java.lang.Runnable f7818f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f7819g;

    /* renamed from: h, reason: collision with root package name */
    private int f7820h;

    /* renamed from: i, reason: collision with root package name */
    private final int[] f7821i = new int[2];

    private class a implements java.lang.Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            android.view.ViewParent parent = androidx.appcompat.widget.H.this.f7816d.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    private class b implements java.lang.Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            androidx.appcompat.widget.H.this.e();
        }
    }

    public H(android.view.View view) {
        this.f7816d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f7813a = android.view.ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = android.view.ViewConfiguration.getTapTimeout();
        this.f7814b = tapTimeout;
        this.f7815c = (tapTimeout + android.view.ViewConfiguration.getLongPressTimeout()) / 2;
    }

    private void a() {
        java.lang.Runnable runnable = this.f7818f;
        if (runnable != null) {
            this.f7816d.removeCallbacks(runnable);
        }
        java.lang.Runnable runnable2 = this.f7817e;
        if (runnable2 != null) {
            this.f7816d.removeCallbacks(runnable2);
        }
    }

    private boolean f(android.view.MotionEvent motionEvent) {
        androidx.appcompat.widget.F f9;
        android.view.View view = this.f7816d;
        s.InterfaceC3211e b9 = b();
        if (b9 != null && b9.a() && (f9 = (androidx.appcompat.widget.F) b9.j()) != null && f9.isShown()) {
            android.view.MotionEvent obtainNoHistory = android.view.MotionEvent.obtainNoHistory(motionEvent);
            i(view, obtainNoHistory);
            j(f9, obtainNoHistory);
            boolean e9 = f9.e(obtainNoHistory, this.f7820h);
            obtainNoHistory.recycle();
            int actionMasked = motionEvent.getActionMasked();
            boolean z9 = (actionMasked == 1 || actionMasked == 3) ? false : true;
            if (e9 && z9) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0017, code lost:
    
        if (r1 != 3) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean g(android.view.MotionEvent r6) {
        /*
            r5 = this;
            android.view.View r0 = r5.f7816d
            boolean r1 = r0.isEnabled()
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            int r1 = r6.getActionMasked()
            if (r1 == 0) goto L41
            r3 = 1
            if (r1 == r3) goto L3d
            r4 = 2
            if (r1 == r4) goto L1a
            r6 = 3
            if (r1 == r6) goto L3d
            goto L6d
        L1a:
            int r1 = r5.f7820h
            int r1 = r6.findPointerIndex(r1)
            if (r1 < 0) goto L6d
            float r4 = r6.getX(r1)
            float r6 = r6.getY(r1)
            float r1 = r5.f7813a
            boolean r6 = h(r0, r4, r6, r1)
            if (r6 != 0) goto L6d
            r5.a()
            android.view.ViewParent r6 = r0.getParent()
            r6.requestDisallowInterceptTouchEvent(r3)
            return r3
        L3d:
            r5.a()
            goto L6d
        L41:
            int r6 = r6.getPointerId(r2)
            r5.f7820h = r6
            java.lang.Runnable r6 = r5.f7817e
            if (r6 != 0) goto L52
            androidx.appcompat.widget.H$a r6 = new androidx.appcompat.widget.H$a
            r6.<init>()
            r5.f7817e = r6
        L52:
            java.lang.Runnable r6 = r5.f7817e
            int r1 = r5.f7814b
            long r3 = (long) r1
            r0.postDelayed(r6, r3)
            java.lang.Runnable r6 = r5.f7818f
            if (r6 != 0) goto L65
            androidx.appcompat.widget.H$b r6 = new androidx.appcompat.widget.H$b
            r6.<init>()
            r5.f7818f = r6
        L65:
            java.lang.Runnable r6 = r5.f7818f
            int r1 = r5.f7815c
            long r3 = (long) r1
            r0.postDelayed(r6, r3)
        L6d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.H.g(android.view.MotionEvent):boolean");
    }

    private static boolean h(android.view.View view, float f9, float f10, float f11) {
        float f12 = -f11;
        return f9 >= f12 && f10 >= f12 && f9 < ((float) (view.getRight() - view.getLeft())) + f11 && f10 < ((float) (view.getBottom() - view.getTop())) + f11;
    }

    private boolean i(android.view.View view, android.view.MotionEvent motionEvent) {
        view.getLocationOnScreen(this.f7821i);
        motionEvent.offsetLocation(r0[0], r0[1]);
        return true;
    }

    private boolean j(android.view.View view, android.view.MotionEvent motionEvent) {
        view.getLocationOnScreen(this.f7821i);
        motionEvent.offsetLocation(-r0[0], -r0[1]);
        return true;
    }

    public abstract s.InterfaceC3211e b();

    protected abstract boolean c();

    protected boolean d() {
        s.InterfaceC3211e b9 = b();
        if (b9 == null || !b9.a()) {
            return true;
        }
        b9.dismiss();
        return true;
    }

    void e() {
        a();
        android.view.View view = this.f7816d;
        if (view.isEnabled() && !view.isLongClickable() && c()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long uptimeMillis = android.os.SystemClock.uptimeMillis();
            android.view.MotionEvent obtain = android.view.MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(obtain);
            obtain.recycle();
            this.f7819g = true;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(android.view.View view, android.view.MotionEvent motionEvent) {
        boolean z9;
        boolean z10 = this.f7819g;
        if (z10) {
            z9 = f(motionEvent) || !d();
        } else {
            z9 = g(motionEvent) && c();
            if (z9) {
                long uptimeMillis = android.os.SystemClock.uptimeMillis();
                android.view.MotionEvent obtain = android.view.MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f7816d.onTouchEvent(obtain);
                obtain.recycle();
            }
        }
        this.f7819g = z9;
        return z9 || z10;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(android.view.View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(android.view.View view) {
        this.f7819g = false;
        this.f7820h = -1;
        java.lang.Runnable runnable = this.f7817e;
        if (runnable != null) {
            this.f7816d.removeCallbacks(runnable);
        }
    }
}
