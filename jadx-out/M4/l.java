package M4;

/* loaded from: /home/user/ff_apk/classes.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    private final M4.m[] f2576a = new M4.m[4];

    /* renamed from: b, reason: collision with root package name */
    private final android.graphics.Matrix[] f2577b = new android.graphics.Matrix[4];

    /* renamed from: c, reason: collision with root package name */
    private final android.graphics.Matrix[] f2578c = new android.graphics.Matrix[4];

    /* renamed from: d, reason: collision with root package name */
    private final android.graphics.PointF f2579d = new android.graphics.PointF();

    /* renamed from: e, reason: collision with root package name */
    private final android.graphics.Path f2580e = new android.graphics.Path();

    /* renamed from: f, reason: collision with root package name */
    private final android.graphics.Path f2581f = new android.graphics.Path();

    /* renamed from: g, reason: collision with root package name */
    private final M4.m f2582g = new M4.m();

    /* renamed from: h, reason: collision with root package name */
    private final float[] f2583h = new float[2];

    /* renamed from: i, reason: collision with root package name */
    private final float[] f2584i = new float[2];

    /* renamed from: j, reason: collision with root package name */
    private final android.graphics.Path f2585j = new android.graphics.Path();

    /* renamed from: k, reason: collision with root package name */
    private final android.graphics.Path f2586k = new android.graphics.Path();

    /* renamed from: l, reason: collision with root package name */
    private boolean f2587l = true;

    private static class a {

        /* renamed from: a, reason: collision with root package name */
        static final M4.l f2588a = new M4.l();
    }

    public interface b {
        void a(M4.m mVar, android.graphics.Matrix matrix, int i9);

        void b(M4.m mVar, android.graphics.Matrix matrix, int i9);
    }

    static final class c {

        /* renamed from: a, reason: collision with root package name */
        public final M4.k f2589a;

        /* renamed from: b, reason: collision with root package name */
        public final android.graphics.Path f2590b;

        /* renamed from: c, reason: collision with root package name */
        public final android.graphics.RectF f2591c;

        /* renamed from: d, reason: collision with root package name */
        public final M4.l.b f2592d;

        /* renamed from: e, reason: collision with root package name */
        public final float f2593e;

        c(M4.k kVar, float f9, android.graphics.RectF rectF, M4.l.b bVar, android.graphics.Path path) {
            this.f2592d = bVar;
            this.f2589a = kVar;
            this.f2593e = f9;
            this.f2591c = rectF;
            this.f2590b = path;
        }
    }

    public l() {
        for (int i9 = 0; i9 < 4; i9++) {
            this.f2576a[i9] = new M4.m();
            this.f2577b[i9] = new android.graphics.Matrix();
            this.f2578c[i9] = new android.graphics.Matrix();
        }
    }

    private float a(int i9) {
        return ((i9 + 1) % 4) * 90;
    }

    private void b(M4.l.c cVar, int i9) {
        this.f2583h[0] = this.f2576a[i9].k();
        this.f2583h[1] = this.f2576a[i9].l();
        this.f2577b[i9].mapPoints(this.f2583h);
        if (i9 == 0) {
            android.graphics.Path path = cVar.f2590b;
            float[] fArr = this.f2583h;
            path.moveTo(fArr[0], fArr[1]);
        } else {
            android.graphics.Path path2 = cVar.f2590b;
            float[] fArr2 = this.f2583h;
            path2.lineTo(fArr2[0], fArr2[1]);
        }
        this.f2576a[i9].d(this.f2577b[i9], cVar.f2590b);
        M4.l.b bVar = cVar.f2592d;
        if (bVar != null) {
            bVar.a(this.f2576a[i9], this.f2577b[i9], i9);
        }
    }

    private void c(M4.l.c cVar, int i9) {
        int i10 = (i9 + 1) % 4;
        this.f2583h[0] = this.f2576a[i9].i();
        this.f2583h[1] = this.f2576a[i9].j();
        this.f2577b[i9].mapPoints(this.f2583h);
        this.f2584i[0] = this.f2576a[i10].k();
        this.f2584i[1] = this.f2576a[i10].l();
        this.f2577b[i10].mapPoints(this.f2584i);
        float f9 = this.f2583h[0];
        float[] fArr = this.f2584i;
        float max = java.lang.Math.max(((float) java.lang.Math.hypot(f9 - fArr[0], r1[1] - fArr[1])) - 0.001f, 0.0f);
        float i11 = i(cVar.f2591c, i9);
        this.f2582g.n(0.0f, 0.0f);
        M4.f j9 = j(i9, cVar.f2589a);
        j9.b(max, i11, cVar.f2593e, this.f2582g);
        this.f2585j.reset();
        this.f2582g.d(this.f2578c[i9], this.f2585j);
        if (this.f2587l && (j9.a() || l(this.f2585j, i9) || l(this.f2585j, i10))) {
            android.graphics.Path path = this.f2585j;
            path.op(path, this.f2581f, android.graphics.Path.Op.DIFFERENCE);
            this.f2583h[0] = this.f2582g.k();
            this.f2583h[1] = this.f2582g.l();
            this.f2578c[i9].mapPoints(this.f2583h);
            android.graphics.Path path2 = this.f2580e;
            float[] fArr2 = this.f2583h;
            path2.moveTo(fArr2[0], fArr2[1]);
            this.f2582g.d(this.f2578c[i9], this.f2580e);
        } else {
            this.f2582g.d(this.f2578c[i9], cVar.f2590b);
        }
        M4.l.b bVar = cVar.f2592d;
        if (bVar != null) {
            bVar.b(this.f2582g, this.f2578c[i9], i9);
        }
    }

    private void f(int i9, android.graphics.RectF rectF, android.graphics.PointF pointF) {
        if (i9 == 1) {
            pointF.set(rectF.right, rectF.bottom);
            return;
        }
        if (i9 == 2) {
            pointF.set(rectF.left, rectF.bottom);
        } else if (i9 != 3) {
            pointF.set(rectF.right, rectF.top);
        } else {
            pointF.set(rectF.left, rectF.top);
        }
    }

    private M4.c g(int i9, M4.k kVar) {
        return i9 != 1 ? i9 != 2 ? i9 != 3 ? kVar.t() : kVar.r() : kVar.j() : kVar.l();
    }

    private M4.d h(int i9, M4.k kVar) {
        return i9 != 1 ? i9 != 2 ? i9 != 3 ? kVar.s() : kVar.q() : kVar.i() : kVar.k();
    }

    private float i(android.graphics.RectF rectF, int i9) {
        float[] fArr = this.f2583h;
        M4.m mVar = this.f2576a[i9];
        fArr[0] = mVar.f2596c;
        fArr[1] = mVar.f2597d;
        this.f2577b[i9].mapPoints(fArr);
        return (i9 == 1 || i9 == 3) ? java.lang.Math.abs(rectF.centerX() - this.f2583h[0]) : java.lang.Math.abs(rectF.centerY() - this.f2583h[1]);
    }

    private M4.f j(int i9, M4.k kVar) {
        return i9 != 1 ? i9 != 2 ? i9 != 3 ? kVar.o() : kVar.p() : kVar.n() : kVar.h();
    }

    public static M4.l k() {
        return M4.l.a.f2588a;
    }

    private boolean l(android.graphics.Path path, int i9) {
        this.f2586k.reset();
        this.f2576a[i9].d(this.f2577b[i9], this.f2586k);
        android.graphics.RectF rectF = new android.graphics.RectF();
        path.computeBounds(rectF, true);
        this.f2586k.computeBounds(rectF, true);
        path.op(this.f2586k, android.graphics.Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }

    private void m(M4.l.c cVar, int i9) {
        h(i9, cVar.f2589a).b(this.f2576a[i9], 90.0f, cVar.f2593e, cVar.f2591c, g(i9, cVar.f2589a));
        float a9 = a(i9);
        this.f2577b[i9].reset();
        f(i9, cVar.f2591c, this.f2579d);
        android.graphics.Matrix matrix = this.f2577b[i9];
        android.graphics.PointF pointF = this.f2579d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.f2577b[i9].preRotate(a9);
    }

    private void n(int i9) {
        this.f2583h[0] = this.f2576a[i9].i();
        this.f2583h[1] = this.f2576a[i9].j();
        this.f2577b[i9].mapPoints(this.f2583h);
        float a9 = a(i9);
        this.f2578c[i9].reset();
        android.graphics.Matrix matrix = this.f2578c[i9];
        float[] fArr = this.f2583h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.f2578c[i9].preRotate(a9);
    }

    public void d(M4.k kVar, float f9, android.graphics.RectF rectF, M4.l.b bVar, android.graphics.Path path) {
        path.rewind();
        this.f2580e.rewind();
        this.f2581f.rewind();
        this.f2581f.addRect(rectF, android.graphics.Path.Direction.CW);
        M4.l.c cVar = new M4.l.c(kVar, f9, rectF, bVar, path);
        for (int i9 = 0; i9 < 4; i9++) {
            m(cVar, i9);
            n(i9);
        }
        for (int i10 = 0; i10 < 4; i10++) {
            b(cVar, i10);
            c(cVar, i10);
        }
        path.close();
        this.f2580e.close();
        if (this.f2580e.isEmpty()) {
            return;
        }
        path.op(this.f2580e, android.graphics.Path.Op.UNION);
    }

    public void e(M4.k kVar, float f9, android.graphics.RectF rectF, android.graphics.Path path) {
        d(kVar, f9, rectF, null, path);
    }
}
