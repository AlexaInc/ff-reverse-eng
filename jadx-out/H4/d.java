package H4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class d {
    private static float a(java.lang.String[] strArr, int i9) {
        float parseFloat = java.lang.Float.parseFloat(strArr[i9]);
        if (parseFloat >= 0.0f && parseFloat <= 1.0f) {
            return parseFloat;
        }
        throw new java.lang.IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + parseFloat);
    }

    private static java.lang.String b(java.lang.String str, java.lang.String str2) {
        return str.substring(str2.length() + 1, str.length() - 1);
    }

    private static android.animation.TimeInterpolator c(java.lang.String str) {
        if (!e(str, "cubic-bezier")) {
            if (e(str, "path")) {
                return Y.a.b(M.d.e(b(str, "path")));
            }
            throw new java.lang.IllegalArgumentException("Invalid motion easing type: " + str);
        }
        java.lang.String[] split = b(str, "cubic-bezier").split(",");
        if (split.length == 4) {
            return Y.a.a(a(split, 0), a(split, 1), a(split, 2), a(split, 3));
        }
        throw new java.lang.IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + split.length);
    }

    private static boolean d(java.lang.String str) {
        return e(str, "cubic-bezier") || e(str, "path");
    }

    private static boolean e(java.lang.String str, java.lang.String str2) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(str2);
        sb.append("(");
        return str.startsWith(sb.toString()) && str.endsWith(")");
    }

    public static int f(android.content.Context context, int i9, int i10) {
        return J4.b.c(context, i9, i10);
    }

    public static android.animation.TimeInterpolator g(android.content.Context context, int i9, android.animation.TimeInterpolator timeInterpolator) {
        android.util.TypedValue typedValue = new android.util.TypedValue();
        if (!context.getTheme().resolveAttribute(i9, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type != 3) {
            throw new java.lang.IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        }
        java.lang.String valueOf = java.lang.String.valueOf(typedValue.string);
        return d(valueOf) ? c(valueOf) : android.view.animation.AnimationUtils.loadInterpolator(context, typedValue.resourceId);
    }
}
