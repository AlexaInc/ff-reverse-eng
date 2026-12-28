package L4;

/* loaded from: /home/user/ff_apk/classes.dex */
public class a {

    /* renamed from: i, reason: collision with root package name */
    private static final int[] f2080i = new int[3];

    /* renamed from: j, reason: collision with root package name */
    private static final float[] f2081j = {0.0f, 0.5f, 1.0f};

    /* renamed from: k, reason: collision with root package name */
    private static final int[] f2082k = new int[4];

    /* renamed from: l, reason: collision with root package name */
    private static final float[] f2083l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* renamed from: a, reason: collision with root package name */
    private final android.graphics.Paint f2084a;

    /* renamed from: b, reason: collision with root package name */
    private final android.graphics.Paint f2085b;

    /* renamed from: c, reason: collision with root package name */
    private final android.graphics.Paint f2086c;

    /* renamed from: d, reason: collision with root package name */
    private int f2087d;

    /* renamed from: e, reason: collision with root package name */
    private int f2088e;

    /* renamed from: f, reason: collision with root package name */
    private int f2089f;

    /* renamed from: g, reason: collision with root package name */
    private final android.graphics.Path f2090g;

    /* renamed from: h, reason: collision with root package name */
    private final android.graphics.Paint f2091h;

    public a() {
        this(-16777216);
    }

    public void a(android.graphics.Canvas canvas, android.graphics.Matrix matrix, android.graphics.RectF rectF, int i9, float f9, float f10) {
        float f11;
        boolean z9 = f10 < 0.0f;
        android.graphics.Path path = this.f2090g;
        if (z9) {
            int[] iArr = f2082k;
            iArr[0] = 0;
            iArr[1] = this.f2089f;
            iArr[2] = this.f2088e;
            iArr[3] = this.f2087d;
            f11 = f9;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            f11 = f9;
            path.arcTo(rectF, f11, f10);
            path.close();
            float f12 = -i9;
            rectF.inset(f12, f12);
            int[] iArr2 = f2082k;
            iArr2[0] = 0;
            iArr2[1] = this.f2087d;
            iArr2[2] = this.f2088e;
            iArr2[3] = this.f2089f;
        }
        float width = rectF.width() / 2.0f;
        if (width <= 0.0f) {
            return;
        }
        float f13 = 1.0f - (i9 / width);
        float[] fArr = f2083l;
        fArr[1] = f13;
        fArr[2] = ((1.0f - f13) / 2.0f) + f13;
        this.f2085b.setShader(new android.graphics.RadialGradient(rectF.centerX(), rectF.centerY(), width, f2082k, fArr, android.graphics.Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z9) {
            canvas.clipPath(path, android.graphics.Region.Op.DIFFERENCE);
            canvas.drawPath(path, this.f2091h);
        }
        canvas.drawArc(rectF, f11, f10, true, this.f2085b);
        canvas.restore();
    }

    public void b(android.graphics.Canvas canvas, android.graphics.Matrix matrix, android.graphics.RectF rectF, int i9) {
        rectF.bottom += i9;
        rectF.offset(0.0f, -i9);
        int[] iArr = f2080i;
        iArr[0] = this.f2089f;
        iArr[1] = this.f2088e;
        iArr[2] = this.f2087d;
        android.graphics.Paint paint = this.f2086c;
        float f9 = rectF.left;
        paint.setShader(new android.graphics.LinearGradient(f9, rectF.top, f9, rectF.bottom, iArr, f2081j, android.graphics.Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.f2086c);
        canvas.restore();
    }

    public android.graphics.Paint c() {
        return this.f2084a;
    }

    public void d(int i9) {
        this.f2087d = M.a.k(i9, 68);
        this.f2088e = M.a.k(i9, 20);
        this.f2089f = M.a.k(i9, 0);
        this.f2084a.setColor(this.f2087d);
    }

    public a(int i9) {
        this.f2090g = new android.graphics.Path();
        android.graphics.Paint paint = new android.graphics.Paint();
        this.f2091h = paint;
        this.f2084a = new android.graphics.Paint();
        d(i9);
        paint.setColor(0);
        android.graphics.Paint paint2 = new android.graphics.Paint(4);
        this.f2085b = paint2;
        paint2.setStyle(android.graphics.Paint.Style.FILL);
        this.f2086c = new android.graphics.Paint(paint2);
    }
}
