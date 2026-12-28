package com.google.android.material.internal;

import W.AbstractC0371j0;
import android.R;
import android.content.Context;
import android.os.Build;
import android.view.Window;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class c {
    public static void a(Window window, boolean z5, Integer num, Integer num2) {
        boolean z6 = num == null || num.intValue() == 0;
        boolean z7 = num2 == null || num2.intValue() == 0;
        if (z6 || z7) {
            int b5 = C4.a.b(window.getContext(), R.attr.colorBackground, -16777216);
            if (z6) {
                num = Integer.valueOf(b5);
            }
            if (z7) {
                num2 = Integer.valueOf(b5);
            }
        }
        AbstractC0371j0.b(window, !z5);
        int c5 = c(window.getContext(), z5);
        int b6 = b(window.getContext(), z5);
        window.setStatusBarColor(c5);
        window.setNavigationBarColor(b6);
        f(window, d(c5, C4.a.i(num.intValue())));
        e(window, d(b6, C4.a.i(num2.intValue())));
    }

    private static int b(Context context, boolean z5) {
        if (z5 && Build.VERSION.SDK_INT < 27) {
            return M.a.k(C4.a.b(context, R.attr.navigationBarColor, -16777216), 128);
        }
        if (z5) {
            return 0;
        }
        return C4.a.b(context, R.attr.navigationBarColor, -16777216);
    }

    private static int c(Context context, boolean z5) {
        if (z5 && Build.VERSION.SDK_INT < 23) {
            return M.a.k(C4.a.b(context, R.attr.statusBarColor, -16777216), 128);
        }
        if (z5) {
            return 0;
        }
        return C4.a.b(context, R.attr.statusBarColor, -16777216);
    }

    private static boolean d(int i5, boolean z5) {
        if (C4.a.i(i5)) {
            return true;
        }
        return i5 == 0 && z5;
    }

    public static void e(Window window, boolean z5) {
        AbstractC0371j0.a(window, window.getDecorView()).b(z5);
    }

    public static void f(Window window, boolean z5) {
        AbstractC0371j0.a(window, window.getDecorView()).c(z5);
    }
}
