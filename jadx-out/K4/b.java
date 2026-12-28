package K4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f1961a = true;

    /* renamed from: b, reason: collision with root package name */
    private static final int[] f1962b = {android.R.attr.state_pressed};

    /* renamed from: c, reason: collision with root package name */
    private static final int[] f1963c = {android.R.attr.state_hovered, android.R.attr.state_focused};

    /* renamed from: d, reason: collision with root package name */
    private static final int[] f1964d = {android.R.attr.state_focused};

    /* renamed from: e, reason: collision with root package name */
    private static final int[] f1965e = {android.R.attr.state_hovered};

    /* renamed from: f, reason: collision with root package name */
    private static final int[] f1966f = {android.R.attr.state_selected, android.R.attr.state_pressed};

    /* renamed from: g, reason: collision with root package name */
    private static final int[] f1967g = {android.R.attr.state_selected, android.R.attr.state_hovered, android.R.attr.state_focused};

    /* renamed from: h, reason: collision with root package name */
    private static final int[] f1968h = {android.R.attr.state_selected, android.R.attr.state_focused};

    /* renamed from: i, reason: collision with root package name */
    private static final int[] f1969i = {android.R.attr.state_selected, android.R.attr.state_hovered};

    /* renamed from: j, reason: collision with root package name */
    private static final int[] f1970j = {android.R.attr.state_selected};

    /* renamed from: k, reason: collision with root package name */
    private static final int[] f1971k = {android.R.attr.state_enabled, android.R.attr.state_pressed};

    /* renamed from: l, reason: collision with root package name */
    static final java.lang.String f1972l = K4.b.class.getSimpleName();

    private static class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static android.graphics.drawable.Drawable b(@androidx.annotation.NonNull android.content.Context context, int i9) {
            android.graphics.drawable.GradientDrawable gradientDrawable = new android.graphics.drawable.GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setShape(1);
            return new android.graphics.drawable.RippleDrawable(C4.a.g(context, w4.AbstractC3365a.f31222g, android.content.res.ColorStateList.valueOf(0)), null, new android.graphics.drawable.InsetDrawable((android.graphics.drawable.Drawable) gradientDrawable, i9, i9, i9, i9));
        }
    }

    public static android.content.res.ColorStateList a(android.content.res.ColorStateList colorStateList) {
        if (f1961a) {
            int[] iArr = f1964d;
            return new android.content.res.ColorStateList(new int[][]{f1970j, iArr, android.util.StateSet.NOTHING}, new int[]{d(colorStateList, f1966f), d(colorStateList, iArr), d(colorStateList, f1962b)});
        }
        int[] iArr2 = f1966f;
        int[] iArr3 = f1967g;
        int[] iArr4 = f1968h;
        int[] iArr5 = f1969i;
        int[] iArr6 = f1962b;
        int[] iArr7 = f1963c;
        int[] iArr8 = f1964d;
        int[] iArr9 = f1965e;
        return new android.content.res.ColorStateList(new int[][]{iArr2, iArr3, iArr4, iArr5, f1970j, iArr6, iArr7, iArr8, iArr9, android.util.StateSet.NOTHING}, new int[]{d(colorStateList, iArr2), d(colorStateList, iArr3), d(colorStateList, iArr4), d(colorStateList, iArr5), 0, d(colorStateList, iArr6), d(colorStateList, iArr7), d(colorStateList, iArr8), d(colorStateList, iArr9), 0});
    }

    public static android.graphics.drawable.Drawable b(android.content.Context context, int i9) {
        return K4.b.a.b(context, i9);
    }

    private static int c(int i9) {
        return M.a.k(i9, java.lang.Math.min(android.graphics.Color.alpha(i9) * 2, com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE));
    }

    private static int d(android.content.res.ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0;
        return f1961a ? c(colorForState) : colorForState;
    }

    public static android.content.res.ColorStateList e(android.content.res.ColorStateList colorStateList) {
        if (colorStateList == null) {
            return android.content.res.ColorStateList.valueOf(0);
        }
        int i9 = android.os.Build.VERSION.SDK_INT;
        if (i9 >= 22 && i9 <= 27 && android.graphics.Color.alpha(colorStateList.getDefaultColor()) == 0 && android.graphics.Color.alpha(colorStateList.getColorForState(f1971k, 0)) != 0) {
            android.util.Log.w(f1972l, "Use a non-transparent color for the default color as it will be used to finish ripple animations.");
        }
        return colorStateList;
    }

    public static boolean f(int[] iArr) {
        boolean z9 = false;
        boolean z10 = false;
        for (int i9 : iArr) {
            if (i9 == 16842910) {
                z9 = true;
            } else if (i9 == 16842908 || i9 == 16842919 || i9 == 16843623) {
                z10 = true;
            }
        }
        return z9 && z10;
    }
}
