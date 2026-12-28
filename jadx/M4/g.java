package M4;

import M4.k;
import M4.l;
import M4.m;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import com.appff.haptic.base.Utils;
import java.util.BitSet;
import w4.AbstractC2443a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class g extends Drawable implements n, N.e {

    /* renamed from: a1, reason: collision with root package name */
    private static final String f1451a1 = "g";

    /* renamed from: b1, reason: collision with root package name */
    private static final Paint f1452b1;

    /* renamed from: W0, reason: collision with root package name */
    private PorterDuffColorFilter f1453W0;

    /* renamed from: X, reason: collision with root package name */
    private final l.b f1454X;

    /* renamed from: X0, reason: collision with root package name */
    private int f1455X0;

    /* renamed from: Y, reason: collision with root package name */
    private final l f1456Y;

    /* renamed from: Y0, reason: collision with root package name */
    private final RectF f1457Y0;

    /* renamed from: Z, reason: collision with root package name */
    private PorterDuffColorFilter f1458Z;

    /* renamed from: Z0, reason: collision with root package name */
    private boolean f1459Z0;

    /* renamed from: a, reason: collision with root package name */
    private c f1460a;

    /* renamed from: b, reason: collision with root package name */
    private final m.g[] f1461b;

    /* renamed from: c, reason: collision with root package name */
    private final m.g[] f1462c;

    /* renamed from: d, reason: collision with root package name */
    private final BitSet f1463d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f1464e;

    /* renamed from: f, reason: collision with root package name */
    private final Matrix f1465f;

    /* renamed from: g, reason: collision with root package name */
    private final Path f1466g;

    /* renamed from: h, reason: collision with root package name */
    private final Path f1467h;

    /* renamed from: i, reason: collision with root package name */
    private final RectF f1468i;

    /* renamed from: j, reason: collision with root package name */
    private final RectF f1469j;

    /* renamed from: k, reason: collision with root package name */
    private final Region f1470k;

    /* renamed from: l, reason: collision with root package name */
    private final Region f1471l;

    /* renamed from: v, reason: collision with root package name */
    private k f1472v;

    /* renamed from: w, reason: collision with root package name */
    private final Paint f1473w;

    /* renamed from: x, reason: collision with root package name */
    private final Paint f1474x;

    /* renamed from: y, reason: collision with root package name */
    private final L4.a f1475y;

    class a implements l.b {
        a() {
        }

        @Override // M4.l.b
        public void a(m mVar, Matrix matrix, int i5) {
            g.this.f1463d.set(i5, mVar.e());
            g.this.f1461b[i5] = mVar.f(matrix);
        }

        @Override // M4.l.b
        public void b(m mVar, Matrix matrix, int i5) {
            g.this.f1463d.set(i5 + 4, mVar.e());
            g.this.f1462c[i5] = mVar.f(matrix);
        }
    }

    class b implements k.c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f1477a;

        b(float f5) {
            this.f1477a = f5;
        }

        @Override // M4.k.c
        public M4.c a(M4.c cVar) {
            return cVar instanceof i ? cVar : new M4.b(this.f1477a, cVar);
        }
    }

    static {
        Paint paint = new Paint(1);
        f1452b1 = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public g() {
        this(new k());
    }

    private float C() {
        if (J()) {
            return this.f1474x.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    private boolean H() {
        c cVar = this.f1460a;
        int i5 = cVar.f1495q;
        if (i5 == 1 || cVar.f1496r <= 0) {
            return false;
        }
        return i5 == 2 || R();
    }

    private boolean I() {
        Paint.Style style = this.f1460a.f1500v;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    private boolean J() {
        Paint.Style style = this.f1460a.f1500v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f1474x.getStrokeWidth() > 0.0f;
    }

    private void L() {
        super.invalidateSelf();
    }

    private void O(Canvas canvas) {
        if (H()) {
            canvas.save();
            Q(canvas);
            if (!this.f1459Z0) {
                n(canvas);
                canvas.restore();
                return;
            }
            int width = (int) (this.f1457Y0.width() - getBounds().width());
            int height = (int) (this.f1457Y0.height() - getBounds().height());
            if (width < 0 || height < 0) {
                throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
            }
            Bitmap createBitmap = Bitmap.createBitmap(((int) this.f1457Y0.width()) + (this.f1460a.f1496r * 2) + width, ((int) this.f1457Y0.height()) + (this.f1460a.f1496r * 2) + height, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap);
            float f5 = (getBounds().left - this.f1460a.f1496r) - width;
            float f6 = (getBounds().top - this.f1460a.f1496r) - height;
            canvas2.translate(-f5, -f6);
            n(canvas2);
            canvas.drawBitmap(createBitmap, f5, f6, (Paint) null);
            createBitmap.recycle();
            canvas.restore();
        }
    }

    private static int P(int i5, int i6) {
        return (i5 * (i6 + (i6 >>> 7))) >>> 8;
    }

    private void Q(Canvas canvas) {
        canvas.translate(z(), A());
    }

    private boolean c0(int[] iArr) {
        boolean z5;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f1460a.f1482d == null || color2 == (colorForState2 = this.f1460a.f1482d.getColorForState(iArr, (color2 = this.f1473w.getColor())))) {
            z5 = false;
        } else {
            this.f1473w.setColor(colorForState2);
            z5 = true;
        }
        if (this.f1460a.f1483e == null || color == (colorForState = this.f1460a.f1483e.getColorForState(iArr, (color = this.f1474x.getColor())))) {
            return z5;
        }
        this.f1474x.setColor(colorForState);
        return true;
    }

    private boolean d0() {
        PorterDuffColorFilter porterDuffColorFilter = this.f1458Z;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f1453W0;
        c cVar = this.f1460a;
        this.f1458Z = k(cVar.f1485g, cVar.f1486h, this.f1473w, true);
        c cVar2 = this.f1460a;
        this.f1453W0 = k(cVar2.f1484f, cVar2.f1486h, this.f1474x, false);
        c cVar3 = this.f1460a;
        if (cVar3.f1499u) {
            this.f1475y.d(cVar3.f1485g.getColorForState(getState(), 0));
        }
        return (V.b.a(porterDuffColorFilter, this.f1458Z) && V.b.a(porterDuffColorFilter2, this.f1453W0)) ? false : true;
    }

    private void e0() {
        float G5 = G();
        this.f1460a.f1496r = (int) Math.ceil(0.75f * G5);
        this.f1460a.f1497s = (int) Math.ceil(G5 * 0.25f);
        d0();
        L();
    }

    private PorterDuffColorFilter f(Paint paint, boolean z5) {
        if (!z5) {
            return null;
        }
        int color = paint.getColor();
        int l5 = l(color);
        this.f1455X0 = l5;
        if (l5 != color) {
            return new PorterDuffColorFilter(l5, PorterDuff.Mode.SRC_IN);
        }
        return null;
    }

    private void g(RectF rectF, Path path) {
        h(rectF, path);
        if (this.f1460a.f1488j != 1.0f) {
            this.f1465f.reset();
            Matrix matrix = this.f1465f;
            float f5 = this.f1460a.f1488j;
            matrix.setScale(f5, f5, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f1465f);
        }
        path.computeBounds(this.f1457Y0, true);
    }

    private void i() {
        k y5 = B().y(new b(-C()));
        this.f1472v = y5;
        this.f1456Y.e(y5, this.f1460a.f1489k, t(), this.f1467h);
    }

    private PorterDuffColorFilter j(ColorStateList colorStateList, PorterDuff.Mode mode, boolean z5) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z5) {
            colorForState = l(colorForState);
        }
        this.f1455X0 = colorForState;
        return new PorterDuffColorFilter(colorForState, mode);
    }

    private PorterDuffColorFilter k(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z5) {
        return (colorStateList == null || mode == null) ? f(paint, z5) : j(colorStateList, mode, z5);
    }

    public static g m(Context context, float f5, ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(C4.a.c(context, AbstractC2443a.f23315l, g.class.getSimpleName()));
        }
        g gVar = new g();
        gVar.K(context);
        gVar.U(colorStateList);
        gVar.T(f5);
        return gVar;
    }

    private void n(Canvas canvas) {
        if (this.f1463d.cardinality() > 0) {
            Log.w(f1451a1, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f1460a.f1497s != 0) {
            canvas.drawPath(this.f1466g, this.f1475y.c());
        }
        for (int i5 = 0; i5 < 4; i5++) {
            this.f1461b[i5].a(this.f1475y, this.f1460a.f1496r, canvas);
            this.f1462c[i5].a(this.f1475y, this.f1460a.f1496r, canvas);
        }
        if (this.f1459Z0) {
            int z5 = z();
            int A5 = A();
            canvas.translate(-z5, -A5);
            canvas.drawPath(this.f1466g, f1452b1);
            canvas.translate(z5, A5);
        }
    }

    private void o(Canvas canvas) {
        p(canvas, this.f1473w, this.f1466g, this.f1460a.f1479a, s());
    }

    private void p(Canvas canvas, Paint paint, Path path, k kVar, RectF rectF) {
        if (!kVar.u(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float a5 = kVar.t().a(rectF) * this.f1460a.f1489k;
            canvas.drawRoundRect(rectF, a5, a5, paint);
        }
    }

    private RectF t() {
        this.f1469j.set(s());
        float C5 = C();
        this.f1469j.inset(C5, C5);
        return this.f1469j;
    }

    public int A() {
        c cVar = this.f1460a;
        return (int) (cVar.f1497s * Math.cos(Math.toRadians(cVar.f1498t)));
    }

    public k B() {
        return this.f1460a.f1479a;
    }

    public float D() {
        return this.f1460a.f1479a.r().a(s());
    }

    public float E() {
        return this.f1460a.f1479a.t().a(s());
    }

    public float F() {
        return this.f1460a.f1494p;
    }

    public float G() {
        return u() + F();
    }

    public void K(Context context) {
        this.f1460a.f1480b = new E4.a(context);
        e0();
    }

    public boolean M() {
        E4.a aVar = this.f1460a.f1480b;
        return aVar != null && aVar.d();
    }

    public boolean N() {
        return this.f1460a.f1479a.u(s());
    }

    public boolean R() {
        return (N() || this.f1466g.isConvex() || Build.VERSION.SDK_INT >= 29) ? false : true;
    }

    public void S(M4.c cVar) {
        setShapeAppearanceModel(this.f1460a.f1479a.x(cVar));
    }

    public void T(float f5) {
        c cVar = this.f1460a;
        if (cVar.f1493o != f5) {
            cVar.f1493o = f5;
            e0();
        }
    }

    public void U(ColorStateList colorStateList) {
        c cVar = this.f1460a;
        if (cVar.f1482d != colorStateList) {
            cVar.f1482d = colorStateList;
            onStateChange(getState());
        }
    }

    public void V(float f5) {
        c cVar = this.f1460a;
        if (cVar.f1489k != f5) {
            cVar.f1489k = f5;
            this.f1464e = true;
            invalidateSelf();
        }
    }

    public void W(int i5, int i6, int i7, int i8) {
        c cVar = this.f1460a;
        if (cVar.f1487i == null) {
            cVar.f1487i = new Rect();
        }
        this.f1460a.f1487i.set(i5, i6, i7, i8);
        invalidateSelf();
    }

    public void X(float f5) {
        c cVar = this.f1460a;
        if (cVar.f1492n != f5) {
            cVar.f1492n = f5;
            e0();
        }
    }

    public void Y(float f5, int i5) {
        b0(f5);
        a0(ColorStateList.valueOf(i5));
    }

    public void Z(float f5, ColorStateList colorStateList) {
        b0(f5);
        a0(colorStateList);
    }

    public void a0(ColorStateList colorStateList) {
        c cVar = this.f1460a;
        if (cVar.f1483e != colorStateList) {
            cVar.f1483e = colorStateList;
            onStateChange(getState());
        }
    }

    public void b0(float f5) {
        this.f1460a.f1490l = f5;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f1473w.setColorFilter(this.f1458Z);
        int alpha = this.f1473w.getAlpha();
        this.f1473w.setAlpha(P(alpha, this.f1460a.f1491m));
        this.f1474x.setColorFilter(this.f1453W0);
        this.f1474x.setStrokeWidth(this.f1460a.f1490l);
        int alpha2 = this.f1474x.getAlpha();
        this.f1474x.setAlpha(P(alpha2, this.f1460a.f1491m));
        if (this.f1464e) {
            i();
            g(s(), this.f1466g);
            this.f1464e = false;
        }
        O(canvas);
        if (I()) {
            o(canvas);
        }
        if (J()) {
            r(canvas);
        }
        this.f1473w.setAlpha(alpha);
        this.f1474x.setAlpha(alpha2);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f1460a.f1491m;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f1460a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.f1460a.f1495q == 2) {
            return;
        }
        if (N()) {
            outline.setRoundRect(getBounds(), D() * this.f1460a.f1489k);
        } else {
            g(s(), this.f1466g);
            com.google.android.material.drawable.f.i(outline, this.f1466g);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.f1460a.f1487i;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f1470k.set(getBounds());
        g(s(), this.f1466g);
        this.f1471l.setPath(this.f1466g, this.f1470k);
        this.f1470k.op(this.f1471l, Region.Op.DIFFERENCE);
        return this.f1470k;
    }

    protected final void h(RectF rectF, Path path) {
        l lVar = this.f1456Y;
        c cVar = this.f1460a;
        lVar.d(cVar.f1479a, cVar.f1489k, rectF, this.f1454X, path);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f1464e = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f1460a.f1485g;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f1460a.f1484f;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.f1460a.f1483e;
        if (colorStateList3 != null && colorStateList3.isStateful()) {
            return true;
        }
        ColorStateList colorStateList4 = this.f1460a.f1482d;
        return colorStateList4 != null && colorStateList4.isStateful();
    }

    protected int l(int i5) {
        float G5 = G() + x();
        E4.a aVar = this.f1460a.f1480b;
        return aVar != null ? aVar.c(i5, G5) : i5;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f1460a = new c(this.f1460a);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f1464e = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean z5 = c0(iArr) || d0();
        if (z5) {
            invalidateSelf();
        }
        return z5;
    }

    protected void q(Canvas canvas, Paint paint, Path path, RectF rectF) {
        p(canvas, paint, path, this.f1460a.f1479a, rectF);
    }

    protected void r(Canvas canvas) {
        p(canvas, this.f1474x, this.f1467h, this.f1472v, t());
    }

    protected RectF s() {
        this.f1468i.set(getBounds());
        return this.f1468i;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i5) {
        c cVar = this.f1460a;
        if (cVar.f1491m != i5) {
            cVar.f1491m = i5;
            L();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f1460a.f1481c = colorFilter;
        L();
    }

    @Override // M4.n
    public void setShapeAppearanceModel(k kVar) {
        this.f1460a.f1479a = kVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i5) {
        setTintList(ColorStateList.valueOf(i5));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f1460a.f1485g = colorStateList;
        d0();
        L();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        c cVar = this.f1460a;
        if (cVar.f1486h != mode) {
            cVar.f1486h = mode;
            d0();
            L();
        }
    }

    public float u() {
        return this.f1460a.f1493o;
    }

    public ColorStateList v() {
        return this.f1460a.f1482d;
    }

    public float w() {
        return this.f1460a.f1489k;
    }

    public float x() {
        return this.f1460a.f1492n;
    }

    public int y() {
        return this.f1455X0;
    }

    public int z() {
        c cVar = this.f1460a;
        return (int) (cVar.f1497s * Math.sin(Math.toRadians(cVar.f1498t)));
    }

    public g(Context context, AttributeSet attributeSet, int i5, int i6) {
        this(k.e(context, attributeSet, i5, i6).m());
    }

    public g(k kVar) {
        this(new c(kVar, null));
    }

    protected g(c cVar) {
        l lVar;
        this.f1461b = new m.g[4];
        this.f1462c = new m.g[4];
        this.f1463d = new BitSet(8);
        this.f1465f = new Matrix();
        this.f1466g = new Path();
        this.f1467h = new Path();
        this.f1468i = new RectF();
        this.f1469j = new RectF();
        this.f1470k = new Region();
        this.f1471l = new Region();
        Paint paint = new Paint(1);
        this.f1473w = paint;
        Paint paint2 = new Paint(1);
        this.f1474x = paint2;
        this.f1475y = new L4.a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            lVar = l.k();
        } else {
            lVar = new l();
        }
        this.f1456Y = lVar;
        this.f1457Y0 = new RectF();
        this.f1459Z0 = true;
        this.f1460a = cVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        d0();
        c0(getState());
        this.f1454X = new a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static class c extends Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        k f1479a;

        /* renamed from: b, reason: collision with root package name */
        E4.a f1480b;

        /* renamed from: c, reason: collision with root package name */
        ColorFilter f1481c;

        /* renamed from: d, reason: collision with root package name */
        ColorStateList f1482d;

        /* renamed from: e, reason: collision with root package name */
        ColorStateList f1483e;

        /* renamed from: f, reason: collision with root package name */
        ColorStateList f1484f;

        /* renamed from: g, reason: collision with root package name */
        ColorStateList f1485g;

        /* renamed from: h, reason: collision with root package name */
        PorterDuff.Mode f1486h;

        /* renamed from: i, reason: collision with root package name */
        Rect f1487i;

        /* renamed from: j, reason: collision with root package name */
        float f1488j;

        /* renamed from: k, reason: collision with root package name */
        float f1489k;

        /* renamed from: l, reason: collision with root package name */
        float f1490l;

        /* renamed from: m, reason: collision with root package name */
        int f1491m;

        /* renamed from: n, reason: collision with root package name */
        float f1492n;

        /* renamed from: o, reason: collision with root package name */
        float f1493o;

        /* renamed from: p, reason: collision with root package name */
        float f1494p;

        /* renamed from: q, reason: collision with root package name */
        int f1495q;

        /* renamed from: r, reason: collision with root package name */
        int f1496r;

        /* renamed from: s, reason: collision with root package name */
        int f1497s;

        /* renamed from: t, reason: collision with root package name */
        int f1498t;

        /* renamed from: u, reason: collision with root package name */
        boolean f1499u;

        /* renamed from: v, reason: collision with root package name */
        Paint.Style f1500v;

        public c(k kVar, E4.a aVar) {
            this.f1482d = null;
            this.f1483e = null;
            this.f1484f = null;
            this.f1485g = null;
            this.f1486h = PorterDuff.Mode.SRC_IN;
            this.f1487i = null;
            this.f1488j = 1.0f;
            this.f1489k = 1.0f;
            this.f1491m = Utils.MAX_STRENGTH_VALUE;
            this.f1492n = 0.0f;
            this.f1493o = 0.0f;
            this.f1494p = 0.0f;
            this.f1495q = 0;
            this.f1496r = 0;
            this.f1497s = 0;
            this.f1498t = 0;
            this.f1499u = false;
            this.f1500v = Paint.Style.FILL_AND_STROKE;
            this.f1479a = kVar;
            this.f1480b = aVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            g gVar = new g(this);
            gVar.f1464e = true;
            return gVar;
        }

        public c(c cVar) {
            this.f1482d = null;
            this.f1483e = null;
            this.f1484f = null;
            this.f1485g = null;
            this.f1486h = PorterDuff.Mode.SRC_IN;
            this.f1487i = null;
            this.f1488j = 1.0f;
            this.f1489k = 1.0f;
            this.f1491m = Utils.MAX_STRENGTH_VALUE;
            this.f1492n = 0.0f;
            this.f1493o = 0.0f;
            this.f1494p = 0.0f;
            this.f1495q = 0;
            this.f1496r = 0;
            this.f1497s = 0;
            this.f1498t = 0;
            this.f1499u = false;
            this.f1500v = Paint.Style.FILL_AND_STROKE;
            this.f1479a = cVar.f1479a;
            this.f1480b = cVar.f1480b;
            this.f1490l = cVar.f1490l;
            this.f1481c = cVar.f1481c;
            this.f1482d = cVar.f1482d;
            this.f1483e = cVar.f1483e;
            this.f1486h = cVar.f1486h;
            this.f1485g = cVar.f1485g;
            this.f1491m = cVar.f1491m;
            this.f1488j = cVar.f1488j;
            this.f1497s = cVar.f1497s;
            this.f1495q = cVar.f1495q;
            this.f1499u = cVar.f1499u;
            this.f1489k = cVar.f1489k;
            this.f1492n = cVar.f1492n;
            this.f1493o = cVar.f1493o;
            this.f1494p = cVar.f1494p;
            this.f1496r = cVar.f1496r;
            this.f1498t = cVar.f1498t;
            this.f1484f = cVar.f1484f;
            this.f1500v = cVar.f1500v;
            if (cVar.f1487i != null) {
                this.f1487i = new Rect(cVar.f1487i);
            }
        }
    }
}
