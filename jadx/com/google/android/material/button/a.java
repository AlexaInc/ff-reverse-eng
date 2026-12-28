package com.google.android.material.button;

import J4.c;
import K4.b;
import M4.g;
import M4.k;
import M4.n;
import W.X;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import com.google.android.material.internal.v;
import w4.AbstractC2443a;
import w4.j;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class a {

    /* renamed from: u, reason: collision with root package name */
    private static final boolean f17131u;

    /* renamed from: v, reason: collision with root package name */
    private static final boolean f17132v;

    /* renamed from: a, reason: collision with root package name */
    private final MaterialButton f17133a;

    /* renamed from: b, reason: collision with root package name */
    private k f17134b;

    /* renamed from: c, reason: collision with root package name */
    private int f17135c;

    /* renamed from: d, reason: collision with root package name */
    private int f17136d;

    /* renamed from: e, reason: collision with root package name */
    private int f17137e;

    /* renamed from: f, reason: collision with root package name */
    private int f17138f;

    /* renamed from: g, reason: collision with root package name */
    private int f17139g;

    /* renamed from: h, reason: collision with root package name */
    private int f17140h;

    /* renamed from: i, reason: collision with root package name */
    private PorterDuff.Mode f17141i;

    /* renamed from: j, reason: collision with root package name */
    private ColorStateList f17142j;

    /* renamed from: k, reason: collision with root package name */
    private ColorStateList f17143k;

    /* renamed from: l, reason: collision with root package name */
    private ColorStateList f17144l;

    /* renamed from: m, reason: collision with root package name */
    private Drawable f17145m;

    /* renamed from: q, reason: collision with root package name */
    private boolean f17149q;

    /* renamed from: s, reason: collision with root package name */
    private LayerDrawable f17151s;

    /* renamed from: t, reason: collision with root package name */
    private int f17152t;

    /* renamed from: n, reason: collision with root package name */
    private boolean f17146n = false;

    /* renamed from: o, reason: collision with root package name */
    private boolean f17147o = false;

    /* renamed from: p, reason: collision with root package name */
    private boolean f17148p = false;

    /* renamed from: r, reason: collision with root package name */
    private boolean f17150r = true;

    static {
        int i5 = Build.VERSION.SDK_INT;
        f17131u = true;
        f17132v = i5 <= 22;
    }

    a(MaterialButton materialButton, k kVar) {
        this.f17133a = materialButton;
        this.f17134b = kVar;
    }

    private void G(int i5, int i6) {
        int H5 = X.H(this.f17133a);
        int paddingTop = this.f17133a.getPaddingTop();
        int G5 = X.G(this.f17133a);
        int paddingBottom = this.f17133a.getPaddingBottom();
        int i7 = this.f17137e;
        int i8 = this.f17138f;
        this.f17138f = i6;
        this.f17137e = i5;
        if (!this.f17147o) {
            H();
        }
        X.C0(this.f17133a, H5, (paddingTop + i5) - i7, G5, (paddingBottom + i6) - i8);
    }

    private void H() {
        this.f17133a.setInternalBackground(a());
        g f5 = f();
        if (f5 != null) {
            f5.T(this.f17152t);
            f5.setState(this.f17133a.getDrawableState());
        }
    }

    private void I(k kVar) {
        if (f17132v && !this.f17147o) {
            int H5 = X.H(this.f17133a);
            int paddingTop = this.f17133a.getPaddingTop();
            int G5 = X.G(this.f17133a);
            int paddingBottom = this.f17133a.getPaddingBottom();
            H();
            X.C0(this.f17133a, H5, paddingTop, G5, paddingBottom);
            return;
        }
        if (f() != null) {
            f().setShapeAppearanceModel(kVar);
        }
        if (n() != null) {
            n().setShapeAppearanceModel(kVar);
        }
        if (e() != null) {
            e().setShapeAppearanceModel(kVar);
        }
    }

    private void K() {
        g f5 = f();
        g n5 = n();
        if (f5 != null) {
            f5.Z(this.f17140h, this.f17143k);
            if (n5 != null) {
                n5.Y(this.f17140h, this.f17146n ? C4.a.d(this.f17133a, AbstractC2443a.f23315l) : 0);
            }
        }
    }

    private InsetDrawable L(Drawable drawable) {
        return new InsetDrawable(drawable, this.f17135c, this.f17137e, this.f17136d, this.f17138f);
    }

    private Drawable a() {
        g gVar = new g(this.f17134b);
        gVar.K(this.f17133a.getContext());
        N.a.o(gVar, this.f17142j);
        PorterDuff.Mode mode = this.f17141i;
        if (mode != null) {
            N.a.p(gVar, mode);
        }
        gVar.Z(this.f17140h, this.f17143k);
        g gVar2 = new g(this.f17134b);
        gVar2.setTint(0);
        gVar2.Y(this.f17140h, this.f17146n ? C4.a.d(this.f17133a, AbstractC2443a.f23315l) : 0);
        if (f17131u) {
            g gVar3 = new g(this.f17134b);
            this.f17145m = gVar3;
            N.a.n(gVar3, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(b.e(this.f17144l), L(new LayerDrawable(new Drawable[]{gVar2, gVar})), this.f17145m);
            this.f17151s = rippleDrawable;
            return rippleDrawable;
        }
        K4.a aVar = new K4.a(this.f17134b);
        this.f17145m = aVar;
        N.a.o(aVar, b.e(this.f17144l));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gVar2, gVar, this.f17145m});
        this.f17151s = layerDrawable;
        return L(layerDrawable);
    }

    private g g(boolean z5) {
        LayerDrawable layerDrawable = this.f17151s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return f17131u ? (g) ((LayerDrawable) ((InsetDrawable) this.f17151s.getDrawable(0)).getDrawable()).getDrawable(!z5 ? 1 : 0) : (g) this.f17151s.getDrawable(!z5 ? 1 : 0);
    }

    private g n() {
        return g(true);
    }

    void A(boolean z5) {
        this.f17146n = z5;
        K();
    }

    void B(ColorStateList colorStateList) {
        if (this.f17143k != colorStateList) {
            this.f17143k = colorStateList;
            K();
        }
    }

    void C(int i5) {
        if (this.f17140h != i5) {
            this.f17140h = i5;
            K();
        }
    }

    void D(ColorStateList colorStateList) {
        if (this.f17142j != colorStateList) {
            this.f17142j = colorStateList;
            if (f() != null) {
                N.a.o(f(), this.f17142j);
            }
        }
    }

    void E(PorterDuff.Mode mode) {
        if (this.f17141i != mode) {
            this.f17141i = mode;
            if (f() == null || this.f17141i == null) {
                return;
            }
            N.a.p(f(), this.f17141i);
        }
    }

    void F(boolean z5) {
        this.f17150r = z5;
    }

    void J(int i5, int i6) {
        Drawable drawable = this.f17145m;
        if (drawable != null) {
            drawable.setBounds(this.f17135c, this.f17137e, i6 - this.f17136d, i5 - this.f17138f);
        }
    }

    int b() {
        return this.f17139g;
    }

    public int c() {
        return this.f17138f;
    }

    public int d() {
        return this.f17137e;
    }

    public n e() {
        LayerDrawable layerDrawable = this.f17151s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.f17151s.getNumberOfLayers() > 2 ? (n) this.f17151s.getDrawable(2) : (n) this.f17151s.getDrawable(1);
    }

    g f() {
        return g(false);
    }

    ColorStateList h() {
        return this.f17144l;
    }

    k i() {
        return this.f17134b;
    }

    ColorStateList j() {
        return this.f17143k;
    }

    int k() {
        return this.f17140h;
    }

    ColorStateList l() {
        return this.f17142j;
    }

    PorterDuff.Mode m() {
        return this.f17141i;
    }

    boolean o() {
        return this.f17147o;
    }

    boolean p() {
        return this.f17149q;
    }

    boolean q() {
        return this.f17150r;
    }

    void r(TypedArray typedArray) {
        this.f17135c = typedArray.getDimensionPixelOffset(j.f23775p2, 0);
        this.f17136d = typedArray.getDimensionPixelOffset(j.f23781q2, 0);
        this.f17137e = typedArray.getDimensionPixelOffset(j.f23787r2, 0);
        this.f17138f = typedArray.getDimensionPixelOffset(j.f23793s2, 0);
        if (typedArray.hasValue(j.f23817w2)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(j.f23817w2, -1);
            this.f17139g = dimensionPixelSize;
            z(this.f17134b.w(dimensionPixelSize));
            this.f17148p = true;
        }
        this.f17140h = typedArray.getDimensionPixelSize(j.f23566G2, 0);
        this.f17141i = v.i(typedArray.getInt(j.f23811v2, -1), PorterDuff.Mode.SRC_IN);
        this.f17142j = c.a(this.f17133a.getContext(), typedArray, j.f23805u2);
        this.f17143k = c.a(this.f17133a.getContext(), typedArray, j.f23560F2);
        this.f17144l = c.a(this.f17133a.getContext(), typedArray, j.f23554E2);
        this.f17149q = typedArray.getBoolean(j.f23799t2, false);
        this.f17152t = typedArray.getDimensionPixelSize(j.f23823x2, 0);
        this.f17150r = typedArray.getBoolean(j.f23572H2, true);
        int H5 = X.H(this.f17133a);
        int paddingTop = this.f17133a.getPaddingTop();
        int G5 = X.G(this.f17133a);
        int paddingBottom = this.f17133a.getPaddingBottom();
        if (typedArray.hasValue(j.f23769o2)) {
            t();
        } else {
            H();
        }
        X.C0(this.f17133a, H5 + this.f17135c, paddingTop + this.f17137e, G5 + this.f17136d, paddingBottom + this.f17138f);
    }

    void s(int i5) {
        if (f() != null) {
            f().setTint(i5);
        }
    }

    void t() {
        this.f17147o = true;
        this.f17133a.setSupportBackgroundTintList(this.f17142j);
        this.f17133a.setSupportBackgroundTintMode(this.f17141i);
    }

    void u(boolean z5) {
        this.f17149q = z5;
    }

    void v(int i5) {
        if (this.f17148p && this.f17139g == i5) {
            return;
        }
        this.f17139g = i5;
        this.f17148p = true;
        z(this.f17134b.w(i5));
    }

    public void w(int i5) {
        G(this.f17137e, i5);
    }

    public void x(int i5) {
        G(i5, this.f17138f);
    }

    void y(ColorStateList colorStateList) {
        if (this.f17144l != colorStateList) {
            this.f17144l = colorStateList;
            boolean z5 = f17131u;
            if (z5 && (this.f17133a.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.f17133a.getBackground()).setColor(b.e(colorStateList));
            } else {
                if (z5 || !(this.f17133a.getBackground() instanceof K4.a)) {
                    return;
                }
                ((K4.a) this.f17133a.getBackground()).setTintList(b.e(colorStateList));
            }
        }
    }

    void z(k kVar) {
        this.f17134b = kVar;
        I(kVar);
    }
}
