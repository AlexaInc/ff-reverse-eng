package J4;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class b {
    public static TypedValue a(Context context, int i5) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i5, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static boolean b(Context context, int i5, boolean z5) {
        TypedValue a5 = a(context, i5);
        return (a5 == null || a5.type != 18) ? z5 : a5.data != 0;
    }

    public static int c(Context context, int i5, int i6) {
        TypedValue a5 = a(context, i5);
        return (a5 == null || a5.type != 16) ? i6 : a5.data;
    }

    public static int d(Context context, int i5, String str) {
        return e(context, i5, str).data;
    }

    public static TypedValue e(Context context, int i5, String str) {
        TypedValue a5 = a(context, i5);
        if (a5 != null) {
            return a5;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i5)));
    }

    public static TypedValue f(View view, int i5) {
        return e(view.getContext(), i5, view.getClass().getCanonicalName());
    }
}
