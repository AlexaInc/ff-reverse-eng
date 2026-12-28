package W;

import android.os.Build;
import android.view.View;
import android.view.Window;

/* renamed from: W.j0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0371j0 {

    /* renamed from: W.j0$a */
    static class a {
        static void a(Window window, boolean z5) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z5 ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
        }
    }

    /* renamed from: W.j0$b */
    static class b {
        static void a(Window window, boolean z5) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z5 ? systemUiVisibility & (-257) : systemUiVisibility | 256);
            window.setDecorFitsSystemWindows(z5);
        }
    }

    /* renamed from: W.j0$c */
    static class c {
        static void a(Window window, boolean z5) {
            window.setDecorFitsSystemWindows(z5);
        }
    }

    public static V0 a(Window window, View view) {
        return new V0(window, view);
    }

    public static void b(Window window, boolean z5) {
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 35) {
            c.a(window, z5);
        } else if (i5 >= 30) {
            b.a(window, z5);
        } else {
            a.a(window, z5);
        }
    }
}
