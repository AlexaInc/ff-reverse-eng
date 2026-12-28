package androidx.core.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private static java.lang.reflect.Field f9306a;

    /* renamed from: b, reason: collision with root package name */
    private static boolean f9307b;

    static class a {
        static android.content.res.ColorStateList a(android.widget.CompoundButton compoundButton) {
            return compoundButton.getButtonTintList();
        }

        static android.graphics.PorterDuff.Mode b(android.widget.CompoundButton compoundButton) {
            return compoundButton.getButtonTintMode();
        }

        static void c(android.widget.CompoundButton compoundButton, android.content.res.ColorStateList colorStateList) {
            compoundButton.setButtonTintList(colorStateList);
        }

        static void d(android.widget.CompoundButton compoundButton, android.graphics.PorterDuff.Mode mode) {
            compoundButton.setButtonTintMode(mode);
        }
    }

    static class b {
        static android.graphics.drawable.Drawable a(android.widget.CompoundButton compoundButton) {
            return compoundButton.getButtonDrawable();
        }
    }

    public static android.graphics.drawable.Drawable a(android.widget.CompoundButton compoundButton) {
        if (android.os.Build.VERSION.SDK_INT >= 23) {
            return androidx.core.widget.c.b.a(compoundButton);
        }
        if (!f9307b) {
            try {
                java.lang.reflect.Field declaredField = android.widget.CompoundButton.class.getDeclaredField("mButtonDrawable");
                f9306a = declaredField;
                declaredField.setAccessible(true);
            } catch (java.lang.NoSuchFieldException e9) {
                android.util.Log.i("CompoundButtonCompat", "Failed to retrieve mButtonDrawable field", e9);
            }
            f9307b = true;
        }
        java.lang.reflect.Field field = f9306a;
        if (field != null) {
            try {
                return (android.graphics.drawable.Drawable) field.get(compoundButton);
            } catch (java.lang.IllegalAccessException e10) {
                android.util.Log.i("CompoundButtonCompat", "Failed to get button drawable via reflection", e10);
                f9306a = null;
            }
        }
        return null;
    }

    public static android.content.res.ColorStateList b(android.widget.CompoundButton compoundButton) {
        return androidx.core.widget.c.a.a(compoundButton);
    }

    public static android.graphics.PorterDuff.Mode c(android.widget.CompoundButton compoundButton) {
        return androidx.core.widget.c.a.b(compoundButton);
    }

    public static void d(android.widget.CompoundButton compoundButton, android.content.res.ColorStateList colorStateList) {
        androidx.core.widget.c.a.c(compoundButton, colorStateList);
    }

    public static void e(android.widget.CompoundButton compoundButton, android.graphics.PorterDuff.Mode mode) {
        androidx.core.widget.c.a.d(compoundButton, mode);
    }
}
