package q0;

/* renamed from: q0.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
abstract class AbstractInterpolatorC3131d implements android.view.animation.Interpolator {

    /* renamed from: a, reason: collision with root package name */
    private final float[] f30237a;

    /* renamed from: b, reason: collision with root package name */
    private final float f30238b;

    protected AbstractInterpolatorC3131d(float[] fArr) {
        this.f30237a = fArr;
        this.f30238b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f9) {
        if (f9 >= 1.0f) {
            return 1.0f;
        }
        if (f9 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f30237a;
        int min = java.lang.Math.min((int) ((fArr.length - 1) * f9), fArr.length - 2);
        float f10 = this.f30238b;
        float f11 = (f9 - (min * f10)) / f10;
        float[] fArr2 = this.f30237a;
        float f12 = fArr2[min];
        return f12 + (f11 * (fArr2[min + 1] - f12));
    }
}
