package M4;

/* loaded from: /home/user/ff_apk/classes.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    public float f2594a;

    /* renamed from: b, reason: collision with root package name */
    public float f2595b;

    /* renamed from: c, reason: collision with root package name */
    public float f2596c;

    /* renamed from: d, reason: collision with root package name */
    public float f2597d;

    /* renamed from: e, reason: collision with root package name */
    public float f2598e;

    /* renamed from: f, reason: collision with root package name */
    public float f2599f;

    /* renamed from: g, reason: collision with root package name */
    private final java.util.List f2600g = new java.util.ArrayList();

    /* renamed from: h, reason: collision with root package name */
    private final java.util.List f2601h = new java.util.ArrayList();

    /* renamed from: i, reason: collision with root package name */
    private boolean f2602i;

    class a extends M4.m.g {

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ java.util.List f2603c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ android.graphics.Matrix f2604d;

        a(java.util.List list, android.graphics.Matrix matrix) {
            this.f2603c = list;
            this.f2604d = matrix;
        }

        @Override // M4.m.g
        public void b(android.graphics.Matrix matrix, L4.a aVar, int i9, android.graphics.Canvas canvas) {
            java.util.Iterator it = this.f2603c.iterator();
            while (it.hasNext()) {
                ((M4.m.g) it.next()).b(this.f2604d, aVar, i9, canvas);
            }
        }
    }

    static class b extends M4.m.g {

        /* renamed from: c, reason: collision with root package name */
        private final M4.m.d f2606c;

        public b(M4.m.d dVar) {
            this.f2606c = dVar;
        }

        @Override // M4.m.g
        public void b(android.graphics.Matrix matrix, L4.a aVar, int i9, android.graphics.Canvas canvas) {
            aVar.a(canvas, matrix, new android.graphics.RectF(this.f2606c.k(), this.f2606c.o(), this.f2606c.l(), this.f2606c.j()), i9, this.f2606c.m(), this.f2606c.n());
        }
    }

    static class c extends M4.m.g {

        /* renamed from: c, reason: collision with root package name */
        private final M4.m.e f2607c;

        /* renamed from: d, reason: collision with root package name */
        private final float f2608d;

        /* renamed from: e, reason: collision with root package name */
        private final float f2609e;

        public c(M4.m.e eVar, float f9, float f10) {
            this.f2607c = eVar;
            this.f2608d = f9;
            this.f2609e = f10;
        }

        @Override // M4.m.g
        public void b(android.graphics.Matrix matrix, L4.a aVar, int i9, android.graphics.Canvas canvas) {
            android.graphics.RectF rectF = new android.graphics.RectF(0.0f, 0.0f, (float) java.lang.Math.hypot(this.f2607c.f2618c - this.f2609e, this.f2607c.f2617b - this.f2608d), 0.0f);
            this.f2621a.set(matrix);
            this.f2621a.preTranslate(this.f2608d, this.f2609e);
            this.f2621a.preRotate(c());
            aVar.b(canvas, this.f2621a, rectF, i9);
        }

        float c() {
            return (float) java.lang.Math.toDegrees(java.lang.Math.atan((this.f2607c.f2618c - this.f2609e) / (this.f2607c.f2617b - this.f2608d)));
        }
    }

    public static class d extends M4.m.f {

        /* renamed from: h, reason: collision with root package name */
        private static final android.graphics.RectF f2610h = new android.graphics.RectF();

        /* renamed from: b, reason: collision with root package name */
        public float f2611b;

        /* renamed from: c, reason: collision with root package name */
        public float f2612c;

        /* renamed from: d, reason: collision with root package name */
        public float f2613d;

        /* renamed from: e, reason: collision with root package name */
        public float f2614e;

        /* renamed from: f, reason: collision with root package name */
        public float f2615f;

        /* renamed from: g, reason: collision with root package name */
        public float f2616g;

        public d(float f9, float f10, float f11, float f12) {
            q(f9);
            u(f10);
            r(f11);
            p(f12);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float j() {
            return this.f2614e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float k() {
            return this.f2611b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float l() {
            return this.f2613d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float m() {
            return this.f2615f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float n() {
            return this.f2616g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float o() {
            return this.f2612c;
        }

        private void p(float f9) {
            this.f2614e = f9;
        }

        private void q(float f9) {
            this.f2611b = f9;
        }

        private void r(float f9) {
            this.f2613d = f9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(float f9) {
            this.f2615f = f9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t(float f9) {
            this.f2616g = f9;
        }

        private void u(float f9) {
            this.f2612c = f9;
        }

        @Override // M4.m.f
        public void a(android.graphics.Matrix matrix, android.graphics.Path path) {
            android.graphics.Matrix matrix2 = this.f2619a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            android.graphics.RectF rectF = f2610h;
            rectF.set(k(), o(), l(), j());
            path.arcTo(rectF, m(), n(), false);
            path.transform(matrix);
        }
    }

    public static class e extends M4.m.f {

        /* renamed from: b, reason: collision with root package name */
        private float f2617b;

        /* renamed from: c, reason: collision with root package name */
        private float f2618c;

        @Override // M4.m.f
        public void a(android.graphics.Matrix matrix, android.graphics.Path path) {
            android.graphics.Matrix matrix2 = this.f2619a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f2617b, this.f2618c);
            path.transform(matrix);
        }
    }

    public static abstract class f {

        /* renamed from: a, reason: collision with root package name */
        protected final android.graphics.Matrix f2619a = new android.graphics.Matrix();

        public abstract void a(android.graphics.Matrix matrix, android.graphics.Path path);
    }

    static abstract class g {

        /* renamed from: b, reason: collision with root package name */
        static final android.graphics.Matrix f2620b = new android.graphics.Matrix();

        /* renamed from: a, reason: collision with root package name */
        final android.graphics.Matrix f2621a = new android.graphics.Matrix();

        g() {
        }

        public final void a(L4.a aVar, int i9, android.graphics.Canvas canvas) {
            b(f2620b, aVar, i9, canvas);
        }

        public abstract void b(android.graphics.Matrix matrix, L4.a aVar, int i9, android.graphics.Canvas canvas);
    }

    public m() {
        n(0.0f, 0.0f);
    }

    private void b(float f9) {
        if (g() == f9) {
            return;
        }
        float g9 = ((f9 - g()) + 360.0f) % 360.0f;
        if (g9 > 180.0f) {
            return;
        }
        M4.m.d dVar = new M4.m.d(i(), j(), i(), j());
        dVar.s(g());
        dVar.t(g9);
        this.f2601h.add(new M4.m.b(dVar));
        p(f9);
    }

    private void c(M4.m.g gVar, float f9, float f10) {
        b(f9);
        this.f2601h.add(gVar);
        p(f10);
    }

    private float g() {
        return this.f2598e;
    }

    private float h() {
        return this.f2599f;
    }

    private void p(float f9) {
        this.f2598e = f9;
    }

    private void q(float f9) {
        this.f2599f = f9;
    }

    private void r(float f9) {
        this.f2596c = f9;
    }

    private void s(float f9) {
        this.f2597d = f9;
    }

    private void t(float f9) {
        this.f2594a = f9;
    }

    private void u(float f9) {
        this.f2595b = f9;
    }

    public void a(float f9, float f10, float f11, float f12, float f13, float f14) {
        M4.m.d dVar = new M4.m.d(f9, f10, f11, f12);
        dVar.s(f13);
        dVar.t(f14);
        this.f2600g.add(dVar);
        M4.m.b bVar = new M4.m.b(dVar);
        float f15 = f13 + f14;
        boolean z9 = f14 < 0.0f;
        if (z9) {
            f13 = (f13 + 180.0f) % 360.0f;
        }
        c(bVar, f13, z9 ? (180.0f + f15) % 360.0f : f15);
        double d9 = f15;
        r(((f9 + f11) * 0.5f) + (((f11 - f9) / 2.0f) * ((float) java.lang.Math.cos(java.lang.Math.toRadians(d9)))));
        s(((f10 + f12) * 0.5f) + (((f12 - f10) / 2.0f) * ((float) java.lang.Math.sin(java.lang.Math.toRadians(d9)))));
    }

    public void d(android.graphics.Matrix matrix, android.graphics.Path path) {
        int size = this.f2600g.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((M4.m.f) this.f2600g.get(i9)).a(matrix, path);
        }
    }

    boolean e() {
        return this.f2602i;
    }

    M4.m.g f(android.graphics.Matrix matrix) {
        b(h());
        return new M4.m.a(new java.util.ArrayList(this.f2601h), new android.graphics.Matrix(matrix));
    }

    float i() {
        return this.f2596c;
    }

    float j() {
        return this.f2597d;
    }

    float k() {
        return this.f2594a;
    }

    float l() {
        return this.f2595b;
    }

    public void m(float f9, float f10) {
        M4.m.e eVar = new M4.m.e();
        eVar.f2617b = f9;
        eVar.f2618c = f10;
        this.f2600g.add(eVar);
        M4.m.c cVar = new M4.m.c(eVar, i(), j());
        c(cVar, cVar.c() + 270.0f, cVar.c() + 270.0f);
        r(f9);
        s(f10);
    }

    public void n(float f9, float f10) {
        o(f9, f10, 270.0f, 0.0f);
    }

    public void o(float f9, float f10, float f11, float f12) {
        t(f9);
        u(f10);
        r(f9);
        s(f10);
        p(f11);
        q((f11 + f12) % 360.0f);
        this.f2600g.clear();
        this.f2601h.clear();
        this.f2602i = false;
    }
}
