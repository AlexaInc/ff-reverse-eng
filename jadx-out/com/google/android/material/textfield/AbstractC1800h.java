package com.google.android.material.textfield;

/* renamed from: com.google.android.material.textfield.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
abstract class AbstractC1800h extends M4.g {

    /* renamed from: c1, reason: collision with root package name */
    com.google.android.material.textfield.AbstractC1800h.b f21028c1;

    /* renamed from: com.google.android.material.textfield.h$c */
    private static class c extends com.google.android.material.textfield.AbstractC1800h {
        c(com.google.android.material.textfield.AbstractC1800h.b bVar) {
            super(bVar);
        }

        @Override // M4.g
        protected void r(android.graphics.Canvas canvas) {
            if (this.f21028c1.f21029w.isEmpty()) {
                super.r(canvas);
                return;
            }
            canvas.save();
            if (android.os.Build.VERSION.SDK_INT >= 26) {
                canvas.clipOutRect(this.f21028c1.f21029w);
            } else {
                canvas.clipRect(this.f21028c1.f21029w, android.graphics.Region.Op.DIFFERENCE);
            }
            super.r(canvas);
            canvas.restore();
        }
    }

    static com.google.android.material.textfield.AbstractC1800h g0(M4.k kVar) {
        if (kVar == null) {
            kVar = new M4.k();
        }
        return h0(new com.google.android.material.textfield.AbstractC1800h.b(kVar, new android.graphics.RectF()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.android.material.textfield.AbstractC1800h h0(com.google.android.material.textfield.AbstractC1800h.b bVar) {
        return new com.google.android.material.textfield.AbstractC1800h.c(bVar);
    }

    boolean i0() {
        return !this.f21028c1.f21029w.isEmpty();
    }

    void j0() {
        k0(0.0f, 0.0f, 0.0f, 0.0f);
    }

    void k0(float f9, float f10, float f11, float f12) {
        if (f9 == this.f21028c1.f21029w.left && f10 == this.f21028c1.f21029w.top && f11 == this.f21028c1.f21029w.right && f12 == this.f21028c1.f21029w.bottom) {
            return;
        }
        this.f21028c1.f21029w.set(f9, f10, f11, f12);
        invalidateSelf();
    }

    void l0(android.graphics.RectF rectF) {
        k0(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    @Override // M4.g, android.graphics.drawable.Drawable
    public android.graphics.drawable.Drawable mutate() {
        this.f21028c1 = new com.google.android.material.textfield.AbstractC1800h.b(this.f21028c1);
        return this;
    }

    /* renamed from: com.google.android.material.textfield.h$b */
    private static final class b extends M4.g.c {

        /* renamed from: w, reason: collision with root package name */
        private final android.graphics.RectF f21029w;

        @Override // M4.g.c, android.graphics.drawable.Drawable.ConstantState
        public android.graphics.drawable.Drawable newDrawable() {
            com.google.android.material.textfield.AbstractC1800h h02 = com.google.android.material.textfield.AbstractC1800h.h0(this);
            h02.invalidateSelf();
            return h02;
        }

        private b(M4.k kVar, android.graphics.RectF rectF) {
            super(kVar, null);
            this.f21029w = rectF;
        }

        private b(com.google.android.material.textfield.AbstractC1800h.b bVar) {
            super(bVar);
            this.f21029w = bVar.f21029w;
        }
    }

    private AbstractC1800h(com.google.android.material.textfield.AbstractC1800h.b bVar) {
        super(bVar);
        this.f21028c1 = bVar;
    }
}
