package androidx.transition;

import android.os.Build;
import android.view.View;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class L extends J {

    /* renamed from: i, reason: collision with root package name */
    private static boolean f8319i = true;

    static class a {
        static void a(View view, int i5) {
            view.setTransitionVisibility(i5);
        }
    }

    L() {
    }

    @Override // androidx.transition.D
    public void g(View view, int i5) {
        if (Build.VERSION.SDK_INT == 28) {
            super.g(view, i5);
        } else if (f8319i) {
            try {
                a.a(view, i5);
            } catch (NoSuchMethodError unused) {
                f8319i = false;
            }
        }
    }
}
