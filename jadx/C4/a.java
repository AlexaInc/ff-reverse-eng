package C4;

import J4.b;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import com.appff.haptic.base.Utils;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class a {
    public static int a(int i5, int i6) {
        return M.a.k(i5, (Color.alpha(i5) * i6) / Utils.MAX_STRENGTH_VALUE);
    }

    public static int b(Context context, int i5, int i6) {
        Integer f5 = f(context, i5);
        return f5 != null ? f5.intValue() : i6;
    }

    public static int c(Context context, int i5, String str) {
        return m(context, b.e(context, i5, str));
    }

    public static int d(View view, int i5) {
        return m(view.getContext(), b.f(view, i5));
    }

    public static int e(View view, int i5, int i6) {
        return b(view.getContext(), i5, i6);
    }

    public static Integer f(Context context, int i5) {
        TypedValue a5 = b.a(context, i5);
        if (a5 != null) {
            return Integer.valueOf(m(context, a5));
        }
        return null;
    }

    public static ColorStateList g(Context context, int i5, ColorStateList colorStateList) {
        TypedValue a5 = b.a(context, i5);
        ColorStateList n5 = a5 != null ? n(context, a5) : null;
        return n5 == null ? colorStateList : n5;
    }

    public static ColorStateList h(Context context, int i5) {
        TypedValue a5 = b.a(context, i5);
        if (a5 == null) {
            return null;
        }
        int i6 = a5.resourceId;
        if (i6 != 0) {
            return androidx.core.content.b.e(context, i6);
        }
        int i7 = a5.data;
        if (i7 != 0) {
            return ColorStateList.valueOf(i7);
        }
        return null;
    }

    public static boolean i(int i5) {
        return i5 != 0 && M.a.d(i5) > 0.5d;
    }

    public static int j(int i5, int i6) {
        return M.a.g(i6, i5);
    }

    public static int k(int i5, int i6, float f5) {
        return j(i5, M.a.k(i6, Math.round(Color.alpha(i6) * f5)));
    }

    public static int l(View view, int i5, int i6, float f5) {
        return k(d(view, i5), d(view, i6), f5);
    }

    private static int m(Context context, TypedValue typedValue) {
        int i5 = typedValue.resourceId;
        return i5 != 0 ? androidx.core.content.b.d(context, i5) : typedValue.data;
    }

    private static ColorStateList n(Context context, TypedValue typedValue) {
        int i5 = typedValue.resourceId;
        return i5 != 0 ? androidx.core.content.b.e(context, i5) : ColorStateList.valueOf(typedValue.data);
    }
}
