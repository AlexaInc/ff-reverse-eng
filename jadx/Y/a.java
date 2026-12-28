package Y;

import android.graphics.Path;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class a {

    /* renamed from: Y.a$a, reason: collision with other inner class name */
    static class C0071a {
        static Interpolator a(float f5, float f6, float f7, float f8) {
            return new PathInterpolator(f5, f6, f7, f8);
        }

        static Interpolator b(Path path) {
            return new PathInterpolator(path);
        }
    }

    public static Interpolator a(float f5, float f6, float f7, float f8) {
        return C0071a.a(f5, f6, f7, f8);
    }

    public static Interpolator b(Path path) {
        return C0071a.b(path);
    }
}
