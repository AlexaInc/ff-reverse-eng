package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;
import o.AbstractC2242a;

/* renamed from: androidx.appcompat.widget.m, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0457m {

    /* renamed from: a, reason: collision with root package name */
    private final ImageView f5291a;

    /* renamed from: b, reason: collision with root package name */
    private U f5292b;

    /* renamed from: c, reason: collision with root package name */
    private U f5293c;

    /* renamed from: d, reason: collision with root package name */
    private U f5294d;

    /* renamed from: e, reason: collision with root package name */
    private int f5295e = 0;

    public C0457m(ImageView imageView) {
        this.f5291a = imageView;
    }

    private boolean a(Drawable drawable) {
        if (this.f5294d == null) {
            this.f5294d = new U();
        }
        U u5 = this.f5294d;
        u5.a();
        ColorStateList a5 = androidx.core.widget.e.a(this.f5291a);
        if (a5 != null) {
            u5.f5174d = true;
            u5.f5171a = a5;
        }
        PorterDuff.Mode b5 = androidx.core.widget.e.b(this.f5291a);
        if (b5 != null) {
            u5.f5173c = true;
            u5.f5172b = b5;
        }
        if (!u5.f5174d && !u5.f5173c) {
            return false;
        }
        C0452h.i(drawable, u5, this.f5291a.getDrawableState());
        return true;
    }

    private boolean l() {
        int i5 = Build.VERSION.SDK_INT;
        return i5 > 21 ? this.f5292b != null : i5 == 21;
    }

    void b() {
        if (this.f5291a.getDrawable() != null) {
            this.f5291a.getDrawable().setLevel(this.f5295e);
        }
    }

    void c() {
        Drawable drawable = this.f5291a.getDrawable();
        if (drawable != null) {
            E.b(drawable);
        }
        if (drawable != null) {
            if (l() && a(drawable)) {
                return;
            }
            U u5 = this.f5293c;
            if (u5 != null) {
                C0452h.i(drawable, u5, this.f5291a.getDrawableState());
                return;
            }
            U u6 = this.f5292b;
            if (u6 != null) {
                C0452h.i(drawable, u6, this.f5291a.getDrawableState());
            }
        }
    }

    ColorStateList d() {
        U u5 = this.f5293c;
        if (u5 != null) {
            return u5.f5171a;
        }
        return null;
    }

    PorterDuff.Mode e() {
        U u5 = this.f5293c;
        if (u5 != null) {
            return u5.f5172b;
        }
        return null;
    }

    boolean f() {
        return !(this.f5291a.getBackground() instanceof RippleDrawable);
    }

    public void g(AttributeSet attributeSet, int i5) {
        int n5;
        W v5 = W.v(this.f5291a.getContext(), attributeSet, n.j.f22166P, i5, 0);
        ImageView imageView = this.f5291a;
        W.X.m0(imageView, imageView.getContext(), n.j.f22166P, attributeSet, v5.r(), i5, 0);
        try {
            Drawable drawable = this.f5291a.getDrawable();
            if (drawable == null && (n5 = v5.n(n.j.f22171Q, -1)) != -1 && (drawable = AbstractC2242a.b(this.f5291a.getContext(), n5)) != null) {
                this.f5291a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                E.b(drawable);
            }
            if (v5.s(n.j.f22176R)) {
                androidx.core.widget.e.c(this.f5291a, v5.c(n.j.f22176R));
            }
            if (v5.s(n.j.f22181S)) {
                androidx.core.widget.e.d(this.f5291a, E.e(v5.k(n.j.f22181S, -1), null));
            }
            v5.x();
        } catch (Throwable th) {
            v5.x();
            throw th;
        }
    }

    void h(Drawable drawable) {
        this.f5295e = drawable.getLevel();
    }

    public void i(int i5) {
        if (i5 != 0) {
            Drawable b5 = AbstractC2242a.b(this.f5291a.getContext(), i5);
            if (b5 != null) {
                E.b(b5);
            }
            this.f5291a.setImageDrawable(b5);
        } else {
            this.f5291a.setImageDrawable(null);
        }
        c();
    }

    void j(ColorStateList colorStateList) {
        if (this.f5293c == null) {
            this.f5293c = new U();
        }
        U u5 = this.f5293c;
        u5.f5171a = colorStateList;
        u5.f5174d = true;
        c();
    }

    void k(PorterDuff.Mode mode) {
        if (this.f5293c == null) {
            this.f5293c = new U();
        }
        U u5 = this.f5293c;
        u5.f5172b = mode;
        u5.f5173c = true;
        c();
    }
}
