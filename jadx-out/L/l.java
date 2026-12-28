package L;

/* loaded from: /home/user/ff_apk/classes.dex */
final class l {

    /* renamed from: k, reason: collision with root package name */
    static final L.l f2056k = k(L.b.f2021c, (float) ((L.b.h(50.0f) * 63.66197723675813d) / 100.0d), 50.0f, 2.0f, false);

    /* renamed from: a, reason: collision with root package name */
    private final float f2057a;

    /* renamed from: b, reason: collision with root package name */
    private final float f2058b;

    /* renamed from: c, reason: collision with root package name */
    private final float f2059c;

    /* renamed from: d, reason: collision with root package name */
    private final float f2060d;

    /* renamed from: e, reason: collision with root package name */
    private final float f2061e;

    /* renamed from: f, reason: collision with root package name */
    private final float f2062f;

    /* renamed from: g, reason: collision with root package name */
    private final float[] f2063g;

    /* renamed from: h, reason: collision with root package name */
    private final float f2064h;

    /* renamed from: i, reason: collision with root package name */
    private final float f2065i;

    /* renamed from: j, reason: collision with root package name */
    private final float f2066j;

    private l(float f9, float f10, float f11, float f12, float f13, float f14, float[] fArr, float f15, float f16, float f17) {
        this.f2062f = f9;
        this.f2057a = f10;
        this.f2058b = f11;
        this.f2059c = f12;
        this.f2060d = f13;
        this.f2061e = f14;
        this.f2063g = fArr;
        this.f2064h = f15;
        this.f2065i = f16;
        this.f2066j = f17;
    }

    static L.l k(float[] fArr, float f9, float f10, float f11, boolean z9) {
        float[][] fArr2 = L.b.f2019a;
        float f12 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f13 = fArr3[0] * f12;
        float f14 = fArr[1];
        float f15 = f13 + (fArr3[1] * f14);
        float f16 = fArr[2];
        float f17 = f15 + (fArr3[2] * f16);
        float[] fArr4 = fArr2[1];
        float f18 = (fArr4[0] * f12) + (fArr4[1] * f14) + (fArr4[2] * f16);
        float[] fArr5 = fArr2[2];
        float f19 = (f12 * fArr5[0]) + (f14 * fArr5[1]) + (f16 * fArr5[2]);
        float f20 = (f11 / 10.0f) + 0.8f;
        float d9 = ((double) f20) >= 0.9d ? L.b.d(0.59f, 0.69f, (f20 - 0.9f) * 10.0f) : L.b.d(0.525f, 0.59f, (f20 - 0.8f) * 10.0f);
        float exp = z9 ? 1.0f : (1.0f - (((float) java.lang.Math.exp(((-f9) - 42.0f) / 92.0f)) * 0.2777778f)) * f20;
        double d10 = exp;
        if (d10 > 1.0d) {
            exp = 1.0f;
        } else if (d10 < 0.0d) {
            exp = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f17) * exp) + 1.0f) - exp, (((100.0f / f18) * exp) + 1.0f) - exp, (((100.0f / f19) * exp) + 1.0f) - exp};
        float f21 = 1.0f / ((5.0f * f9) + 1.0f);
        float f22 = f21 * f21 * f21 * f21;
        float f23 = 1.0f - f22;
        float cbrt = (f22 * f9) + (0.1f * f23 * f23 * ((float) java.lang.Math.cbrt(f9 * 5.0d)));
        float h9 = L.b.h(f10) / fArr[1];
        double d11 = h9;
        float sqrt = ((float) java.lang.Math.sqrt(d11)) + 1.48f;
        float pow = 0.725f / ((float) java.lang.Math.pow(d11, 0.2d));
        float[] fArr7 = {(float) java.lang.Math.pow(((fArr6[0] * cbrt) * f17) / 100.0d, 0.42d), (float) java.lang.Math.pow(((fArr6[1] * cbrt) * f18) / 100.0d, 0.42d), (float) java.lang.Math.pow(((fArr6[2] * cbrt) * f19) / 100.0d, 0.42d)};
        float f24 = fArr7[0];
        float f25 = (f24 * 400.0f) / (f24 + 27.13f);
        float f26 = fArr7[1];
        float f27 = (f26 * 400.0f) / (f26 + 27.13f);
        float f28 = fArr7[2];
        float[] fArr8 = {f25, f27, (400.0f * f28) / (f28 + 27.13f)};
        return new L.l(h9, ((fArr8[0] * 2.0f) + fArr8[1] + (fArr8[2] * 0.05f)) * pow, pow, pow, d9, f20, fArr6, cbrt, (float) java.lang.Math.pow(cbrt, 0.25d), sqrt);
    }

    float a() {
        return this.f2057a;
    }

    float b() {
        return this.f2060d;
    }

    float c() {
        return this.f2064h;
    }

    float d() {
        return this.f2065i;
    }

    float e() {
        return this.f2062f;
    }

    float f() {
        return this.f2058b;
    }

    float g() {
        return this.f2061e;
    }

    float h() {
        return this.f2059c;
    }

    float[] i() {
        return this.f2063g;
    }

    float j() {
        return this.f2066j;
    }
}
