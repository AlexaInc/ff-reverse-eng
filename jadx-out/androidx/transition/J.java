package androidx.transition;

/* loaded from: /home/user/ff_apk/classes.dex */
class J extends androidx.transition.H {

    /* renamed from: h, reason: collision with root package name */
    private static boolean f11284h = true;

    static class a {
        static void a(android.view.View view, int i9, int i10, int i11, int i12) {
            view.setLeftTopRightBottom(i9, i10, i11, i12);
        }
    }

    J() {
    }

    @Override // androidx.transition.D
    public void e(android.view.View view, int i9, int i10, int i11, int i12) {
        if (f11284h) {
            try {
                androidx.transition.J.a.a(view, i9, i10, i11, i12);
            } catch (java.lang.NoSuchMethodError unused) {
                f11284h = false;
            }
        }
    }
}
