package com.google.android.material.timepicker;

/* loaded from: /home/user/ff_apk/classes.dex */
class ClockHandView extends android.view.View {

    /* renamed from: W0, reason: collision with root package name */
    private boolean f21160W0;

    /* renamed from: X0, reason: collision with root package name */
    private double f21161X0;

    /* renamed from: Y0, reason: collision with root package name */
    private int f21162Y0;

    /* renamed from: Z0, reason: collision with root package name */
    private int f21163Z0;

    /* renamed from: a, reason: collision with root package name */
    private final int f21164a;

    /* renamed from: b, reason: collision with root package name */
    private final android.animation.TimeInterpolator f21165b;

    /* renamed from: c, reason: collision with root package name */
    private final android.animation.ValueAnimator f21166c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f21167d;

    /* renamed from: e, reason: collision with root package name */
    private float f21168e;

    /* renamed from: f, reason: collision with root package name */
    private float f21169f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f21170g;

    /* renamed from: h, reason: collision with root package name */
    private final int f21171h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f21172i;

    /* renamed from: j, reason: collision with root package name */
    private final java.util.List f21173j;

    /* renamed from: k, reason: collision with root package name */
    private final int f21174k;

    /* renamed from: l, reason: collision with root package name */
    private final float f21175l;

    /* renamed from: v, reason: collision with root package name */
    private final android.graphics.Paint f21176v;

    /* renamed from: w, reason: collision with root package name */
    private final android.graphics.RectF f21177w;

    /* renamed from: x, reason: collision with root package name */
    private final int f21178x;

    /* renamed from: y, reason: collision with root package name */
    private float f21179y;

