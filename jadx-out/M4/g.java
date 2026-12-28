package M4;

/* loaded from: /home/user/ff_apk/classes.dex */
public class g extends android.graphics.drawable.Drawable implements M4.n, N.e {

    /* renamed from: a1, reason: collision with root package name */
    private static final java.lang.String f2499a1 = "g";

    /* renamed from: b1, reason: collision with root package name */
    private static final android.graphics.Paint f2500b1;

    /* renamed from: W0, reason: collision with root package name */
    private android.graphics.PorterDuffColorFilter f2501W0;

    /* renamed from: X, reason: collision with root package name */
    private final M4.l.b f2502X;

    /* renamed from: X0, reason: collision with root package name */
    private int f2503X0;

    /* renamed from: Y, reason: collision with root package name */
    private final M4.l f2504Y;

    /* renamed from: Y0, reason: collision with root package name */
    private final android.graphics.RectF f2505Y0;

    /* renamed from: Z, reason: collision with root package name */
    private android.graphics.PorterDuffColorFilter f2506Z;

    /* renamed from: Z0, reason: collision with root package name */
    private boolean f2507Z0;

    /* renamed from: a, reason: collision with root package name */
    private M4.g.c f2508a;

    /* renamed from: b, reason: collision with root package name */
    private final M4.m.g[] f2509b;

    /* renamed from: c, reason: collision with root package name */
    private final M4.m.g[] f2510c;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.BitSet f2511d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f2512e;

    /* renamed from: f, reason: collision with root package name */
    private final android.graphics.Matrix f2513f;

    /* renamed from: g, reason: collision with root package name */
    private final android.graphics.Path f2514g;

    /* renamed from: h, reason: collision with root package name */
    private final android.graphics.Path f2515h;

    /* renamed from: i, reason: collision with root package name */
    private final android.graphics.RectF f2516i;

    /* renamed from: j, reason: collision with root package name */
    private final android.graphics.RectF f2517j;

    /* renamed from: k, reason: collision with root package name */
    private final android.graphics.Region f2518k;

    /* renamed from: l, reason: collision with root package name */
    private final android.graphics.Region f2519l;

    /* renamed from: v, reason: collision with root package name */
    private M4.k f2520v;

    /* renamed from: w, reason: collision with root package name */
    private final android.graphics.Paint f2521w;

    /* renamed from: x, reason: collision with root package name */
    private final android.graphics.Paint f2522x;

    /* renamed from: y, reason: collision with root package name */
    private final L4.a f2523y;

    class a implements M4.l.b {
        a() {
        }

        @Override // M4.l.b
        public void a(M4.m mVar, android.graphics.Matrix matrix, int i9) {
            M4.g.this.f2511d.set(i9, mVar.e());
            M4.g.this.f2509b[i9] = mVar.f(matrix);
        }

        @Override // M4.l.b
        public void b(M4.m mVar, android.graphics.Matrix matrix, int i9) {
            M4.g.this.f2511d.set(i9 + 4, mVar.e());
            M4.g.this.f2510c[i9] = mVar.f(matrix);
        }
    }

    class b implements M4.k.c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f2525a;

        b(float f9) {
            this.f2525a = f9;
        }

