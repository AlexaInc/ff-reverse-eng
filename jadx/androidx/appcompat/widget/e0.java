package androidx.appcompat.widget;

import W.AbstractC0353a0;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class e0 implements View.OnAttachStateChangeListener, View.OnHoverListener, View.OnLongClickListener {

    /* renamed from: k, reason: collision with root package name */
    private static e0 f5234k;

    /* renamed from: l, reason: collision with root package name */
    private static e0 f5235l;

    /* renamed from: a, reason: collision with root package name */
    private final View f5236a;

    /* renamed from: b, reason: collision with root package name */
    private final CharSequence f5237b;

    /* renamed from: c, reason: collision with root package name */
    private final int f5238c;

    /* renamed from: d, reason: collision with root package name */
    private final Runnable f5239d = new Runnable() { // from class: androidx.appcompat.widget.c0
        @Override // java.lang.Runnable
        public final void run() {
            e0.this.h(false);
        }
    };

    /* renamed from: e, reason: collision with root package name */
    private final Runnable f5240e = new Runnable() { // from class: androidx.appcompat.widget.d0
        @Override // java.lang.Runnable
        public final void run() {
            e0.this.d();
        }
    };

    /* renamed from: f, reason: collision with root package name */
    private int f5241f;

    /* renamed from: g, reason: collision with root package name */
    private int f5242g;

    /* renamed from: h, reason: collision with root package name */
    private f0 f5243h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f5244i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f5245j;

    private e0(View view, CharSequence charSequence) {
        this.f5236a = view;
        this.f5237b = charSequence;
        this.f5238c = AbstractC0353a0.g(ViewConfiguration.get(view.getContext()));
        c();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    private void b() {
        this.f5236a.removeCallbacks(this.f5239d);
    }

    private void c() {
        this.f5245j = true;
    }

    private void e() {
        this.f5236a.postDelayed(this.f5239d, ViewConfiguration.getLongPressTimeout());
    }

    private static void f(e0 e0Var) {
        e0 e0Var2 = f5234k;
        if (e0Var2 != null) {
            e0Var2.b();
        }
        f5234k = e0Var;
        if (e0Var != null) {
            e0Var.e();
        }
    }

    public static void g(View view, CharSequence charSequence) {
        e0 e0Var = f5234k;
        if (e0Var != null && e0Var.f5236a == view) {
            f(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new e0(view, charSequence);
            return;
        }
        e0 e0Var2 = f5235l;
        if (e0Var2 != null && e0Var2.f5236a == view) {
            e0Var2.d();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    private boolean i(MotionEvent motionEvent) {
        int x5 = (int) motionEvent.getX();
        int y5 = (int) motionEvent.getY();
        if (!this.f5245j && Math.abs(x5 - this.f5241f) <= this.f5238c && Math.abs(y5 - this.f5242g) <= this.f5238c) {
            return false;
        }
        this.f5241f = x5;
        this.f5242g = y5;
        this.f5245j = false;
        return true;
    }

    void d() {
        if (f5235l == this) {
            f5235l = null;
            f0 f0Var = this.f5243h;
            if (f0Var != null) {
                f0Var.c();
                this.f5243h = null;
                c();
                this.f5236a.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f5234k == this) {
            f(null);
        }
        this.f5236a.removeCallbacks(this.f5240e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(boolean z5) {
        long longPressTimeout;
        long j5;
        long j6;
        if (this.f5236a.isAttachedToWindow()) {
            f(null);
            e0 e0Var = f5235l;
            if (e0Var != null) {
                e0Var.d();
            }
            f5235l = this;
            this.f5244i = z5;
            f0 f0Var = new f0(this.f5236a.getContext());
            this.f5243h = f0Var;
            f0Var.e(this.f5236a, this.f5241f, this.f5242g, this.f5244i, this.f5237b);
            this.f5236a.addOnAttachStateChangeListener(this);
            if (this.f5244i) {
                j6 = 2500;
            } else {
                if ((W.X.M(this.f5236a) & 1) == 1) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j5 = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j5 = 15000;
                }
                j6 = j5 - longPressTimeout;
            }
            this.f5236a.removeCallbacks(this.f5240e);
            this.f5236a.postDelayed(this.f5240e, j6);
        }
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f5243h != null && this.f5244i) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f5236a.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                c();
                d();
            }
        } else if (this.f5236a.isEnabled() && this.f5243h == null && i(motionEvent)) {
            f(this);
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f5241f = view.getWidth() / 2;
        this.f5242g = view.getHeight() / 2;
        h(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        d();
    }
}
