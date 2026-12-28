package Y;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class a {

    /* renamed from: Y.a$a, reason: collision with other inner class name */
    static class C0125a {
        static android.view.animation.Interpolator a(float f9, float f10, float f11, float f12) {
            return new android.view.animation.PathInterpolator(f9, f10, f11, f12);
        }

        static android.view.animation.Interpolator b(android.graphics.Path path) {
            return new android.view.animation.PathInterpolator(path);
        }
    }

    public static android.view.animation.Interpolator a(float f9, float f10, float f11, float f12) {
        return Y.a.C0125a.a(f9, f10, f11, f12);
    }

    public static android.view.animation.Interpolator b(android.graphics.Path path) {
        return Y.a.C0125a.b(path);
    }
}
