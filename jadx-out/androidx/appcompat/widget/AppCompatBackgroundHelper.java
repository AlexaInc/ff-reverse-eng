package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
class AppCompatBackgroundHelper {

    /* renamed from: a, reason: collision with root package name */
    private final android.view.View f7699a;

    /* renamed from: d, reason: collision with root package name */
    private androidx.appcompat.widget.U f7702d;

    /* renamed from: e, reason: collision with root package name */
    private androidx.appcompat.widget.U f7703e;

    /* renamed from: f, reason: collision with root package name */
    private androidx.appcompat.widget.U f7704f;

    /* renamed from: c, reason: collision with root package name */
    private int f7701c = -1;

    /* renamed from: b, reason: collision with root package name */
    private final androidx.appcompat.widget.C0790h f7700b = androidx.appcompat.widget.C0790h.b();

    AppCompatBackgroundHelper(android.view.View view) {
        this.f7699a = view;
    }

    private boolean a(android.graphics.drawable.Drawable drawable) {
        if (this.f7704f == null) {
            this.f7704f = new androidx.appcompat.widget.U();
        }
        androidx.appcompat.widget.U u9 = this.f7704f;
        u9.a();
        android.content.res.ColorStateList t9 = W.X.t(this.f7699a);
        if (t9 != null) {
            u9.f8117d = true;
            u9.f8114a = t9;
        }
        android.graphics.PorterDuff.Mode u10 = W.X.u(this.f7699a);
        if (u10 != null) {
            u9.f8116c = true;
            u9.f8115b = u10;
        }
        if (!u9.f8117d && !u9.f8116c) {
            return false;
        }
        androidx.appcompat.widget.C0790h.i(drawable, u9, this.f7699a.getDrawableState());
        return true;
    }

    private boolean k() {
        int i9 = android.os.Build.VERSION.SDK_INT;
        return i9 > 21 ? this.f7702d != null : i9 == 21;
    }

    void b() {
        android.graphics.drawable.Drawable background = this.f7699a.getBackground();
        if (background != null) {
            if (k() && a(background)) {
                return;
            }
            androidx.appcompat.widget.U u9 = this.f7703e;
            if (u9 != null) {
                androidx.appcompat.widget.C0790h.i(background, u9, this.f7699a.getDrawableState());
                return;
            }
            androidx.appcompat.widget.U u10 = this.f7702d;
            if (u10 != null) {
                androidx.appcompat.widget.C0790h.i(background, u10, this.f7699a.getDrawableState());
            }
        }
    }

    android.content.res.ColorStateList c() {
        androidx.appcompat.widget.U u9 = this.f7703e;
        if (u9 != null) {
            return u9.f8114a;
        }
        return null;
    }

    android.graphics.PorterDuff.Mode d() {
        androidx.appcompat.widget.U u9 = this.f7703e;
        if (u9 != null) {
            return u9.f8115b;
        }
        return null;
    }

    void e(android.util.AttributeSet attributeSet, int i9) {
        androidx.appcompat.widget.W v9 = androidx.appcompat.widget.W.v(this.f7699a.getContext(), attributeSet, n.j.f29163M3, i9, 0);
        android.view.View view = this.f7699a;
        W.X.m0(view, view.getContext(), n.j.f29163M3, attributeSet, v9.r(), i9, 0);
        try {
            if (v9.s(n.j.f29168N3)) {
                this.f7701c = v9.n(n.j.f29168N3, -1);
                android.content.res.ColorStateList f9 = this.f7700b.f(this.f7699a.getContext(), this.f7701c);
                if (f9 != null) {
                    h(f9);
                }
            }
            if (v9.s(n.j.f29173O3)) {
                W.X.t0(this.f7699a, v9.c(n.j.f29173O3));
            }
            if (v9.s(n.j.f29178P3)) {
                W.X.u0(this.f7699a, androidx.appcompat.widget.E.e(v9.k(n.j.f29178P3, -1), null));
            }
            v9.x();
        } catch (java.lang.Throwable th) {
            v9.x();
            throw th;
        }
    }

    void f(android.graphics.drawable.Drawable drawable) {
        this.f7701c = -1;
        h(null);
        b();
    }

    void g(int i9) {
        this.f7701c = i9;
        androidx.appcompat.widget.C0790h c0790h = this.f7700b;
        h(c0790h != null ? c0790h.f(this.f7699a.getContext(), i9) : null);
        b();
    }

    void h(android.content.res.ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f7702d == null) {
                this.f7702d = new androidx.appcompat.widget.U();
            }
            androidx.appcompat.widget.U u9 = this.f7702d;
            u9.f8114a = colorStateList;
            u9.f8117d = true;
        } else {
            this.f7702d = null;
        }
        b();
    }

    void i(android.content.res.ColorStateList colorStateList) {
        if (this.f7703e == null) {
            this.f7703e = new androidx.appcompat.widget.U();
        }
        androidx.appcompat.widget.U u9 = this.f7703e;
        u9.f8114a = colorStateList;
        u9.f8117d = true;
        b();
    }

    void j(android.graphics.PorterDuff.Mode mode) {
        if (this.f7703e == null) {
            this.f7703e = new androidx.appcompat.widget.U();
        }
        androidx.appcompat.widget.U u9 = this.f7703e;
        u9.f8115b = mode;
        u9.f8116c = true;
        b();
    }
}
