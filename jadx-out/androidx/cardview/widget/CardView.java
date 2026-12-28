package androidx.cardview.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public class CardView extends android.widget.FrameLayout {

    /* renamed from: h, reason: collision with root package name */
    private static final int[] f8341h = {android.R.attr.colorBackground};

    /* renamed from: i, reason: collision with root package name */
    private static final androidx.cardview.widget.c f8342i;

    /* renamed from: a, reason: collision with root package name */
    private boolean f8343a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f8344b;

    /* renamed from: c, reason: collision with root package name */
    int f8345c;

    /* renamed from: d, reason: collision with root package name */
    int f8346d;

    /* renamed from: e, reason: collision with root package name */
    final android.graphics.Rect f8347e;

    /* renamed from: f, reason: collision with root package name */
    final android.graphics.Rect f8348f;

    /* renamed from: g, reason: collision with root package name */
    private final androidx.cardview.widget.b f8349g;

    class a implements androidx.cardview.widget.b {

        /* renamed from: a, reason: collision with root package name */
        private android.graphics.drawable.Drawable f8350a;

        a() {
        }

        @Override // androidx.cardview.widget.b
        public void a(android.graphics.drawable.Drawable drawable) {
            this.f8350a = drawable;
            androidx.cardview.widget.CardView.this.setBackgroundDrawable(drawable);
        }

        @Override // androidx.cardview.widget.b
        public boolean b() {
            return androidx.cardview.widget.CardView.this.getPreventCornerOverlap();
        }

        @Override // androidx.cardview.widget.b
        public boolean c() {
            return androidx.cardview.widget.CardView.this.getUseCompatPadding();
        }

        @Override // androidx.cardview.widget.b
        public android.graphics.drawable.Drawable d() {
            return this.f8350a;
        }

        @Override // androidx.cardview.widget.b
        public android.view.View e() {
            return androidx.cardview.widget.CardView.this;
        }

        @Override // androidx.cardview.widget.b
        public void f(int i9, int i10, int i11, int i12) {
            androidx.cardview.widget.CardView.this.f8348f.set(i9, i10, i11, i12);
            androidx.cardview.widget.CardView cardView = androidx.cardview.widget.CardView.this;
            android.graphics.Rect rect = cardView.f8347e;
            androidx.cardview.widget.CardView.super.setPadding(i9 + rect.left, i10 + rect.top, i11 + rect.right, i12 + rect.bottom);
        }
    }

    static {
        androidx.cardview.widget.a aVar = new androidx.cardview.widget.a();
        f8342i = aVar;
        aVar.i();
    }

    public CardView(@androidx.annotation.NonNull android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, x.AbstractC3391a.f32103a);
    }

    @androidx.annotation.NonNull
    public android.content.res.ColorStateList getCardBackgroundColor() {
        return f8342i.h(this.f8349g);
    }

    public float getCardElevation() {
        return f8342i.c(this.f8349g);
    }

    public int getContentPaddingBottom() {
        return this.f8347e.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f8347e.left;
    }

    public int getContentPaddingRight() {
        return this.f8347e.right;
    }

    public int getContentPaddingTop() {
        return this.f8347e.top;
    }

    public float getMaxCardElevation() {
        return f8342i.g(this.f8349g);
    }

    public boolean getPreventCornerOverlap() {
        return this.f8344b;
    }

    public float getRadius() {
        return f8342i.d(this.f8349g);
    }

    public boolean getUseCompatPadding() {
        return this.f8343a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i9, int i10) {
        if (f8342i instanceof androidx.cardview.widget.a) {
            super.onMeasure(i9, i10);
            return;
        }
        int mode = android.view.View.MeasureSpec.getMode(i9);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            i9 = android.view.View.MeasureSpec.makeMeasureSpec(java.lang.Math.max((int) java.lang.Math.ceil(r0.k(this.f8349g)), android.view.View.MeasureSpec.getSize(i9)), mode);
        }
        int mode2 = android.view.View.MeasureSpec.getMode(i10);
        if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
            i10 = android.view.View.MeasureSpec.makeMeasureSpec(java.lang.Math.max((int) java.lang.Math.ceil(r0.j(this.f8349g)), android.view.View.MeasureSpec.getSize(i10)), mode2);
        }
        super.onMeasure(i9, i10);
    }

    public void setCardBackgroundColor(int i9) {
        f8342i.m(this.f8349g, android.content.res.ColorStateList.valueOf(i9));
    }

    public void setCardElevation(float f9) {
        f8342i.f(this.f8349g, f9);
    }

    public void setMaxCardElevation(float f9) {
        f8342i.n(this.f8349g, f9);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i9) {
        this.f8346d = i9;
        super.setMinimumHeight(i9);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i9) {
        this.f8345c = i9;
        super.setMinimumWidth(i9);
    }

    @Override // android.view.View
    public void setPadding(int i9, int i10, int i11, int i12) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i9, int i10, int i11, int i12) {
    }

    public void setPreventCornerOverlap(boolean z9) {
        if (z9 != this.f8344b) {
            this.f8344b = z9;
            f8342i.l(this.f8349g);
        }
    }

    public void setRadius(float f9) {
        f8342i.b(this.f8349g, f9);
    }

    public void setUseCompatPadding(boolean z9) {
        if (this.f8343a != z9) {
            this.f8343a = z9;
            f8342i.e(this.f8349g);
        }
    }

    public CardView(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        android.content.res.ColorStateList valueOf;
        android.graphics.Rect rect = new android.graphics.Rect();
        this.f8347e = rect;
        this.f8348f = new android.graphics.Rect();
        androidx.cardview.widget.CardView.a aVar = new androidx.cardview.widget.CardView.a();
        this.f8349g = aVar;
        android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, x.AbstractC3394d.f32107a, i9, x.AbstractC3393c.f32106a);
        if (obtainStyledAttributes.hasValue(x.AbstractC3394d.f32110d)) {
            valueOf = obtainStyledAttributes.getColorStateList(x.AbstractC3394d.f32110d);
        } else {
            android.content.res.TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(f8341h);
            int color = obtainStyledAttributes2.getColor(0, 0);
            obtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            android.graphics.Color.colorToHSV(color, fArr);
            valueOf = android.content.res.ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(x.AbstractC3392b.f32105b) : getResources().getColor(x.AbstractC3392b.f32104a));
        }
        android.content.res.ColorStateList colorStateList = valueOf;
        float dimension = obtainStyledAttributes.getDimension(x.AbstractC3394d.f32111e, 0.0f);
        float dimension2 = obtainStyledAttributes.getDimension(x.AbstractC3394d.f32112f, 0.0f);
        float dimension3 = obtainStyledAttributes.getDimension(x.AbstractC3394d.f32113g, 0.0f);
        this.f8343a = obtainStyledAttributes.getBoolean(x.AbstractC3394d.f32115i, false);
        this.f8344b = obtainStyledAttributes.getBoolean(x.AbstractC3394d.f32114h, true);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(x.AbstractC3394d.f32116j, 0);
        rect.left = obtainStyledAttributes.getDimensionPixelSize(x.AbstractC3394d.f32118l, dimensionPixelSize);
        rect.top = obtainStyledAttributes.getDimensionPixelSize(x.AbstractC3394d.f32120n, dimensionPixelSize);
        rect.right = obtainStyledAttributes.getDimensionPixelSize(x.AbstractC3394d.f32119m, dimensionPixelSize);
        rect.bottom = obtainStyledAttributes.getDimensionPixelSize(x.AbstractC3394d.f32117k, dimensionPixelSize);
        float f9 = dimension2 > dimension3 ? dimension2 : dimension3;
        this.f8345c = obtainStyledAttributes.getDimensionPixelSize(x.AbstractC3394d.f32108b, 0);
        this.f8346d = obtainStyledAttributes.getDimensionPixelSize(x.AbstractC3394d.f32109c, 0);
        obtainStyledAttributes.recycle();
        f8342i.a(aVar, context, colorStateList, dimension, dimension2, f9);
    }

    public void setCardBackgroundColor(android.content.res.ColorStateList colorStateList) {
        f8342i.m(this.f8349g, colorStateList);
    }
}
