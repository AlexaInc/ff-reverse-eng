package J4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class b {
    public static android.util.TypedValue a(android.content.Context context, int i9) {
        android.util.TypedValue typedValue = new android.util.TypedValue();
        if (context.getTheme().resolveAttribute(i9, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static boolean b(android.content.Context context, int i9, boolean z9) {
        android.util.TypedValue a9 = a(context, i9);
        return (a9 == null || a9.type != 18) ? z9 : a9.data != 0;
    }

    public static int c(android.content.Context context, int i9, int i10) {
        android.util.TypedValue a9 = a(context, i9);
        return (a9 == null || a9.type != 16) ? i10 : a9.data;
    }

    public static int d(android.content.Context context, int i9, java.lang.String str) {
        return e(context, i9, str).data;
    }

    public static android.util.TypedValue e(android.content.Context context, int i9, java.lang.String str) {
        android.util.TypedValue a9 = a(context, i9);
        if (a9 != null) {
            return a9;
        }
        throw new java.lang.IllegalArgumentException(java.lang.String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i9)));
    }

    public static android.util.TypedValue f(android.view.View view, int i9) {
        return e(view.getContext(), i9, view.getClass().getCanonicalName());
    }
}
