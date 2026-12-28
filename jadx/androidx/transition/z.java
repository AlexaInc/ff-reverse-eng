package androidx.transition;

import android.os.Build;
import android.view.ViewGroup;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class z {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f8473a = true;

    static class a {
        static int a(ViewGroup viewGroup, int i5) {
            return viewGroup.getChildDrawingOrder(i5);
        }

        static void b(ViewGroup viewGroup, boolean z5) {
            viewGroup.suppressLayout(z5);
        }
    }

    private static void a(ViewGroup viewGroup, boolean z5) {
        if (f8473a) {
            try {
                a.b(viewGroup, z5);
            } catch (NoSuchMethodError unused) {
                f8473a = false;
            }
        }
    }

    static void b(ViewGroup viewGroup, boolean z5) {
        if (Build.VERSION.SDK_INT >= 29) {
            a.b(viewGroup, z5);
        } else {
            a(viewGroup, z5);
        }
    }
}
