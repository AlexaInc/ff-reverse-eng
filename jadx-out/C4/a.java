package C4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class a {
    public static int a(int i9, int i10) {
        return M.a.k(i9, (android.graphics.Color.alpha(i9) * i10) / com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
    }

    public static int b(android.content.Context context, int i9, int i10) {
        java.lang.Integer f9 = f(context, i9);
        return f9 != null ? f9.intValue() : i10;
    }

    public static int c(android.content.Context context, int i9, java.lang.String str) {
        return m(context, J4.b.e(context, i9, str));
    }

    public static int d(android.view.View view, int i9) {
        return m(view.getContext(), J4.b.f(view, i9));
    }

    public static int e(android.view.View view, int i9, int i10) {
        return b(view.getContext(), i9, i10);
    }

    public static java.lang.Integer f(android.content.Context context, int i9) {
        android.util.TypedValue a9 = J4.b.a(context, i9);
        if (a9 != null) {
            return java.lang.Integer.valueOf(m(context, a9));
        }
        return null;
    }

    public static android.content.res.ColorStateList g(android.content.Context context, int i9, android.content.res.ColorStateList colorStateList) {
        android.util.TypedValue a9 = J4.b.a(context, i9);
        android.content.res.ColorStateList n9 = a9 != null ? n(context, a9) : null;
        return n9 == null ? colorStateList : n9;
    }

    public static android.content.res.ColorStateList h(android.content.Context context, int i9) {
        android.util.TypedValue a9 = J4.b.a(context, i9);
        if (a9 == null) {
            return null;
        }
        int i10 = a9.resourceId;
        if (i10 != 0) {
            return androidx.core.content.b.e(context, i10);
        }
        int i11 = a9.data;
        if (i11 != 0) {
            return android.content.res.ColorStateList.valueOf(i11);
        }
        return null;
    }

    public static boolean i(int i9) {
        return i9 != 0 && M.a.d(i9) > 0.5d;
    }

    public static int j(int i9, int i10) {
        return M.a.g(i10, i9);
    }

    public static int k(int i9, int i10, float f9) {
        return j(i9, M.a.k(i10, java.lang.Math.round(android.graphics.Color.alpha(i10) * f9)));
    }

    public static int l(android.view.View view, int i9, int i10, float f9) {
        return k(d(view, i9), d(view, i10), f9);
    }

    private static int m(android.content.Context context, android.util.TypedValue typedValue) {
        int i9 = typedValue.resourceId;
        return i9 != 0 ? androidx.core.content.b.d(context, i9) : typedValue.data;
    }

    private static android.content.res.ColorStateList n(android.content.Context context, android.util.TypedValue typedValue) {
        int i9 = typedValue.resourceId;
        return i9 != 0 ? androidx.core.content.b.e(context, i9) : android.content.res.ColorStateList.valueOf(typedValue.data);
    }
}
