package M;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.ThreadLocal f2315a = new java.lang.ThreadLocal();

    public static void a(int i9, int i10, int i11, double[] dArr) {
        if (dArr.length != 3) {
            throw new java.lang.IllegalArgumentException("outXyz must have a length of 3.");
        }
        double d9 = i9 / 255.0d;
        double pow = d9 < 0.04045d ? d9 / 12.92d : java.lang.Math.pow((d9 + 0.055d) / 1.055d, 2.4d);
        double d10 = i10 / 255.0d;
        double pow2 = d10 < 0.04045d ? d10 / 12.92d : java.lang.Math.pow((d10 + 0.055d) / 1.055d, 2.4d);
        double d11 = i11 / 255.0d;
        double pow3 = d11 < 0.04045d ? d11 / 12.92d : java.lang.Math.pow((d11 + 0.055d) / 1.055d, 2.4d);
        dArr[0] = ((0.4124d * pow) + (0.3576d * pow2) + (0.1805d * pow3)) * 100.0d;
        dArr[1] = ((0.2126d * pow) + (0.7152d * pow2) + (0.0722d * pow3)) * 100.0d;
        dArr[2] = ((pow * 0.0193d) + (pow2 * 0.1192d) + (pow3 * 0.9505d)) * 100.0d;
    }

    public static int b(double d9, double d10, double d11) {
        double d12 = (((3.2406d * d9) + ((-1.5372d) * d10)) + ((-0.4986d) * d11)) / 100.0d;
        double d13 = ((((-0.9689d) * d9) + (1.8758d * d10)) + (0.0415d * d11)) / 100.0d;
        double d14 = (((0.0557d * d9) + ((-0.204d) * d10)) + (1.057d * d11)) / 100.0d;
        return android.graphics.Color.rgb(i((int) java.lang.Math.round((d12 > 0.0031308d ? (java.lang.Math.pow(d12, 0.4166666666666667d) * 1.055d) - 0.055d : d12 * 12.92d) * 255.0d), 0, com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE), i((int) java.lang.Math.round((d13 > 0.0031308d ? (java.lang.Math.pow(d13, 0.4166666666666667d) * 1.055d) - 0.055d : d13 * 12.92d) * 255.0d), 0, com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE), i((int) java.lang.Math.round((d14 > 0.0031308d ? (java.lang.Math.pow(d14, 0.4166666666666667d) * 1.055d) - 0.055d : 12.92d * d14) * 255.0d), 0, com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE));
    }

    public static int c(int i9, int i10, float f9) {
        float f10 = 1.0f - f9;
        return android.graphics.Color.argb((int) ((android.graphics.Color.alpha(i9) * f10) + (android.graphics.Color.alpha(i10) * f9)), (int) ((android.graphics.Color.red(i9) * f10) + (android.graphics.Color.red(i10) * f9)), (int) ((android.graphics.Color.green(i9) * f10) + (android.graphics.Color.green(i10) * f9)), (int) ((android.graphics.Color.blue(i9) * f10) + (android.graphics.Color.blue(i10) * f9)));
    }

    public static double d(int i9) {
        double[] j9 = j();
        e(i9, j9);
        return j9[1] / 100.0d;
    }

    public static void e(int i9, double[] dArr) {
        a(android.graphics.Color.red(i9), android.graphics.Color.green(i9), android.graphics.Color.blue(i9), dArr);
    }

    private static int f(int i9, int i10) {
        return 255 - (((255 - i10) * (255 - i9)) / com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
    }

    public static int g(int i9, int i10) {
        int alpha = android.graphics.Color.alpha(i10);
        int alpha2 = android.graphics.Color.alpha(i9);
        int f9 = f(alpha2, alpha);
        return android.graphics.Color.argb(f9, h(android.graphics.Color.red(i9), alpha2, android.graphics.Color.red(i10), alpha, f9), h(android.graphics.Color.green(i9), alpha2, android.graphics.Color.green(i10), alpha, f9), h(android.graphics.Color.blue(i9), alpha2, android.graphics.Color.blue(i10), alpha, f9));
    }

    private static int h(int i9, int i10, int i11, int i12, int i13) {
        if (i13 == 0) {
            return 0;
        }
        return (((i9 * com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE) * i10) + ((i11 * i12) * (255 - i10))) / (i13 * com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
    }

    private static int i(int i9, int i10, int i11) {
        return i9 < i10 ? i10 : java.lang.Math.min(i9, i11);
    }

    private static double[] j() {
        java.lang.ThreadLocal threadLocal = f2315a;
        double[] dArr = (double[]) threadLocal.get();
        if (dArr != null) {
            return dArr;
        }
        double[] dArr2 = new double[3];
        threadLocal.set(dArr2);
        return dArr2;
    }

    public static int k(int i9, int i10) {
        if (i10 < 0 || i10 > 255) {
            throw new java.lang.IllegalArgumentException("alpha must be between 0 and 255.");
        }
        return (i9 & 16777215) | (i10 << 24);
    }
}
