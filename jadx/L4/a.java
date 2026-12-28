package L4;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class a {

    /* renamed from: i, reason: collision with root package name */
    private static final int[] f1255i = new int[3];

    /* renamed from: j, reason: collision with root package name */
    private static final float[] f1256j = {0.0f, 0.5f, 1.0f};

    /* renamed from: k, reason: collision with root package name */
    private static final int[] f1257k = new int[4];

    /* renamed from: l, reason: collision with root package name */
    private static final float[] f1258l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* renamed from: a, reason: collision with root package name */
    private final Paint f1259a;

    /* renamed from: b, reason: collision with root package name */
    private final Paint f1260b;

    /* renamed from: c, reason: collision with root package name */
    private final Paint f1261c;

    /* renamed from: d, reason: collision with root package name */
    private int f1262d;

    /* renamed from: e, reason: collision with root package name */
    private int f1263e;

    /* renamed from: f, reason: collision with root package name */
    private int f1264f;

    /* renamed from: g, reason: collision with root package name */
    private final Path f1265g;

    /* renamed from: h, reason: collision with root package name */
    private final Paint f1266h;

    public a() {
        this(-16777216);
    }

    public void a(Canvas canvas, Matrix matrix, RectF rectF, int i5, float f5, float f6) {
        float f7;
        boolean z5 = f6 < 0.0f;
        Path path = this.f1265g;
        if (z5) {
            int[] iArr = f1257k;
            iArr[0] = 0;
            iArr[1] = this.f1264f;
            iArr[2] = this.f1263e;
            iArr[3] = this.f1262d;
            f7 = f5;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            f7 = f5;
            path.arcTo(rectF, f7, f6);
            path.close();
            float f8 = -i5;
            rectF.inset(f8, f8);
            int[] iArr2 = f1257k;
            iArr2[0] = 0;
            iArr2[1] = this.f1262d;
            iArr2[2] = this.f1263e;
            iArr2[3] = this.f1264f;
        }
        float width = rectF.width() / 2.0f;
        if (width <= 0.0f) {
            return;
        }
        float f9 = 1.0f - (i5 / width);
        float[] fArr = f1258l;
        fArr[1] = f9;
        fArr[2] = ((1.0f - f9) / 2.0f) + f9;
        this.f1260b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), width, f1257k, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z5) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, this.f1266h);
        }
        canvas.drawArc(rectF, f7, f6, true, this.f1260b);
        canvas.restore();
    }

    public void b(Canvas canvas, Matrix matrix, RectF rectF, int i5) {
        rectF.bottom += i5;
        rectF.offset(0.0f, -i5);
        int[] iArr = f1255i;
        iArr[0] = this.f1264f;
        iArr[1] = this.f1263e;
        iArr[2] = this.f1262d;
        Paint paint = this.f1261c;
        float f5 = rectF.left;
        paint.setShader(new LinearGradient(f5, rectF.top, f5, rectF.bottom, iArr, f1256j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.f1261c);
        canvas.restore();
    }

    public Paint c() {
        return this.f1259a;
    }

    public void d(int i5) {
        this.f1262d = M.a.k(i5, 68);
        this.f1263e = M.a.k(i5, 20);
        this.f1264f = M.a.k(i5, 0);
        this.f1259a.setColor(this.f1262d);
    }

    public a(int i5) {
        this.f1265g = new Path();
        Paint paint = new Paint();
        this.f1266h = paint;
        this.f1259a = new Paint();
        d(i5);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f1260b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f1261c = new Paint(paint2);
    }
}
