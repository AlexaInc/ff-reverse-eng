package com.google.android.material.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    private static final int[] f20757a = {w4.AbstractC3365a.f31225j};

    /* renamed from: b, reason: collision with root package name */
    private static final int[] f20758b = {w4.AbstractC3365a.f31226k};

    public static void a(android.content.Context context) {
        e(context, f20757a, "Theme.AppCompat");
    }

    private static void b(android.content.Context context, android.util.AttributeSet attributeSet, int i9, int i10) {
        android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, w4.j.f31852v7, i9, i10);
        boolean z9 = obtainStyledAttributes.getBoolean(w4.j.f31870x7, false);
        obtainStyledAttributes.recycle();
        if (z9) {
            android.util.TypedValue typedValue = new android.util.TypedValue();
            if (!context.getTheme().resolveAttribute(w4.AbstractC3365a.f31233r, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                c(context);
            }
        }
        a(context);
    }

    public static void c(android.content.Context context) {
        e(context, f20758b, "Theme.MaterialComponents");
    }

    private static void d(android.content.Context context, android.util.AttributeSet attributeSet, int[] iArr, int i9, int i10, int... iArr2) {
        boolean z9;
        android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, w4.j.f31852v7, i9, i10);
        if (!obtainStyledAttributes.getBoolean(w4.j.f31879y7, false)) {
            obtainStyledAttributes.recycle();
            return;
        }
        if (iArr2 == null || iArr2.length == 0) {
            z9 = obtainStyledAttributes.getResourceId(w4.j.f31861w7, -1) != -1;
        } else {
            z9 = f(context, attributeSet, iArr, i9, i10, iArr2);
        }
        obtainStyledAttributes.recycle();
        if (!z9) {
            throw new java.lang.IllegalArgumentException("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
        }
    }

    private static void e(android.content.Context context, int[] iArr, java.lang.String str) {
        if (h(context, iArr)) {
            return;
        }
        throw new java.lang.IllegalArgumentException("The style on this component requires your app theme to be " + str + " (or a descendant).");
    }

    private static boolean f(android.content.Context context, android.util.AttributeSet attributeSet, int[] iArr, int i9, int i10, int... iArr2) {
        android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i9, i10);
        for (int i11 : iArr2) {
            if (obtainStyledAttributes.getResourceId(i11, -1) == -1) {
                obtainStyledAttributes.recycle();
                return false;
            }
        }
        obtainStyledAttributes.recycle();
        return true;
    }

    public static boolean g(android.content.Context context) {
        return J4.b.b(context, w4.AbstractC3365a.f31232q, false);
    }

    private static boolean h(android.content.Context context, int[] iArr) {
        android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        for (int i9 = 0; i9 < iArr.length; i9++) {
            if (!obtainStyledAttributes.hasValue(i9)) {
                obtainStyledAttributes.recycle();
                return false;
            }
        }
        obtainStyledAttributes.recycle();
        return true;
    }

    public static android.content.res.TypedArray i(android.content.Context context, android.util.AttributeSet attributeSet, int[] iArr, int i9, int i10, int... iArr2) {
        b(context, attributeSet, i9, i10);
        d(context, attributeSet, iArr, i9, i10, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i9, i10);
    }

    public static androidx.appcompat.widget.W j(android.content.Context context, android.util.AttributeSet attributeSet, int[] iArr, int i9, int i10, int... iArr2) {
        b(context, attributeSet, i9, i10);
        d(context, attributeSet, iArr, i9, i10, iArr2);
        return androidx.appcompat.widget.W.v(context, attributeSet, iArr, i9, i10);
    }
}
