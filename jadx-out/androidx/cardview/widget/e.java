package androidx.cardview.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class e extends android.graphics.drawable.Drawable {

    /* renamed from: a, reason: collision with root package name */
    private static final double f8363a = java.lang.Math.cos(java.lang.Math.toRadians(45.0d));

    static float a(float f9, float f10, boolean z9) {
        return z9 ? (float) (f9 + ((1.0d - f8363a) * f10)) : f9;
    }

    static float b(float f9, float f10, boolean z9) {
        return z9 ? (float) ((f9 * 1.5f) + ((1.0d - f8363a) * f10)) : f9 * 1.5f;
    }
}
