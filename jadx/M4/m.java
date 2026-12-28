package M4;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    public float f1546a;

    /* renamed from: b, reason: collision with root package name */
    public float f1547b;

    /* renamed from: c, reason: collision with root package name */
    public float f1548c;

    /* renamed from: d, reason: collision with root package name */
    public float f1549d;

    /* renamed from: e, reason: collision with root package name */
    public float f1550e;

    /* renamed from: f, reason: collision with root package name */
    public float f1551f;

    /* renamed from: g, reason: collision with root package name */
    private final List f1552g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    private final List f1553h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    private boolean f1554i;

    class a extends g {

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f1555c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ Matrix f1556d;

        a(List list, Matrix matrix) {
            this.f1555c = list;
            this.f1556d = matrix;
        }

        @Override // M4.m.g
        public void b(Matrix matrix, L4.a aVar, int i5, Canvas canvas) {
            Iterator it = this.f1555c.iterator();
            while (it.hasNext()) {
                ((g) it.next()).b(this.f1556d, aVar, i5, canvas);
            }
        }
    }

    static class b extends g {

        /* renamed from: c, reason: collision with root package name */
        private final d f1558c;

        public b(d dVar) {
            this.f1558c = dVar;
        }

        @Override // M4.m.g
        public void b(Matrix matrix, L4.a aVar, int i5, Canvas canvas) {
            aVar.a(canvas, matrix, new RectF(this.f1558c.k(), this.f1558c.o(), this.f1558c.l(), this.f1558c.j()), i5, this.f1558c.m(), this.f1558c.n());
        }
    }

    static class c extends g {

        /* renamed from: c, reason: collision with root package name */
        private final e f1559c;

        /* renamed from: d, reason: collision with root package name */
        private final float f1560d;

        /* renamed from: e, reason: collision with root package name */
        private final float f1561e;

        public c(e eVar, float f5, float f6) {
            this.f1559c = eVar;
            this.f1560d = f5;
            this.f1561e = f6;
        }

        @Override // M4.m.g
        public void b(Matrix matrix, L4.a aVar, int i5, Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(this.f1559c.f1570c - this.f1561e, this.f1559c.f1569b - this.f1560d), 0.0f);
            this.f1573a.set(matrix);
            this.f1573a.preTranslate(this.f1560d, this.f1561e);
            this.f1573a.preRotate(c());
            aVar.b(canvas, this.f1573a, rectF, i5);
        }

        float c() {
            return (float) Math.toDegrees(Math.atan((this.f1559c.f1570c - this.f1561e) / (this.f1559c.f1569b - this.f1560d)));
        }
    }

    public static class d extends f {

        /* renamed from: h, reason: collision with root package name */
        private static final RectF f1562h = new RectF();

        /* renamed from: b, reason: collision with root package name */
        public float f1563b;

        /* renamed from: c, reason: collision with root package name */
        public float f1564c;

        /* renamed from: d, reason: collision with root package name */
        public float f1565d;

        /* renamed from: e, reason: collision with root package name */
        public float f1566e;

        /* renamed from: f, reason: collision with root package name */
        public float f1567f;

        /* renamed from: g, reason: collision with root package name */
        public float f1568g;

        public d(float f5, float f6, float f7, float f8) {
            q(f5);
            u(f6);
            r(f7);
            p(f8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float j() {
            return this.f1566e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float k() {
            return this.f1563b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float l() {
            return this.f1565d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float m() {
            return this.f1567f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float n() {
            return this.f1568g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float o() {
            return this.f1564c;
        }

        private void p(float f5) {
            this.f1566e = f5;
        }

        private void q(float f5) {
            this.f1563b = f5;
        }

        private void r(float f5) {
            this.f1565d = f5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(float f5) {
            this.f1567f = f5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t(float f5) {
            this.f1568g = f5;
        }

        private void u(float f5) {
            this.f1564c = f5;
        }

        @Override // M4.m.f
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f1571a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f1562h;
            rectF.set(k(), o(), l(), j());
            path.arcTo(rectF, m(), n(), false);
            path.transform(matrix);
        }
    }

    public static class e extends f {

        /* renamed from: b, reason: collision with root package name */
        private float f1569b;

        /* renamed from: c, reason: collision with root package name */
        private float f1570c;

        @Override // M4.m.f
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f1571a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f1569b, this.f1570c);
            path.transform(matrix);
        }
    }

    public static abstract class f {

        /* renamed from: a, reason: collision with root package name */
        protected final Matrix f1571a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    static abstract class g {

        /* renamed from: b, reason: collision with root package name */
        static final Matrix f1572b = new Matrix();

        /* renamed from: a, reason: collision with root package name */
        final Matrix f1573a = new Matrix();

        g() {
        }

        public final void a(L4.a aVar, int i5, Canvas canvas) {
            b(f1572b, aVar, i5, canvas);
        }

        public abstract void b(Matrix matrix, L4.a aVar, int i5, Canvas canvas);
    }

    public m() {
        n(0.0f, 0.0f);
    }

    private void b(float f5) {
        if (g() == f5) {
            return;
        }
        float g5 = ((f5 - g()) + 360.0f) % 360.0f;
        if (g5 > 180.0f) {
            return;
        }
        d dVar = new d(i(), j(), i(), j());
        dVar.s(g());
        dVar.t(g5);
        this.f1553h.add(new b(dVar));
        p(f5);
    }

    private void c(g gVar, float f5, float f6) {
        b(f5);
        this.f1553h.add(gVar);
        p(f6);
    }

    private float g() {
        return this.f1550e;
    }

    private float h() {
        return this.f1551f;
    }

    private void p(float f5) {
        this.f1550e = f5;
    }

    private void q(float f5) {
        this.f1551f = f5;
    }

    private void r(float f5) {
        this.f1548c = f5;
    }

    private void s(float f5) {
        this.f1549d = f5;
    }

    private void t(float f5) {
        this.f1546a = f5;
    }

    private void u(float f5) {
        this.f1547b = f5;
    }

    public void a(float f5, float f6, float f7, float f8, float f9, float f10) {
        d dVar = new d(f5, f6, f7, f8);
        dVar.s(f9);
        dVar.t(f10);
        this.f1552g.add(dVar);
        b bVar = new b(dVar);
        float f11 = f9 + f10;
        boolean z5 = f10 < 0.0f;
        if (z5) {
            f9 = (f9 + 180.0f) % 360.0f;
        }
        c(bVar, f9, z5 ? (180.0f + f11) % 360.0f : f11);
        double d5 = f11;
        r(((f5 + f7) * 0.5f) + (((f7 - f5) / 2.0f) * ((float) Math.cos(Math.toRadians(d5)))));
        s(((f6 + f8) * 0.5f) + (((f8 - f6) / 2.0f) * ((float) Math.sin(Math.toRadians(d5)))));
    }

    public void d(Matrix matrix, Path path) {
        int size = this.f1552g.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((f) this.f1552g.get(i5)).a(matrix, path);
        }
    }

    boolean e() {
        return this.f1554i;
    }

    g f(Matrix matrix) {
        b(h());
        return new a(new ArrayList(this.f1553h), new Matrix(matrix));
    }

    float i() {
        return this.f1548c;
    }

    float j() {
        return this.f1549d;
    }

    float k() {
        return this.f1546a;
    }

    float l() {
        return this.f1547b;
    }

    public void m(float f5, float f6) {
        e eVar = new e();
        eVar.f1569b = f5;
        eVar.f1570c = f6;
        this.f1552g.add(eVar);
        c cVar = new c(eVar, i(), j());
        c(cVar, cVar.c() + 270.0f, cVar.c() + 270.0f);
        r(f5);
        s(f6);
    }

    public void n(float f5, float f6) {
        o(f5, f6, 270.0f, 0.0f);
    }

    public void o(float f5, float f6, float f7, float f8) {
        t(f5);
        u(f6);
        r(f5);
        s(f6);
        p(f7);
        q((f7 + f8) % 360.0f);
        this.f1552g.clear();
        this.f1553h.clear();
        this.f1554i = false;
    }
}
