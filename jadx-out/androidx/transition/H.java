package androidx.transition;

/* loaded from: /home/user/ff_apk/classes.dex */
class H extends androidx.transition.D {

    /* renamed from: f, reason: collision with root package name */
    private static boolean f11282f = true;

    /* renamed from: g, reason: collision with root package name */
    private static boolean f11283g = true;

    static class a {
        static void a(android.view.View view, android.graphics.Matrix matrix) {
            view.setAnimationMatrix(matrix);
        }

        static void b(android.view.View view, android.graphics.Matrix matrix) {
            view.transformMatrixToGlobal(matrix);
        }

        static void c(android.view.View view, android.graphics.Matrix matrix) {
            view.transformMatrixToLocal(matrix);
        }
    }

    H() {
    }

    @Override // androidx.transition.D
    public void h(android.view.View view, android.graphics.Matrix matrix) {
        if (f11282f) {
            try {
                androidx.transition.H.a.b(view, matrix);
            } catch (java.lang.NoSuchMethodError unused) {
                f11282f = false;
            }
        }
    }

    @Override // androidx.transition.D
    public void i(android.view.View view, android.graphics.Matrix matrix) {
        if (f11283g) {
            try {
                androidx.transition.H.a.c(view, matrix);
            } catch (java.lang.NoSuchMethodError unused) {
                f11283g = false;
            }
        }
    }
}
