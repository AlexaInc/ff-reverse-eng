package com.google.android.material.textfield;

import M4.g;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* renamed from: com.google.android.material.textfield.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class AbstractC1440h extends M4.g {

    /* renamed from: c1, reason: collision with root package name */
    b f17945c1;

    /* renamed from: com.google.android.material.textfield.h$c */
    private static class c extends AbstractC1440h {
        c(b bVar) {
            super(bVar);
        }

        @Override // M4.g
        protected void r(Canvas canvas) {
            if (this.f17945c1.f17946w.isEmpty()) {
                super.r(canvas);
                return;
            }
            canvas.save();
            if (Build.VERSION.SDK_INT >= 26) {
                canvas.clipOutRect(this.f17945c1.f17946w);
            } else {
                canvas.clipRect(this.f17945c1.f17946w, Region.Op.DIFFERENCE);
            }
            super.r(canvas);
            canvas.restore();
        }
    }

    static AbstractC1440h g0(M4.k kVar) {
        if (kVar == null) {
            kVar = new M4.k();
        }
        return h0(new b(kVar, new RectF()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static AbstractC1440h h0(b bVar) {
        return new c(bVar);
    }

    boolean i0() {
        return !this.f17945c1.f17946w.isEmpty();
    }

    void j0() {
        k0(0.0f, 0.0f, 0.0f, 0.0f);
    }

    void k0(float f5, float f6, float f7, float f8) {
        if (f5 == this.f17945c1.f17946w.left && f6 == this.f17945c1.f17946w.top && f7 == this.f17945c1.f17946w.right && f8 == this.f17945c1.f17946w.bottom) {
            return;
        }
        this.f17945c1.f17946w.set(f5, f6, f7, f8);
        invalidateSelf();
    }

    void l0(RectF rectF) {
        k0(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    @Override // M4.g, android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f17945c1 = new b(this.f17945c1);
        return this;
    }

    /* renamed from: com.google.android.material.textfield.h$b */
    private static final class b extends g.c {

        /* renamed from: w, reason: collision with root package name */
        private final RectF f17946w;

        @Override // M4.g.c, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            AbstractC1440h h02 = AbstractC1440h.h0(this);
            h02.invalidateSelf();
            return h02;
        }

        private b(M4.k kVar, RectF rectF) {
            super(kVar, null);
            this.f17946w = rectF;
        }

        private b(b bVar) {
            super(bVar);
            this.f17946w = bVar.f17946w;
        }
    }

    private AbstractC1440h(b bVar) {
        super(bVar);
        this.f17945c1 = bVar;
    }
}
