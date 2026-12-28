package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
class e0 implements android.view.View.OnAttachStateChangeListener, android.view.View.OnHoverListener, android.view.View.OnLongClickListener {

    /* renamed from: k, reason: collision with root package name */
    private static androidx.appcompat.widget.e0 f8177k;

    /* renamed from: l, reason: collision with root package name */
    private static androidx.appcompat.widget.e0 f8178l;

    /* renamed from: a, reason: collision with root package name */
    private final android.view.View f8179a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.CharSequence f8180b;

    /* renamed from: c, reason: collision with root package name */
    private final int f8181c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.Runnable f8182d = new java.lang.Runnable() { // from class: androidx.appcompat.widget.c0
        @Override // java.lang.Runnable
        public final void run() {
            androidx.appcompat.widget.e0.this.h(false);
        }
    };

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.Runnable f8183e = new java.lang.Runnable() { // from class: androidx.appcompat.widget.d0
        @Override // java.lang.Runnable
        public final void run() {
            androidx.appcompat.widget.e0.this.d();
        }
    };

    /* renamed from: f, reason: collision with root package name */
    private int f8184f;

    /* renamed from: g, reason: collision with root package name */
    private int f8185g;

    /* renamed from: h, reason: collision with root package name */
    private androidx.appcompat.widget.f0 f8186h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f8187i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f8188j;

    private e0(android.view.View view, java.lang.CharSequence charSequence) {
        this.f8179a = view;
        this.f8180b = charSequence;
        this.f8181c = W.AbstractC0661a0.g(android.view.ViewConfiguration.get(view.getContext()));
        c();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    private void b() {
        this.f8179a.removeCallbacks(this.f8182d);
    }

    private void c() {
        this.f8188j = true;
    }

    private void e() {
        this.f8179a.postDelayed(this.f8182d, android.view.ViewConfiguration.getLongPressTimeout());
    }

    private static void f(androidx.appcompat.widget.e0 e0Var) {
        androidx.appcompat.widget.e0 e0Var2 = f8177k;
        if (e0Var2 != null) {
            e0Var2.b();
        }
        f8177k = e0Var;
        if (e0Var != null) {
            e0Var.e();
        }
    }

    public static void g(android.view.View view, java.lang.CharSequence charSequence) {
        androidx.appcompat.widget.e0 e0Var = f8177k;
        if (e0Var != null && e0Var.f8179a == view) {
            f(null);
        }
        if (!android.text.TextUtils.isEmpty(charSequence)) {
            new androidx.appcompat.widget.e0(view, charSequence);
            return;
        }
        androidx.appcompat.widget.e0 e0Var2 = f8178l;
        if (e0Var2 != null && e0Var2.f8179a == view) {
            e0Var2.d();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    private boolean i(android.view.MotionEvent motionEvent) {
        int x9 = (int) motionEvent.getX();
        int y9 = (int) motionEvent.getY();
        if (!this.f8188j && java.lang.Math.abs(x9 - this.f8184f) <= this.f8181c && java.lang.Math.abs(y9 - this.f8185g) <= this.f8181c) {
            return false;
        }
        this.f8184f = x9;
        this.f8185g = y9;
        this.f8188j = false;
        return true;
    }

    void d() {
        if (f8178l == this) {
            f8178l = null;
            androidx.appcompat.widget.f0 f0Var = this.f8186h;
            if (f0Var != null) {
                f0Var.c();
                this.f8186h = null;
                c();
                this.f8179a.removeOnAttachStateChangeListener(this);
            } else {
                android.util.Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f8177k == this) {
            f(null);
        }
        this.f8179a.removeCallbacks(this.f8183e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(boolean z9) {
        long longPressTimeout;
        long j9;
        long j10;
        if (this.f8179a.isAttachedToWindow()) {
            f(null);
            androidx.appcompat.widget.e0 e0Var = f8178l;
            if (e0Var != null) {
                e0Var.d();
            }
            f8178l = this;
            this.f8187i = z9;
            androidx.appcompat.widget.f0 f0Var = new androidx.appcompat.widget.f0(this.f8179a.getContext());
            this.f8186h = f0Var;
            f0Var.e(this.f8179a, this.f8184f, this.f8185g, this.f8187i, this.f8180b);
            this.f8179a.addOnAttachStateChangeListener(this);
            if (this.f8187i) {
                j10 = 2500;
            } else {
                if ((W.X.M(this.f8179a) & 1) == 1) {
                    longPressTimeout = android.view.ViewConfiguration.getLongPressTimeout();
                    j9 = 3000;
                } else {
                    longPressTimeout = android.view.ViewConfiguration.getLongPressTimeout();
                    j9 = 15000;
                }
                j10 = j9 - longPressTimeout;
            }
            this.f8179a.removeCallbacks(this.f8183e);
            this.f8179a.postDelayed(this.f8183e, j10);
        }
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(android.view.View view, android.view.MotionEvent motionEvent) {
        if (this.f8186h != null && this.f8187i) {
            return false;
        }
        android.view.accessibility.AccessibilityManager accessibilityManager = (android.view.accessibility.AccessibilityManager) this.f8179a.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                c();
                d();
            }
        } else if (this.f8179a.isEnabled() && this.f8186h == null && i(motionEvent)) {
            f(this);
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(android.view.View view) {
        this.f8184f = view.getWidth() / 2;
        this.f8185g = view.getHeight() / 2;
        h(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(android.view.View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(android.view.View view) {
        d();
    }
}
