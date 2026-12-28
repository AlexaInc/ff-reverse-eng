package androidx.transition;

import android.view.View;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class J extends H {

    /* renamed from: h, reason: collision with root package name */
    private static boolean f8318h = true;

    static class a {
        static void a(View view, int i5, int i6, int i7, int i8) {
            view.setLeftTopRightBottom(i5, i6, i7, i8);
        }
    }

    J() {
    }

    @Override // androidx.transition.D
    public void e(View view, int i5, int i6, int i7, int i8) {
        if (f8318h) {
            try {
                a.a(view, i5, i6, i7, i8);
            } catch (NoSuchMethodError unused) {
                f8318h = false;
            }
        }
    }
}
