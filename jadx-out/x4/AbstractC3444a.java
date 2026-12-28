package x4;

/* renamed from: x4.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC3444a {

    /* renamed from: a, reason: collision with root package name */
    public static final android.animation.TimeInterpolator f32274a = new android.view.animation.LinearInterpolator();

    /* renamed from: b, reason: collision with root package name */
    public static final android.animation.TimeInterpolator f32275b = new q0.C3129b();

    /* renamed from: c, reason: collision with root package name */
    public static final android.animation.TimeInterpolator f32276c = new q0.C3128a();

    /* renamed from: d, reason: collision with root package name */
    public static final android.animation.TimeInterpolator f32277d = new q0.C3130c();

    /* renamed from: e, reason: collision with root package name */
    public static final android.animation.TimeInterpolator f32278e = new android.view.animation.DecelerateInterpolator();

    public static float a(float f9, float f10, float f11) {
        return f9 + (f11 * (f10 - f9));
    }

    public static float b(float f9, float f10, float f11, float f12, float f13) {
        return f13 <= f11 ? f9 : f13 >= f12 ? f10 : a(f9, f10, (f13 - f11) / (f12 - f11));
    }

    public static int c(int i9, int i10, float f9) {
        return i9 + java.lang.Math.round(f9 * (i10 - i9));
    }
}
