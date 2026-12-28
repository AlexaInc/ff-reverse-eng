package androidx.transition;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class D {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f11277a = true;

    /* renamed from: b, reason: collision with root package name */
    private static java.lang.reflect.Method f11278b;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f11279c;

    /* renamed from: d, reason: collision with root package name */
    private static java.lang.reflect.Field f11280d;

    /* renamed from: e, reason: collision with root package name */
    private static boolean f11281e;

    static class a {
        static float a(android.view.View view) {
            float transitionAlpha;
            transitionAlpha = view.getTransitionAlpha();
            return transitionAlpha;
        }

        static void b(android.view.View view, float f9) {
            view.setTransitionAlpha(f9);
        }
    }

    D() {
    }

    private void b() {
        if (f11279c) {
            return;
        }
        try {
            java.lang.Class cls = java.lang.Integer.TYPE;
            java.lang.reflect.Method declaredMethod = android.view.View.class.getDeclaredMethod("setFrame", cls, cls, cls, cls);
            f11278b = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (java.lang.NoSuchMethodException e9) {
            android.util.Log.i("ViewUtilsApi19", "Failed to retrieve setFrame method", e9);
        }
        f11279c = true;
    }

    public void a(android.view.View view) {
    }

    public float c(android.view.View view) {
        if (f11277a) {
            try {
                return androidx.transition.D.a.a(view);
            } catch (java.lang.NoSuchMethodError unused) {
                f11277a = false;
            }
        }
        return view.getAlpha();
    }

    public void d(android.view.View view) {
    }

    public void e(android.view.View view, int i9, int i10, int i11, int i12) {
        b();
        java.lang.reflect.Method method = f11278b;
        if (method != null) {
            try {
                method.invoke(view, java.lang.Integer.valueOf(i9), java.lang.Integer.valueOf(i10), java.lang.Integer.valueOf(i11), java.lang.Integer.valueOf(i12));
            } catch (java.lang.IllegalAccessException unused) {
            } catch (java.lang.reflect.InvocationTargetException e9) {
                throw new java.lang.RuntimeException(e9.getCause());
            }
        }
    }

    public void f(android.view.View view, float f9) {
        if (f11277a) {
            try {
                androidx.transition.D.a.b(view, f9);
                return;
            } catch (java.lang.NoSuchMethodError unused) {
                f11277a = false;
            }
        }
        view.setAlpha(f9);
    }

    public void g(android.view.View view, int i9) {
        if (!f11281e) {
            try {
                java.lang.reflect.Field declaredField = android.view.View.class.getDeclaredField("mViewFlags");
                f11280d = declaredField;
                declaredField.setAccessible(true);
            } catch (java.lang.NoSuchFieldException unused) {
                android.util.Log.i("ViewUtilsApi19", "fetchViewFlagsField: ");
            }
            f11281e = true;
        }
        java.lang.reflect.Field field = f11280d;
        if (field != null) {
            try {
                f11280d.setInt(view, i9 | (field.getInt(view) & (-13)));
            } catch (java.lang.IllegalAccessException unused2) {
            }
        }
    }

    public abstract void h(android.view.View view, android.graphics.Matrix matrix);

    public abstract void i(android.view.View view, android.graphics.Matrix matrix);
}
