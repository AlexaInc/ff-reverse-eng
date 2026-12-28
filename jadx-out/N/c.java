package N;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class c extends android.graphics.drawable.Drawable {

    /* renamed from: a, reason: collision with root package name */
    final android.graphics.Bitmap f2681a;

    /* renamed from: b, reason: collision with root package name */
    private int f2682b;

    /* renamed from: e, reason: collision with root package name */
    private final android.graphics.BitmapShader f2685e;

    /* renamed from: g, reason: collision with root package name */
    private float f2687g;

    /* renamed from: k, reason: collision with root package name */
    private boolean f2691k;

    /* renamed from: l, reason: collision with root package name */
    private int f2692l;

    /* renamed from: m, reason: collision with root package name */
    private int f2693m;

    /* renamed from: c, reason: collision with root package name */
    private int f2683c = 119;

    /* renamed from: d, reason: collision with root package name */
    private final android.graphics.Paint f2684d = new android.graphics.Paint(3);

    /* renamed from: f, reason: collision with root package name */
    private final android.graphics.Matrix f2686f = new android.graphics.Matrix();

    /* renamed from: h, reason: collision with root package name */
    final android.graphics.Rect f2688h = new android.graphics.Rect();

    /* renamed from: i, reason: collision with root package name */
    private final android.graphics.RectF f2689i = new android.graphics.RectF();

    /* renamed from: j, reason: collision with root package name */
    private boolean f2690j = true;

    c(android.content.res.Resources resources, android.graphics.Bitmap bitmap) {
        this.f2682b = 160;
        if (resources != null) {
            this.f2682b = resources.getDisplayMetrics().densityDpi;
        }
        this.f2681a = bitmap;
        if (bitmap != null) {
            a();
            android.graphics.Shader.TileMode tileMode = android.graphics.Shader.TileMode.CLAMP;
            this.f2685e = new android.graphics.BitmapShader(bitmap, tileMode, tileMode);
        } else {
            this.f2693m = -1;
            this.f2692l = -1;
            this.f2685e = null;
        }
    }

    private void a() {
        this.f2692l = this.f2681a.getScaledWidth(this.f2682b);
        this.f2693m = this.f2681a.getScaledHeight(this.f2682b);
    }

    private static boolean d(float f9) {
        return f9 > 0.05f;
    }

    private void g() {
        this.f2687g = java.lang.Math.min(this.f2693m, this.f2692l) / 2;
    }

    public float b() {
        return this.f2687g;
    }

    abstract void c(int i9, int i10, int i11, android.graphics.Rect rect, android.graphics.Rect rect2);

    @Override // android.graphics.drawable.Drawable
    public void draw(android.graphics.Canvas canvas) {
        android.graphics.Bitmap bitmap = this.f2681a;
        if (bitmap == null) {
            return;
        }
        h();
        if (this.f2684d.getShader() == null) {
            canvas.drawBitmap(bitmap, (android.graphics.Rect) null, this.f2688h, this.f2684d);
            return;
        }
        android.graphics.RectF rectF = this.f2689i;
        float f9 = this.f2687g;
        canvas.drawRoundRect(rectF, f9, f9, this.f2684d);
    }

    public void e(boolean z9) {
        this.f2691k = z9;
        this.f2690j = true;
        if (!z9) {
            f(0.0f);
            return;
        }
        g();
        this.f2684d.setShader(this.f2685e);
        invalidateSelf();
    }

    public void f(float f9) {
        if (this.f2687g == f9) {
            return;
        }
        this.f2691k = false;
        if (d(f9)) {
            this.f2684d.setShader(this.f2685e);
        } else {
            this.f2684d.setShader(null);
        }
        this.f2687g = f9;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f2684d.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public android.graphics.ColorFilter getColorFilter() {
        return this.f2684d.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f2693m;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f2692l;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        android.graphics.Bitmap bitmap;
        return (this.f2683c != 119 || this.f2691k || (bitmap = this.f2681a) == null || bitmap.hasAlpha() || this.f2684d.getAlpha() < 255 || d(this.f2687g)) ? -3 : -1;
    }

    void h() {
        N.c cVar;
        if (this.f2690j) {
            if (this.f2691k) {
                int min = java.lang.Math.min(this.f2692l, this.f2693m);
                cVar = this;
                cVar.c(this.f2683c, min, min, getBounds(), this.f2688h);
                int min2 = java.lang.Math.min(cVar.f2688h.width(), cVar.f2688h.height());
                cVar.f2688h.inset(java.lang.Math.max(0, (cVar.f2688h.width() - min2) / 2), java.lang.Math.max(0, (cVar.f2688h.height() - min2) / 2));
                cVar.f2687g = min2 * 0.5f;
            } else {
                cVar = this;
                cVar.c(cVar.f2683c, cVar.f2692l, cVar.f2693m, getBounds(), cVar.f2688h);
            }
            cVar.f2689i.set(cVar.f2688h);
            if (cVar.f2685e != null) {
                android.graphics.Matrix matrix = cVar.f2686f;
                android.graphics.RectF rectF = cVar.f2689i;
                matrix.setTranslate(rectF.left, rectF.top);
                cVar.f2686f.preScale(cVar.f2689i.width() / cVar.f2681a.getWidth(), cVar.f2689i.height() / cVar.f2681a.getHeight());
                cVar.f2685e.setLocalMatrix(cVar.f2686f);
                cVar.f2684d.setShader(cVar.f2685e);
            }
            cVar.f2690j = false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(android.graphics.Rect rect) {
        super.onBoundsChange(rect);
        if (this.f2691k) {
            g();
        }
        this.f2690j = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i9) {
        if (i9 != this.f2684d.getAlpha()) {
            this.f2684d.setAlpha(i9);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(android.graphics.ColorFilter colorFilter) {
        this.f2684d.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z9) {
        this.f2684d.setDither(z9);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z9) {
        this.f2684d.setFilterBitmap(z9);
        invalidateSelf();
    }
}
