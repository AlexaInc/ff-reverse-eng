package M4;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class k {

    /* renamed from: m, reason: collision with root package name */
    public static final M4.c f1503m = new i(0.5f);

    /* renamed from: a, reason: collision with root package name */
    d f1504a;

    /* renamed from: b, reason: collision with root package name */
    d f1505b;

    /* renamed from: c, reason: collision with root package name */
    d f1506c;

    /* renamed from: d, reason: collision with root package name */
    d f1507d;

    /* renamed from: e, reason: collision with root package name */
    M4.c f1508e;

    /* renamed from: f, reason: collision with root package name */
    M4.c f1509f;

    /* renamed from: g, reason: collision with root package name */
    M4.c f1510g;

    /* renamed from: h, reason: collision with root package name */
    M4.c f1511h;

    /* renamed from: i, reason: collision with root package name */
    f f1512i;

    /* renamed from: j, reason: collision with root package name */
    f f1513j;

    /* renamed from: k, reason: collision with root package name */
    f f1514k;

    /* renamed from: l, reason: collision with root package name */
    f f1515l;

    public interface c {
        M4.c a(M4.c cVar);
    }

    public static b a() {
        return new b();
    }

    public static b b(Context context, int i5, int i6) {
        return c(context, i5, i6, 0);
    }

    private static b c(Context context, int i5, int i6, int i7) {
        return d(context, i5, i6, new M4.a(i7));
    }

    private static b d(Context context, int i5, int i6, M4.c cVar) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i5);
        if (i6 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i6);
        }
        TypedArray obtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(w4.j.f23813v4);
        try {
            int i7 = obtainStyledAttributes.getInt(w4.j.f23819w4, 0);
            int i8 = obtainStyledAttributes.getInt(w4.j.f23837z4, i7);
            int i9 = obtainStyledAttributes.getInt(w4.j.f23532A4, i7);
            int i10 = obtainStyledAttributes.getInt(w4.j.f23831y4, i7);
            int i11 = obtainStyledAttributes.getInt(w4.j.f23825x4, i7);
            M4.c m5 = m(obtainStyledAttributes, w4.j.f23538B4, cVar);
            M4.c m6 = m(obtainStyledAttributes, w4.j.f23556E4, m5);
            M4.c m7 = m(obtainStyledAttributes, w4.j.f23562F4, m5);
            M4.c m8 = m(obtainStyledAttributes, w4.j.f23550D4, m5);
            return new b().y(i8, m6).C(i9, m7).u(i10, m8).q(i11, m(obtainStyledAttributes, w4.j.f23544C4, m5));
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static b e(Context context, AttributeSet attributeSet, int i5, int i6) {
        return f(context, attributeSet, i5, i6, 0);
    }

    public static b f(Context context, AttributeSet attributeSet, int i5, int i6, int i7) {
        return g(context, attributeSet, i5, i6, new M4.a(i7));
    }

    public static b g(Context context, AttributeSet attributeSet, int i5, int i6, M4.c cVar) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, w4.j.f23836z3, i5, i6);
        int resourceId = obtainStyledAttributes.getResourceId(w4.j.f23531A3, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(w4.j.f23537B3, 0);
        obtainStyledAttributes.recycle();
        return d(context, resourceId, resourceId2, cVar);
    }

    private static M4.c m(TypedArray typedArray, int i5, M4.c cVar) {
        TypedValue peekValue = typedArray.peekValue(i5);
        if (peekValue != null) {
            int i6 = peekValue.type;
            if (i6 == 5) {
                return new M4.a(TypedValue.complexToDimensionPixelSize(peekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i6 == 6) {
                return new i(peekValue.getFraction(1.0f, 1.0f));
            }
        }
        return cVar;
    }

    public f h() {
        return this.f1514k;
    }

    public d i() {
        return this.f1507d;
    }

    public M4.c j() {
        return this.f1511h;
    }

    public d k() {
        return this.f1506c;
    }

    public M4.c l() {
        return this.f1510g;
    }

    public f n() {
        return this.f1515l;
    }

    public f o() {
        return this.f1513j;
    }

    public f p() {
        return this.f1512i;
    }

    public d q() {
        return this.f1504a;
    }

    public M4.c r() {
        return this.f1508e;
    }

    public d s() {
        return this.f1505b;
    }

    public M4.c t() {
        return this.f1509f;
    }

    public boolean u(RectF rectF) {
        boolean z5 = this.f1515l.getClass().equals(f.class) && this.f1513j.getClass().equals(f.class) && this.f1512i.getClass().equals(f.class) && this.f1514k.getClass().equals(f.class);
        float a5 = this.f1508e.a(rectF);
        return z5 && ((this.f1509f.a(rectF) > a5 ? 1 : (this.f1509f.a(rectF) == a5 ? 0 : -1)) == 0 && (this.f1511h.a(rectF) > a5 ? 1 : (this.f1511h.a(rectF) == a5 ? 0 : -1)) == 0 && (this.f1510g.a(rectF) > a5 ? 1 : (this.f1510g.a(rectF) == a5 ? 0 : -1)) == 0) && ((this.f1505b instanceof j) && (this.f1504a instanceof j) && (this.f1506c instanceof j) && (this.f1507d instanceof j));
    }

    public b v() {
        return new b(this);
    }

    public k w(float f5) {
        return v().o(f5).m();
    }

    public k x(M4.c cVar) {
        return v().p(cVar).m();
    }

    public k y(c cVar) {
        return v().B(cVar.a(r())).F(cVar.a(t())).t(cVar.a(j())).x(cVar.a(l())).m();
    }

    private k(b bVar) {
        this.f1504a = bVar.f1516a;
        this.f1505b = bVar.f1517b;
        this.f1506c = bVar.f1518c;
        this.f1507d = bVar.f1519d;
        this.f1508e = bVar.f1520e;
        this.f1509f = bVar.f1521f;
        this.f1510g = bVar.f1522g;
        this.f1511h = bVar.f1523h;
        this.f1512i = bVar.f1524i;
        this.f1513j = bVar.f1525j;
        this.f1514k = bVar.f1526k;
        this.f1515l = bVar.f1527l;
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private d f1516a;

        /* renamed from: b, reason: collision with root package name */
        private d f1517b;

        /* renamed from: c, reason: collision with root package name */
        private d f1518c;

        /* renamed from: d, reason: collision with root package name */
        private d f1519d;

        /* renamed from: e, reason: collision with root package name */
        private M4.c f1520e;

        /* renamed from: f, reason: collision with root package name */
        private M4.c f1521f;

        /* renamed from: g, reason: collision with root package name */
        private M4.c f1522g;

        /* renamed from: h, reason: collision with root package name */
        private M4.c f1523h;

        /* renamed from: i, reason: collision with root package name */
        private f f1524i;

        /* renamed from: j, reason: collision with root package name */
        private f f1525j;

        /* renamed from: k, reason: collision with root package name */
        private f f1526k;

        /* renamed from: l, reason: collision with root package name */
        private f f1527l;

        public b() {
            this.f1516a = h.b();
            this.f1517b = h.b();
            this.f1518c = h.b();
            this.f1519d = h.b();
            this.f1520e = new M4.a(0.0f);
            this.f1521f = new M4.a(0.0f);
            this.f1522g = new M4.a(0.0f);
            this.f1523h = new M4.a(0.0f);
            this.f1524i = h.c();
            this.f1525j = h.c();
            this.f1526k = h.c();
            this.f1527l = h.c();
        }

        private static float n(d dVar) {
            if (dVar instanceof j) {
                return ((j) dVar).f1502a;
            }
            if (dVar instanceof e) {
                return ((e) dVar).f1450a;
            }
            return -1.0f;
        }

        public b A(float f5) {
            this.f1520e = new M4.a(f5);
            return this;
        }

        public b B(M4.c cVar) {
            this.f1520e = cVar;
            return this;
        }

        public b C(int i5, M4.c cVar) {
            return D(h.a(i5)).F(cVar);
        }

        public b D(d dVar) {
            this.f1517b = dVar;
            float n5 = n(dVar);
            if (n5 != -1.0f) {
                E(n5);
            }
            return this;
        }

        public b E(float f5) {
            this.f1521f = new M4.a(f5);
            return this;
        }

        public b F(M4.c cVar) {
            this.f1521f = cVar;
            return this;
        }

        public k m() {
            return new k(this);
        }

        public b o(float f5) {
            return A(f5).E(f5).w(f5).s(f5);
        }

        public b p(M4.c cVar) {
            return B(cVar).F(cVar).x(cVar).t(cVar);
        }

        public b q(int i5, M4.c cVar) {
            return r(h.a(i5)).t(cVar);
        }

        public b r(d dVar) {
            this.f1519d = dVar;
            float n5 = n(dVar);
            if (n5 != -1.0f) {
                s(n5);
            }
            return this;
        }

        public b s(float f5) {
            this.f1523h = new M4.a(f5);
            return this;
        }

        public b t(M4.c cVar) {
            this.f1523h = cVar;
            return this;
        }

        public b u(int i5, M4.c cVar) {
            return v(h.a(i5)).x(cVar);
        }

        public b v(d dVar) {
            this.f1518c = dVar;
            float n5 = n(dVar);
            if (n5 != -1.0f) {
                w(n5);
            }
            return this;
        }

        public b w(float f5) {
            this.f1522g = new M4.a(f5);
            return this;
        }

        public b x(M4.c cVar) {
            this.f1522g = cVar;
            return this;
        }

        public b y(int i5, M4.c cVar) {
            return z(h.a(i5)).B(cVar);
        }

        public b z(d dVar) {
            this.f1516a = dVar;
            float n5 = n(dVar);
            if (n5 != -1.0f) {
                A(n5);
            }
            return this;
        }

        public b(k kVar) {
            this.f1516a = h.b();
            this.f1517b = h.b();
            this.f1518c = h.b();
            this.f1519d = h.b();
            this.f1520e = new M4.a(0.0f);
            this.f1521f = new M4.a(0.0f);
            this.f1522g = new M4.a(0.0f);
            this.f1523h = new M4.a(0.0f);
            this.f1524i = h.c();
            this.f1525j = h.c();
            this.f1526k = h.c();
            this.f1527l = h.c();
            this.f1516a = kVar.f1504a;
            this.f1517b = kVar.f1505b;
            this.f1518c = kVar.f1506c;
            this.f1519d = kVar.f1507d;
            this.f1520e = kVar.f1508e;
            this.f1521f = kVar.f1509f;
            this.f1522g = kVar.f1510g;
            this.f1523h = kVar.f1511h;
            this.f1524i = kVar.f1512i;
            this.f1525j = kVar.f1513j;
            this.f1526k = kVar.f1514k;
            this.f1527l = kVar.f1515l;
        }
    }

    public k() {
        this.f1504a = h.b();
        this.f1505b = h.b();
        this.f1506c = h.b();
        this.f1507d = h.b();
        this.f1508e = new M4.a(0.0f);
        this.f1509f = new M4.a(0.0f);
        this.f1510g = new M4.a(0.0f);
        this.f1511h = new M4.a(0.0f);
        this.f1512i = h.c();
        this.f1513j = h.c();
        this.f1514k = h.c();
        this.f1515l = h.c();
    }
}
