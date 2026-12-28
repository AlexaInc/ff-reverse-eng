package M4;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.internal.v;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class h {
    static d a(int i5) {
        return i5 != 0 ? i5 != 1 ? b() : new e() : new j();
    }

    static d b() {
        return new j();
    }

    static f c() {
        return new f();
    }

    public static void d(View view, float f5) {
        Drawable background = view.getBackground();
        if (background instanceof g) {
            ((g) background).T(f5);
        }
    }

    public static void e(View view) {
        Drawable background = view.getBackground();
        if (background instanceof g) {
            f(view, (g) background);
        }
    }

    public static void f(View view, g gVar) {
        if (gVar.M()) {
            gVar.X(v.f(view));
        }
    }
}
