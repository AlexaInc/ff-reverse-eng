package L;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class b {

    /* renamed from: a, reason: collision with root package name */
    static final float[][] f2019a = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};

    /* renamed from: b, reason: collision with root package name */
    static final float[][] f2020b = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};

    /* renamed from: c, reason: collision with root package name */
    static final float[] f2021c = {95.047f, 100.0f, 108.883f};

    /* renamed from: d, reason: collision with root package name */
    static final float[][] f2022d = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};

    static int a(float f9) {
        if (f9 < 1.0f) {
            return -16777216;
        }
        if (f9 > 99.0f) {
            return -1;
        }
        float f10 = (f9 + 16.0f) / 116.0f;
        float f11 = f9 > 8.0f ? f10 * f10 * f10 : f9 / 903.2963f;
        float f12 = f10 * f10 * f10;
        boolean z9 = f12 > 0.008856452f;
        float f13 = z9 ? f12 : ((f10 * 116.0f) - 16.0f) / 903.2963f;
        if (!z9) {
            f12 = ((f10 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = f2021c;
        return M.a.b(f13 * fArr[0], f11 * fArr[1], f12 * fArr[2]);
    }

    static float b(int i9) {
        return c(g(i9));
    }

    static float c(float f9) {
        float f10 = f9 / 100.0f;
        return f10 <= 0.008856452f ? f10 * 903.2963f : (((float) java.lang.Math.cbrt(f10)) * 116.0f) - 16.0f;
    }

    static float d(float f9, float f10, float f11) {
        return f9 + ((f10 - f9) * f11);
    }

    static float e(int i9) {
        float f9 = i9 / 255.0f;
        return (f9 <= 0.04045f ? f9 / 12.92f : (float) java.lang.Math.pow((f9 + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    static void f(int i9, float[] fArr) {
        float e9 = e(android.graphics.Color.red(i9));
        float e10 = e(android.graphics.Color.green(i9));
        float e11 = e(android.graphics.Color.blue(i9));
        float[][] fArr2 = f2022d;
        float[] fArr3 = fArr2[0];
        fArr[0] = (fArr3[0] * e9) + (fArr3[1] * e10) + (fArr3[2] * e11);
        float[] fArr4 = fArr2[1];
        fArr[1] = (fArr4[0] * e9) + (fArr4[1] * e10) + (fArr4[2] * e11);
        float[] fArr5 = fArr2[2];
        fArr[2] = (e9 * fArr5[0]) + (e10 * fArr5[1]) + (e11 * fArr5[2]);
    }

    static float g(int i9) {
        float e9 = e(android.graphics.Color.red(i9));
        float e10 = e(android.graphics.Color.green(i9));
        float e11 = e(android.graphics.Color.blue(i9));
        float[] fArr = f2022d[1];
        return (e9 * fArr[0]) + (e10 * fArr[1]) + (e11 * fArr[2]);
    }

    static float h(float f9) {
        return (f9 > 8.0f ? (float) java.lang.Math.pow((f9 + 16.0d) / 116.0d, 3.0d) : f9 / 903.2963f) * 100.0f;
    }
}
