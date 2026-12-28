package androidx.transition;

/* loaded from: /home/user/ff_apk/classes.dex */
class L extends androidx.transition.J {

    /* renamed from: i, reason: collision with root package name */
    private static boolean f11285i = true;

    static class a {
        static void a(android.view.View view, int i9) {
            view.setTransitionVisibility(i9);
        }
    }

    L() {
    }

    @Override // androidx.transition.D
    public void g(android.view.View view, int i9) {
        if (android.os.Build.VERSION.SDK_INT == 28) {
            super.g(view, i9);
        } else if (f11285i) {
            try {
                androidx.transition.L.a.a(view, i9);
            } catch (java.lang.NoSuchMethodError unused) {
                f11285i = false;
            }
        }
    }
}
