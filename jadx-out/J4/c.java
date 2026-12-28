package J4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class c {
    public static android.content.res.ColorStateList a(android.content.Context context, android.content.res.TypedArray typedArray, int i9) {
        int resourceId;
        android.content.res.ColorStateList a9;
        return (!typedArray.hasValue(i9) || (resourceId = typedArray.getResourceId(i9, 0)) == 0 || (a9 = o.AbstractC3024a.a(context, resourceId)) == null) ? typedArray.getColorStateList(i9) : a9;
    }

    public static android.content.res.ColorStateList b(android.content.Context context, androidx.appcompat.widget.W w9, int i9) {
        int n9;
        android.content.res.ColorStateList a9;
        return (!w9.s(i9) || (n9 = w9.n(i9, 0)) == 0 || (a9 = o.AbstractC3024a.a(context, n9)) == null) ? w9.c(i9) : a9;
    }

    public static int c(android.content.Context context, android.content.res.TypedArray typedArray, int i9, int i10) {
        android.util.TypedValue typedValue = new android.util.TypedValue();
        if (!typedArray.getValue(i9, typedValue) || typedValue.type != 2) {
            return typedArray.getDimensionPixelSize(i9, i10);
        }
        android.content.res.TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(0, i10);
        obtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    public static android.graphics.drawable.Drawable d(android.content.Context context, android.content.res.TypedArray typedArray, int i9) {
        int resourceId;
        android.graphics.drawable.Drawable b9;
        return (!typedArray.hasValue(i9) || (resourceId = typedArray.getResourceId(i9, 0)) == 0 || (b9 = o.AbstractC3024a.b(context, resourceId)) == null) ? typedArray.getDrawable(i9) : b9;
    }

    static int e(android.content.res.TypedArray typedArray, int i9, int i10) {
        return typedArray.hasValue(i9) ? i9 : i10;
    }

    public static J4.d f(android.content.Context context, android.content.res.TypedArray typedArray, int i9) {
        int resourceId;
        if (!typedArray.hasValue(i9) || (resourceId = typedArray.getResourceId(i9, 0)) == 0) {
            return null;
        }
        return new J4.d(context, resourceId);
    }

    public static boolean g(android.content.Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    public static boolean h(android.content.Context context) {
        return context.getResources().getConfiguration().fontScale >= 2.0f;
    }
}
