package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class AppCompatBackgroundHelper {

    /* renamed from: a, reason: collision with root package name */
    private final View f4756a;

    /* renamed from: d, reason: collision with root package name */
    private U f4759d;

    /* renamed from: e, reason: collision with root package name */
    private U f4760e;

    /* renamed from: f, reason: collision with root package name */
    private U f4761f;

    /* renamed from: c, reason: collision with root package name */
    private int f4758c = -1;

    /* renamed from: b, reason: collision with root package name */
    private final C0452h f4757b = C0452h.b();

    AppCompatBackgroundHelper(View view) {
        this.f4756a = view;
    }

    private boolean a(Drawable drawable) {
        if (this.f4761f == null) {
            this.f4761f = new U();
        }
        U u5 = this.f4761f;
        u5.a();
        ColorStateList t5 = W.X.t(this.f4756a);
        if (t5 != null) {
            u5.f5174d = true;
            u5.f5171a = t5;
        }
        PorterDuff.Mode u6 = W.X.u(this.f4756a);
        if (u6 != null) {
            u5.f5173c = true;
            u5.f5172b = u6;
        }
        if (!u5.f5174d && !u5.f5173c) {
            return false;
        }
        C0452h.i(drawable, u5, this.f4756a.getDrawableState());
        return true;
    }

    private boolean k() {
        int i5 = Build.VERSION.SDK_INT;
        return i5 > 21 ? this.f4759d != null : i5 == 21;
    }

    void b() {
        Drawable background = this.f4756a.getBackground();
        if (background != null) {
            if (k() && a(background)) {
                return;
            }
            U u5 = this.f4760e;
            if (u5 != null) {
                C0452h.i(background, u5, this.f4756a.getDrawableState());
                return;
            }
            U u6 = this.f4759d;
            if (u6 != null) {
                C0452h.i(background, u6, this.f4756a.getDrawableState());
            }
        }
    }

    ColorStateList c() {
        U u5 = this.f4760e;
        if (u5 != null) {
            return u5.f5171a;
        }
        return null;
    }

    PorterDuff.Mode d() {
        U u5 = this.f4760e;
        if (u5 != null) {
            return u5.f5172b;
        }
        return null;
    }

    void e(AttributeSet attributeSet, int i5) {
        W v5 = W.v(this.f4756a.getContext(), attributeSet, n.j.f22155M3, i5, 0);
        View view = this.f4756a;
        W.X.m0(view, view.getContext(), n.j.f22155M3, attributeSet, v5.r(), i5, 0);
        try {
            if (v5.s(n.j.f22160N3)) {
                this.f4758c = v5.n(n.j.f22160N3, -1);
                ColorStateList f5 = this.f4757b.f(this.f4756a.getContext(), this.f4758c);
                if (f5 != null) {
                    h(f5);
                }
            }
            if (v5.s(n.j.f22165O3)) {
                W.X.t0(this.f4756a, v5.c(n.j.f22165O3));
            }
            if (v5.s(n.j.f22170P3)) {
                W.X.u0(this.f4756a, E.e(v5.k(n.j.f22170P3, -1), null));
            }
            v5.x();
        } catch (Throwable th) {
            v5.x();
            throw th;
        }
    }

    void f(Drawable drawable) {
        this.f4758c = -1;
        h(null);
        b();
    }

    void g(int i5) {
        this.f4758c = i5;
        C0452h c0452h = this.f4757b;
        h(c0452h != null ? c0452h.f(this.f4756a.getContext(), i5) : null);
        b();
    }

    void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f4759d == null) {
                this.f4759d = new U();
            }
            U u5 = this.f4759d;
            u5.f5171a = colorStateList;
            u5.f5174d = true;
        } else {
            this.f4759d = null;
        }
        b();
    }

    void i(ColorStateList colorStateList) {
        if (this.f4760e == null) {
            this.f4760e = new U();
        }
        U u5 = this.f4760e;
        u5.f5171a = colorStateList;
        u5.f5174d = true;
        b();
    }

    void j(PorterDuff.Mode mode) {
        if (this.f4760e == null) {
            this.f4760e = new U();
        }
        U u5 = this.f4760e;
        u5.f5172b = mode;
        u5.f5173c = true;
        b();
    }
}
