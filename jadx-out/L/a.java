package L;

/* loaded from: /home/user/ff_apk/classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final float f2010a;

    /* renamed from: b, reason: collision with root package name */
    private final float f2011b;

    /* renamed from: c, reason: collision with root package name */
    private final float f2012c;

    /* renamed from: d, reason: collision with root package name */
    private final float f2013d;

    /* renamed from: e, reason: collision with root package name */
    private final float f2014e;

    /* renamed from: f, reason: collision with root package name */
    private final float f2015f;

    /* renamed from: g, reason: collision with root package name */
    private final float f2016g;

    /* renamed from: h, reason: collision with root package name */
    private final float f2017h;

    /* renamed from: i, reason: collision with root package name */
    private final float f2018i;

    a(float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        this.f2010a = f9;
        this.f2011b = f10;
        this.f2012c = f11;
        this.f2013d = f12;
        this.f2014e = f13;
        this.f2015f = f14;
        this.f2016g = f15;
        this.f2017h = f16;
        this.f2018i = f17;
    }

    private static L.a b(float f9, float f10, float f11) {
        float f12 = 100.0f;
        float f13 = 1000.0f;
        L.a aVar = null;
        float f14 = 1000.0f;
        float f15 = 0.0f;
        while (java.lang.Math.abs(f15 - f12) > 0.01f) {
            float f16 = ((f12 - f15) / 2.0f) + f15;
            int p9 = e(f16, f10, f9).p();
            float b9 = L.b.b(p9);
            float abs = java.lang.Math.abs(f11 - b9);
            if (abs < 0.2f) {
                L.a c9 = c(p9);
                float a9 = c9.a(e(c9.k(), c9.i(), f9));
                if (a9 <= 1.0f) {
                    aVar = c9;
                    f13 = abs;
                    f14 = a9;
                }
            }
            if (f13 == 0.0f && f14 == 0.0f) {
                return aVar;
            }
            if (b9 < f11) {
                f15 = f16;
            } else {
                f12 = f16;
            }
        }
        return aVar;
    }

    static L.a c(int i9) {
        float[] fArr = new float[7];
        float[] fArr2 = new float[3];
        d(i9, L.l.f2056k, fArr, fArr2);
        return new L.a(fArr2[0], fArr2[1], fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5], fArr[6]);
    }

    static void d(int i9, L.l lVar, float[] fArr, float[] fArr2) {
        L.b.f(i9, fArr2);
        float[][] fArr3 = L.b.f2019a;
        float f9 = fArr2[0];
        float[] fArr4 = fArr3[0];
        float f10 = fArr4[0] * f9;
        float f11 = fArr2[1];
        float f12 = f10 + (fArr4[1] * f11);
        float f13 = fArr2[2];
        float f14 = f12 + (fArr4[2] * f13);
        float[] fArr5 = fArr3[1];
        float f15 = (fArr5[0] * f9) + (fArr5[1] * f11) + (fArr5[2] * f13);
        float[] fArr6 = fArr3[2];
        float f16 = (f9 * fArr6[0]) + (f11 * fArr6[1]) + (f13 * fArr6[2]);
        float f17 = lVar.i()[0] * f14;
        float f18 = lVar.i()[1] * f15;
        float f19 = lVar.i()[2] * f16;
        float pow = (float) java.lang.Math.pow((lVar.c() * java.lang.Math.abs(f17)) / 100.0d, 0.42d);
        float pow2 = (float) java.lang.Math.pow((lVar.c() * java.lang.Math.abs(f18)) / 100.0d, 0.42d);
        float pow3 = (float) java.lang.Math.pow((lVar.c() * java.lang.Math.abs(f19)) / 100.0d, 0.42d);
        float signum = ((java.lang.Math.signum(f17) * 400.0f) * pow) / (pow + 27.13f);
        float signum2 = ((java.lang.Math.signum(f18) * 400.0f) * pow2) / (pow2 + 27.13f);
        float signum3 = ((java.lang.Math.signum(f19) * 400.0f) * pow3) / (pow3 + 27.13f);
        double d9 = signum3;
        float f20 = ((float) (((signum * 11.0d) + (signum2 * (-12.0d))) + d9)) / 11.0f;
        float f21 = ((float) ((signum + signum2) - (d9 * 2.0d))) / 9.0f;
        float f22 = signum2 * 20.0f;
        float f23 = (((signum * 20.0f) + f22) + (21.0f * signum3)) / 20.0f;
        float f24 = (((signum * 40.0f) + f22) + signum3) / 20.0f;
        float atan2 = (((float) java.lang.Math.atan2(f21, f20)) * 180.0f) / 3.1415927f;
        if (atan2 < 0.0f) {
            atan2 += 360.0f;
        } else if (atan2 >= 360.0f) {
            atan2 -= 360.0f;
        }
        float f25 = (3.1415927f * atan2) / 180.0f;
        float pow4 = ((float) java.lang.Math.pow((f24 * lVar.f()) / lVar.a(), lVar.b() * lVar.j())) * 100.0f;
        float b9 = (4.0f / lVar.b()) * ((float) java.lang.Math.sqrt(pow4 / 100.0f)) * (lVar.a() + 4.0f) * lVar.d();
        float sqrt = ((float) java.lang.Math.sqrt(pow4 / 100.0d)) * ((float) java.lang.Math.pow(1.64d - java.lang.Math.pow(0.29d, lVar.e()), 0.73d)) * ((float) java.lang.Math.pow((((((((float) (java.lang.Math.cos((((((double) atan2) < 20.14d ? 360.0f + atan2 : atan2) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * lVar.g()) * lVar.h()) * ((float) java.lang.Math.sqrt((f20 * f20) + (f21 * f21)))) / (f23 + 0.305f), 0.9d));
        float d10 = lVar.d() * sqrt;
        float sqrt2 = ((float) java.lang.Math.sqrt((r4 * lVar.b()) / (lVar.a() + 4.0f))) * 50.0f;
        float f26 = (1.7f * pow4) / ((0.007f * pow4) + 1.0f);
        float log = ((float) java.lang.Math.log((0.0228f * d10) + 1.0f)) * 43.85965f;
        double d11 = f25;
        float cos = ((float) java.lang.Math.cos(d11)) * log;
        float sin = log * ((float) java.lang.Math.sin(d11));
        fArr2[0] = atan2;
        fArr2[1] = sqrt;
        if (fArr != null) {
            fArr[0] = pow4;
            fArr[1] = b9;
            fArr[2] = d10;
            fArr[3] = sqrt2;
            fArr[4] = f26;
            fArr[5] = cos;
            fArr[6] = sin;
        }
    }

    private static L.a e(float f9, float f10, float f11) {
        return f(f9, f10, f11, L.l.f2056k);
    }

    private static L.a f(float f9, float f10, float f11, L.l lVar) {
        float b9 = (4.0f / lVar.b()) * ((float) java.lang.Math.sqrt(f9 / 100.0d)) * (lVar.a() + 4.0f) * lVar.d();
        float d9 = lVar.d() * f10;
        float sqrt = ((float) java.lang.Math.sqrt(((f10 / ((float) java.lang.Math.sqrt(r4))) * lVar.b()) / (lVar.a() + 4.0f))) * 50.0f;
        float f12 = (1.7f * f9) / ((0.007f * f9) + 1.0f);
        float log = ((float) java.lang.Math.log((d9 * 0.0228d) + 1.0d)) * 43.85965f;
        double d10 = (3.1415927f * f11) / 180.0f;
        return new L.a(f11, f10, f9, b9, d9, sqrt, f12, ((float) java.lang.Math.cos(d10)) * log, log * ((float) java.lang.Math.sin(d10)));
    }

    public static int m(float f9, float f10, float f11) {
        return n(f9, f10, f11, L.l.f2056k);
    }

    static int n(float f9, float f10, float f11, L.l lVar) {
        if (f10 < 1.0d || java.lang.Math.round(f11) <= 0.0d || java.lang.Math.round(f11) >= 100.0d) {
            return L.b.a(f11);
        }
        float min = f9 < 0.0f ? 0.0f : java.lang.Math.min(360.0f, f9);
        float f12 = f10;
        L.a aVar = null;
        float f13 = 0.0f;
        boolean z9 = true;
        while (java.lang.Math.abs(f13 - f10) >= 0.4f) {
            L.a b9 = b(min, f12, f11);
            if (!z9) {
                if (b9 == null) {
                    f10 = f12;
                } else {
                    f13 = f12;
                    aVar = b9;
                }
                f12 = ((f10 - f13) / 2.0f) + f13;
            } else {
                if (b9 != null) {
                    return b9.o(lVar);
                }
                f12 = ((f10 - f13) / 2.0f) + f13;
                z9 = false;
            }
        }
        return aVar == null ? L.b.a(f11) : aVar.o(lVar);
    }

    float a(L.a aVar) {
        float l9 = l() - aVar.l();
        float g9 = g() - aVar.g();
        float h9 = h() - aVar.h();
        return (float) (java.lang.Math.pow(java.lang.Math.sqrt((l9 * l9) + (g9 * g9) + (h9 * h9)), 0.63d) * 1.41d);
    }

    float g() {
        return this.f2017h;
    }

    float h() {
        return this.f2018i;
    }

    float i() {
        return this.f2011b;
    }

    float j() {
        return this.f2010a;
    }

    float k() {
        return this.f2012c;
    }

    float l() {
        return this.f2016g;
    }

    int o(L.l lVar) {
        float pow = (float) java.lang.Math.pow(((((double) i()) == 0.0d || ((double) k()) == 0.0d) ? 0.0f : i() / ((float) java.lang.Math.sqrt(k() / 100.0d))) / java.lang.Math.pow(1.64d - java.lang.Math.pow(0.29d, lVar.e()), 0.73d), 1.1111111111111112d);
        double j9 = (j() * 3.1415927f) / 180.0f;
        float cos = ((float) (java.lang.Math.cos(2.0d + j9) + 3.8d)) * 0.25f;
        float a9 = lVar.a() * ((float) java.lang.Math.pow(k() / 100.0d, (1.0d / lVar.b()) / lVar.j()));
        float g9 = cos * 3846.1538f * lVar.g() * lVar.h();
        float f9 = a9 / lVar.f();
        float sin = (float) java.lang.Math.sin(j9);
        float cos2 = (float) java.lang.Math.cos(j9);
        float f10 = (((0.305f + f9) * 23.0f) * pow) / (((g9 * 23.0f) + ((11.0f * pow) * cos2)) + ((pow * 108.0f) * sin));
        float f11 = cos2 * f10;
        float f12 = f10 * sin;
        float f13 = f9 * 460.0f;
        float f14 = (((451.0f * f11) + f13) + (288.0f * f12)) / 1403.0f;
        float f15 = ((f13 - (891.0f * f11)) - (261.0f * f12)) / 1403.0f;
        float signum = java.lang.Math.signum(f14) * (100.0f / lVar.c()) * ((float) java.lang.Math.pow((float) java.lang.Math.max(0.0d, (java.lang.Math.abs(f14) * 27.13d) / (400.0d - java.lang.Math.abs(f14))), 2.380952380952381d));
        float signum2 = java.lang.Math.signum(f15) * (100.0f / lVar.c()) * ((float) java.lang.Math.pow((float) java.lang.Math.max(0.0d, (java.lang.Math.abs(f15) * 27.13d) / (400.0d - java.lang.Math.abs(f15))), 2.380952380952381d));
        float signum3 = java.lang.Math.signum(((f13 - (f11 * 220.0f)) - (f12 * 6300.0f)) / 1403.0f) * (100.0f / lVar.c()) * ((float) java.lang.Math.pow((float) java.lang.Math.max(0.0d, (java.lang.Math.abs(r8) * 27.13d) / (400.0d - java.lang.Math.abs(r8))), 2.380952380952381d));
        float f16 = signum / lVar.i()[0];
        float f17 = signum2 / lVar.i()[1];
        float f18 = signum3 / lVar.i()[2];
        float[][] fArr = L.b.f2020b;
        float[] fArr2 = fArr[0];
        float f19 = (fArr2[0] * f16) + (fArr2[1] * f17) + (fArr2[2] * f18);
        float[] fArr3 = fArr[1];
        float f20 = (fArr3[0] * f16) + (fArr3[1] * f17) + (fArr3[2] * f18);
        float[] fArr4 = fArr[2];
        return M.a.b(f19, f20, (f16 * fArr4[0]) + (f17 * fArr4[1]) + (f18 * fArr4[2]));
    }

    int p() {
        return o(L.l.f2056k);
    }
}
