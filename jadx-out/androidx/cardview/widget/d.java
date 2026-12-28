package androidx.cardview.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
class d extends android.graphics.drawable.Drawable {

    /* renamed from: a, reason: collision with root package name */
    private float f8352a;

    /* renamed from: c, reason: collision with root package name */
    private final android.graphics.RectF f8354c;

    /* renamed from: d, reason: collision with root package name */
    private final android.graphics.Rect f8355d;

    /* renamed from: e, reason: collision with root package name */
    private float f8356e;

    /* renamed from: h, reason: collision with root package name */
    private android.content.res.ColorStateList f8359h;

    /* renamed from: i, reason: collision with root package name */
    private android.graphics.PorterDuffColorFilter f8360i;

    /* renamed from: j, reason: collision with root package name */
    private android.content.res.ColorStateList f8361j;

    /* renamed from: f, reason: collision with root package name */
    private boolean f8357f = false;

    /* renamed from: g, reason: collision with root package name */
    private boolean f8358g = true;

    /* renamed from: k, reason: collision with root package name */
    private android.graphics.PorterDuff.Mode f8362k = android.graphics.PorterDuff.Mode.SRC_IN;

    /* renamed from: b, reason: collision with root package name */
    private final android.graphics.Paint f8353b = new android.graphics.Paint(5);

    d(android.content.res.ColorStateList colorStateList, float f9) {
        this.f8352a = f9;
        e(colorStateList);
        this.f8354c = new android.graphics.RectF();
        this.f8355d = new android.graphics.Rect();
    }

    private android.graphics.PorterDuffColorFilter a(android.content.res.ColorStateList colorStateList, android.graphics.PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new android.graphics.PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    private void e(android.content.res.ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = android.content.res.ColorStateList.valueOf(0);
        }
        this.f8359h = colorStateList;
        this.f8353b.setColor(colorStateList.getColorForState(getState(), this.f8359h.getDefaultColor()));
    }

    private void i(android.graphics.Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f8354c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f8355d.set(rect);
        if (this.f8357f) {
            this.f8355d.inset((int) java.lang.Math.ceil(androidx.cardview.widget.e.a(this.f8356e, this.f8352a, this.f8358g)), (int) java.lang.Math.ceil(androidx.cardview.widget.e.b(this.f8356e, this.f8352a, this.f8358g)));
            this.f8354c.set(this.f8355d);
        }
    }

    public android.content.res.ColorStateList b() {
        return this.f8359h;
    }

    float c() {
        return this.f8356e;
    }

    public float d() {
        return this.f8352a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(android.graphics.Canvas canvas) {
        boolean z9;
        android.graphics.Paint paint = this.f8353b;
        if (this.f8360i == null || paint.getColorFilter() != null) {
            z9 = false;
        } else {
            paint.setColorFilter(this.f8360i);
            z9 = true;
        }
        android.graphics.RectF rectF = this.f8354c;
        float f9 = this.f8352a;
        canvas.drawRoundRect(rectF, f9, f9, paint);
        if (z9) {
            paint.setColorFilter(null);
        }
    }

    public void f(android.content.res.ColorStateList colorStateList) {
        e(colorStateList);
        invalidateSelf();
    }

    void g(float f9, boolean z9, boolean z10) {
        if (f9 == this.f8356e && this.f8357f == z9 && this.f8358g == z10) {
            return;
        }
        this.f8356e = f9;
        this.f8357f = z9;
        this.f8358g = z10;
        i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(android.graphics.Outline outline) {
        outline.setRoundRect(this.f8355d, this.f8352a);
    }

    void h(float f9) {
        if (f9 == this.f8352a) {
            return;
        }
        this.f8352a = f9;
        i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        android.content.res.ColorStateList colorStateList = this.f8361j;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        android.content.res.ColorStateList colorStateList2 = this.f8359h;
        return (colorStateList2 != null && colorStateList2.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(android.graphics.Rect rect) {
        super.onBoundsChange(rect);
        i(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        android.graphics.PorterDuff.Mode mode;
        android.content.res.ColorStateList colorStateList = this.f8359h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z9 = colorForState != this.f8353b.getColor();
        if (z9) {
            this.f8353b.setColor(colorForState);
        }
        android.content.res.ColorStateList colorStateList2 = this.f8361j;
        if (colorStateList2 == null || (mode = this.f8362k) == null) {
            return z9;
        }
        this.f8360i = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i9) {
        this.f8353b.setAlpha(i9);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(android.graphics.ColorFilter colorFilter) {
        this.f8353b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(android.content.res.ColorStateList colorStateList) {
        this.f8361j = colorStateList;
        this.f8360i = a(colorStateList, this.f8362k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(android.graphics.PorterDuff.Mode mode) {
        this.f8362k = mode;
        this.f8360i = a(this.f8361j, mode);
        invalidateSelf();
    }
}
