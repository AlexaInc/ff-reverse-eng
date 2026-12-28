package q0;

import android.view.animation.Interpolator;

/* renamed from: q0.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class AbstractInterpolatorC2288d implements Interpolator {

    /* renamed from: a, reason: collision with root package name */
    private final float[] f22863a;

    /* renamed from: b, reason: collision with root package name */
    private final float f22864b;

    protected AbstractInterpolatorC2288d(float[] fArr) {
        this.f22863a = fArr;
        this.f22864b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f5) {
        if (f5 >= 1.0f) {
            return 1.0f;
        }
        if (f5 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f22863a;
        int min = Math.min((int) ((fArr.length - 1) * f5), fArr.length - 2);
        float f6 = this.f22864b;
        float f7 = (f5 - (min * f6)) / f6;
        float[] fArr2 = this.f22863a;
        float f8 = fArr2[min];
        return f8 + (f7 * (fArr2[min + 1] - f8));
    }
}
