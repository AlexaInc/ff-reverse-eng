package androidx.vectordrawable.graphics.drawable;

import L.k;
import M.d;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import com.appff.haptic.base.Utils;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import y.C2504a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class j extends androidx.vectordrawable.graphics.drawable.i {

    /* renamed from: k, reason: collision with root package name */
    static final PorterDuff.Mode f8506k = PorterDuff.Mode.SRC_IN;

    /* renamed from: b, reason: collision with root package name */
    private h f8507b;

    /* renamed from: c, reason: collision with root package name */
    private PorterDuffColorFilter f8508c;

    /* renamed from: d, reason: collision with root package name */
    private ColorFilter f8509d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f8510e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f8511f;

    /* renamed from: g, reason: collision with root package name */
    private Drawable.ConstantState f8512g;

    /* renamed from: h, reason: collision with root package name */
    private final float[] f8513h;

    /* renamed from: i, reason: collision with root package name */
    private final Matrix f8514i;

    /* renamed from: j, reason: collision with root package name */
    private final Rect f8515j;

    private static class b extends f {
        b() {
        }

        private void f(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f8542b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f8541a = M.d.d(string2);
            }
            this.f8543c = k.k(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        @Override // androidx.vectordrawable.graphics.drawable.j.f
        public boolean c() {
            return true;
        }

        public void e(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (k.r(xmlPullParser, "pathData")) {
                TypedArray s5 = k.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f8477d);
                f(s5, xmlPullParser);
                s5.recycle();
            }
        }

        b(b bVar) {
            super(bVar);
        }
    }

    private static abstract class e {
        private e() {
        }

        public boolean a() {
            return false;
        }

        public boolean b(int[] iArr) {
            return false;
        }
    }

    private static class h extends Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        int f8562a;

        /* renamed from: b, reason: collision with root package name */
        g f8563b;

        /* renamed from: c, reason: collision with root package name */
        ColorStateList f8564c;

        /* renamed from: d, reason: collision with root package name */
        PorterDuff.Mode f8565d;

        /* renamed from: e, reason: collision with root package name */
        boolean f8566e;

        /* renamed from: f, reason: collision with root package name */
        Bitmap f8567f;

        /* renamed from: g, reason: collision with root package name */
        ColorStateList f8568g;

        /* renamed from: h, reason: collision with root package name */
        PorterDuff.Mode f8569h;

        /* renamed from: i, reason: collision with root package name */
        int f8570i;

        /* renamed from: j, reason: collision with root package name */
        boolean f8571j;

        /* renamed from: k, reason: collision with root package name */
        boolean f8572k;

        /* renamed from: l, reason: collision with root package name */
        Paint f8573l;

        public h(h hVar) {
            this.f8564c = null;
            this.f8565d = j.f8506k;
            if (hVar != null) {
                this.f8562a = hVar.f8562a;
                g gVar = new g(hVar.f8563b);
                this.f8563b = gVar;
                if (hVar.f8563b.f8550e != null) {
                    gVar.f8550e = new Paint(hVar.f8563b.f8550e);
                }
                if (hVar.f8563b.f8549d != null) {
                    this.f8563b.f8549d = new Paint(hVar.f8563b.f8549d);
                }
                this.f8564c = hVar.f8564c;
                this.f8565d = hVar.f8565d;
                this.f8566e = hVar.f8566e;
            }
        }

        public boolean a(int i5, int i6) {
            return i5 == this.f8567f.getWidth() && i6 == this.f8567f.getHeight();
        }

        public boolean b() {
            return !this.f8572k && this.f8568g == this.f8564c && this.f8569h == this.f8565d && this.f8571j == this.f8566e && this.f8570i == this.f8563b.getRootAlpha();
        }

        public void c(int i5, int i6) {
            if (this.f8567f == null || !a(i5, i6)) {
                this.f8567f = Bitmap.createBitmap(i5, i6, Bitmap.Config.ARGB_8888);
                this.f8572k = true;
            }
        }

        public void d(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f8567f, (Rect) null, rect, e(colorFilter));
        }

        public Paint e(ColorFilter colorFilter) {
            if (!f() && colorFilter == null) {
                return null;
            }
            if (this.f8573l == null) {
                Paint paint = new Paint();
                this.f8573l = paint;
                paint.setFilterBitmap(true);
            }
            this.f8573l.setAlpha(this.f8563b.getRootAlpha());
            this.f8573l.setColorFilter(colorFilter);
            return this.f8573l;
        }

        public boolean f() {
            return this.f8563b.getRootAlpha() < 255;
        }

        public boolean g() {
            return this.f8563b.f();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f8562a;
        }

        public boolean h(int[] iArr) {
            boolean g5 = this.f8563b.g(iArr);
            this.f8572k |= g5;
            return g5;
        }

        public void i() {
            this.f8568g = this.f8564c;
            this.f8569h = this.f8565d;
            this.f8570i = this.f8563b.getRootAlpha();
            this.f8571j = this.f8566e;
            this.f8572k = false;
        }

        public void j(int i5, int i6) {
            this.f8567f.eraseColor(0);
            this.f8563b.b(new Canvas(this.f8567f), i5, i6, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new j(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new j(this);
        }

        public h() {
            this.f8564c = null;
            this.f8565d = j.f8506k;
            this.f8563b = new g();
        }
    }

    j() {
        this.f8511f = true;
        this.f8513h = new float[9];
        this.f8514i = new Matrix();
        this.f8515j = new Rect();
        this.f8507b = new h();
    }

    static int a(int i5, float f5) {
        return (i5 & 16777215) | (((int) (Color.alpha(i5) * f5)) << 24);
    }

    public static j b(Resources resources, int i5, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            j jVar = new j();
            jVar.f8505a = L.h.e(resources, i5, theme);
            jVar.f8512g = new i(jVar.f8505a.getConstantState());
            return jVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i5);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next == 2) {
                return c(resources, xml, asAttributeSet, theme);
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e5) {
            Log.e("VectorDrawableCompat", "parser error", e5);
            return null;
        } catch (XmlPullParserException e6) {
            Log.e("VectorDrawableCompat", "parser error", e6);
            return null;
        }
    }

    public static j c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        j jVar = new j();
        jVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return jVar;
    }

    private void e(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        h hVar = this.f8507b;
        g gVar = hVar.f8563b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(gVar.f8553h);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z5 = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                d dVar = (d) arrayDeque.peek();
                if ("path".equals(name)) {
                    c cVar = new c();
                    cVar.g(resources, attributeSet, theme, xmlPullParser);
                    dVar.f8529b.add(cVar);
                    if (cVar.getPathName() != null) {
                        gVar.f8561p.put(cVar.getPathName(), cVar);
                    }
                    hVar.f8562a = cVar.f8544d | hVar.f8562a;
                    z5 = false;
                } else if ("clip-path".equals(name)) {
                    b bVar = new b();
                    bVar.e(resources, attributeSet, theme, xmlPullParser);
                    dVar.f8529b.add(bVar);
                    if (bVar.getPathName() != null) {
                        gVar.f8561p.put(bVar.getPathName(), bVar);
                    }
                    hVar.f8562a = bVar.f8544d | hVar.f8562a;
                } else if ("group".equals(name)) {
                    d dVar2 = new d();
                    dVar2.c(resources, attributeSet, theme, xmlPullParser);
                    dVar.f8529b.add(dVar2);
                    arrayDeque.push(dVar2);
                    if (dVar2.getGroupName() != null) {
                        gVar.f8561p.put(dVar2.getGroupName(), dVar2);
                    }
                    hVar.f8562a = dVar2.f8538k | hVar.f8562a;
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z5) {
            throw new XmlPullParserException("no path defined");
        }
    }

    private boolean f() {
        return isAutoMirrored() && N.a.f(this) == 1;
    }

    private static PorterDuff.Mode g(int i5, PorterDuff.Mode mode) {
        if (i5 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i5 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i5 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i5) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    private void i(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
        h hVar = this.f8507b;
        g gVar = hVar.f8563b;
        hVar.f8565d = g(k.k(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList g5 = k.g(typedArray, xmlPullParser, theme, "tint", 1);
        if (g5 != null) {
            hVar.f8564c = g5;
        }
        hVar.f8566e = k.e(typedArray, xmlPullParser, "autoMirrored", 5, hVar.f8566e);
        gVar.f8556k = k.j(typedArray, xmlPullParser, "viewportWidth", 7, gVar.f8556k);
        float j5 = k.j(typedArray, xmlPullParser, "viewportHeight", 8, gVar.f8557l);
        gVar.f8557l = j5;
        if (gVar.f8556k <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (j5 <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        gVar.f8554i = typedArray.getDimension(3, gVar.f8554i);
        float dimension = typedArray.getDimension(2, gVar.f8555j);
        gVar.f8555j = dimension;
        if (gVar.f8554i <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
        }
        gVar.setAlpha(k.j(typedArray, xmlPullParser, "alpha", 4, gVar.getAlpha()));
        String string = typedArray.getString(0);
        if (string != null) {
            gVar.f8559n = string;
            gVar.f8561p.put(string, gVar);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f8505a;
        if (drawable == null) {
            return false;
        }
        N.a.b(drawable);
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    Object d(String str) {
        return this.f8507b.f8563b.f8561p.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f8505a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f8515j);
        if (this.f8515j.width() <= 0 || this.f8515j.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f8509d;
        if (colorFilter == null) {
            colorFilter = this.f8508c;
        }
        canvas.getMatrix(this.f8514i);
        this.f8514i.getValues(this.f8513h);
        float abs = Math.abs(this.f8513h[0]);
        float abs2 = Math.abs(this.f8513h[4]);
        float abs3 = Math.abs(this.f8513h[1]);
        float abs4 = Math.abs(this.f8513h[3]);
        if (abs3 != 0.0f || abs4 != 0.0f) {
            abs = 1.0f;
            abs2 = 1.0f;
        }
        int min = Math.min(2048, (int) (this.f8515j.width() * abs));
        int min2 = Math.min(2048, (int) (this.f8515j.height() * abs2));
        if (min <= 0 || min2 <= 0) {
            return;
        }
        int save = canvas.save();
        Rect rect = this.f8515j;
        canvas.translate(rect.left, rect.top);
        if (f()) {
            canvas.translate(this.f8515j.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.f8515j.offsetTo(0, 0);
        this.f8507b.c(min, min2);
        if (!this.f8511f) {
            this.f8507b.j(min, min2);
        } else if (!this.f8507b.b()) {
            this.f8507b.j(min, min2);
            this.f8507b.i();
        }
        this.f8507b.d(canvas, colorFilter, this.f8515j);
        canvas.restoreToCount(save);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f8505a;
        return drawable != null ? N.a.d(drawable) : this.f8507b.f8563b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f8505a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f8507b.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f8505a;
        return drawable != null ? N.a.e(drawable) : this.f8509d;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f8505a != null && Build.VERSION.SDK_INT >= 24) {
            return new i(this.f8505a.getConstantState());
        }
        this.f8507b.f8562a = getChangingConfigurations();
        return this.f8507b;
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f8505a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f8507b.f8563b.f8555j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f8505a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f8507b.f8563b.f8554i;
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f8505a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    void h(boolean z5) {
        this.f8511f = z5;
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = this.f8505a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f8505a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f8505a;
        return drawable != null ? N.a.h(drawable) : this.f8507b.f8566e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f8505a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        h hVar = this.f8507b;
        if (hVar == null) {
            return false;
        }
        if (hVar.g()) {
            return true;
        }
        ColorStateList colorStateList = this.f8507b.f8564c;
        return colorStateList != null && colorStateList.isStateful();
    }

    PorterDuffColorFilter j(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f8505a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f8510e && super.mutate() == this) {
            this.f8507b = new h(this.f8507b);
            this.f8510e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f8505a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean z5;
        PorterDuff.Mode mode;
        Drawable drawable = this.f8505a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        h hVar = this.f8507b;
        ColorStateList colorStateList = hVar.f8564c;
        if (colorStateList == null || (mode = hVar.f8565d) == null) {
            z5 = false;
        } else {
            this.f8508c = j(this.f8508c, colorStateList, mode);
            invalidateSelf();
            z5 = true;
        }
        if (!hVar.g() || !hVar.h(iArr)) {
            return z5;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j5) {
        Drawable drawable = this.f8505a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j5);
        } else {
            super.scheduleSelf(runnable, j5);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i5) {
        Drawable drawable = this.f8505a;
        if (drawable != null) {
            drawable.setAlpha(i5);
        } else if (this.f8507b.f8563b.getRootAlpha() != i5) {
            this.f8507b.f8563b.setRootAlpha(i5);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z5) {
        Drawable drawable = this.f8505a;
        if (drawable != null) {
            N.a.j(drawable, z5);
        } else {
            this.f8507b.f8566e = z5;
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i5) {
        super.setChangingConfigurations(i5);
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i5, PorterDuff.Mode mode) {
        super.setColorFilter(i5, mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z5) {
        super.setFilterBitmap(z5);
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f5, float f6) {
        super.setHotspot(f5, f6);
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i5, int i6, int i7, int i8) {
        super.setHotspotBounds(i5, i6, i7, i8);
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i5) {
        Drawable drawable = this.f8505a;
        if (drawable != null) {
            N.a.n(drawable, i5);
        } else {
            setTintList(ColorStateList.valueOf(i5));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f8505a;
        if (drawable != null) {
            N.a.o(drawable, colorStateList);
            return;
        }
        h hVar = this.f8507b;
        if (hVar.f8564c != colorStateList) {
            hVar.f8564c = colorStateList;
            this.f8508c = j(this.f8508c, colorStateList, hVar.f8565d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f8505a;
        if (drawable != null) {
            N.a.p(drawable, mode);
            return;
        }
        h hVar = this.f8507b;
        if (hVar.f8565d != mode) {
            hVar.f8565d = mode;
            this.f8508c = j(this.f8508c, hVar.f8564c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z5, boolean z6) {
        Drawable drawable = this.f8505a;
        return drawable != null ? drawable.setVisible(z5, z6) : super.setVisible(z5, z6);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f8505a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    private static class i extends Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        private final Drawable.ConstantState f8574a;

        public i(Drawable.ConstantState constantState) {
            this.f8574a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f8574a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f8574a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            j jVar = new j();
            jVar.f8505a = (VectorDrawable) this.f8574a.newDrawable();
            return jVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            j jVar = new j();
            jVar.f8505a = (VectorDrawable) this.f8574a.newDrawable(resources);
            return jVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            j jVar = new j();
            jVar.f8505a = (VectorDrawable) this.f8574a.newDrawable(resources, theme);
            return jVar;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f8505a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f8509d = colorFilter;
            invalidateSelf();
        }
    }

    private static abstract class f extends e {

        /* renamed from: a, reason: collision with root package name */
        protected d.b[] f8541a;

        /* renamed from: b, reason: collision with root package name */
        String f8542b;

        /* renamed from: c, reason: collision with root package name */
        int f8543c;

        /* renamed from: d, reason: collision with root package name */
        int f8544d;

        public f() {
            super();
            this.f8541a = null;
            this.f8543c = 0;
        }

        public boolean c() {
            return false;
        }

        public void d(Path path) {
            path.reset();
            d.b[] bVarArr = this.f8541a;
            if (bVarArr != null) {
                d.b.i(bVarArr, path);
            }
        }

        public d.b[] getPathData() {
            return this.f8541a;
        }

        public String getPathName() {
            return this.f8542b;
        }

        public void setPathData(d.b[] bVarArr) {
            if (M.d.b(this.f8541a, bVarArr)) {
                M.d.k(this.f8541a, bVarArr);
            } else {
                this.f8541a = M.d.f(bVarArr);
            }
        }

        public f(f fVar) {
            super();
            this.f8541a = null;
            this.f8543c = 0;
            this.f8542b = fVar.f8542b;
            this.f8544d = fVar.f8544d;
            this.f8541a = M.d.f(fVar.f8541a);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        Drawable drawable = this.f8505a;
        if (drawable != null) {
            N.a.g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        h hVar = this.f8507b;
        hVar.f8563b = new g();
        TypedArray s5 = k.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f8474a);
        i(s5, xmlPullParser, theme);
        s5.recycle();
        hVar.f8562a = getChangingConfigurations();
        hVar.f8572k = true;
        e(resources, xmlPullParser, attributeSet, theme);
        this.f8508c = j(this.f8508c, hVar.f8564c, hVar.f8565d);
    }

    j(h hVar) {
        this.f8511f = true;
        this.f8513h = new float[9];
        this.f8514i = new Matrix();
        this.f8515j = new Rect();
        this.f8507b = hVar;
        this.f8508c = j(this.f8508c, hVar.f8564c, hVar.f8565d);
    }

    private static class c extends f {

        /* renamed from: e, reason: collision with root package name */
        private int[] f8516e;

        /* renamed from: f, reason: collision with root package name */
        L.d f8517f;

        /* renamed from: g, reason: collision with root package name */
        float f8518g;

        /* renamed from: h, reason: collision with root package name */
        L.d f8519h;

        /* renamed from: i, reason: collision with root package name */
        float f8520i;

        /* renamed from: j, reason: collision with root package name */
        float f8521j;

        /* renamed from: k, reason: collision with root package name */
        float f8522k;

        /* renamed from: l, reason: collision with root package name */
        float f8523l;

        /* renamed from: m, reason: collision with root package name */
        float f8524m;

        /* renamed from: n, reason: collision with root package name */
        Paint.Cap f8525n;

        /* renamed from: o, reason: collision with root package name */
        Paint.Join f8526o;

        /* renamed from: p, reason: collision with root package name */
        float f8527p;

        c() {
            this.f8518g = 0.0f;
            this.f8520i = 1.0f;
            this.f8521j = 1.0f;
            this.f8522k = 0.0f;
            this.f8523l = 1.0f;
            this.f8524m = 0.0f;
            this.f8525n = Paint.Cap.BUTT;
            this.f8526o = Paint.Join.MITER;
            this.f8527p = 4.0f;
        }

        private Paint.Cap e(int i5, Paint.Cap cap) {
            return i5 != 0 ? i5 != 1 ? i5 != 2 ? cap : Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }

        private Paint.Join f(int i5, Paint.Join join) {
            return i5 != 0 ? i5 != 1 ? i5 != 2 ? join : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER;
        }

        private void h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f8516e = null;
            if (k.r(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f8542b = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f8541a = M.d.d(string2);
                }
                this.f8519h = k.i(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.f8521j = k.j(typedArray, xmlPullParser, "fillAlpha", 12, this.f8521j);
                this.f8525n = e(k.k(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f8525n);
                this.f8526o = f(k.k(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f8526o);
                this.f8527p = k.j(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f8527p);
                this.f8517f = k.i(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.f8520i = k.j(typedArray, xmlPullParser, "strokeAlpha", 11, this.f8520i);
                this.f8518g = k.j(typedArray, xmlPullParser, "strokeWidth", 4, this.f8518g);
                this.f8523l = k.j(typedArray, xmlPullParser, "trimPathEnd", 6, this.f8523l);
                this.f8524m = k.j(typedArray, xmlPullParser, "trimPathOffset", 7, this.f8524m);
                this.f8522k = k.j(typedArray, xmlPullParser, "trimPathStart", 5, this.f8522k);
                this.f8543c = k.k(typedArray, xmlPullParser, "fillType", 13, this.f8543c);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.j.e
        public boolean a() {
            return this.f8519h.i() || this.f8517f.i();
        }

        @Override // androidx.vectordrawable.graphics.drawable.j.e
        public boolean b(int[] iArr) {
            return this.f8517f.j(iArr) | this.f8519h.j(iArr);
        }

        public void g(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray s5 = k.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f8476c);
            h(s5, xmlPullParser, theme);
            s5.recycle();
        }

        float getFillAlpha() {
            return this.f8521j;
        }

        int getFillColor() {
            return this.f8519h.e();
        }

        float getStrokeAlpha() {
            return this.f8520i;
        }

        int getStrokeColor() {
            return this.f8517f.e();
        }

        float getStrokeWidth() {
            return this.f8518g;
        }

        float getTrimPathEnd() {
            return this.f8523l;
        }

        float getTrimPathOffset() {
            return this.f8524m;
        }

        float getTrimPathStart() {
            return this.f8522k;
        }

        void setFillAlpha(float f5) {
            this.f8521j = f5;
        }

        void setFillColor(int i5) {
            this.f8519h.k(i5);
        }

        void setStrokeAlpha(float f5) {
            this.f8520i = f5;
        }

        void setStrokeColor(int i5) {
            this.f8517f.k(i5);
        }

        void setStrokeWidth(float f5) {
            this.f8518g = f5;
        }

        void setTrimPathEnd(float f5) {
            this.f8523l = f5;
        }

        void setTrimPathOffset(float f5) {
            this.f8524m = f5;
        }

        void setTrimPathStart(float f5) {
            this.f8522k = f5;
        }

        c(c cVar) {
            super(cVar);
            this.f8518g = 0.0f;
            this.f8520i = 1.0f;
            this.f8521j = 1.0f;
            this.f8522k = 0.0f;
            this.f8523l = 1.0f;
            this.f8524m = 0.0f;
            this.f8525n = Paint.Cap.BUTT;
            this.f8526o = Paint.Join.MITER;
            this.f8527p = 4.0f;
            this.f8516e = cVar.f8516e;
            this.f8517f = cVar.f8517f;
            this.f8518g = cVar.f8518g;
            this.f8520i = cVar.f8520i;
            this.f8519h = cVar.f8519h;
            this.f8543c = cVar.f8543c;
            this.f8521j = cVar.f8521j;
            this.f8522k = cVar.f8522k;
            this.f8523l = cVar.f8523l;
            this.f8524m = cVar.f8524m;
            this.f8525n = cVar.f8525n;
            this.f8526o = cVar.f8526o;
            this.f8527p = cVar.f8527p;
        }
    }

    private static class g {

        /* renamed from: q, reason: collision with root package name */
        private static final Matrix f8545q = new Matrix();

        /* renamed from: a, reason: collision with root package name */
        private final Path f8546a;

        /* renamed from: b, reason: collision with root package name */
        private final Path f8547b;

        /* renamed from: c, reason: collision with root package name */
        private final Matrix f8548c;

        /* renamed from: d, reason: collision with root package name */
        Paint f8549d;

        /* renamed from: e, reason: collision with root package name */
        Paint f8550e;

        /* renamed from: f, reason: collision with root package name */
        private PathMeasure f8551f;

        /* renamed from: g, reason: collision with root package name */
        private int f8552g;

        /* renamed from: h, reason: collision with root package name */
        final d f8553h;

        /* renamed from: i, reason: collision with root package name */
        float f8554i;

        /* renamed from: j, reason: collision with root package name */
        float f8555j;

        /* renamed from: k, reason: collision with root package name */
        float f8556k;

        /* renamed from: l, reason: collision with root package name */
        float f8557l;

        /* renamed from: m, reason: collision with root package name */
        int f8558m;

        /* renamed from: n, reason: collision with root package name */
        String f8559n;

        /* renamed from: o, reason: collision with root package name */
        Boolean f8560o;

        /* renamed from: p, reason: collision with root package name */
        final C2504a f8561p;

        public g() {
            this.f8548c = new Matrix();
            this.f8554i = 0.0f;
            this.f8555j = 0.0f;
            this.f8556k = 0.0f;
            this.f8557l = 0.0f;
            this.f8558m = Utils.MAX_STRENGTH_VALUE;
            this.f8559n = null;
            this.f8560o = null;
            this.f8561p = new C2504a();
            this.f8553h = new d();
            this.f8546a = new Path();
            this.f8547b = new Path();
        }

        private static float a(float f5, float f6, float f7, float f8) {
            return (f5 * f8) - (f6 * f7);
        }

        private void c(d dVar, Matrix matrix, Canvas canvas, int i5, int i6, ColorFilter colorFilter) {
            d dVar2 = dVar;
            dVar2.f8528a.set(matrix);
            dVar2.f8528a.preConcat(dVar2.f8537j);
            canvas.save();
            int i7 = 0;
            while (i7 < dVar2.f8529b.size()) {
                e eVar = (e) dVar2.f8529b.get(i7);
                if (eVar instanceof d) {
                    c((d) eVar, dVar2.f8528a, canvas, i5, i6, colorFilter);
                } else if (eVar instanceof f) {
                    d(dVar2, (f) eVar, canvas, i5, i6, colorFilter);
                }
                i7++;
                dVar2 = dVar;
            }
            canvas.restore();
        }

        private void d(d dVar, f fVar, Canvas canvas, int i5, int i6, ColorFilter colorFilter) {
            float f5 = i5 / this.f8556k;
            float f6 = i6 / this.f8557l;
            float min = Math.min(f5, f6);
            Matrix matrix = dVar.f8528a;
            this.f8548c.set(matrix);
            this.f8548c.postScale(f5, f6);
            float e5 = e(matrix);
            if (e5 == 0.0f) {
                return;
            }
            fVar.d(this.f8546a);
            Path path = this.f8546a;
            this.f8547b.reset();
            if (fVar.c()) {
                this.f8547b.setFillType(fVar.f8543c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                this.f8547b.addPath(path, this.f8548c);
                canvas.clipPath(this.f8547b);
                return;
            }
            c cVar = (c) fVar;
            float f7 = cVar.f8522k;
            if (f7 != 0.0f || cVar.f8523l != 1.0f) {
                float f8 = cVar.f8524m;
                float f9 = (f7 + f8) % 1.0f;
                float f10 = (cVar.f8523l + f8) % 1.0f;
                if (this.f8551f == null) {
                    this.f8551f = new PathMeasure();
                }
                this.f8551f.setPath(this.f8546a, false);
                float length = this.f8551f.getLength();
                float f11 = f9 * length;
                float f12 = f10 * length;
                path.reset();
                if (f11 > f12) {
                    this.f8551f.getSegment(f11, length, path, true);
                    this.f8551f.getSegment(0.0f, f12, path, true);
                } else {
                    this.f8551f.getSegment(f11, f12, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.f8547b.addPath(path, this.f8548c);
            if (cVar.f8519h.l()) {
                L.d dVar2 = cVar.f8519h;
                if (this.f8550e == null) {
                    Paint paint = new Paint(1);
                    this.f8550e = paint;
                    paint.setStyle(Paint.Style.FILL);
                }
                Paint paint2 = this.f8550e;
                if (dVar2.h()) {
                    Shader f13 = dVar2.f();
                    f13.setLocalMatrix(this.f8548c);
                    paint2.setShader(f13);
                    paint2.setAlpha(Math.round(cVar.f8521j * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(Utils.MAX_STRENGTH_VALUE);
                    paint2.setColor(j.a(dVar2.e(), cVar.f8521j));
                }
                paint2.setColorFilter(colorFilter);
                this.f8547b.setFillType(cVar.f8543c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.f8547b, paint2);
            }
            if (cVar.f8517f.l()) {
                L.d dVar3 = cVar.f8517f;
                if (this.f8549d == null) {
                    Paint paint3 = new Paint(1);
                    this.f8549d = paint3;
                    paint3.setStyle(Paint.Style.STROKE);
                }
                Paint paint4 = this.f8549d;
                Paint.Join join = cVar.f8526o;
                if (join != null) {
                    paint4.setStrokeJoin(join);
                }
                Paint.Cap cap = cVar.f8525n;
                if (cap != null) {
                    paint4.setStrokeCap(cap);
                }
                paint4.setStrokeMiter(cVar.f8527p);
                if (dVar3.h()) {
                    Shader f14 = dVar3.f();
                    f14.setLocalMatrix(this.f8548c);
                    paint4.setShader(f14);
                    paint4.setAlpha(Math.round(cVar.f8520i * 255.0f));
                } else {
                    paint4.setShader(null);
                    paint4.setAlpha(Utils.MAX_STRENGTH_VALUE);
                    paint4.setColor(j.a(dVar3.e(), cVar.f8520i));
                }
                paint4.setColorFilter(colorFilter);
                paint4.setStrokeWidth(cVar.f8518g * min * e5);
                canvas.drawPath(this.f8547b, paint4);
            }
        }

        private float e(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float hypot = (float) Math.hypot(fArr[0], fArr[1]);
            float hypot2 = (float) Math.hypot(fArr[2], fArr[3]);
            float a5 = a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float max = Math.max(hypot, hypot2);
            if (max > 0.0f) {
                return Math.abs(a5) / max;
            }
            return 0.0f;
        }

        public void b(Canvas canvas, int i5, int i6, ColorFilter colorFilter) {
            c(this.f8553h, f8545q, canvas, i5, i6, colorFilter);
        }

        public boolean f() {
            if (this.f8560o == null) {
                this.f8560o = Boolean.valueOf(this.f8553h.a());
            }
            return this.f8560o.booleanValue();
        }

        public boolean g(int[] iArr) {
            return this.f8553h.b(iArr);
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f8558m;
        }

        public void setAlpha(float f5) {
            setRootAlpha((int) (f5 * 255.0f));
        }

        public void setRootAlpha(int i5) {
            this.f8558m = i5;
        }

        public g(g gVar) {
            this.f8548c = new Matrix();
            this.f8554i = 0.0f;
            this.f8555j = 0.0f;
            this.f8556k = 0.0f;
            this.f8557l = 0.0f;
            this.f8558m = Utils.MAX_STRENGTH_VALUE;
            this.f8559n = null;
            this.f8560o = null;
            C2504a c2504a = new C2504a();
            this.f8561p = c2504a;
            this.f8553h = new d(gVar.f8553h, c2504a);
            this.f8546a = new Path(gVar.f8546a);
            this.f8547b = new Path(gVar.f8547b);
            this.f8554i = gVar.f8554i;
            this.f8555j = gVar.f8555j;
            this.f8556k = gVar.f8556k;
            this.f8557l = gVar.f8557l;
            this.f8552g = gVar.f8552g;
            this.f8558m = gVar.f8558m;
            this.f8559n = gVar.f8559n;
            String str = gVar.f8559n;
            if (str != null) {
                c2504a.put(str, this);
            }
            this.f8560o = gVar.f8560o;
        }
    }

    private static class d extends e {

        /* renamed from: a, reason: collision with root package name */
        final Matrix f8528a;

        /* renamed from: b, reason: collision with root package name */
        final ArrayList f8529b;

        /* renamed from: c, reason: collision with root package name */
        float f8530c;

        /* renamed from: d, reason: collision with root package name */
        private float f8531d;

        /* renamed from: e, reason: collision with root package name */
        private float f8532e;

        /* renamed from: f, reason: collision with root package name */
        private float f8533f;

        /* renamed from: g, reason: collision with root package name */
        private float f8534g;

        /* renamed from: h, reason: collision with root package name */
        private float f8535h;

        /* renamed from: i, reason: collision with root package name */
        private float f8536i;

        /* renamed from: j, reason: collision with root package name */
        final Matrix f8537j;

        /* renamed from: k, reason: collision with root package name */
        int f8538k;

        /* renamed from: l, reason: collision with root package name */
        private int[] f8539l;

        /* renamed from: m, reason: collision with root package name */
        private String f8540m;

        public d(d dVar, C2504a c2504a) {
            super();
            f bVar;
            this.f8528a = new Matrix();
            this.f8529b = new ArrayList();
            this.f8530c = 0.0f;
            this.f8531d = 0.0f;
            this.f8532e = 0.0f;
            this.f8533f = 1.0f;
            this.f8534g = 1.0f;
            this.f8535h = 0.0f;
            this.f8536i = 0.0f;
            Matrix matrix = new Matrix();
            this.f8537j = matrix;
            this.f8540m = null;
            this.f8530c = dVar.f8530c;
            this.f8531d = dVar.f8531d;
            this.f8532e = dVar.f8532e;
            this.f8533f = dVar.f8533f;
            this.f8534g = dVar.f8534g;
            this.f8535h = dVar.f8535h;
            this.f8536i = dVar.f8536i;
            this.f8539l = dVar.f8539l;
            String str = dVar.f8540m;
            this.f8540m = str;
            this.f8538k = dVar.f8538k;
            if (str != null) {
                c2504a.put(str, this);
            }
            matrix.set(dVar.f8537j);
            ArrayList arrayList = dVar.f8529b;
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                Object obj = arrayList.get(i5);
                if (obj instanceof d) {
                    this.f8529b.add(new d((d) obj, c2504a));
                } else {
                    if (obj instanceof c) {
                        bVar = new c((c) obj);
                    } else {
                        if (!(obj instanceof b)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        bVar = new b((b) obj);
                    }
                    this.f8529b.add(bVar);
                    Object obj2 = bVar.f8542b;
                    if (obj2 != null) {
                        c2504a.put(obj2, bVar);
                    }
                }
            }
        }

        private void d() {
            this.f8537j.reset();
            this.f8537j.postTranslate(-this.f8531d, -this.f8532e);
            this.f8537j.postScale(this.f8533f, this.f8534g);
            this.f8537j.postRotate(this.f8530c, 0.0f, 0.0f);
            this.f8537j.postTranslate(this.f8535h + this.f8531d, this.f8536i + this.f8532e);
        }

        private void e(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f8539l = null;
            this.f8530c = k.j(typedArray, xmlPullParser, "rotation", 5, this.f8530c);
            this.f8531d = typedArray.getFloat(1, this.f8531d);
            this.f8532e = typedArray.getFloat(2, this.f8532e);
            this.f8533f = k.j(typedArray, xmlPullParser, "scaleX", 3, this.f8533f);
            this.f8534g = k.j(typedArray, xmlPullParser, "scaleY", 4, this.f8534g);
            this.f8535h = k.j(typedArray, xmlPullParser, "translateX", 6, this.f8535h);
            this.f8536i = k.j(typedArray, xmlPullParser, "translateY", 7, this.f8536i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f8540m = string;
            }
            d();
        }

        @Override // androidx.vectordrawable.graphics.drawable.j.e
        public boolean a() {
            for (int i5 = 0; i5 < this.f8529b.size(); i5++) {
                if (((e) this.f8529b.get(i5)).a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.vectordrawable.graphics.drawable.j.e
        public boolean b(int[] iArr) {
            boolean z5 = false;
            for (int i5 = 0; i5 < this.f8529b.size(); i5++) {
                z5 |= ((e) this.f8529b.get(i5)).b(iArr);
            }
            return z5;
        }

        public void c(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray s5 = k.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f8475b);
            e(s5, xmlPullParser);
            s5.recycle();
        }

        public String getGroupName() {
            return this.f8540m;
        }

        public Matrix getLocalMatrix() {
            return this.f8537j;
        }

        public float getPivotX() {
            return this.f8531d;
        }

        public float getPivotY() {
            return this.f8532e;
        }

        public float getRotation() {
            return this.f8530c;
        }

        public float getScaleX() {
            return this.f8533f;
        }

        public float getScaleY() {
            return this.f8534g;
        }

        public float getTranslateX() {
            return this.f8535h;
        }

        public float getTranslateY() {
            return this.f8536i;
        }

        public void setPivotX(float f5) {
            if (f5 != this.f8531d) {
                this.f8531d = f5;
                d();
            }
        }

        public void setPivotY(float f5) {
            if (f5 != this.f8532e) {
                this.f8532e = f5;
                d();
            }
        }

        public void setRotation(float f5) {
            if (f5 != this.f8530c) {
                this.f8530c = f5;
                d();
            }
        }

        public void setScaleX(float f5) {
            if (f5 != this.f8533f) {
                this.f8533f = f5;
                d();
            }
        }

        public void setScaleY(float f5) {
            if (f5 != this.f8534g) {
                this.f8534g = f5;
                d();
            }
        }

        public void setTranslateX(float f5) {
            if (f5 != this.f8535h) {
                this.f8535h = f5;
                d();
            }
        }

        public void setTranslateY(float f5) {
            if (f5 != this.f8536i) {
                this.f8536i = f5;
                d();
            }
        }

        public d() {
            super();
            this.f8528a = new Matrix();
            this.f8529b = new ArrayList();
            this.f8530c = 0.0f;
            this.f8531d = 0.0f;
            this.f8532e = 0.0f;
            this.f8533f = 1.0f;
            this.f8534g = 1.0f;
            this.f8535h = 0.0f;
            this.f8536i = 0.0f;
            this.f8537j = new Matrix();
            this.f8540m = null;
        }
    }
}
