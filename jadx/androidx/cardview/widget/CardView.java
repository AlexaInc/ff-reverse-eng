package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import x.AbstractC2447a;
import x.AbstractC2448b;
import x.AbstractC2449c;
import x.AbstractC2450d;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class CardView extends FrameLayout {

    /* renamed from: h, reason: collision with root package name */
    private static final int[] f5398h = {R.attr.colorBackground};

    /* renamed from: i, reason: collision with root package name */
    private static final c f5399i;

    /* renamed from: a, reason: collision with root package name */
    private boolean f5400a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f5401b;

    /* renamed from: c, reason: collision with root package name */
    int f5402c;

    /* renamed from: d, reason: collision with root package name */
    int f5403d;

    /* renamed from: e, reason: collision with root package name */
    final Rect f5404e;

    /* renamed from: f, reason: collision with root package name */
    final Rect f5405f;

    /* renamed from: g, reason: collision with root package name */
    private final b f5406g;

    class a implements b {

        /* renamed from: a, reason: collision with root package name */
        private Drawable f5407a;

        a() {
        }

        @Override // androidx.cardview.widget.b
        public void a(Drawable drawable) {
            this.f5407a = drawable;
            CardView.this.setBackgroundDrawable(drawable);
        }

        @Override // androidx.cardview.widget.b
        public boolean b() {
            return CardView.this.getPreventCornerOverlap();
        }

        @Override // androidx.cardview.widget.b
        public boolean c() {
            return CardView.this.getUseCompatPadding();
        }

        @Override // androidx.cardview.widget.b
        public Drawable d() {
            return this.f5407a;
        }

        @Override // androidx.cardview.widget.b
        public View e() {
            return CardView.this;
        }

        @Override // androidx.cardview.widget.b
        public void f(int i5, int i6, int i7, int i8) {
            CardView.this.f5405f.set(i5, i6, i7, i8);
            CardView cardView = CardView.this;
            Rect rect = cardView.f5404e;
            CardView.super.setPadding(i5 + rect.left, i6 + rect.top, i7 + rect.right, i8 + rect.bottom);
        }
    }

    static {
        androidx.cardview.widget.a aVar = new androidx.cardview.widget.a();
        f5399i = aVar;
        aVar.i();
    }

    public CardView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC2447a.f23838a);
    }

    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return f5399i.h(this.f5406g);
    }

    public float getCardElevation() {
        return f5399i.c(this.f5406g);
    }

    public int getContentPaddingBottom() {
        return this.f5404e.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f5404e.left;
    }

    public int getContentPaddingRight() {
        return this.f5404e.right;
    }

    public int getContentPaddingTop() {
        return this.f5404e.top;
    }

    public float getMaxCardElevation() {
        return f5399i.g(this.f5406g);
    }

    public boolean getPreventCornerOverlap() {
        return this.f5401b;
    }

    public float getRadius() {
        return f5399i.d(this.f5406g);
    }

    public boolean getUseCompatPadding() {
        return this.f5400a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i5, int i6) {
        if (f5399i instanceof androidx.cardview.widget.a) {
            super.onMeasure(i5, i6);
            return;
        }
        int mode = View.MeasureSpec.getMode(i5);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            i5 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(r0.k(this.f5406g)), View.MeasureSpec.getSize(i5)), mode);
        }
        int mode2 = View.MeasureSpec.getMode(i6);
        if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
            i6 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(r0.j(this.f5406g)), View.MeasureSpec.getSize(i6)), mode2);
        }
        super.onMeasure(i5, i6);
    }

    public void setCardBackgroundColor(int i5) {
        f5399i.m(this.f5406g, ColorStateList.valueOf(i5));
    }

    public void setCardElevation(float f5) {
        f5399i.f(this.f5406g, f5);
    }

    public void setMaxCardElevation(float f5) {
        f5399i.n(this.f5406g, f5);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i5) {
        this.f5403d = i5;
        super.setMinimumHeight(i5);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i5) {
        this.f5402c = i5;
        super.setMinimumWidth(i5);
    }

    @Override // android.view.View
    public void setPadding(int i5, int i6, int i7, int i8) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i5, int i6, int i7, int i8) {
    }

    public void setPreventCornerOverlap(boolean z5) {
        if (z5 != this.f5401b) {
            this.f5401b = z5;
            f5399i.l(this.f5406g);
        }
    }

    public void setRadius(float f5) {
        f5399i.b(this.f5406g, f5);
    }

    public void setUseCompatPadding(boolean z5) {
        if (this.f5400a != z5) {
            this.f5400a = z5;
            f5399i.e(this.f5406g);
        }
    }

    public CardView(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        ColorStateList valueOf;
        Rect rect = new Rect();
        this.f5404e = rect;
        this.f5405f = new Rect();
        a aVar = new a();
        this.f5406g = aVar;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2450d.f23842a, i5, AbstractC2449c.f23841a);
        if (obtainStyledAttributes.hasValue(AbstractC2450d.f23845d)) {
            valueOf = obtainStyledAttributes.getColorStateList(AbstractC2450d.f23845d);
        } else {
            TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(f5398h);
            int color = obtainStyledAttributes2.getColor(0, 0);
            obtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            valueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(AbstractC2448b.f23840b) : getResources().getColor(AbstractC2448b.f23839a));
        }
        ColorStateList colorStateList = valueOf;
        float dimension = obtainStyledAttributes.getDimension(AbstractC2450d.f23846e, 0.0f);
        float dimension2 = obtainStyledAttributes.getDimension(AbstractC2450d.f23847f, 0.0f);
        float dimension3 = obtainStyledAttributes.getDimension(AbstractC2450d.f23848g, 0.0f);
        this.f5400a = obtainStyledAttributes.getBoolean(AbstractC2450d.f23850i, false);
        this.f5401b = obtainStyledAttributes.getBoolean(AbstractC2450d.f23849h, true);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(AbstractC2450d.f23851j, 0);
        rect.left = obtainStyledAttributes.getDimensionPixelSize(AbstractC2450d.f23853l, dimensionPixelSize);
        rect.top = obtainStyledAttributes.getDimensionPixelSize(AbstractC2450d.f23855n, dimensionPixelSize);
        rect.right = obtainStyledAttributes.getDimensionPixelSize(AbstractC2450d.f23854m, dimensionPixelSize);
        rect.bottom = obtainStyledAttributes.getDimensionPixelSize(AbstractC2450d.f23852k, dimensionPixelSize);
        float f5 = dimension2 > dimension3 ? dimension2 : dimension3;
        this.f5402c = obtainStyledAttributes.getDimensionPixelSize(AbstractC2450d.f23843b, 0);
        this.f5403d = obtainStyledAttributes.getDimensionPixelSize(AbstractC2450d.f23844c, 0);
        obtainStyledAttributes.recycle();
        f5399i.a(aVar, context, colorStateList, dimension, dimension2, f5);
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        f5399i.m(this.f5406g, colorStateList);
    }
}
