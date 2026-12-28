package androidx.appcompat.widget;

/* renamed from: androidx.appcompat.widget.u, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
class C0802u extends androidx.appcompat.widget.C0798p {

    /* renamed from: d, reason: collision with root package name */
    private final android.widget.SeekBar f8254d;

    /* renamed from: e, reason: collision with root package name */
    private android.graphics.drawable.Drawable f8255e;

    /* renamed from: f, reason: collision with root package name */
    private android.content.res.ColorStateList f8256f;

    /* renamed from: g, reason: collision with root package name */
    private android.graphics.PorterDuff.Mode f8257g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f8258h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f8259i;

    C0802u(android.widget.SeekBar seekBar) {
        super(seekBar);
        this.f8256f = null;
        this.f8257g = null;
        this.f8258h = false;
        this.f8259i = false;
        this.f8254d = seekBar;
    }

    private void f() {
        android.graphics.drawable.Drawable drawable = this.f8255e;
        if (drawable != null) {
            if (this.f8258h || this.f8259i) {
                android.graphics.drawable.Drawable r9 = N.a.r(drawable.mutate());
                this.f8255e = r9;
                if (this.f8258h) {
                    N.a.o(r9, this.f8256f);
                }
                if (this.f8259i) {
                    N.a.p(this.f8255e, this.f8257g);
                }
                if (this.f8255e.isStateful()) {
                    this.f8255e.setState(this.f8254d.getDrawableState());
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.C0798p
    void c(android.util.AttributeSet attributeSet, int i9) {
        super.c(attributeSet, i9);
        androidx.appcompat.widget.W v9 = androidx.appcompat.widget.W.v(this.f8254d.getContext(), attributeSet, n.j.f29194T, i9, 0);
        android.widget.SeekBar seekBar = this.f8254d;
        W.X.m0(seekBar, seekBar.getContext(), n.j.f29194T, attributeSet, v9.r(), i9, 0);
        android.graphics.drawable.Drawable h9 = v9.h(n.j.f29199U);
        if (h9 != null) {
            this.f8254d.setThumb(h9);
        }
        j(v9.g(n.j.f29203V));
        if (v9.s(n.j.f29211X)) {
            this.f8257g = androidx.appcompat.widget.E.e(v9.k(n.j.f29211X, -1), this.f8257g);
            this.f8259i = true;
        }
        if (v9.s(n.j.f29207W)) {
            this.f8256f = v9.c(n.j.f29207W);
            this.f8258h = true;
        }
        v9.x();
        f();
    }

    void g(android.graphics.Canvas canvas) {
        if (this.f8255e != null) {
            int max = this.f8254d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f8255e.getIntrinsicWidth();
                int intrinsicHeight = this.f8255e.getIntrinsicHeight();
                int i9 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i10 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f8255e.setBounds(-i9, -i10, i9, i10);
                float width = ((this.f8254d.getWidth() - this.f8254d.getPaddingLeft()) - this.f8254d.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(this.f8254d.getPaddingLeft(), this.f8254d.getHeight() / 2);
                for (int i11 = 0; i11 <= max; i11++) {
                    this.f8255e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }

    void h() {
        android.graphics.drawable.Drawable drawable = this.f8255e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f8254d.getDrawableState())) {
            this.f8254d.invalidateDrawable(drawable);
        }
    }

    void i() {
        android.graphics.drawable.Drawable drawable = this.f8255e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    void j(android.graphics.drawable.Drawable drawable) {
        android.graphics.drawable.Drawable drawable2 = this.f8255e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f8255e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f8254d);
            N.a.m(drawable, this.f8254d.getLayoutDirection());
            if (drawable.isStateful()) {
                drawable.setState(this.f8254d.getDrawableState());
            }
            f();
        }
        this.f8254d.invalidate();
    }
}
