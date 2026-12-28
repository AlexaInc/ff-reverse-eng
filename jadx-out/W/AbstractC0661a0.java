package W;

/* renamed from: W.a0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC0661a0 {

    /* renamed from: a, reason: collision with root package name */
    private static java.lang.reflect.Method f5229a;

    /* renamed from: W.a0$a */
    static class a {
        static float a(android.view.ViewConfiguration viewConfiguration) {
            return viewConfiguration.getScaledHorizontalScrollFactor();
        }

        static float b(android.view.ViewConfiguration viewConfiguration) {
            return viewConfiguration.getScaledVerticalScrollFactor();
        }
    }

    /* renamed from: W.a0$b */
    static class b {
        static int a(android.view.ViewConfiguration viewConfiguration) {
            return viewConfiguration.getScaledHoverSlop();
        }

        static boolean b(android.view.ViewConfiguration viewConfiguration) {
            return viewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent();
        }
    }

    /* renamed from: W.a0$c */
    static class c {
        static int a(android.view.ViewConfiguration viewConfiguration, int i9, int i10, int i11) {
            return viewConfiguration.getScaledMaximumFlingVelocity(i9, i10, i11);
        }

        static int b(android.view.ViewConfiguration viewConfiguration, int i9, int i10, int i11) {
            return viewConfiguration.getScaledMinimumFlingVelocity(i9, i10, i11);
        }
    }

    static {
        if (android.os.Build.VERSION.SDK_INT == 25) {
            try {
                f5229a = android.view.ViewConfiguration.class.getDeclaredMethod("getScaledScrollFactor", null);
            } catch (java.lang.Exception unused) {
                android.util.Log.i("ViewConfigCompat", "Could not find method getScaledScrollFactor() on ViewConfiguration");
            }
        }
    }

    private static int a(android.content.res.Resources resources, int i9, V.h hVar, int i10) {
        int dimensionPixelSize;
        return i9 != -1 ? (i9 == 0 || (dimensionPixelSize = resources.getDimensionPixelSize(i9)) < 0) ? i10 : dimensionPixelSize : ((java.lang.Integer) hVar.get()).intValue();
    }

    private static float b(android.view.ViewConfiguration viewConfiguration, android.content.Context context) {
        java.lang.reflect.Method method;
        if (android.os.Build.VERSION.SDK_INT >= 25 && (method = f5229a) != null) {
            try {
                return ((java.lang.Integer) method.invoke(viewConfiguration, null)).intValue();
            } catch (java.lang.Exception unused) {
                android.util.Log.i("ViewConfigCompat", "Could not find method getScaledScrollFactor() on ViewConfiguration");
            }
        }
        android.util.TypedValue typedValue = new android.util.TypedValue();
        if (context.getTheme().resolveAttribute(android.R.attr.listPreferredItemHeight, typedValue, true)) {
            return typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return 0.0f;
    }

    private static int c(android.content.res.Resources resources, java.lang.String str, java.lang.String str2) {
        return resources.getIdentifier(str, str2, "android");
    }

    private static int d(android.content.res.Resources resources, int i9, int i10) {
        if (i9 == 4194304 && i10 == 26) {
            return c(resources, "config_viewMaxRotaryEncoderFlingVelocity", "dimen");
        }
        return -1;
    }

    private static int e(android.content.res.Resources resources, int i9, int i10) {
        if (i9 == 4194304 && i10 == 26) {
            return c(resources, "config_viewMinRotaryEncoderFlingVelocity", "dimen");
        }
        return -1;
    }

    public static float f(android.view.ViewConfiguration viewConfiguration, android.content.Context context) {
        return android.os.Build.VERSION.SDK_INT >= 26 ? W.AbstractC0661a0.a.a(viewConfiguration) : b(viewConfiguration, context);
    }

    public static int g(android.view.ViewConfiguration viewConfiguration) {
        return android.os.Build.VERSION.SDK_INT >= 28 ? W.AbstractC0661a0.b.a(viewConfiguration) : viewConfiguration.getScaledTouchSlop() / 2;
    }

    public static int h(android.content.Context context, final android.view.ViewConfiguration viewConfiguration, int i9, int i10, int i11) {
        if (android.os.Build.VERSION.SDK_INT >= 34) {
            return W.AbstractC0661a0.c.a(viewConfiguration, i9, i10, i11);
        }
        if (!k(i9, i10, i11)) {
            return Integer.MIN_VALUE;
        }
        android.content.res.Resources resources = context.getResources();
        int d9 = d(resources, i11, i10);
        j$.util.Objects.requireNonNull(viewConfiguration);
        return a(resources, d9, new V.h() { // from class: W.Y
            @Override // V.h
            public final java.lang.Object get() {
                return java.lang.Integer.valueOf(viewConfiguration.getScaledMaximumFlingVelocity());
            }
        }, Integer.MIN_VALUE);
    }

    public static int i(android.content.Context context, final android.view.ViewConfiguration viewConfiguration, int i9, int i10, int i11) {
        if (android.os.Build.VERSION.SDK_INT >= 34) {
            return W.AbstractC0661a0.c.b(viewConfiguration, i9, i10, i11);
        }
        if (!k(i9, i10, i11)) {
            return com.google.protobuf.Reader.READ_DONE;
        }
        android.content.res.Resources resources = context.getResources();
        int e9 = e(resources, i11, i10);
        j$.util.Objects.requireNonNull(viewConfiguration);
        return a(resources, e9, new V.h() { // from class: W.Z
            @Override // V.h
            public final java.lang.Object get() {
                return java.lang.Integer.valueOf(viewConfiguration.getScaledMinimumFlingVelocity());
            }
        }, com.google.protobuf.Reader.READ_DONE);
    }

    public static float j(android.view.ViewConfiguration viewConfiguration, android.content.Context context) {
        return android.os.Build.VERSION.SDK_INT >= 26 ? W.AbstractC0661a0.a.b(viewConfiguration) : b(viewConfiguration, context);
    }

    private static boolean k(int i9, int i10, int i11) {
        android.view.InputDevice device = android.view.InputDevice.getDevice(i9);
        return (device == null || device.getMotionRange(i10, i11) == null) ? false : true;
    }

    public static boolean l(android.view.ViewConfiguration viewConfiguration, android.content.Context context) {
        if (android.os.Build.VERSION.SDK_INT >= 28) {
            return W.AbstractC0661a0.b.b(viewConfiguration);
        }
        android.content.res.Resources resources = context.getResources();
        int c9 = c(resources, "config_showMenuShortcutsWhenKeyboardPresent", "bool");
        return c9 != 0 && resources.getBoolean(c9);
    }
}
