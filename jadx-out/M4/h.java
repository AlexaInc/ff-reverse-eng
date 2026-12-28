package M4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class h {
    static M4.d a(int i9) {
        return i9 != 0 ? i9 != 1 ? b() : new M4.e() : new M4.j();
    }

    static M4.d b() {
        return new M4.j();
    }

    static M4.f c() {
        return new M4.f();
    }

    public static void d(android.view.View view, float f9) {
        android.graphics.drawable.Drawable background = view.getBackground();
        if (background instanceof M4.g) {
            ((M4.g) background).T(f9);
        }
    }

    public static void e(android.view.View view) {
        android.graphics.drawable.Drawable background = view.getBackground();
        if (background instanceof M4.g) {
            f(view, (M4.g) background);
        }
    }

    public static void f(android.view.View view, M4.g gVar) {
        if (gVar.M()) {
            gVar.X(com.google.android.material.internal.v.f(view));
        }
    }
}
