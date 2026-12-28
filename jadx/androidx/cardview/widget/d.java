package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class d extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    private float f5409a;

    /* renamed from: c, reason: collision with root package name */
    private final RectF f5411c;

    /* renamed from: d, reason: collision with root package name */
    private final Rect f5412d;

    /* renamed from: e, reason: collision with root package name */
    private float f5413e;

    /* renamed from: h, reason: collision with root package name */
    private ColorStateList f5416h;

    /* renamed from: i, reason: collision with root package name */
    private PorterDuffColorFilter f5417i;

    /* renamed from: j, reason: collision with root package name */
    private ColorStateList f5418j;

    /* renamed from: f, reason: collision with root package name */
    private boolean f5414f = false;

    /* renamed from: g, reason: collision with root package name */
    private boolean f5415g = true;

    /* renamed from: k, reason: collision with root package name */
    private PorterDuff.Mode f5419k = PorterDuff.Mode.SRC_IN;

    /* renamed from: b, reason: collision with root package name */
    private final Paint f5410b = new Paint(5);

    d(ColorStateList colorStateList, float f5) {
        this.f5409a = f5;
        e(colorStateList);
        this.f5411c = new RectF();
        this.f5412d = new Rect();
    }

    private PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    private void e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f5416h = colorStateList;
        this.f5410b.setColor(colorStateList.getColorForState(getState(), this.f5416h.getDefaultColor()));
    }

    private void i(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f5411c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f5412d.set(rect);
        if (this.f5414f) {
            this.f5412d.inset((int) Math.ceil(e.a(this.f5413e, this.f5409a, this.f5415g)), (int) Math.ceil(e.b(this.f5413e, this.f5409a, this.f5415g)));
            this.f5411c.set(this.f5412d);
        }
    }

    public ColorStateList b() {
        return this.f5416h;
    }

    float c() {
        return this.f5413e;
    }

    public float d() {
        return this.f5409a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z5;
        Paint paint = this.f5410b;
        if (this.f5417i == null || paint.getColorFilter() != null) {
            z5 = false;
        } else {
            paint.setColorFilter(this.f5417i);
            z5 = true;
        }
        RectF rectF = this.f5411c;
        float f5 = this.f5409a;
        canvas.drawRoundRect(rectF, f5, f5, paint);
        if (z5) {
            paint.setColorFilter(null);
        }
    }

    public void f(ColorStateList colorStateList) {
        e(colorStateList);
        invalidateSelf();
    }

    void g(float f5, boolean z5, boolean z6) {
        if (f5 == this.f5413e && this.f5414f == z5 && this.f5415g == z6) {
            return;
        }
        this.f5413e = f5;
        this.f5414f = z5;
        this.f5415g = z6;
        i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f5412d, this.f5409a);
    }

    void h(float f5) {
        if (f5 == this.f5409a) {
            return;
        }
        this.f5409a = f5;
        i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f5418j;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f5416h;
        return (colorStateList2 != null && colorStateList2.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        i(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f5416h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z5 = colorForState != this.f5410b.getColor();
        if (z5) {
            this.f5410b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f5418j;
        if (colorStateList2 == null || (mode = this.f5419k) == null) {
            return z5;
        }
        this.f5417i = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i5) {
        this.f5410b.setAlpha(i5);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f5410b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f5418j = colorStateList;
        this.f5417i = a(colorStateList, this.f5419k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f5419k = mode;
        this.f5417i = a(this.f5418j, mode);
        invalidateSelf();
    }
}
