package M4;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    private final m[] f1528a = new m[4];

    /* renamed from: b, reason: collision with root package name */
    private final Matrix[] f1529b = new Matrix[4];

    /* renamed from: c, reason: collision with root package name */
    private final Matrix[] f1530c = new Matrix[4];

    /* renamed from: d, reason: collision with root package name */
    private final PointF f1531d = new PointF();

    /* renamed from: e, reason: collision with root package name */
    private final Path f1532e = new Path();

    /* renamed from: f, reason: collision with root package name */
    private final Path f1533f = new Path();

    /* renamed from: g, reason: collision with root package name */
    private final m f1534g = new m();

    /* renamed from: h, reason: collision with root package name */
    private final float[] f1535h = new float[2];

    /* renamed from: i, reason: collision with root package name */
    private final float[] f1536i = new float[2];

    /* renamed from: j, reason: collision with root package name */
    private final Path f1537j = new Path();

    /* renamed from: k, reason: collision with root package name */
    private final Path f1538k = new Path();

    /* renamed from: l, reason: collision with root package name */
    private boolean f1539l = true;

    private static class a {

        /* renamed from: a, reason: collision with root package name */
        static final l f1540a = new l();
    }

    public interface b {
        void a(m mVar, Matrix matrix, int i5);

        void b(m mVar, Matrix matrix, int i5);
    }

    static final class c {

        /* renamed from: a, reason: collision with root package name */
        public final k f1541a;

        /* renamed from: b, reason: collision with root package name */
        public final Path f1542b;

        /* renamed from: c, reason: collision with root package name */
        public final RectF f1543c;

        /* renamed from: d, reason: collision with root package name */
        public final b f1544d;

        /* renamed from: e, reason: collision with root package name */
        public final float f1545e;

        c(k kVar, float f5, RectF rectF, b bVar, Path path) {
            this.f1544d = bVar;
            this.f1541a = kVar;
            this.f1545e = f5;
            this.f1543c = rectF;
            this.f1542b = path;
        }
    }

    public l() {
        for (int i5 = 0; i5 < 4; i5++) {
            this.f1528a[i5] = new m();
            this.f1529b[i5] = new Matrix();
            this.f1530c[i5] = new Matrix();
        }
    }

    private float a(int i5) {
        return ((i5 + 1) % 4) * 90;
    }

    private void b(c cVar, int i5) {
        this.f1535h[0] = this.f1528a[i5].k();
        this.f1535h[1] = this.f1528a[i5].l();
        this.f1529b[i5].mapPoints(this.f1535h);
        if (i5 == 0) {
            Path path = cVar.f1542b;
            float[] fArr = this.f1535h;
            path.moveTo(fArr[0], fArr[1]);
        } else {
            Path path2 = cVar.f1542b;
            float[] fArr2 = this.f1535h;
            path2.lineTo(fArr2[0], fArr2[1]);
        }
        this.f1528a[i5].d(this.f1529b[i5], cVar.f1542b);
        b bVar = cVar.f1544d;
        if (bVar != null) {
            bVar.a(this.f1528a[i5], this.f1529b[i5], i5);
        }
    }

    private void c(c cVar, int i5) {
        int i6 = (i5 + 1) % 4;
        this.f1535h[0] = this.f1528a[i5].i();
        this.f1535h[1] = this.f1528a[i5].j();
        this.f1529b[i5].mapPoints(this.f1535h);
        this.f1536i[0] = this.f1528a[i6].k();
        this.f1536i[1] = this.f1528a[i6].l();
        this.f1529b[i6].mapPoints(this.f1536i);
        float f5 = this.f1535h[0];
        float[] fArr = this.f1536i;
        float max = Math.max(((float) Math.hypot(f5 - fArr[0], r1[1] - fArr[1])) - 0.001f, 0.0f);
        float i7 = i(cVar.f1543c, i5);
        this.f1534g.n(0.0f, 0.0f);
        f j5 = j(i5, cVar.f1541a);
        j5.b(max, i7, cVar.f1545e, this.f1534g);
        this.f1537j.reset();
        this.f1534g.d(this.f1530c[i5], this.f1537j);
        if (this.f1539l && (j5.a() || l(this.f1537j, i5) || l(this.f1537j, i6))) {
            Path path = this.f1537j;
            path.op(path, this.f1533f, Path.Op.DIFFERENCE);
            this.f1535h[0] = this.f1534g.k();
            this.f1535h[1] = this.f1534g.l();
            this.f1530c[i5].mapPoints(this.f1535h);
            Path path2 = this.f1532e;
            float[] fArr2 = this.f1535h;
            path2.moveTo(fArr2[0], fArr2[1]);
            this.f1534g.d(this.f1530c[i5], this.f1532e);
        } else {
            this.f1534g.d(this.f1530c[i5], cVar.f1542b);
        }
        b bVar = cVar.f1544d;
        if (bVar != null) {
            bVar.b(this.f1534g, this.f1530c[i5], i5);
        }
    }

    private void f(int i5, RectF rectF, PointF pointF) {
        if (i5 == 1) {
            pointF.set(rectF.right, rectF.bottom);
            return;
        }
        if (i5 == 2) {
            pointF.set(rectF.left, rectF.bottom);
        } else if (i5 != 3) {
            pointF.set(rectF.right, rectF.top);
        } else {
            pointF.set(rectF.left, rectF.top);
        }
    }

    private M4.c g(int i5, k kVar) {
        return i5 != 1 ? i5 != 2 ? i5 != 3 ? kVar.t() : kVar.r() : kVar.j() : kVar.l();
    }

    private d h(int i5, k kVar) {
        return i5 != 1 ? i5 != 2 ? i5 != 3 ? kVar.s() : kVar.q() : kVar.i() : kVar.k();
    }

    private float i(RectF rectF, int i5) {
        float[] fArr = this.f1535h;
        m mVar = this.f1528a[i5];
        fArr[0] = mVar.f1548c;
        fArr[1] = mVar.f1549d;
        this.f1529b[i5].mapPoints(fArr);
        return (i5 == 1 || i5 == 3) ? Math.abs(rectF.centerX() - this.f1535h[0]) : Math.abs(rectF.centerY() - this.f1535h[1]);
    }

    private f j(int i5, k kVar) {
        return i5 != 1 ? i5 != 2 ? i5 != 3 ? kVar.o() : kVar.p() : kVar.n() : kVar.h();
    }

    public static l k() {
        return a.f1540a;
    }

    private boolean l(Path path, int i5) {
        this.f1538k.reset();
        this.f1528a[i5].d(this.f1529b[i5], this.f1538k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.f1538k.computeBounds(rectF, true);
        path.op(this.f1538k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }

    private void m(c cVar, int i5) {
        h(i5, cVar.f1541a).b(this.f1528a[i5], 90.0f, cVar.f1545e, cVar.f1543c, g(i5, cVar.f1541a));
        float a5 = a(i5);
        this.f1529b[i5].reset();
        f(i5, cVar.f1543c, this.f1531d);
        Matrix matrix = this.f1529b[i5];
        PointF pointF = this.f1531d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.f1529b[i5].preRotate(a5);
    }

    private void n(int i5) {
        this.f1535h[0] = this.f1528a[i5].i();
        this.f1535h[1] = this.f1528a[i5].j();
        this.f1529b[i5].mapPoints(this.f1535h);
        float a5 = a(i5);
        this.f1530c[i5].reset();
        Matrix matrix = this.f1530c[i5];
        float[] fArr = this.f1535h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.f1530c[i5].preRotate(a5);
    }

    public void d(k kVar, float f5, RectF rectF, b bVar, Path path) {
        path.rewind();
        this.f1532e.rewind();
        this.f1533f.rewind();
        this.f1533f.addRect(rectF, Path.Direction.CW);
        c cVar = new c(kVar, f5, rectF, bVar, path);
        for (int i5 = 0; i5 < 4; i5++) {
            m(cVar, i5);
            n(i5);
        }
        for (int i6 = 0; i6 < 4; i6++) {
            b(cVar, i6);
            c(cVar, i6);
        }
        path.close();
        this.f1532e.close();
        if (this.f1532e.isEmpty()) {
            return;
        }
        path.op(this.f1532e, Path.Op.UNION);
    }

    public void e(k kVar, float f5, RectF rectF, Path path) {
        d(kVar, f5, rectF, null, path);
    }
}
