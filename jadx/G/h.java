package G;

import G.d;
import G.e;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class h extends e {

    /* renamed from: w0, reason: collision with root package name */
    protected float f723w0 = -1.0f;

    /* renamed from: x0, reason: collision with root package name */
    protected int f724x0 = -1;

    /* renamed from: y0, reason: collision with root package name */
    protected int f725y0 = -1;

    /* renamed from: z0, reason: collision with root package name */
    private d f726z0 = this.f577C;

    /* renamed from: A0, reason: collision with root package name */
    private int f721A0 = 0;

    /* renamed from: B0, reason: collision with root package name */
    private int f722B0 = 0;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f727a;

        static {
            int[] iArr = new int[d.b.values().length];
            f727a = iArr;
            try {
                iArr[d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f727a[d.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f727a[d.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f727a[d.b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f727a[d.b.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f727a[d.b.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f727a[d.b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f727a[d.b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f727a[d.b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public h() {
        this.f585K.clear();
        this.f585K.add(this.f726z0);
        int length = this.f584J.length;
        for (int i5 = 0; i5 < length; i5++) {
            this.f584J[i5] = this.f726z0;
        }
    }

    @Override // G.e
    public void J0(F.d dVar) {
        if (G() == null) {
            return;
        }
        int x5 = dVar.x(this.f726z0);
        if (this.f721A0 == 1) {
            F0(x5);
            G0(0);
            h0(G().v());
            E0(0);
            return;
        }
        F0(0);
        G0(x5);
        E0(G().P());
        h0(0);
    }

    public int K0() {
        return this.f721A0;
    }

    public int L0() {
        return this.f724x0;
    }

    public int M0() {
        return this.f725y0;
    }

    public float N0() {
        return this.f723w0;
    }

    public void O0(int i5) {
        if (i5 > -1) {
            this.f723w0 = -1.0f;
            this.f724x0 = i5;
            this.f725y0 = -1;
        }
    }

    public void P0(int i5) {
        if (i5 > -1) {
            this.f723w0 = -1.0f;
            this.f724x0 = -1;
            this.f725y0 = i5;
        }
    }

    public void Q0(float f5) {
        if (f5 > -1.0f) {
            this.f723w0 = f5;
            this.f724x0 = -1;
            this.f725y0 = -1;
        }
    }

    public void R0(int i5) {
        if (this.f721A0 == i5) {
            return;
        }
        this.f721A0 = i5;
        this.f585K.clear();
        if (this.f721A0 == 1) {
            this.f726z0 = this.f576B;
        } else {
            this.f726z0 = this.f577C;
        }
        this.f585K.add(this.f726z0);
        int length = this.f584J.length;
        for (int i6 = 0; i6 < length; i6++) {
            this.f584J[i6] = this.f726z0;
        }
    }

    @Override // G.e
    public void f(F.d dVar) {
        f fVar = (f) G();
        if (fVar == null) {
            return;
        }
        d m5 = fVar.m(d.b.LEFT);
        d m6 = fVar.m(d.b.RIGHT);
        e eVar = this.f588N;
        boolean z5 = eVar != null && eVar.f587M[0] == e.b.WRAP_CONTENT;
        if (this.f721A0 == 0) {
            m5 = fVar.m(d.b.TOP);
            m6 = fVar.m(d.b.BOTTOM);
            e eVar2 = this.f588N;
            z5 = eVar2 != null && eVar2.f587M[1] == e.b.WRAP_CONTENT;
        }
        if (this.f724x0 != -1) {
            F.i q5 = dVar.q(this.f726z0);
            dVar.e(q5, dVar.q(m5), this.f724x0, 8);
            if (z5) {
                dVar.h(dVar.q(m6), q5, 0, 5);
                return;
            }
            return;
        }
        if (this.f725y0 == -1) {
            if (this.f723w0 != -1.0f) {
                dVar.d(F.d.s(dVar, dVar.q(this.f726z0), dVar.q(m6), this.f723w0));
                return;
            }
            return;
        }
        F.i q6 = dVar.q(this.f726z0);
        F.i q7 = dVar.q(m6);
        dVar.e(q6, q7, -this.f725y0, 8);
        if (z5) {
            dVar.h(q6, dVar.q(m5), 0, 5);
            dVar.h(q7, q6, 0, 5);
        }
    }

    @Override // G.e
    public boolean g() {
        return true;
    }

    @Override // G.e
    public d m(d.b bVar) {
        switch (a.f727a[bVar.ordinal()]) {
            case 1:
            case 2:
                if (this.f721A0 == 1) {
                    return this.f726z0;
                }
                break;
            case 3:
            case 4:
                if (this.f721A0 == 0) {
                    return this.f726z0;
                }
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
        }
        throw new AssertionError(bVar.name());
    }
}
