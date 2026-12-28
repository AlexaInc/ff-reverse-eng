package N;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static java.lang.reflect.Method f2677a;

    /* renamed from: b, reason: collision with root package name */
    private static boolean f2678b;

    /* renamed from: c, reason: collision with root package name */
    private static java.lang.reflect.Method f2679c;

    /* renamed from: d, reason: collision with root package name */
    private static boolean f2680d;

    /* renamed from: N.a$a, reason: collision with other inner class name */
    static class C0048a {
        static void a(android.graphics.drawable.Drawable drawable, android.content.res.Resources.Theme theme) {
            drawable.applyTheme(theme);
        }

        static boolean b(android.graphics.drawable.Drawable drawable) {
            return drawable.canApplyTheme();
        }

        static android.graphics.ColorFilter c(android.graphics.drawable.Drawable drawable) {
            return drawable.getColorFilter();
        }

        static void d(android.graphics.drawable.Drawable drawable, android.content.res.Resources resources, org.xmlpull.v1.XmlPullParser xmlPullParser, android.util.AttributeSet attributeSet, android.content.res.Resources.Theme theme) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
        }

        static void e(android.graphics.drawable.Drawable drawable, float f9, float f10) {
            drawable.setHotspot(f9, f10);
        }

        static void f(android.graphics.drawable.Drawable drawable, int i9, int i10, int i11, int i12) {
            drawable.setHotspotBounds(i9, i10, i11, i12);
        }

        static void g(android.graphics.drawable.Drawable drawable, int i9) {
            drawable.setTint(i9);
        }

        static void h(android.graphics.drawable.Drawable drawable, android.content.res.ColorStateList colorStateList) {
            drawable.setTintList(colorStateList);
        }

        static void i(android.graphics.drawable.Drawable drawable, android.graphics.PorterDuff.Mode mode) {
            drawable.setTintMode(mode);
        }
    }

    static class b {
        static int a(android.graphics.drawable.Drawable drawable) {
            return drawable.getLayoutDirection();
        }

        static boolean b(android.graphics.drawable.Drawable drawable, int i9) {
            return drawable.setLayoutDirection(i9);
        }
    }

    public static void a(android.graphics.drawable.Drawable drawable, android.content.res.Resources.Theme theme) {
        N.a.C0048a.a(drawable, theme);
    }

    public static boolean b(android.graphics.drawable.Drawable drawable) {
        return N.a.C0048a.b(drawable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void c(android.graphics.drawable.Drawable drawable) {
        android.graphics.drawable.DrawableContainer.DrawableContainerState drawableContainerState;
        if (android.os.Build.VERSION.SDK_INT >= 23) {
            drawable.clearColorFilter();
            return;
        }
        drawable.clearColorFilter();
        if (drawable instanceof android.graphics.drawable.InsetDrawable) {
            c(((android.graphics.drawable.InsetDrawable) drawable).getDrawable());
            return;
        }
        if (drawable instanceof N.f) {
            c(((N.f) drawable).b());
            return;
        }
        if (!(drawable instanceof android.graphics.drawable.DrawableContainer) || (drawableContainerState = (android.graphics.drawable.DrawableContainer.DrawableContainerState) ((android.graphics.drawable.DrawableContainer) drawable).getConstantState()) == null) {
            return;
        }
        int childCount = drawableContainerState.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            android.graphics.drawable.Drawable child = drawableContainerState.getChild(i9);
            if (child != null) {
                c(child);
            }
        }
    }

    public static int d(android.graphics.drawable.Drawable drawable) {
        return drawable.getAlpha();
    }

    public static android.graphics.ColorFilter e(android.graphics.drawable.Drawable drawable) {
        return N.a.C0048a.c(drawable);
    }

    public static int f(android.graphics.drawable.Drawable drawable) {
        if (android.os.Build.VERSION.SDK_INT >= 23) {
            return N.a.b.a(drawable);
        }
        if (!f2680d) {
            try {
                java.lang.reflect.Method declaredMethod = android.graphics.drawable.Drawable.class.getDeclaredMethod("getLayoutDirection", null);
                f2679c = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (java.lang.NoSuchMethodException e9) {
                android.util.Log.i("DrawableCompat", "Failed to retrieve getLayoutDirection() method", e9);
            }
            f2680d = true;
        }
        java.lang.reflect.Method method = f2679c;
        if (method == null) {
            return 0;
        }
        try {
            return ((java.lang.Integer) method.invoke(drawable, null)).intValue();
        } catch (java.lang.Exception e10) {
            android.util.Log.i("DrawableCompat", "Failed to invoke getLayoutDirection() via reflection", e10);
            f2679c = null;
            return 0;
        }
    }

    public static void g(android.graphics.drawable.Drawable drawable, android.content.res.Resources resources, org.xmlpull.v1.XmlPullParser xmlPullParser, android.util.AttributeSet attributeSet, android.content.res.Resources.Theme theme) {
        N.a.C0048a.d(drawable, resources, xmlPullParser, attributeSet, theme);
    }

    public static boolean h(android.graphics.drawable.Drawable drawable) {
        return drawable.isAutoMirrored();
    }

    public static void i(android.graphics.drawable.Drawable drawable) {
        drawable.jumpToCurrentState();
    }

    public static void j(android.graphics.drawable.Drawable drawable, boolean z9) {
        drawable.setAutoMirrored(z9);
    }

    public static void k(android.graphics.drawable.Drawable drawable, float f9, float f10) {
        N.a.C0048a.e(drawable, f9, f10);
    }

    public static void l(android.graphics.drawable.Drawable drawable, int i9, int i10, int i11, int i12) {
        N.a.C0048a.f(drawable, i9, i10, i11, i12);
    }

    public static boolean m(android.graphics.drawable.Drawable drawable, int i9) {
        if (android.os.Build.VERSION.SDK_INT >= 23) {
            return N.a.b.b(drawable, i9);
        }
        if (!f2678b) {
            try {
                java.lang.reflect.Method declaredMethod = android.graphics.drawable.Drawable.class.getDeclaredMethod("setLayoutDirection", java.lang.Integer.TYPE);
                f2677a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (java.lang.NoSuchMethodException e9) {
                android.util.Log.i("DrawableCompat", "Failed to retrieve setLayoutDirection(int) method", e9);
            }
            f2678b = true;
        }
        java.lang.reflect.Method method = f2677a;
        if (method != null) {
            try {
                method.invoke(drawable, java.lang.Integer.valueOf(i9));
                return true;
            } catch (java.lang.Exception e10) {
                android.util.Log.i("DrawableCompat", "Failed to invoke setLayoutDirection(int) via reflection", e10);
                f2677a = null;
            }
        }
        return false;
    }

    public static void n(android.graphics.drawable.Drawable drawable, int i9) {
        N.a.C0048a.g(drawable, i9);
    }

    public static void o(android.graphics.drawable.Drawable drawable, android.content.res.ColorStateList colorStateList) {
        N.a.C0048a.h(drawable, colorStateList);
    }

    public static void p(android.graphics.drawable.Drawable drawable, android.graphics.PorterDuff.Mode mode) {
        N.a.C0048a.i(drawable, mode);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static android.graphics.drawable.Drawable q(android.graphics.drawable.Drawable drawable) {
        return drawable instanceof N.f ? ((N.f) drawable).b() : drawable;
    }

    public static android.graphics.drawable.Drawable r(android.graphics.drawable.Drawable drawable) {
        return (android.os.Build.VERSION.SDK_INT < 23 && !(drawable instanceof N.e)) ? new N.h(drawable) : drawable;
    }
}
