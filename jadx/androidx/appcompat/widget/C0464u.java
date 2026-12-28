package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;

/* renamed from: androidx.appcompat.widget.u, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class C0464u extends C0460p {

    /* renamed from: d, reason: collision with root package name */
    private final SeekBar f5311d;

    /* renamed from: e, reason: collision with root package name */
    private Drawable f5312e;

    /* renamed from: f, reason: collision with root package name */
    private ColorStateList f5313f;

    /* renamed from: g, reason: collision with root package name */
    private PorterDuff.Mode f5314g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f5315h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f5316i;

    C0464u(SeekBar seekBar) {
        super(seekBar);
        this.f5313f = null;
        this.f5314g = null;
        this.f5315h = false;
        this.f5316i = false;
        this.f5311d = seekBar;
    }

    private void f() {
        Drawable drawable = this.f5312e;
        if (drawable != null) {
            if (this.f5315h || this.f5316i) {
                Drawable r5 = N.a.r(drawable.mutate());
                this.f5312e = r5;
                if (this.f5315h) {
                    N.a.o(r5, this.f5313f);
                }
                if (this.f5316i) {
                    N.a.p(this.f5312e, this.f5314g);
                }
                if (this.f5312e.isStateful()) {
                    this.f5312e.setState(this.f5311d.getDrawableState());
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.C0460p
    void c(AttributeSet attributeSet, int i5) {
        super.c(attributeSet, i5);
        W v5 = W.v(this.f5311d.getContext(), attributeSet, n.j.f22186T, i5, 0);
        SeekBar seekBar = this.f5311d;
        W.X.m0(seekBar, seekBar.getContext(), n.j.f22186T, attributeSet, v5.r(), i5, 0);
        Drawable h5 = v5.h(n.j.f22191U);
        if (h5 != null) {
            this.f5311d.setThumb(h5);
        }
        j(v5.g(n.j.f22195V));
        if (v5.s(n.j.f22203X)) {
            this.f5314g = E.e(v5.k(n.j.f22203X, -1), this.f5314g);
            this.f5316i = true;
        }
        if (v5.s(n.j.f22199W)) {
            this.f5313f = v5.c(n.j.f22199W);
            this.f5315h = true;
        }
        v5.x();
        f();
    }

    void g(Canvas canvas) {
        if (this.f5312e != null) {
            int max = this.f5311d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f5312e.getIntrinsicWidth();
                int intrinsicHeight = this.f5312e.getIntrinsicHeight();
                int i5 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i6 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f5312e.setBounds(-i5, -i6, i5, i6);
                float width = ((this.f5311d.getWidth() - this.f5311d.getPaddingLeft()) - this.f5311d.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(this.f5311d.getPaddingLeft(), this.f5311d.getHeight() / 2);
                for (int i7 = 0; i7 <= max; i7++) {
                    this.f5312e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }

    void h() {
        Drawable drawable = this.f5312e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f5311d.getDrawableState())) {
            this.f5311d.invalidateDrawable(drawable);
        }
    }

    void i() {
        Drawable drawable = this.f5312e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    void j(Drawable drawable) {
        Drawable drawable2 = this.f5312e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f5312e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f5311d);
            N.a.m(drawable, this.f5311d.getLayoutDirection());
            if (drawable.isStateful()) {
                drawable.setState(this.f5311d.getDrawableState());
            }
            f();
        }
        this.f5311d.invalidate();
    }
}
