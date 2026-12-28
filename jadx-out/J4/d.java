package J4;

/* loaded from: /home/user/ff_apk/classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public final android.content.res.ColorStateList f1816a;

    /* renamed from: b, reason: collision with root package name */
    public final android.content.res.ColorStateList f1817b;

    /* renamed from: c, reason: collision with root package name */
    public final android.content.res.ColorStateList f1818c;

    /* renamed from: d, reason: collision with root package name */
    public final java.lang.String f1819d;

    /* renamed from: e, reason: collision with root package name */
    public final int f1820e;

    /* renamed from: f, reason: collision with root package name */
    public final int f1821f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f1822g;

    /* renamed from: h, reason: collision with root package name */
    public final float f1823h;

    /* renamed from: i, reason: collision with root package name */
    public final float f1824i;

    /* renamed from: j, reason: collision with root package name */
    public final float f1825j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f1826k;

    /* renamed from: l, reason: collision with root package name */
    public final float f1827l;

    /* renamed from: m, reason: collision with root package name */
    private android.content.res.ColorStateList f1828m;

    /* renamed from: n, reason: collision with root package name */
    private float f1829n;

    /* renamed from: o, reason: collision with root package name */
    private final int f1830o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f1831p = false;

    /* renamed from: q, reason: collision with root package name */
    private android.graphics.Typeface f1832q;

    class a extends L.h.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ J4.f f1833a;

        a(J4.f fVar) {
            this.f1833a = fVar;
        }

        @Override // L.h.e
        public void f(int i9) {
            J4.d.this.f1831p = true;
            this.f1833a.a(i9);
        }

        @Override // L.h.e
        public void g(android.graphics.Typeface typeface) {
            J4.d dVar = J4.d.this;
            dVar.f1832q = android.graphics.Typeface.create(typeface, dVar.f1820e);
            J4.d.this.f1831p = true;
            this.f1833a.b(J4.d.this.f1832q, false);
        }
    }

    class b extends J4.f {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ android.content.Context f1835a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ android.text.TextPaint f1836b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ J4.f f1837c;

        b(android.content.Context context, android.text.TextPaint textPaint, J4.f fVar) {
            this.f1835a = context;
            this.f1836b = textPaint;
            this.f1837c = fVar;
        }

        @Override // J4.f
        public void a(int i9) {
            this.f1837c.a(i9);
        }

        @Override // J4.f
        public void b(android.graphics.Typeface typeface, boolean z9) {
            J4.d.this.p(this.f1835a, this.f1836b, typeface);
            this.f1837c.b(typeface, z9);
        }
    }

    public d(android.content.Context context, int i9) {
        android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i9, w4.j.f31533K5);
        l(obtainStyledAttributes.getDimension(w4.j.f31541L5, 0.0f));
        k(J4.c.a(context, obtainStyledAttributes, w4.j.f31565O5));
        this.f1816a = J4.c.a(context, obtainStyledAttributes, w4.j.f31573P5);
        this.f1817b = J4.c.a(context, obtainStyledAttributes, w4.j.f31581Q5);
        this.f1820e = obtainStyledAttributes.getInt(w4.j.f31557N5, 0);
        this.f1821f = obtainStyledAttributes.getInt(w4.j.f31549M5, 1);
        int e9 = J4.c.e(obtainStyledAttributes, w4.j.f31629W5, w4.j.f31621V5);
        this.f1830o = obtainStyledAttributes.getResourceId(e9, 0);
        this.f1819d = obtainStyledAttributes.getString(e9);
        this.f1822g = obtainStyledAttributes.getBoolean(w4.j.f31637X5, false);
        this.f1818c = J4.c.a(context, obtainStyledAttributes, w4.j.f31589R5);
        this.f1823h = obtainStyledAttributes.getFloat(w4.j.f31597S5, 0.0f);
        this.f1824i = obtainStyledAttributes.getFloat(w4.j.f31605T5, 0.0f);
        this.f1825j = obtainStyledAttributes.getFloat(w4.j.f31613U5, 0.0f);
        obtainStyledAttributes.recycle();
        android.content.res.TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(i9, w4.j.f31470D3);
        this.f1826k = obtainStyledAttributes2.hasValue(w4.j.f31479E3);
        this.f1827l = obtainStyledAttributes2.getFloat(w4.j.f31479E3, 0.0f);
        obtainStyledAttributes2.recycle();
    }

    private void d() {
        java.lang.String str;
        if (this.f1832q == null && (str = this.f1819d) != null) {
            this.f1832q = android.graphics.Typeface.create(str, this.f1820e);
        }
        if (this.f1832q == null) {
            int i9 = this.f1821f;
            if (i9 == 1) {
                this.f1832q = android.graphics.Typeface.SANS_SERIF;
            } else if (i9 == 2) {
                this.f1832q = android.graphics.Typeface.SERIF;
            } else if (i9 != 3) {
                this.f1832q = android.graphics.Typeface.DEFAULT;
            } else {
                this.f1832q = android.graphics.Typeface.MONOSPACE;
            }
            this.f1832q = android.graphics.Typeface.create(this.f1832q, this.f1820e);
        }
    }

    private boolean m(android.content.Context context) {
        if (J4.e.a()) {
            return true;
        }
        int i9 = this.f1830o;
        return (i9 != 0 ? L.h.c(context, i9) : null) != null;
    }

    public android.graphics.Typeface e() {
        d();
        return this.f1832q;
    }

    public android.graphics.Typeface f(android.content.Context context) {
        if (this.f1831p) {
            return this.f1832q;
        }
        if (!context.isRestricted()) {
            try {
                android.graphics.Typeface g9 = L.h.g(context, this.f1830o);
                this.f1832q = g9;
                if (g9 != null) {
                    this.f1832q = android.graphics.Typeface.create(g9, this.f1820e);
                }
            } catch (android.content.res.Resources.NotFoundException | java.lang.UnsupportedOperationException unused) {
            } catch (java.lang.Exception e9) {
                android.util.Log.d("TextAppearance", "Error loading font " + this.f1819d, e9);
            }
        }
        d();
        this.f1831p = true;
        return this.f1832q;
    }

    public void g(android.content.Context context, J4.f fVar) {
        if (m(context)) {
            f(context);
        } else {
            d();
        }
        int i9 = this.f1830o;
        if (i9 == 0) {
            this.f1831p = true;
        }
        if (this.f1831p) {
            fVar.b(this.f1832q, true);
            return;
        }
        try {
            L.h.i(context, i9, new J4.d.a(fVar), null);
        } catch (android.content.res.Resources.NotFoundException unused) {
            this.f1831p = true;
            fVar.a(1);
        } catch (java.lang.Exception e9) {
            android.util.Log.d("TextAppearance", "Error loading font " + this.f1819d, e9);
            this.f1831p = true;
            fVar.a(-3);
        }
    }

    public void h(android.content.Context context, android.text.TextPaint textPaint, J4.f fVar) {
        p(context, textPaint, e());
        g(context, new J4.d.b(context, textPaint, fVar));
    }

    public android.content.res.ColorStateList i() {
        return this.f1828m;
    }

    public float j() {
        return this.f1829n;
    }

    public void k(android.content.res.ColorStateList colorStateList) {
        this.f1828m = colorStateList;
    }

    public void l(float f9) {
        this.f1829n = f9;
    }

    public void n(android.content.Context context, android.text.TextPaint textPaint, J4.f fVar) {
        o(context, textPaint, fVar);
        android.content.res.ColorStateList colorStateList = this.f1828m;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f9 = this.f1825j;
        float f10 = this.f1823h;
        float f11 = this.f1824i;
        android.content.res.ColorStateList colorStateList2 = this.f1818c;
        textPaint.setShadowLayer(f9, f10, f11, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public void o(android.content.Context context, android.text.TextPaint textPaint, J4.f fVar) {
        if (m(context)) {
            p(context, textPaint, f(context));
        } else {
            h(context, textPaint, fVar);
        }
    }

    public void p(android.content.Context context, android.text.TextPaint textPaint, android.graphics.Typeface typeface) {
        android.graphics.Typeface a9 = J4.j.a(context, typeface);
        if (a9 != null) {
            typeface = a9;
        }
        textPaint.setTypeface(typeface);
        int i9 = this.f1820e & (~typeface.getStyle());
        textPaint.setFakeBoldText((i9 & 1) != 0);
        textPaint.setTextSkewX((i9 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f1829n);
        if (this.f1826k) {
            textPaint.setLetterSpacing(this.f1827l);
        }
    }
}
