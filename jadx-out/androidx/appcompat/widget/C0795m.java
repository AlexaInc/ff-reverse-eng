package androidx.appcompat.widget;

/* renamed from: androidx.appcompat.widget.m, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C0795m {

    /* renamed from: a, reason: collision with root package name */
    private final android.widget.ImageView f8234a;

    /* renamed from: b, reason: collision with root package name */
    private androidx.appcompat.widget.U f8235b;

    /* renamed from: c, reason: collision with root package name */
    private androidx.appcompat.widget.U f8236c;

    /* renamed from: d, reason: collision with root package name */
    private androidx.appcompat.widget.U f8237d;

    /* renamed from: e, reason: collision with root package name */
    private int f8238e = 0;

    public C0795m(android.widget.ImageView imageView) {
        this.f8234a = imageView;
    }

    private boolean a(android.graphics.drawable.Drawable drawable) {
        if (this.f8237d == null) {
            this.f8237d = new androidx.appcompat.widget.U();
        }
        androidx.appcompat.widget.U u9 = this.f8237d;
        u9.a();
        android.content.res.ColorStateList a9 = androidx.core.widget.e.a(this.f8234a);
        if (a9 != null) {
            u9.f8117d = true;
            u9.f8114a = a9;
        }
        android.graphics.PorterDuff.Mode b9 = androidx.core.widget.e.b(this.f8234a);
        if (b9 != null) {
            u9.f8116c = true;
            u9.f8115b = b9;
        }
        if (!u9.f8117d && !u9.f8116c) {
            return false;
        }
        androidx.appcompat.widget.C0790h.i(drawable, u9, this.f8234a.getDrawableState());
        return true;
    }

    private boolean l() {
        int i9 = android.os.Build.VERSION.SDK_INT;
        return i9 > 21 ? this.f8235b != null : i9 == 21;
    }

    void b() {
        if (this.f8234a.getDrawable() != null) {
            this.f8234a.getDrawable().setLevel(this.f8238e);
        }
    }

    void c() {
        android.graphics.drawable.Drawable drawable = this.f8234a.getDrawable();
        if (drawable != null) {
            androidx.appcompat.widget.E.b(drawable);
        }
        if (drawable != null) {
            if (l() && a(drawable)) {
                return;
            }
            androidx.appcompat.widget.U u9 = this.f8236c;
            if (u9 != null) {
                androidx.appcompat.widget.C0790h.i(drawable, u9, this.f8234a.getDrawableState());
                return;
            }
            androidx.appcompat.widget.U u10 = this.f8235b;
            if (u10 != null) {
                androidx.appcompat.widget.C0790h.i(drawable, u10, this.f8234a.getDrawableState());
            }
        }
    }

    android.content.res.ColorStateList d() {
        androidx.appcompat.widget.U u9 = this.f8236c;
        if (u9 != null) {
            return u9.f8114a;
        }
        return null;
    }

    android.graphics.PorterDuff.Mode e() {
        androidx.appcompat.widget.U u9 = this.f8236c;
        if (u9 != null) {
            return u9.f8115b;
        }
        return null;
    }

    boolean f() {
        return !(this.f8234a.getBackground() instanceof android.graphics.drawable.RippleDrawable);
    }

    public void g(android.util.AttributeSet attributeSet, int i9) {
        int n9;
        androidx.appcompat.widget.W v9 = androidx.appcompat.widget.W.v(this.f8234a.getContext(), attributeSet, n.j.f29174P, i9, 0);
        android.widget.ImageView imageView = this.f8234a;
        W.X.m0(imageView, imageView.getContext(), n.j.f29174P, attributeSet, v9.r(), i9, 0);
        try {
            android.graphics.drawable.Drawable drawable = this.f8234a.getDrawable();
            if (drawable == null && (n9 = v9.n(n.j.f29179Q, -1)) != -1 && (drawable = o.AbstractC3024a.b(this.f8234a.getContext(), n9)) != null) {
                this.f8234a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                androidx.appcompat.widget.E.b(drawable);
            }
            if (v9.s(n.j.f29184R)) {
                androidx.core.widget.e.c(this.f8234a, v9.c(n.j.f29184R));
            }
            if (v9.s(n.j.f29189S)) {
                androidx.core.widget.e.d(this.f8234a, androidx.appcompat.widget.E.e(v9.k(n.j.f29189S, -1), null));
            }
            v9.x();
        } catch (java.lang.Throwable th) {
            v9.x();
            throw th;
        }
    }

    void h(android.graphics.drawable.Drawable drawable) {
        this.f8238e = drawable.getLevel();
    }

    public void i(int i9) {
        if (i9 != 0) {
            android.graphics.drawable.Drawable b9 = o.AbstractC3024a.b(this.f8234a.getContext(), i9);
            if (b9 != null) {
                androidx.appcompat.widget.E.b(b9);
            }
            this.f8234a.setImageDrawable(b9);
        } else {
            this.f8234a.setImageDrawable(null);
        }
        c();
    }

    void j(android.content.res.ColorStateList colorStateList) {
        if (this.f8236c == null) {
            this.f8236c = new androidx.appcompat.widget.U();
        }
        androidx.appcompat.widget.U u9 = this.f8236c;
        u9.f8114a = colorStateList;
        u9.f8117d = true;
        c();
    }

    void k(android.graphics.PorterDuff.Mode mode) {
        if (this.f8236c == null) {
            this.f8236c = new androidx.appcompat.widget.U();
        }
        androidx.appcompat.widget.U u9 = this.f8236c;
        u9.f8115b = mode;
        u9.f8116c = true;
        c();
    }
}
