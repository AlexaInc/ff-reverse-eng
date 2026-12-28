package androidx.transition;

import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class D {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f8311a = true;

    /* renamed from: b, reason: collision with root package name */
    private static Method f8312b;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f8313c;

    /* renamed from: d, reason: collision with root package name */
    private static Field f8314d;

    /* renamed from: e, reason: collision with root package name */
    private static boolean f8315e;

    static class a {
        static float a(View view) {
            float transitionAlpha;
            transitionAlpha = view.getTransitionAlpha();
            return transitionAlpha;
        }

        static void b(View view, float f5) {
            view.setTransitionAlpha(f5);
        }
    }

    D() {
    }

    private void b() {
        if (f8313c) {
            return;
        }
        try {
            Class cls = Integer.TYPE;
            Method declaredMethod = View.class.getDeclaredMethod("setFrame", cls, cls, cls, cls);
            f8312b = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException e5) {
            Log.i("ViewUtilsApi19", "Failed to retrieve setFrame method", e5);
        }
        f8313c = true;
    }

    public void a(View view) {
    }

    public float c(View view) {
        if (f8311a) {
            try {
                return a.a(view);
            } catch (NoSuchMethodError unused) {
                f8311a = false;
            }
        }
        return view.getAlpha();
    }

    public void d(View view) {
    }

    public void e(View view, int i5, int i6, int i7, int i8) {
        b();
        Method method = f8312b;
        if (method != null) {
            try {
                method.invoke(view, Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8));
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e5) {
                throw new RuntimeException(e5.getCause());
            }
        }
    }

    public void f(View view, float f5) {
        if (f8311a) {
            try {
                a.b(view, f5);
                return;
            } catch (NoSuchMethodError unused) {
                f8311a = false;
            }
        }
        view.setAlpha(f5);
    }

    public void g(View view, int i5) {
        if (!f8315e) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f8314d = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsApi19", "fetchViewFlagsField: ");
            }
            f8315e = true;
        }
        Field field = f8314d;
        if (field != null) {
            try {
                f8314d.setInt(view, i5 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public abstract void h(View view, Matrix matrix);

    public abstract void i(View view, Matrix matrix);
}