        @Override // M4.k.c
        public M4.c a(M4.c cVar) {
            return cVar instanceof M4.i ? cVar : new M4.b(this.f2525a, cVar);
        }
    }

    static {
        android.graphics.Paint paint = new android.graphics.Paint(1);
        f2500b1 = paint;
        paint.setColor(-1);
        paint.setXfermode(new android.graphics.PorterDuffXfermode(android.graphics.PorterDuff.Mode.DST_OUT));
    }

    public g() {
        this(new M4.k());
    }

    private float C() {
        if (J()) {
            return this.f2522x.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    private boolean H() {
        M4.g.c cVar = this.f2508a;
        int i9 = cVar.f2543q;
        if (i9 == 1 || cVar.f2544r <= 0) {
            return false;
        }
        return i9 == 2 || R();
    }

    private boolean I() {
        android.graphics.Paint.Style style = this.f2508a.f2548v;
        return style == android.graphics.Paint.Style.FILL_AND_STROKE || style == android.graphics.Paint.Style.FILL;
    }

    private boolean J() {
        android.graphics.Paint.Style style = this.f2508a.f2548v;
        return (style == android.graphics.Paint.Style.FILL_AND_STROKE || style == android.graphics.Paint.Style.STROKE) && this.f2522x.getStrokeWidth() > 0.0f;
    }

    private void L() {
        super.invalidateSelf();
    }

    private void O(android.graphics.Canvas canvas) {
        if (H()) {
            canvas.save();
            Q(canvas);
            if (!this.f2507Z0) {
                n(canvas);
                canvas.restore();
                return;
            }
            int width = (int) (this.f2505Y0.width() - getBounds().width());
            int height = (int) (this.f2505Y0.height() - getBounds().height());
            if (width < 0 || height < 0) {
                throw new java.lang.IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
            }
            android.graphics.Bitmap createBitmap = android.graphics.Bitmap.createBitmap(((int) this.f2505Y0.width()) + (this.f2508a.f2544r * 2) + width, ((int) this.f2505Y0.height()) + (this.f2508a.f2544r * 2) + height, android.graphics.Bitmap.Config.ARGB_8888);
            android.graphics.Canvas canvas2 = new android.graphics.Canvas(createBitmap);
            float f9 = (getBounds().left - this.f2508a.f2544r) - width;
            float f10 = (getBounds().top - this.f2508a.f2544r) - height;
            canvas2.translate(-f9, -f10);
            n(canvas2);
            canvas.drawBitmap(createBitmap, f9, f10, (android.graphics.Paint) null);
            createBitmap.recycle();
            canvas.restore();
        }
    }

    private static int P(int i9, int i10) {
        return (i9 * (i10 + (i10 >>> 7))) >>> 8;
    }

    private void Q(android.graphics.Canvas canvas) {
        canvas.translate(z(), A());
    }

    private boolean c0(int[] iArr) {
        boolean z9;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f2508a.f2530d == null || color2 == (colorForState2 = this.f2508a.f2530d.getColorForState(iArr, (color2 = this.f2521w.getColor())))) {
            z9 = false;
        } else {
            this.f2521w.setColor(colorForState2);
            z9 = true;
        }
        if (this.f2508a.f2531e == null || color == (colorForState = this.f2508a.f2531e.getColorForState(iArr, (color = this.f2522x.getColor())))) {
            return z9;
        }
        this.f2522x.setColor(colorForState);
        return true;
    }

    private boolean d0() {
        android.graphics.PorterDuffColorFilter porterDuffColorFilter = this.f2506Z;
        android.graphics.PorterDuffColorFilter porterDuffColorFilter2 = this.f2501W0;
        M4.g.c cVar = this.f2508a;
        this.f2506Z = k(cVar.f2533g, cVar.f2534h, this.f2521w, true);
        M4.g.c cVar2 = this.f2508a;
        this.f2501W0 = k(cVar2.f2532f, cVar2.f2534h, this.f2522x, false);
        M4.g.c cVar3 = this.f2508a;
        if (cVar3.f2547u) {
            this.f2523y.d(cVar3.f2533g.getColorForState(getState(), 0));
        }
        return (V.b.a(porterDuffColorFilter, this.f2506Z) && V.b.a(porterDuffColorFilter2, this.f2501W0)) ? false : true;
    }

    private void e0() {
        float G9 = G();
        this.f2508a.f2544r = (int) java.lang.Math.ceil(0.75f * G9);
        this.f2508a.f2545s = (int) java.lang.Math.ceil(G9 * 0.25f);
        d0();
        L();
    }

    private android.graphics.PorterDuffColorFilter f(android.graphics.Paint paint, boolean z9) {
        if (!z9) {
            return null;
        }
        int color = paint.getColor();
        int l9 = l(color);
        this.f2503X0 = l9;
        if (l9 != color) {
            return new android.graphics.PorterDuffColorFilter(l9, android.graphics.PorterDuff.Mode.SRC_IN);
        }
        return null;
    }

    private void g(android.graphics.RectF rectF, android.graphics.Path path) {
        h(rectF, path);
        if (this.f2508a.f2536j != 1.0f) {
            this.f2513f.reset();
            android.graphics.Matrix matrix = this.f2513f;
            float f9 = this.f2508a.f2536j;
            matrix.setScale(f9, f9, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f2513f);
        }
        path.computeBounds(this.f2505Y0, true);
    }

    private void i() {
        M4.k y9 = B().y(new M4.g.b(-C()));
        this.f2520v = y9;
        this.f2504Y.e(y9, this.f2508a.f2537k, t(), this.f2515h);
    }

    private android.graphics.PorterDuffColorFilter j(android.content.res.ColorStateList colorStateList, android.graphics.PorterDuff.Mode mode, boolean z9) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z9) {
            colorForState = l(colorForState);
        }
        this.f2503X0 = colorForState;
        return new android.graphics.PorterDuffColorFilter(colorForState, mode);
    }

    private android.graphics.PorterDuffColorFilter k(android.content.res.ColorStateList colorStateList, android.graphics.PorterDuff.Mode mode, android.graphics.Paint paint, boolean z9) {
        return (colorStateList == null || mode == null) ? f(paint, z9) : j(colorStateList, mode, z9);
    }

    public static M4.g m(android.content.Context context, float f9, android.content.res.ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = android.content.res.ColorStateList.valueOf(C4.a.c(context, w4.AbstractC3365a.f31227l, M4.g.class.getSimpleName()));
        }
        M4.g gVar = new M4.g();
        gVar.K(context);
        gVar.U(colorStateList);
        gVar.T(f9);
        return gVar;
    }

    private void n(android.graphics.Canvas canvas) {
        if (this.f2511d.cardinality() > 0) {
            android.util.Log.w(f2499a1, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f2508a.f2545s != 0) {
            canvas.drawPath(this.f2514g, this.f2523y.c());
        }
        for (int i9 = 0; i9 < 4; i9++) {
            this.f2509b[i9].a(this.f2523y, this.f2508a.f2544r, canvas);
            this.f2510c[i9].a(this.f2523y, this.f2508a.f2544r, canvas);
        }
        if (this.f2507Z0) {
            int z9 = z();
            int A9 = A();
            canvas.translate(-z9, -A9);
            canvas.drawPath(this.f2514g, f2500b1);
            canvas.translate(z9, A9);
        }
    }

    private void o(android.graphics.Canvas canvas) {
        p(canvas, this.f2521w, this.f2514g, this.f2508a.f2527a, s());
    }

    private void p(android.graphics.Canvas canvas, android.graphics.Paint paint, android.graphics.Path path, M4.k kVar, android.graphics.RectF rectF) {
        if (!kVar.u(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float a9 = kVar.t().a(rectF) * this.f2508a.f2537k;
            canvas.drawRoundRect(rectF, a9, a9, paint);
        }
    }

    private android.graphics.RectF t() {
        this.f2517j.set(s());
        float C9 = C();
        this.f2517j.inset(C9, C9);
        return this.f2517j;
    }

    public int A() {
        M4.g.c cVar = this.f2508a;
        return (int) (cVar.f2545s * java.lang.Math.cos(java.lang.Math.toRadians(cVar.f2546t)));
    }

    public M4.k B() {
        return this.f2508a.f2527a;
    }

    public float D() {
        return this.f2508a.f2527a.r().a(s());
    }

    public float E() {
        return this.f2508a.f2527a.t().a(s());
    }

    public float F() {
        return this.f2508a.f2542p;
    }

    public float G() {
        return u() + F();
    }

    public void K(android.content.Context context) {
        this.f2508a.f2528b = new E4.a(context);
        e0();
    }

    public boolean M() {
        E4.a aVar = this.f2508a.f2528b;
        return aVar != null && aVar.d();
    }

    public boolean N() {
        return this.f2508a.f2527a.u(s());
    }

    public boolean R() {
        return (N() || this.f2514g.isConvex() || android.os.Build.VERSION.SDK_INT >= 29) ? false : true;
    }

    public void S(M4.c cVar) {
        setShapeAppearanceModel(this.f2508a.f2527a.x(cVar));
    }

    public void T(float f9) {
        M4.g.c cVar = this.f2508a;
        if (cVar.f2541o != f9) {
            cVar.f2541o = f9;
            e0();
        }
    }

    public void U(android.content.res.ColorStateList colorStateList) {
        M4.g.c cVar = this.f2508a;
        if (cVar.f2530d != colorStateList) {
            cVar.f2530d = colorStateList;
            onStateChange(getState());
        }
    }

    public void V(float f9) {
        M4.g.c cVar = this.f2508a;
        if (cVar.f2537k != f9) {
            cVar.f2537k = f9;
            this.f2512e = true;
            invalidateSelf();
        }
    }

    public void W(int i9, int i10, int i11, int i12) {
        M4.g.c cVar = this.f2508a;
        if (cVar.f2535i == null) {
            cVar.f2535i = new android.graphics.Rect();
        }
        this.f2508a.f2535i.set(i9, i10, i11, i12);
        invalidateSelf();
    }

    public void X(float f9) {
        M4.g.c cVar = this.f2508a;
        if (cVar.f2540n != f9) {
            cVar.f2540n = f9;
            e0();
        }
    }

    public void Y(float f9, int i9) {
        b0(f9);
        a0(android.content.res.ColorStateList.valueOf(i9));
    }

    public void Z(float f9, android.content.res.ColorStateList colorStateList) {
        b0(f9);
        a0(colorStateList);
    }

    public void a0(android.content.res.ColorStateList colorStateList) {
        M4.g.c cVar = this.f2508a;
        if (cVar.f2531e != colorStateList) {
            cVar.f2531e = colorStateList;
            onStateChange(getState());
        }
    }

    public void b0(float f9) {
        this.f2508a.f2538l = f9;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(android.graphics.Canvas canvas) {
        this.f2521w.setColorFilter(this.f2506Z);
        int alpha = this.f2521w.getAlpha();
        this.f2521w.setAlpha(P(alpha, this.f2508a.f2539m));
        this.f2522x.setColorFilter(this.f2501W0);
        this.f2522x.setStrokeWidth(this.f2508a.f2538l);
        int alpha2 = this.f2522x.getAlpha();
        this.f2522x.setAlpha(P(alpha2, this.f2508a.f2539m));
        if (this.f2512e) {
            i();
            g(s(), this.f2514g);
            this.f2512e = false;
        }
        O(canvas);
        if (I()) {
            o(canvas);
        }
        if (J()) {
            r(canvas);
        }
        this.f2521w.setAlpha(alpha);
        this.f2522x.setAlpha(alpha2);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f2508a.f2539m;
    }

    @Override // android.graphics.drawable.Drawable
    public android.graphics.drawable.Drawable.ConstantState getConstantState() {
        return this.f2508a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(android.graphics.Outline outline) {
        if (this.f2508a.f2543q == 2) {
            return;
        }
        if (N()) {
            outline.setRoundRect(getBounds(), D() * this.f2508a.f2537k);
        } else {
            g(s(), this.f2514g);
            com.google.android.material.drawable.f.i(outline, this.f2514g);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(android.graphics.Rect rect) {
        android.graphics.Rect rect2 = this.f2508a.f2535i;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public android.graphics.Region getTransparentRegion() {
        this.f2518k.set(getBounds());
        g(s(), this.f2514g);
        this.f2519l.setPath(this.f2514g, this.f2518k);
        this.f2518k.op(this.f2519l, android.graphics.Region.Op.DIFFERENCE);
        return this.f2518k;
    }

    protected final void h(android.graphics.RectF rectF, android.graphics.Path path) {
        M4.l lVar = this.f2504Y;
        M4.g.c cVar = this.f2508a;
        lVar.d(cVar.f2527a, cVar.f2537k, rectF, this.f2502X, path);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f2512e = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        android.content.res.ColorStateList colorStateList = this.f2508a.f2533g;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        android.content.res.ColorStateList colorStateList2 = this.f2508a.f2532f;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        android.content.res.ColorStateList colorStateList3 = this.f2508a.f2531e;
        if (colorStateList3 != null && colorStateList3.isStateful()) {
            return true;
        }
        android.content.res.ColorStateList colorStateList4 = this.f2508a.f2530d;
        return colorStateList4 != null && colorStateList4.isStateful();
    }

    protected int l(int i9) {
        float G9 = G() + x();
        E4.a aVar = this.f2508a.f2528b;
        return aVar != null ? aVar.c(i9, G9) : i9;
    }

    @Override // android.graphics.drawable.Drawable
    public android.graphics.drawable.Drawable mutate() {
        this.f2508a = new M4.g.c(this.f2508a);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(android.graphics.Rect rect) {
        this.f2512e = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean z9 = c0(iArr) || d0();
        if (z9) {
            invalidateSelf();
        }
        return z9;
    }

    protected void q(android.graphics.Canvas canvas, android.graphics.Paint paint, android.graphics.Path path, android.graphics.RectF rectF) {
        p(canvas, paint, path, this.f2508a.f2527a, rectF);
    }

    protected void r(android.graphics.Canvas canvas) {
        p(canvas, this.f2522x, this.f2515h, this.f2520v, t());
    }

    protected android.graphics.RectF s() {
        this.f2516i.set(getBounds());
        return this.f2516i;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i9) {
        M4.g.c cVar = this.f2508a;
        if (cVar.f2539m != i9) {
            cVar.f2539m = i9;
            L();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(android.graphics.ColorFilter colorFilter) {
        this.f2508a.f2529c = colorFilter;
        L();
    }

    @Override // M4.n
    public void setShapeAppearanceModel(M4.k kVar) {
        this.f2508a.f2527a = kVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i9) {
        setTintList(android.content.res.ColorStateList.valueOf(i9));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(android.content.res.ColorStateList colorStateList) {
        this.f2508a.f2533g = colorStateList;
        d0();
        L();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(android.graphics.PorterDuff.Mode mode) {
        M4.g.c cVar = this.f2508a;
        if (cVar.f2534h != mode) {
            cVar.f2534h = mode;
            d0();
            L();
        }
    }

    public float u() {
        return this.f2508a.f2541o;
    }

    public android.content.res.ColorStateList v() {
        return this.f2508a.f2530d;
    }

    public float w() {
        return this.f2508a.f2537k;
    }

    public float x() {
        return this.f2508a.f2540n;
    }

    public int y() {
        return this.f2503X0;
    }

    public int z() {
        M4.g.c cVar = this.f2508a;
        return (int) (cVar.f2545s * java.lang.Math.sin(java.lang.Math.toRadians(cVar.f2546t)));
    }

    public g(android.content.Context context, android.util.AttributeSet attributeSet, int i9, int i10) {
        this(M4.k.e(context, attributeSet, i9, i10).m());
    }

    public g(M4.k kVar) {
        this(new M4.g.c(kVar, null));
    }

    protected g(M4.g.c cVar) {
        M4.l lVar;
        this.f2509b = new M4.m.g[4];
        this.f2510c = new M4.m.g[4];
        this.f2511d = new java.util.BitSet(8);
        this.f2513f = new android.graphics.Matrix();
        this.f2514g = new android.graphics.Path();
        this.f2515h = new android.graphics.Path();
        this.f2516i = new android.graphics.RectF();
        this.f2517j = new android.graphics.RectF();
        this.f2518k = new android.graphics.Region();
        this.f2519l = new android.graphics.Region();
        android.graphics.Paint paint = new android.graphics.Paint(1);
        this.f2521w = paint;
        android.graphics.Paint paint2 = new android.graphics.Paint(1);
        this.f2522x = paint2;
        this.f2523y = new L4.a();
        if (android.os.Looper.getMainLooper().getThread() == java.lang.Thread.currentThread()) {
            lVar = M4.l.k();
        } else {
            lVar = new M4.l();
        }
        this.f2504Y = lVar;
        this.f2505Y0 = new android.graphics.RectF();
        this.f2507Z0 = true;
        this.f2508a = cVar;
        paint2.setStyle(android.graphics.Paint.Style.STROKE);
        paint.setStyle(android.graphics.Paint.Style.FILL);
        d0();
        c0(getState());
        this.f2502X = new M4.g.a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static class c extends android.graphics.drawable.Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        M4.k f2527a;

        /* renamed from: b, reason: collision with root package name */
        E4.a f2528b;

        /* renamed from: c, reason: collision with root package name */
        android.graphics.ColorFilter f2529c;

        /* renamed from: d, reason: collision with root package name */
        android.content.res.ColorStateList f2530d;

        /* renamed from: e, reason: collision with root package name */
        android.content.res.ColorStateList f2531e;

        /* renamed from: f, reason: collision with root package name */
        android.content.res.ColorStateList f2532f;

        /* renamed from: g, reason: collision with root package name */
        android.content.res.ColorStateList f2533g;

        /* renamed from: h, reason: collision with root package name */
        android.graphics.PorterDuff.Mode f2534h;

        /* renamed from: i, reason: collision with root package name */
        android.graphics.Rect f2535i;

        /* renamed from: j, reason: collision with root package name */
        float f2536j;

        /* renamed from: k, reason: collision with root package name */
        float f2537k;

        /* renamed from: l, reason: collision with root package name */
        float f2538l;

        /* renamed from: m, reason: collision with root package name */
        int f2539m;

        /* renamed from: n, reason: collision with root package name */
        float f2540n;

        /* renamed from: o, reason: collision with root package name */
        float f2541o;

        /* renamed from: p, reason: collision with root package name */
        float f2542p;

        /* renamed from: q, reason: collision with root package name */
        int f2543q;

        /* renamed from: r, reason: collision with root package name */
        int f2544r;

        /* renamed from: s, reason: collision with root package name */
        int f2545s;

        /* renamed from: t, reason: collision with root package name */
        int f2546t;

        /* renamed from: u, reason: collision with root package name */
        boolean f2547u;

        /* renamed from: v, reason: collision with root package name */
        android.graphics.Paint.Style f2548v;

        public c(M4.k kVar, E4.a aVar) {
            this.f2530d = null;
            this.f2531e = null;
            this.f2532f = null;
            this.f2533g = null;
            this.f2534h = android.graphics.PorterDuff.Mode.SRC_IN;
            this.f2535i = null;
            this.f2536j = 1.0f;
            this.f2537k = 1.0f;
            this.f2539m = com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE;
            this.f2540n = 0.0f;
            this.f2541o = 0.0f;
            this.f2542p = 0.0f;
            this.f2543q = 0;
            this.f2544r = 0;
            this.f2545s = 0;
            this.f2546t = 0;
            this.f2547u = false;
            this.f2548v = android.graphics.Paint.Style.FILL_AND_STROKE;
            this.f2527a = kVar;
            this.f2528b = aVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public android.graphics.drawable.Drawable newDrawable() {
            M4.g gVar = new M4.g(this);
            gVar.f2512e = true;
            return gVar;
        }

        public c(M4.g.c cVar) {
            this.f2530d = null;
            this.f2531e = null;
            this.f2532f = null;
            this.f2533g = null;
            this.f2534h = android.graphics.PorterDuff.Mode.SRC_IN;
            this.f2535i = null;
            this.f2536j = 1.0f;
            this.f2537k = 1.0f;
            this.f2539m = com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE;
            this.f2540n = 0.0f;
            this.f2541o = 0.0f;
            this.f2542p = 0.0f;
            this.f2543q = 0;
            this.f2544r = 0;
            this.f2545s = 0;
            this.f2546t = 0;
            this.f2547u = false;
            this.f2548v = android.graphics.Paint.Style.FILL_AND_STROKE;
            this.f2527a = cVar.f2527a;
            this.f2528b = cVar.f2528b;
            this.f2538l = cVar.f2538l;
            this.f2529c = cVar.f2529c;
            this.f2530d = cVar.f2530d;
            this.f2531e = cVar.f2531e;
            this.f2534h = cVar.f2534h;
            this.f2533g = cVar.f2533g;
            this.f2539m = cVar.f2539m;
            this.f2536j = cVar.f2536j;
            this.f2545s = cVar.f2545s;
            this.f2543q = cVar.f2543q;
            this.f2547u = cVar.f2547u;
            this.f2537k = cVar.f2537k;
            this.f2540n = cVar.f2540n;
            this.f2541o = cVar.f2541o;
            this.f2542p = cVar.f2542p;
            this.f2544r = cVar.f2544r;
            this.f2546t = cVar.f2546t;
            this.f2532f = cVar.f2532f;
            this.f2548v = cVar.f2548v;
            if (cVar.f2535i != null) {
                this.f2535i = new android.graphics.Rect(cVar.f2535i);
            }
        }
    }
}
