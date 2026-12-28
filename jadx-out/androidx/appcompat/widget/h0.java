package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class h0 {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f8219a;

    /* renamed from: b, reason: collision with root package name */
    private static java.lang.reflect.Method f8220b;

    /* renamed from: c, reason: collision with root package name */
    static final boolean f8221c;

    static class a {
        static void a(@androidx.annotation.NonNull android.view.View view, @androidx.annotation.NonNull android.graphics.Rect rect, @androidx.annotation.NonNull android.graphics.Rect rect2) {
            android.graphics.Insets systemWindowInsets = view.computeSystemWindowInsets(new android.view.WindowInsets.Builder().setSystemWindowInsets(android.graphics.Insets.of(rect)).build(), rect2).getSystemWindowInsets();
            rect.set(systemWindowInsets.left, systemWindowInsets.top, systemWindowInsets.right, systemWindowInsets.bottom);
        }
    }

    static {
        f8221c = android.os.Build.VERSION.SDK_INT >= 27;
    }

    public static void a(android.view.View view, android.graphics.Rect rect, android.graphics.Rect rect2) {
        if (android.os.Build.VERSION.SDK_INT >= 29) {
            androidx.appcompat.widget.h0.a.a(view, rect, rect2);
            return;
        }
        if (!f8219a) {
            f8219a = true;
            try {
                java.lang.reflect.Method declaredMethod = android.view.View.class.getDeclaredMethod("computeFitSystemWindows", android.graphics.Rect.class, android.graphics.Rect.class);
                f8220b = declaredMethod;
                if (!declaredMethod.isAccessible()) {
                    f8220b.setAccessible(true);
                }
            } catch (java.lang.NoSuchMethodException unused) {
                android.util.Log.d("ViewUtils", "Could not find method computeFitSystemWindows. Oh well.");
            }
        }
        java.lang.reflect.Method method = f8220b;
        if (method != null) {
            try {
                method.invoke(view, rect, rect2);
            } catch (java.lang.Exception e9) {
                android.util.Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e9);
            }
        }
    }

    public static boolean b(android.view.View view) {
        return view.getLayoutDirection() == 1;
    }

    public static void c(android.view.View view) {
        try {
            java.lang.reflect.Method method = view.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(view, null);
        } catch (java.lang.IllegalAccessException e9) {
            android.util.Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e9);
        } catch (java.lang.NoSuchMethodException unused) {
            android.util.Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (java.lang.reflect.InvocationTargetException e10) {
            android.util.Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e10);
        }
    }
}
