package N;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class c extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    final Bitmap f1578a;

    /* renamed from: b, reason: collision with root package name */
    private int f1579b;

    /* renamed from: e, reason: collision with root package name */
    private final BitmapShader f1582e;

    /* renamed from: g, reason: collision with root package name */
    private float f1584g;

    /* renamed from: k, reason: collision with root package name */
    private boolean f1588k;

    /* renamed from: l, reason: collision with root package name */
    private int f1589l;

    /* renamed from: m, reason: collision with root package name */
    private int f1590m;

    /* renamed from: c, reason: collision with root package name */
    private int f1580c = 119;

    /* renamed from: d, reason: collision with root package name */
    private final Paint f1581d = new Paint(3);

    /* renamed from: f, reason: collision with root package name */
    private final Matrix f1583f = new Matrix();

    /* renamed from: h, reason: collision with root package name */
    final Rect f1585h = new Rect();

    /* renamed from: i, reason: collision with root package name */
    private final RectF f1586i = new RectF();

    /* renamed from: j, reason: collision with root package name */
    private boolean f1587j = true;

    c(Resources resources, Bitmap bitmap) {
        this.f1579b = 160;
        if (resources != null) {
            this.f1579b = resources.getDisplayMetrics().densityDpi;
        }
        this.f1578a = bitmap;
        if (bitmap != null) {
            a();
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f1582e = new BitmapShader(bitmap, tileMode, tileMode);
        } else {
            this.f1590m = -1;
            this.f1589l = -1;
            this.f1582e = null;
        }
    }

    private void a() {
        this.f1589l = this.f1578a.getScaledWidth(this.f1579b);
        this.f1590m = this.f1578a.getScaledHeight(this.f1579b);
    }

    private static boolean d(float f5) {
        return f5 > 0.05f;
    }

    private void g() {
        this.f1584g = Math.min(this.f1590m, this.f1589l) / 2;
    }

    public float b() {
        return this.f1584g;
    }

    abstract void c(int i5, int i6, int i7, Rect rect, Rect rect2);

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f1578a;
        if (bitmap == null) {
            return;
        }
        h();
        if (this.f1581d.getShader() == null) {
            canvas.drawBitmap(bitmap, (Rect) null, this.f1585h, this.f1581d);
            return;
        }
        RectF rectF = this.f1586i;
        float f5 = this.f1584g;
        canvas.drawRoundRect(rectF, f5, f5, this.f1581d);
    }

    public void e(boolean z5) {
        this.f1588k = z5;
        this.f1587j = true;
        if (!z5) {
            f(0.0f);
            return;
        }
        g();
        this.f1581d.setShader(this.f1582e);
        invalidateSelf();
    }

    public void f(float f5) {
        if (this.f1584g == f5) {
            return;
        }
        this.f1588k = false;
        if (d(f5)) {
            this.f1581d.setShader(this.f1582e);
        } else {
            this.f1581d.setShader(null);
        }
        this.f1584g = f5;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f1581d.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f1581d.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f1590m;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f1589l;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Bitmap bitmap;
        return (this.f1580c != 119 || this.f1588k || (bitmap = this.f1578a) == null || bitmap.hasAlpha() || this.f1581d.getAlpha() < 255 || d(this.f1584g)) ? -3 : -1;
    }

    void h() {
        c cVar;
        if (this.f1587j) {
            if (this.f1588k) {
                int min = Math.min(this.f1589l, this.f1590m);
                cVar = this;
                cVar.c(this.f1580c, min, min, getBounds(), this.f1585h);
                int min2 = Math.min(cVar.f1585h.width(), cVar.f1585h.height());
                cVar.f1585h.inset(Math.max(0, (cVar.f1585h.width() - min2) / 2), Math.max(0, (cVar.f1585h.height() - min2) / 2));
                cVar.f1584g = min2 * 0.5f;
            } else {
                cVar = this;
                cVar.c(cVar.f1580c, cVar.f1589l, cVar.f1590m, getBounds(), cVar.f1585h);
            }
            cVar.f1586i.set(cVar.f1585h);
            if (cVar.f1582e != null) {
                Matrix matrix = cVar.f1583f;
                RectF rectF = cVar.f1586i;
                matrix.setTranslate(rectF.left, rectF.top);
                cVar.f1583f.preScale(cVar.f1586i.width() / cVar.f1578a.getWidth(), cVar.f1586i.height() / cVar.f1578a.getHeight());
                cVar.f1582e.setLocalMatrix(cVar.f1583f);
                cVar.f1581d.setShader(cVar.f1582e);
            }
            cVar.f1587j = false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.f1588k) {
            g();
        }
        this.f1587j = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i5) {
        if (i5 != this.f1581d.getAlpha()) {
            this.f1581d.setAlpha(i5);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f1581d.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z5) {
        this.f1581d.setDither(z5);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z5) {
        this.f1581d.setFilterBitmap(z5);
        invalidateSelf();
    }
}
