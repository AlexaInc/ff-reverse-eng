package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import s.InterfaceC2355e;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class H implements View.OnAttachStateChangeListener, View.OnTouchListener {

    /* renamed from: a, reason: collision with root package name */
    private final float f4870a;

    /* renamed from: b, reason: collision with root package name */
    private final int f4871b;

    /* renamed from: c, reason: collision with root package name */
    private final int f4872c;

    /* renamed from: d, reason: collision with root package name */
    final View f4873d;

    /* renamed from: e, reason: collision with root package name */
    private Runnable f4874e;

    /* renamed from: f, reason: collision with root package name */
    private Runnable f4875f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f4876g;

    /* renamed from: h, reason: collision with root package name */
    private int f4877h;

    /* renamed from: i, reason: collision with root package name */
    private final int[] f4878i = new int[2];

    private class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = H.this.f4873d.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            H.this.e();
        }
    }

    public H(View view) {
        this.f4873d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f4870a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f4871b = tapTimeout;
        this.f4872c = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    private void a() {
        Runnable runnable = this.f4875f;
        if (runnable != null) {
            this.f4873d.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f4874e;
        if (runnable2 != null) {
            this.f4873d.removeCallbacks(runnable2);
        }
    }

    private boolean f(MotionEvent motionEvent) {
        F f5;
        View view = this.f4873d;
        InterfaceC2355e b5 = b();
        if (b5 != null && b5.a() && (f5 = (F) b5.j()) != null && f5.isShown()) {
            MotionEvent obtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
            i(view, obtainNoHistory);
            j(f5, obtainNoHistory);
            boolean e5 = f5.e(obtainNoHistory, this.f4877h);
            obtainNoHistory.recycle();
            int actionMasked = motionEvent.getActionMasked();
            boolean z5 = (actionMasked == 1 || actionMasked == 3) ? false : true;
            if (e5 && z5) {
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
            android.view.View r0 = r5.f4873d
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
            int r1 = r5.f4877h
            int r1 = r6.findPointerIndex(r1)
            if (r1 < 0) goto L6d
            float r4 = r6.getX(r1)
            float r6 = r6.getY(r1)
            float r1 = r5.f4870a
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
            r5.f4877h = r6
            java.lang.Runnable r6 = r5.f4874e
            if (r6 != 0) goto L52
            androidx.appcompat.widget.H$a r6 = new androidx.appcompat.widget.H$a
            r6.<init>()
            r5.f4874e = r6
        L52:
            java.lang.Runnable r6 = r5.f4874e
            int r1 = r5.f4871b
            long r3 = (long) r1
            r0.postDelayed(r6, r3)
            java.lang.Runnable r6 = r5.f4875f
            if (r6 != 0) goto L65
            androidx.appcompat.widget.H$b r6 = new androidx.appcompat.widget.H$b
            r6.<init>()
            r5.f4875f = r6
        L65:
            java.lang.Runnable r6 = r5.f4875f
            int r1 = r5.f4872c
            long r3 = (long) r1
            r0.postDelayed(r6, r3)
        L6d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.H.g(android.view.MotionEvent):boolean");
    }

    private static boolean h(View view, float f5, float f6, float f7) {
        float f8 = -f7;
        return f5 >= f8 && f6 >= f8 && f5 < ((float) (view.getRight() - view.getLeft())) + f7 && f6 < ((float) (view.getBottom() - view.getTop())) + f7;
    }

    private boolean i(View view, MotionEvent motionEvent) {
        view.getLocationOnScreen(this.f4878i);
        motionEvent.offsetLocation(r0[0], r0[1]);
        return true;
    }

    private boolean j(View view, MotionEvent motionEvent) {
        view.getLocationOnScreen(this.f4878i);
        motionEvent.offsetLocation(-r0[0], -r0[1]);
        return true;
    }

    public abstract InterfaceC2355e b();

    protected abstract boolean c();

    protected boolean d() {
        InterfaceC2355e b5 = b();
        if (b5 == null || !b5.a()) {
            return true;
        }
        b5.dismiss();
        return true;
    }

    void e() {
        a();
        View view = this.f4873d;
        if (view.isEnabled() && !view.isLongClickable() && c()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long uptimeMillis = SystemClock.uptimeMillis();
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(obtain);
            obtain.recycle();
            this.f4876g = true;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z5;
        boolean z6 = this.f4876g;
        if (z6) {
            z5 = f(motionEvent) || !d();
        } else {
            z5 = g(motionEvent) && c();
            if (z5) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f4873d.onTouchEvent(obtain);
                obtain.recycle();
            }
        }
        this.f4876g = z5;
        return z5 || z6;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f4876g = false;
        this.f4877h = -1;
        Runnable runnable = this.f4874e;
        if (runnable != null) {
            this.f4873d.removeCallbacks(runnable);
        }
    }
}