    class a extends android.animation.AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(android.animation.Animator animator) {
            animator.end();
        }
    }

    public interface b {
        void a(float f9, boolean z9);
    }

    public ClockHandView(android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, w4.AbstractC3365a.f31239x);
    }

    public static /* synthetic */ void a(com.google.android.material.timepicker.ClockHandView clockHandView, android.animation.ValueAnimator valueAnimator) {
        clockHandView.getClass();
        clockHandView.o(((java.lang.Float) valueAnimator.getAnimatedValue()).floatValue(), true);
    }

    private void c(float f9, float f10) {
        this.f21163Z0 = G4.a.a((float) (getWidth() / 2), (float) (getHeight() / 2), f9, f10) > ((float) h(2)) + com.google.android.material.internal.v.c(getContext(), 12) ? 1 : 2;
    }

    private void d(android.graphics.Canvas canvas) {
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float f9 = width;
        float h9 = h(this.f21163Z0);
        float cos = (((float) java.lang.Math.cos(this.f21161X0)) * h9) + f9;
        float f10 = height;
        float sin = (h9 * ((float) java.lang.Math.sin(this.f21161X0))) + f10;
        this.f21176v.setStrokeWidth(0.0f);
        canvas.drawCircle(cos, sin, this.f21174k, this.f21176v);
        double sin2 = java.lang.Math.sin(this.f21161X0);
        double cos2 = java.lang.Math.cos(this.f21161X0);
        this.f21176v.setStrokeWidth(this.f21178x);
        canvas.drawLine(f9, f10, width + ((int) (cos2 * r2)), height + ((int) (r2 * sin2)), this.f21176v);
        canvas.drawCircle(f9, f10, this.f21175l, this.f21176v);
    }

    private int f(float f9, float f10) {
        int degrees = (int) java.lang.Math.toDegrees(java.lang.Math.atan2(f10 - (getHeight() / 2), f9 - (getWidth() / 2)));
        int i9 = degrees + 90;
        return i9 < 0 ? degrees + 450 : i9;
    }

    private int h(int i9) {
        return i9 == 2 ? java.lang.Math.round(this.f21162Y0 * 0.66f) : this.f21162Y0;
    }

    private android.util.Pair j(float f9) {
        float g9 = g();
        if (java.lang.Math.abs(g9 - f9) > 180.0f) {
            if (g9 > 180.0f && f9 < 180.0f) {
                f9 += 360.0f;
            }
            if (g9 < 180.0f && f9 > 180.0f) {
                g9 += 360.0f;
            }
        }
        return new android.util.Pair(java.lang.Float.valueOf(g9), java.lang.Float.valueOf(f9));
    }

    private boolean k(float f9, float f10, boolean z9, boolean z10, boolean z11) {
        float f11 = f(f9, f10);
        boolean z12 = false;
        boolean z13 = g() != f11;
        if (z10 && z13) {
            return true;
        }
        if (!z13 && !z9) {
            return false;
        }
        if (z11 && this.f21167d) {
            z12 = true;
        }
        n(f11, z12);
        return true;
    }

    private void o(float f9, boolean z9) {
        float f10 = f9 % 360.0f;
        this.f21179y = f10;
        this.f21161X0 = java.lang.Math.toRadians(f10 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float h9 = h(this.f21163Z0);
        float cos = width + (((float) java.lang.Math.cos(this.f21161X0)) * h9);
        float sin = height + (h9 * ((float) java.lang.Math.sin(this.f21161X0)));
        android.graphics.RectF rectF = this.f21177w;
        int i9 = this.f21174k;
        rectF.set(cos - i9, sin - i9, cos + i9, sin + i9);
        java.util.Iterator it = this.f21173j.iterator();
        while (it.hasNext()) {
            ((com.google.android.material.timepicker.ClockHandView.b) it.next()).a(f10, z9);
        }
        invalidate();
    }

    public void b(com.google.android.material.timepicker.ClockHandView.b bVar) {
        this.f21173j.add(bVar);
    }

    public android.graphics.RectF e() {
        return this.f21177w;
    }

    public float g() {
        return this.f21179y;
    }

    public int i() {
        return this.f21174k;
    }

    public void l(int i9) {
        this.f21162Y0 = i9;
        invalidate();
    }

    public void m(float f9) {
        n(f9, false);
    }

    public void n(float f9, boolean z9) {
        android.animation.ValueAnimator valueAnimator = this.f21166c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z9) {
            o(f9, false);
            return;
        }
        android.util.Pair j9 = j(f9);
        this.f21166c.setFloatValues(((java.lang.Float) j9.first).floatValue(), ((java.lang.Float) j9.second).floatValue());
        this.f21166c.setDuration(this.f21164a);
        this.f21166c.setInterpolator(this.f21165b);
        this.f21166c.addUpdateListener(new android.animation.ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.timepicker.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(android.animation.ValueAnimator valueAnimator2) {
                com.google.android.material.timepicker.ClockHandView.a(com.google.android.material.timepicker.ClockHandView.this, valueAnimator2);
            }
        });
        this.f21166c.addListener(new com.google.android.material.timepicker.ClockHandView.a());
        this.f21166c.start();
    }

    @Override // android.view.View
    protected void onDraw(android.graphics.Canvas canvas) {
        super.onDraw(canvas);
        d(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z9, int i9, int i10, int i11, int i12) {
        super.onLayout(z9, i9, i10, i11, i12);
        if (this.f21166c.isRunning()) {
            return;
        }
        m(g());
    }

    @Override // android.view.View
    public boolean onTouchEvent(android.view.MotionEvent motionEvent) {
        boolean z9;
        boolean z10;
        boolean z11;
        int actionMasked = motionEvent.getActionMasked();
        float x9 = motionEvent.getX();
        float y9 = motionEvent.getY();
        if (actionMasked == 0) {
            this.f21168e = x9;
            this.f21169f = y9;
            this.f21170g = true;
            this.f21160W0 = false;
            z9 = false;
            z10 = true;
        } else {
            if (actionMasked == 1 || actionMasked == 2) {
                int i9 = (int) (x9 - this.f21168e);
                int i10 = (int) (y9 - this.f21169f);
                this.f21170g = (i9 * i9) + (i10 * i10) > this.f21171h;
                z9 = this.f21160W0;
                boolean z12 = actionMasked == 1;
                if (this.f21172i) {
                    c(x9, y9);
                }
                z11 = z12;
                z10 = false;
                this.f21160W0 |= k(x9, y9, z9, z10, z11);
                return true;
            }
            z9 = false;
            z10 = false;
        }
        z11 = false;
        this.f21160W0 |= k(x9, y9, z9, z10, z11);
        return true;
    }

    void p(boolean z9) {
        if (this.f21172i && !z9) {
            this.f21163Z0 = 1;
        }
        this.f21172i = z9;
        invalidate();
    }

    public ClockHandView(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f21166c = new android.animation.ValueAnimator();
        this.f21173j = new java.util.ArrayList();
        android.graphics.Paint paint = new android.graphics.Paint();
        this.f21176v = paint;
        this.f21177w = new android.graphics.RectF();
        this.f21163Z0 = 1;
        android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, w4.j.f31729i1, i9, w4.i.f31437r);
        this.f21164a = H4.d.f(context, w4.AbstractC3365a.f31241z, 200);
        this.f21165b = H4.d.g(context, w4.AbstractC3365a.f31196G, x4.AbstractC3444a.f32275b);
        this.f21162Y0 = obtainStyledAttributes.getDimensionPixelSize(w4.j.f31747k1, 0);
        this.f21174k = obtainStyledAttributes.getDimensionPixelSize(w4.j.f31756l1, 0);
        this.f21178x = getResources().getDimensionPixelSize(w4.AbstractC3367c.f31297u);
        this.f21175l = r7.getDimensionPixelSize(w4.AbstractC3367c.f31295s);
        int color = obtainStyledAttributes.getColor(w4.j.f31738j1, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        m(0.0f);
        this.f21171h = android.view.ViewConfiguration.get(context).getScaledTouchSlop();
        W.X.x0(this, 2);
        obtainStyledAttributes.recycle();
    }
}
