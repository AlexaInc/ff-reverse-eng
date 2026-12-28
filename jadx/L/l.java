package L;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class l {

    /* renamed from: k, reason: collision with root package name */
    static final l f1231k = k(b.f1196c, (float) ((b.h(50.0f) * 63.66197723675813d) / 100.0d), 50.0f, 2.0f, false);

    /* renamed from: a, reason: collision with root package name */
    private final float f1232a;

    /* renamed from: b, reason: collision with root package name */
    private final float f1233b;

    /* renamed from: c, reason: collision with root package name */
    private final float f1234c;

    /* renamed from: d, reason: collision with root package name */
    private final float f1235d;

    /* renamed from: e, reason: collision with root package name */
    private final float f1236e;

    /* renamed from: f, reason: collision with root package name */
    private final float f1237f;

    /* renamed from: g, reason: collision with root package name */
    private final float[] f1238g;

    /* renamed from: h, reason: collision with root package name */
    private final float f1239h;

    /* renamed from: i, reason: collision with root package name */
    private final float f1240i;

    /* renamed from: j, reason: collision with root package name */
    private final float f1241j;

    private l(float f5, float f6, float f7, float f8, float f9, float f10, float[] fArr, float f11, float f12, float f13) {
        this.f1237f = f5;
        this.f1232a = f6;
        this.f1233b = f7;
        this.f1234c = f8;
        this.f1235d = f9;
        this.f1236e = f10;
        this.f1238g = fArr;
        this.f1239h = f11;
        this.f1240i = f12;
        this.f1241j = f13;
    }

    static l k(float[] fArr, float f5, float f6, float f7, boolean z5) {
        float[][] fArr2 = b.f1194a;
        float f8 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f9 = fArr3[0] * f8;
        float f10 = fArr[1];
        float f11 = f9 + (fArr3[1] * f10);
        float f12 = fArr[2];
        float f13 = f11 + (fArr3[2] * f12);
        float[] fArr4 = fArr2[1];
        float f14 = (fArr4[0] * f8) + (fArr4[1] * f10) + (fArr4[2] * f12);
        float[] fArr5 = fArr2[2];
        float f15 = (f8 * fArr5[0]) + (f10 * fArr5[1]) + (f12 * fArr5[2]);
        float f16 = (f7 / 10.0f) + 0.8f;
        float d5 = ((double) f16) >= 0.9d ? b.d(0.59f, 0.69f, (f16 - 0.9f) * 10.0f) : b.d(0.525f, 0.59f, (f16 - 0.8f) * 10.0f);
        float exp = z5 ? 1.0f : (1.0f - (((float) Math.exp(((-f5) - 42.0f) / 92.0f)) * 0.2777778f)) * f16;
        double d6 = exp;
        if (d6 > 1.0d) {
            exp = 1.0f;
        } else if (d6 < 0.0d) {
            exp = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f13) * exp) + 1.0f) - exp, (((100.0f / f14) * exp) + 1.0f) - exp, (((100.0f / f15) * exp) + 1.0f) - exp};
        float f17 = 1.0f / ((5.0f * f5) + 1.0f);
        float f18 = f17 * f17 * f17 * f17;
        float f19 = 1.0f - f18;
        float cbrt = (f18 * f5) + (0.1f * f19 * f19 * ((float) Math.cbrt(f5 * 5.0d)));
        float h5 = b.h(f6) / fArr[1];
        double d7 = h5;
        float sqrt = ((float) Math.sqrt(d7)) + 1.48f;
        float pow = 0.725f / ((float) Math.pow(d7, 0.2d));
        float[] fArr7 = {(float) Math.pow(((fArr6[0] * cbrt) * f13) / 100.0d, 0.42d), (float) Math.pow(((fArr6[1] * cbrt) * f14) / 100.0d, 0.42d), (float) Math.pow(((fArr6[2] * cbrt) * f15) / 100.0d, 0.42d)};
        float f20 = fArr7[0];
        float f21 = (f20 * 400.0f) / (f20 + 27.13f);
        float f22 = fArr7[1];
        float f23 = (f22 * 400.0f) / (f22 + 27.13f);
        float f24 = fArr7[2];
        float[] fArr8 = {f21, f23, (400.0f * f24) / (f24 + 27.13f)};
        return new l(h5, ((fArr8[0] * 2.0f) + fArr8[1] + (fArr8[2] * 0.05f)) * pow, pow, pow, d5, f16, fArr6, cbrt, (float) Math.pow(cbrt, 0.25d), sqrt);
    }

    float a() {
        return this.f1232a;
    }

    float b() {
        return this.f1235d;
    }

    float c() {
        return this.f1239h;
    }

    float d() {
        return this.f1240i;
    }

    float e() {
        return this.f1237f;
    }

    float f() {
        return this.f1233b;
    }

    float g() {
        return this.f1236e;
    }

    float h() {
        return this.f1234c;
    }

    float[] i() {
        return this.f1238g;
    }

    float j() {
        return this.f1241j;
    }
}
