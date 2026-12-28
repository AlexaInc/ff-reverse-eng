package androidx.transition;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class z {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f11439a = true;

    static class a {
        static int a(android.view.ViewGroup viewGroup, int i9) {
            return viewGroup.getChildDrawingOrder(i9);
        }

        static void b(android.view.ViewGroup viewGroup, boolean z9) {
            viewGroup.suppressLayout(z9);
        }
    }

    private static void a(android.view.ViewGroup viewGroup, boolean z9) {
        if (f11439a) {
            try {
                androidx.transition.z.a.b(viewGroup, z9);
            } catch (java.lang.NoSuchMethodError unused) {
                f11439a = false;
            }
        }
    }

    static void b(android.view.ViewGroup viewGroup, boolean z9) {
        if (android.os.Build.VERSION.SDK_INT >= 29) {
            androidx.transition.z.a.b(viewGroup, z9);
        } else {
            a(viewGroup, z9);
        }
    }
}
