package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class S {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.ThreadLocal f7925a = new java.lang.ThreadLocal();

    /* renamed from: b, reason: collision with root package name */
    static final int[] f7926b = {-16842910};

    /* renamed from: c, reason: collision with root package name */
    static final int[] f7927c = {android.R.attr.state_focused};

    /* renamed from: d, reason: collision with root package name */
    static final int[] f7928d = {android.R.attr.state_activated};

    /* renamed from: e, reason: collision with root package name */
    static final int[] f7929e = {android.R.attr.state_pressed};

    /* renamed from: f, reason: collision with root package name */
    static final int[] f7930f = {android.R.attr.state_checked};

    /* renamed from: g, reason: collision with root package name */
    static final int[] f7931g = {android.R.attr.state_selected};

    /* renamed from: h, reason: collision with root package name */
    static final int[] f7932h = {-16842919, -16842908};

    /* renamed from: i, reason: collision with root package name */
    static final int[] f7933i = new int[0];

    /* renamed from: j, reason: collision with root package name */
    private static final int[] f7934j = new int[1];

    public static void a(android.view.View view, android.content.Context context) {
        android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(n.j.f29344y0);
        try {
            if (!obtainStyledAttributes.hasValue(n.j.f29115D0)) {
                android.util.Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static int b(android.content.Context context, int i9) {
        android.content.res.ColorStateList e9 = e(context, i9);
        if (e9 != null && e9.isStateful()) {
            return e9.getColorForState(f7926b, e9.getDefaultColor());
        }
        android.util.TypedValue f9 = f();
        context.getTheme().resolveAttribute(android.R.attr.disabledAlpha, f9, true);
        return d(context, i9, f9.getFloat());
    }

    public static int c(android.content.Context context, int i9) {
        int[] iArr = f7934j;
        iArr[0] = i9;
        androidx.appcompat.widget.W u9 = androidx.appcompat.widget.W.u(context, null, iArr);
        try {
            return u9.b(0, 0);
        } finally {
            u9.x();
        }
    }

    static int d(android.content.Context context, int i9, float f9) {
        return M.a.k(c(context, i9), java.lang.Math.round(android.graphics.Color.alpha(r0) * f9));
    }

    public static android.content.res.ColorStateList e(android.content.Context context, int i9) {
        int[] iArr = f7934j;
        iArr[0] = i9;
        androidx.appcompat.widget.W u9 = androidx.appcompat.widget.W.u(context, null, iArr);
        try {
            return u9.c(0);
        } finally {
            u9.x();
        }
    }

    private static android.util.TypedValue f() {
        java.lang.ThreadLocal threadLocal = f7925a;
        android.util.TypedValue typedValue = (android.util.TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        android.util.TypedValue typedValue2 = new android.util.TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }
}
