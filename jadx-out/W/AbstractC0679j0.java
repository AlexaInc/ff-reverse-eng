package W;

/* renamed from: W.j0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC0679j0 {

    /* renamed from: W.j0$a */
    static class a {
        static void a(android.view.Window window, boolean z9) {
            android.view.View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z9 ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
        }
    }

    /* renamed from: W.j0$b */
    static class b {
        static void a(android.view.Window window, boolean z9) {
            android.view.View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z9 ? systemUiVisibility & (-257) : systemUiVisibility | 256);
            window.setDecorFitsSystemWindows(z9);
        }
    }

    /* renamed from: W.j0$c */
    static class c {
        static void a(android.view.Window window, boolean z9) {
            window.setDecorFitsSystemWindows(z9);
        }
    }

    public static W.V0 a(android.view.Window window, android.view.View view) {
        return new W.V0(window, view);
    }

    public static void b(android.view.Window window, boolean z9) {
        int i9 = android.os.Build.VERSION.SDK_INT;
        if (i9 >= 35) {
            W.AbstractC0679j0.c.a(window, z9);
        } else if (i9 >= 30) {
            W.AbstractC0679j0.b.a(window, z9);
        } else {
            W.AbstractC0679j0.a.a(window, z9);
        }
    }
}
