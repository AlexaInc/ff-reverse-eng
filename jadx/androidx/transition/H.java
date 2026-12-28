package androidx.transition;

import android.graphics.Matrix;
import android.view.View;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class H extends D {

    /* renamed from: f, reason: collision with root package name */
    private static boolean f8316f = true;

    /* renamed from: g, reason: collision with root package name */
    private static boolean f8317g = true;

    static class a {
        static void a(View view, Matrix matrix) {
            view.setAnimationMatrix(matrix);
        }

        static void b(View view, Matrix matrix) {
            view.transformMatrixToGlobal(matrix);
        }

        static void c(View view, Matrix matrix) {
            view.transformMatrixToLocal(matrix);
        }
    }

    H() {
    }

    @Override // androidx.transition.D
    public void h(View view, Matrix matrix) {
        if (f8316f) {
            try {
                a.b(view, matrix);
            } catch (NoSuchMethodError unused) {
                f8316f = false;
            }
        }
    }

    @Override // androidx.transition.D
    public void i(View view, Matrix matrix) {
        if (f8317g) {
            try {
                a.c(view, matrix);
            } catch (NoSuchMethodError unused) {
                f8317g = false;
            }
        }
    }
}
