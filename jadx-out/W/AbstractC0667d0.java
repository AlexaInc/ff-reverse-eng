package W;

/* renamed from: W.d0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC0667d0 {

    /* renamed from: W.d0$a */
    static class a {
        static boolean a(android.view.ViewParent viewParent, android.view.View view, float f9, float f10, boolean z9) {
            return viewParent.onNestedFling(view, f9, f10, z9);
        }

        static boolean b(android.view.ViewParent viewParent, android.view.View view, float f9, float f10) {
            return viewParent.onNestedPreFling(view, f9, f10);
        }

        static void c(android.view.ViewParent viewParent, android.view.View view, int i9, int i10, int[] iArr) {
            viewParent.onNestedPreScroll(view, i9, i10, iArr);
        }

        static void d(android.view.ViewParent viewParent, android.view.View view, int i9, int i10, int i11, int i12) {
            viewParent.onNestedScroll(view, i9, i10, i11, i12);
        }

        static void e(android.view.ViewParent viewParent, android.view.View view, android.view.View view2, int i9) {
            viewParent.onNestedScrollAccepted(view, view2, i9);
        }

        static boolean f(android.view.ViewParent viewParent, android.view.View view, android.view.View view2, int i9) {
            return viewParent.onStartNestedScroll(view, view2, i9);
        }

        static void g(android.view.ViewParent viewParent, android.view.View view) {
            viewParent.onStopNestedScroll(view);
        }
    }

    public static boolean a(android.view.ViewParent viewParent, android.view.View view, float f9, float f10, boolean z9) {
        try {
            return W.AbstractC0667d0.a.a(viewParent, view, f9, f10, z9);
        } catch (java.lang.AbstractMethodError e9) {
            android.util.Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedFling", e9);
            return false;
        }
    }

    public static boolean b(android.view.ViewParent viewParent, android.view.View view, float f9, float f10) {
        try {
            return W.AbstractC0667d0.a.b(viewParent, view, f9, f10);
        } catch (java.lang.AbstractMethodError e9) {
            android.util.Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedPreFling", e9);
            return false;
        }
    }

    public static void c(android.view.ViewParent viewParent, android.view.View view, int i9, int i10, int[] iArr, int i11) {
        if (viewParent instanceof W.D) {
            ((W.D) viewParent).o(view, i9, i10, iArr, i11);
            return;
        }
        if (i11 == 0) {
            try {
                W.AbstractC0667d0.a.c(viewParent, view, i9, i10, iArr);
            } catch (java.lang.AbstractMethodError e9) {
                android.util.Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedPreScroll", e9);
            }
        }
    }

    public static void d(android.view.ViewParent viewParent, android.view.View view, int i9, int i10, int i11, int i12, int i13, int[] iArr) {
        if (viewParent instanceof W.E) {
            ((W.E) viewParent).j(view, i9, i10, i11, i12, i13, iArr);
            return;
        }
        iArr[0] = iArr[0] + i11;
        iArr[1] = iArr[1] + i12;
        if (viewParent instanceof W.D) {
            ((W.D) viewParent).k(view, i9, i10, i11, i12, i13);
            return;
        }
        if (i13 == 0) {
            try {
                W.AbstractC0667d0.a.d(viewParent, view, i9, i10, i11, i12);
            } catch (java.lang.AbstractMethodError e9) {
                android.util.Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedScroll", e9);
            }
        }
    }

    public static void e(android.view.ViewParent viewParent, android.view.View view, android.view.View view2, int i9, int i10) {
        if (viewParent instanceof W.D) {
            ((W.D) viewParent).m(view, view2, i9, i10);
            return;
        }
        if (i10 == 0) {
            try {
                W.AbstractC0667d0.a.e(viewParent, view, view2, i9);
            } catch (java.lang.AbstractMethodError e9) {
                android.util.Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedScrollAccepted", e9);
            }
        }
    }

    public static boolean f(android.view.ViewParent viewParent, android.view.View view, android.view.View view2, int i9, int i10) {
        if (viewParent instanceof W.D) {
            return ((W.D) viewParent).l(view, view2, i9, i10);
        }
        if (i10 != 0) {
            return false;
        }
        try {
            return W.AbstractC0667d0.a.f(viewParent, view, view2, i9);
        } catch (java.lang.AbstractMethodError e9) {
            android.util.Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onStartNestedScroll", e9);
            return false;
        }
    }

    public static void g(android.view.ViewParent viewParent, android.view.View view, int i9) {
        if (viewParent instanceof W.D) {
            ((W.D) viewParent).n(view, i9);
            return;
        }
        if (i9 == 0) {
            try {
                W.AbstractC0667d0.a.g(viewParent, view);
            } catch (java.lang.AbstractMethodError e9) {
                android.util.Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onStopNestedScroll", e9);
            }
        }
    }
}
