package com.google.android.material.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class c {
    public static void a(android.view.Window window, boolean z9, java.lang.Integer num, java.lang.Integer num2) {
        boolean z10 = num == null || num.intValue() == 0;
        boolean z11 = num2 == null || num2.intValue() == 0;
        if (z10 || z11) {
            int b9 = C4.a.b(window.getContext(), android.R.attr.colorBackground, -16777216);
            if (z10) {
                num = java.lang.Integer.valueOf(b9);
            }
            if (z11) {
                num2 = java.lang.Integer.valueOf(b9);
            }
        }
        W.AbstractC0679j0.b(window, !z9);
        int c9 = c(window.getContext(), z9);
        int b10 = b(window.getContext(), z9);
        window.setStatusBarColor(c9);
        window.setNavigationBarColor(b10);
        f(window, d(c9, C4.a.i(num.intValue())));
        e(window, d(b10, C4.a.i(num2.intValue())));
    }

    private static int b(android.content.Context context, boolean z9) {
        if (z9 && android.os.Build.VERSION.SDK_INT < 27) {
            return M.a.k(C4.a.b(context, android.R.attr.navigationBarColor, -16777216), 128);
        }
        if (z9) {
            return 0;
        }
        return C4.a.b(context, android.R.attr.navigationBarColor, -16777216);
    }

    private static int c(android.content.Context context, boolean z9) {
        if (z9 && android.os.Build.VERSION.SDK_INT < 23) {
            return M.a.k(C4.a.b(context, android.R.attr.statusBarColor, -16777216), 128);
        }
        if (z9) {
            return 0;
        }
        return C4.a.b(context, android.R.attr.statusBarColor, -16777216);
    }

    private static boolean d(int i9, boolean z9) {
        if (C4.a.i(i9)) {
            return true;
        }
        return i9 == 0 && z9;
    }

    public static void e(android.view.Window window, boolean z9) {
        W.AbstractC0679j0.a(window, window.getDecorView()).b(z9);
    }

    public static void f(android.view.Window window, boolean z9) {
        W.AbstractC0679j0.a(window, window.getDecorView()).c(z9);
    }
}
