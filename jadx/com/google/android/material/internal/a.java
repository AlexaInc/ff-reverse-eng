package com.google.android.material.internal;

import J4.a;
import W.AbstractC0387s;
import W.X;
import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.google.android.material.internal.o;
import x4.AbstractC2500a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a {

    /* renamed from: t0, reason: collision with root package name */
    private static final boolean f17567t0 = false;

    /* renamed from: u0, reason: collision with root package name */
    private static final Paint f17568u0 = null;

    /* renamed from: A, reason: collision with root package name */
    private Typeface f17569A;

    /* renamed from: B, reason: collision with root package name */
    private Typeface f17570B;

    /* renamed from: C, reason: collision with root package name */
    private Typeface f17571C;

    /* renamed from: D, reason: collision with root package name */
    private J4.a f17572D;

    /* renamed from: E, reason: collision with root package name */
    private J4.a f17573E;

    /* renamed from: G, reason: collision with root package name */
    private CharSequence f17575G;

    /* renamed from: H, reason: collision with root package name */
    private CharSequence f17576H;

    /* renamed from: I, reason: collision with root package name */
    private boolean f17577I;

    /* renamed from: K, reason: collision with root package name */
    private boolean f17579K;

    /* renamed from: L, reason: collision with root package name */
    private Bitmap f17580L;

    /* renamed from: M, reason: collision with root package name */
    private Paint f17581M;

    /* renamed from: N, reason: collision with root package name */
    private float f17582N;

    /* renamed from: O, reason: collision with root package name */
    private float f17583O;

    /* renamed from: P, reason: collision with root package name */
    private float f17584P;

    /* renamed from: Q, reason: collision with root package name */
    private float f17585Q;

    /* renamed from: R, reason: collision with root package name */
    private float f17586R;

    /* renamed from: S, reason: collision with root package name */
    private int f17587S;

    /* renamed from: T, reason: collision with root package name */
    private int[] f17588T;

    /* renamed from: U, reason: collision with root package name */
    private boolean f17589U;

    /* renamed from: V, reason: collision with root package name */
    private final TextPaint f17590V;

    /* renamed from: W, reason: collision with root package name */
    private final TextPaint f17591W;

    /* renamed from: X, reason: collision with root package name */
    private TimeInterpolator f17592X;

    /* renamed from: Y, reason: collision with root package name */
    private TimeInterpolator f17593Y;

    /* renamed from: Z, reason: collision with root package name */
    private float f17594Z;

    /* renamed from: a, reason: collision with root package name */
    private final View f17595a;

    /* renamed from: a0, reason: collision with root package name */
    private float f17596a0;

    /* renamed from: b, reason: collision with root package name */
    private float f17597b;

    /* renamed from: b0, reason: collision with root package name */
    private float f17598b0;

    /* renamed from: c, reason: collision with root package name */
    private boolean f17599c;

    /* renamed from: c0, reason: collision with root package name */
    private ColorStateList f17600c0;

    /* renamed from: d, reason: collision with root package name */
    private float f17601d;

    /* renamed from: d0, reason: collision with root package name */
    private float f17602d0;

    /* renamed from: e, reason: collision with root package name */
    private float f17603e;

    /* renamed from: e0, reason: collision with root package name */
    private float f17604e0;

    /* renamed from: f, reason: collision with root package name */
    private int f17605f;

    /* renamed from: f0, reason: collision with root package name */
    private float f17606f0;

    /* renamed from: g, reason: collision with root package name */
    private final Rect f17607g;

    /* renamed from: g0, reason: collision with root package name */
    private ColorStateList f17608g0;

    /* renamed from: h, reason: collision with root package name */
    private final Rect f17609h;

    /* renamed from: h0, reason: collision with root package name */
    private float f17610h0;

    /* renamed from: i, reason: collision with root package name */
    private final RectF f17611i;

    /* renamed from: i0, reason: collision with root package name */
    private float f17612i0;

    /* renamed from: j0, reason: collision with root package name */
    private float f17614j0;

    /* renamed from: k0, reason: collision with root package name */
    private StaticLayout f17616k0;

    /* renamed from: l0, reason: collision with root package name */
    private float f17618l0;

    /* renamed from: m0, reason: collision with root package name */
    private float f17620m0;

    /* renamed from: n, reason: collision with root package name */
    private ColorStateList f17621n;

    /* renamed from: n0, reason: collision with root package name */
    private float f17622n0;

    /* renamed from: o, reason: collision with root package name */
    private ColorStateList f17623o;

    /* renamed from: o0, reason: collision with root package name */
    private CharSequence f17624o0;

    /* renamed from: p, reason: collision with root package name */
    private int f17625p;

    /* renamed from: q, reason: collision with root package name */
    private float f17627q;

    /* renamed from: r, reason: collision with root package name */
    private float f17629r;

    /* renamed from: s, reason: collision with root package name */
    private float f17631s;

    /* renamed from: t, reason: collision with root package name */
    private float f17633t;

    /* renamed from: u, reason: collision with root package name */
    private float f17634u;

    /* renamed from: v, reason: collision with root package name */
    private float f17635v;

    /* renamed from: w, reason: collision with root package name */
    private Typeface f17636w;

    /* renamed from: x, reason: collision with root package name */
    private Typeface f17637x;

    /* renamed from: y, reason: collision with root package name */
    private Typeface f17638y;

    /* renamed from: z, reason: collision with root package name */
    private Typeface f17639z;

    /* renamed from: j, reason: collision with root package name */
    private int f17613j = 16;

    /* renamed from: k, reason: collision with root package name */
    private int f17615k = 16;

    /* renamed from: l, reason: collision with root package name */
    private float f17617l = 15.0f;

    /* renamed from: m, reason: collision with root package name */
    private float f17619m = 15.0f;

    /* renamed from: F, reason: collision with root package name */
    private TextUtils.TruncateAt f17574F = TextUtils.TruncateAt.END;

    /* renamed from: J, reason: collision with root package name */
    private boolean f17578J = true;

    /* renamed from: p0, reason: collision with root package name */
    private int f17626p0 = 1;

    /* renamed from: q0, reason: collision with root package name */
    private float f17628q0 = 0.0f;

    /* renamed from: r0, reason: collision with root package name */
    private float f17630r0 = 1.0f;

    /* renamed from: s0, reason: collision with root package name */
    private int f17632s0 = o.f17649n;

    /* renamed from: com.google.android.material.internal.a$a, reason: collision with other inner class name */
    class C0190a implements a.InterfaceC0027a {
        C0190a() {
        }

        @Override // J4.a.InterfaceC0027a
        public void a(Typeface typeface) {
            a.this.T(typeface);
        }
    }

    public a(View view) {
        this.f17595a = view;
        TextPaint textPaint = new TextPaint(129);
        this.f17590V = textPaint;
        this.f17591W = new TextPaint(textPaint);
        this.f17609h = new Rect();
        this.f17607g = new Rect();
        this.f17611i = new RectF();
        this.f17603e = e();
        H(view.getContext().getResources().getConfiguration());
    }

    private void A(TextPaint textPaint) {
        textPaint.setTextSize(this.f17617l);
        textPaint.setTypeface(this.f17639z);
        textPaint.setLetterSpacing(this.f17612i0);
    }

    private void B(float f5) {
        if (this.f17599c) {
            this.f17611i.set(f5 < this.f17603e ? this.f17607g : this.f17609h);
            return;
        }
        this.f17611i.left = G(this.f17607g.left, this.f17609h.left, f5, this.f17592X);
        this.f17611i.top = G(this.f17627q, this.f17629r, f5, this.f17592X);
        this.f17611i.right = G(this.f17607g.right, this.f17609h.right, f5, this.f17592X);
        this.f17611i.bottom = G(this.f17607g.bottom, this.f17609h.bottom, f5, this.f17592X);
    }

    private static boolean C(float f5, float f6) {
        return Math.abs(f5 - f6) < 1.0E-5f;
    }

    private boolean D() {
        return X.C(this.f17595a) == 1;
    }

    private boolean F(CharSequence charSequence, boolean z5) {
        return (z5 ? U.s.f2638d : U.s.f2637c).a(charSequence, 0, charSequence.length());
    }

    private static float G(float f5, float f6, float f7, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f7 = timeInterpolator.getInterpolation(f7);
        }
        return AbstractC2500a.a(f5, f6, f7);
    }

    private float I(TextPaint textPaint, CharSequence charSequence) {
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    private static boolean L(Rect rect, int i5, int i6, int i7, int i8) {
        return rect.left == i5 && rect.top == i6 && rect.right == i7 && rect.bottom == i8;
    }

    private void Q(float f5) {
        this.f17620m0 = f5;
        X.f0(this.f17595a);
    }

    private boolean U(Typeface typeface) {
        J4.a aVar = this.f17573E;
        if (aVar != null) {
            aVar.c();
        }
        if (this.f17638y == typeface) {
            return false;
        }
        this.f17638y = typeface;
        Typeface b5 = J4.j.b(this.f17595a.getContext().getResources().getConfiguration(), typeface);
        this.f17637x = b5;
        if (b5 == null) {
            b5 = this.f17638y;
        }
        this.f17636w = b5;
        return true;
    }

    private void Y(float f5) {
        this.f17622n0 = f5;
        X.f0(this.f17595a);
    }

    private static int a(int i5, int i6, float f5) {
        float f6 = 1.0f - f5;
        return Color.argb(Math.round((Color.alpha(i5) * f6) + (Color.alpha(i6) * f5)), Math.round((Color.red(i5) * f6) + (Color.red(i6) * f5)), Math.round((Color.green(i5) * f6) + (Color.green(i6) * f5)), Math.round((Color.blue(i5) * f6) + (Color.blue(i6) * f5)));
    }

    private void b(boolean z5) {
        StaticLayout staticLayout;
        i(1.0f, z5);
        CharSequence charSequence = this.f17576H;
        if (charSequence != null && (staticLayout = this.f17616k0) != null) {
            this.f17624o0 = TextUtils.ellipsize(charSequence, this.f17590V, staticLayout.getWidth(), this.f17574F);
        }
        CharSequence charSequence2 = this.f17624o0;
        float f5 = 0.0f;
        if (charSequence2 != null) {
            this.f17618l0 = I(this.f17590V, charSequence2);
        } else {
            this.f17618l0 = 0.0f;
        }
        int b5 = AbstractC0387s.b(this.f17615k, this.f17577I ? 1 : 0);
        int i5 = b5 & 112;
        if (i5 == 48) {
            this.f17629r = this.f17609h.top;
        } else if (i5 != 80) {
            this.f17629r = this.f17609h.centerY() - ((this.f17590V.descent() - this.f17590V.ascent()) / 2.0f);
        } else {
            this.f17629r = this.f17609h.bottom + this.f17590V.ascent();
        }
        int i6 = b5 & 8388615;
        if (i6 == 1) {
            this.f17633t = this.f17609h.centerX() - (this.f17618l0 / 2.0f);
        } else if (i6 != 5) {
            this.f17633t = this.f17609h.left;
        } else {
            this.f17633t = this.f17609h.right - this.f17618l0;
        }
        i(0.0f, z5);
        float height = this.f17616k0 != null ? r10.getHeight() : 0.0f;
        StaticLayout staticLayout2 = this.f17616k0;
        if (staticLayout2 == null || this.f17626p0 <= 1) {
            CharSequence charSequence3 = this.f17576H;
            if (charSequence3 != null) {
                f5 = I(this.f17590V, charSequence3);
            }
        } else {
            f5 = staticLayout2.getWidth();
        }
        StaticLayout staticLayout3 = this.f17616k0;
        this.f17625p = staticLayout3 != null ? staticLayout3.getLineCount() : 0;
        int b6 = AbstractC0387s.b(this.f17613j, this.f17577I ? 1 : 0);
        int i7 = b6 & 112;
        if (i7 == 48) {
            this.f17627q = this.f17607g.top;
        } else if (i7 != 80) {
            this.f17627q = this.f17607g.centerY() - (height / 2.0f);
        } else {
            this.f17627q = (this.f17607g.bottom - height) + this.f17590V.descent();
        }
        int i8 = b6 & 8388615;
        if (i8 == 1) {
            this.f17631s = this.f17607g.centerX() - (f5 / 2.0f);
        } else if (i8 != 5) {
            this.f17631s = this.f17607g.left;
        } else {
            this.f17631s = this.f17607g.right - f5;
        }
        j();
        d0(this.f17597b);
    }

    private boolean b0(Typeface typeface) {
        J4.a aVar = this.f17572D;
        if (aVar != null) {
            aVar.c();
        }
        if (this.f17570B == typeface) {
            return false;
        }
        this.f17570B = typeface;
        Typeface b5 = J4.j.b(this.f17595a.getContext().getResources().getConfiguration(), typeface);
        this.f17569A = b5;
        if (b5 == null) {
            b5 = this.f17570B;
        }
        this.f17639z = b5;
        return true;
    }

    private void c() {
        g(this.f17597b);
    }

    private float d(float f5) {
        float f6 = this.f17603e;
        return f5 <= f6 ? AbstractC2500a.b(1.0f, 0.0f, this.f17601d, f6, f5) : AbstractC2500a.b(0.0f, 1.0f, f6, 1.0f, f5);
    }

    private void d0(float f5) {
        h(f5);
        boolean z5 = f17567t0 && this.f17582N != 1.0f;
        this.f17579K = z5;
        if (z5) {
            n();
        }
        X.f0(this.f17595a);
    }

    private float e() {
        float f5 = this.f17601d;
        return f5 + ((1.0f - f5) * 0.5f);
    }

    private boolean f(CharSequence charSequence) {
        boolean D5 = D();
        return this.f17578J ? F(charSequence, D5) : D5;
    }

    private void g(float f5) {
        float f6;
        B(f5);
        if (!this.f17599c) {
            this.f17634u = G(this.f17631s, this.f17633t, f5, this.f17592X);
            this.f17635v = G(this.f17627q, this.f17629r, f5, this.f17592X);
            d0(f5);
            f6 = f5;
        } else if (f5 < this.f17603e) {
            this.f17634u = this.f17631s;
            this.f17635v = this.f17627q;
            d0(0.0f);
            f6 = 0.0f;
        } else {
            this.f17634u = this.f17633t;
            this.f17635v = this.f17629r - Math.max(0, this.f17605f);
            d0(1.0f);
            f6 = 1.0f;
        }
        TimeInterpolator timeInterpolator = AbstractC2500a.f24010b;
        Q(1.0f - G(0.0f, 1.0f, 1.0f - f5, timeInterpolator));
        Y(G(1.0f, 0.0f, f5, timeInterpolator));
        if (this.f17623o != this.f17621n) {
            this.f17590V.setColor(a(v(), t(), f6));
        } else {
            this.f17590V.setColor(t());
        }
        int i5 = Build.VERSION.SDK_INT;
        float f7 = this.f17610h0;
        float f8 = this.f17612i0;
        if (f7 != f8) {
            this.f17590V.setLetterSpacing(G(f8, f7, f5, timeInterpolator));
        } else {
            this.f17590V.setLetterSpacing(f7);
        }
        this.f17584P = G(this.f17602d0, this.f17594Z, f5, null);
        this.f17585Q = G(this.f17604e0, this.f17596a0, f5, null);
        this.f17586R = G(this.f17606f0, this.f17598b0, f5, null);
        int a5 = a(u(this.f17608g0), u(this.f17600c0), f5);
        this.f17587S = a5;
        this.f17590V.setShadowLayer(this.f17584P, this.f17585Q, this.f17586R, a5);
        if (this.f17599c) {
            this.f17590V.setAlpha((int) (d(f5) * this.f17590V.getAlpha()));
            if (i5 >= 31) {
                TextPaint textPaint = this.f17590V;
                textPaint.setShadowLayer(this.f17584P, this.f17585Q, this.f17586R, C4.a.a(this.f17587S, textPaint.getAlpha()));
            }
        }
        X.f0(this.f17595a);
    }

    private void h(float f5) {
        i(f5, false);
    }

    private void i(float f5, boolean z5) {
        float f6;
        float f7;
        Typeface typeface;
        if (this.f17575G == null) {
            return;
        }
        float width = this.f17609h.width();
        float width2 = this.f17607g.width();
        if (C(f5, 1.0f)) {
            f6 = this.f17619m;
            f7 = this.f17610h0;
            this.f17582N = 1.0f;
            typeface = this.f17636w;
        } else {
            float f8 = this.f17617l;
            float f9 = this.f17612i0;
            Typeface typeface2 = this.f17639z;
            if (C(f5, 0.0f)) {
                this.f17582N = 1.0f;
            } else {
                this.f17582N = G(this.f17617l, this.f17619m, f5, this.f17593Y) / this.f17617l;
            }
            float f10 = this.f17619m / this.f17617l;
            width = (z5 || this.f17599c || width2 * f10 <= width) ? width2 : Math.min(width / f10, width2);
            f6 = f8;
            f7 = f9;
            typeface = typeface2;
        }
        if (width > 0.0f) {
            boolean z6 = this.f17583O != f6;
            boolean z7 = this.f17614j0 != f7;
            boolean z8 = this.f17571C != typeface;
            StaticLayout staticLayout = this.f17616k0;
            boolean z9 = z6 || z7 || (staticLayout != null && (width > ((float) staticLayout.getWidth()) ? 1 : (width == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z8 || this.f17589U;
            this.f17583O = f6;
            this.f17614j0 = f7;
            this.f17571C = typeface;
            this.f17589U = false;
            this.f17590V.setLinearText(this.f17582N != 1.0f);
            r5 = z9;
        }
        if (this.f17576H == null || r5) {
            this.f17590V.setTextSize(this.f17583O);
            this.f17590V.setTypeface(this.f17571C);
            this.f17590V.setLetterSpacing(this.f17614j0);
            this.f17577I = f(this.f17575G);
            StaticLayout k5 = k(j0() ? this.f17626p0 : 1, width, this.f17577I);
            this.f17616k0 = k5;
            this.f17576H = k5.getText();
        }
    }

    private void j() {
        Bitmap bitmap = this.f17580L;
        if (bitmap != null) {
            bitmap.recycle();
            this.f17580L = null;
        }
    }

    private boolean j0() {
        if (this.f17626p0 > 1) {
            return (!this.f17577I || this.f17599c) && !this.f17579K;
        }
        return false;
    }

    private StaticLayout k(int i5, float f5, boolean z5) {
        StaticLayout staticLayout = null;
        try {
            staticLayout = o.c(this.f17575G, this.f17590V, (int) f5).e(this.f17574F).h(z5).d(i5 == 1 ? Layout.Alignment.ALIGN_NORMAL : y()).g(false).j(i5).i(this.f17628q0, this.f17630r0).f(this.f17632s0).k(null).a();
        } catch (o.a e5) {
            Log.e("CollapsingTextHelper", e5.getCause().getMessage(), e5);
        }
        return (StaticLayout) V.g.g(staticLayout);
    }

    private void m(Canvas canvas, float f5, float f6) {
        int alpha = this.f17590V.getAlpha();
        canvas.translate(f5, f6);
        if (!this.f17599c) {
            this.f17590V.setAlpha((int) (this.f17622n0 * alpha));
            if (Build.VERSION.SDK_INT >= 31) {
                TextPaint textPaint = this.f17590V;
                textPaint.setShadowLayer(this.f17584P, this.f17585Q, this.f17586R, C4.a.a(this.f17587S, textPaint.getAlpha()));
            }
            this.f17616k0.draw(canvas);
        }
        if (!this.f17599c) {
            this.f17590V.setAlpha((int) (this.f17620m0 * alpha));
        }
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 31) {
            TextPaint textPaint2 = this.f17590V;
            textPaint2.setShadowLayer(this.f17584P, this.f17585Q, this.f17586R, C4.a.a(this.f17587S, textPaint2.getAlpha()));
        }
        int lineBaseline = this.f17616k0.getLineBaseline(0);
        CharSequence charSequence = this.f17624o0;
        float f7 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f7, this.f17590V);
        if (i5 >= 31) {
            this.f17590V.setShadowLayer(this.f17584P, this.f17585Q, this.f17586R, this.f17587S);
        }
        if (this.f17599c) {
            return;
        }
        String trim = this.f17624o0.toString().trim();
        if (trim.endsWith("…")) {
            trim = trim.substring(0, trim.length() - 1);
        }
        String str = trim;
        this.f17590V.setAlpha(alpha);
        canvas.drawText(str, 0, Math.min(this.f17616k0.getLineEnd(0), str.length()), 0.0f, f7, (Paint) this.f17590V);
    }

    private void n() {
        if (this.f17580L != null || this.f17607g.isEmpty() || TextUtils.isEmpty(this.f17576H)) {
            return;
        }
        g(0.0f);
        int width = this.f17616k0.getWidth();
        int height = this.f17616k0.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        this.f17580L = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        this.f17616k0.draw(new Canvas(this.f17580L));
        if (this.f17581M == null) {
            this.f17581M = new Paint(3);
        }
    }

    private float r(int i5, int i6) {
        return (i6 == 17 || (i6 & 7) == 1) ? (i5 / 2.0f) - (this.f17618l0 / 2.0f) : ((i6 & 8388613) == 8388613 || (i6 & 5) == 5) ? this.f17577I ? this.f17609h.left : this.f17609h.right - this.f17618l0 : this.f17577I ? this.f17609h.right - this.f17618l0 : this.f17609h.left;
    }

    private float s(RectF rectF, int i5, int i6) {
        return (i6 == 17 || (i6 & 7) == 1) ? (i5 / 2.0f) + (this.f17618l0 / 2.0f) : ((i6 & 8388613) == 8388613 || (i6 & 5) == 5) ? this.f17577I ? rectF.left + this.f17618l0 : this.f17609h.right : this.f17577I ? this.f17609h.right : rectF.left + this.f17618l0;
    }

    private int u(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f17588T;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    private int v() {
        return u(this.f17621n);
    }

    private Layout.Alignment y() {
        int b5 = AbstractC0387s.b(this.f17613j, this.f17577I ? 1 : 0) & 7;
        return b5 != 1 ? b5 != 5 ? this.f17577I ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : this.f17577I ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_CENTER;
    }

    private void z(TextPaint textPaint) {
        textPaint.setTextSize(this.f17619m);
        textPaint.setTypeface(this.f17636w);
        textPaint.setLetterSpacing(this.f17610h0);
    }

    public final boolean E() {
        ColorStateList colorStateList = this.f17623o;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f17621n;
        return colorStateList2 != null && colorStateList2.isStateful();
    }

    public void H(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f17638y;
            if (typeface != null) {
                this.f17637x = J4.j.b(configuration, typeface);
            }
            Typeface typeface2 = this.f17570B;
            if (typeface2 != null) {
                this.f17569A = J4.j.b(configuration, typeface2);
            }
            Typeface typeface3 = this.f17637x;
            if (typeface3 == null) {
                typeface3 = this.f17638y;
            }
            this.f17636w = typeface3;
            Typeface typeface4 = this.f17569A;
            if (typeface4 == null) {
                typeface4 = this.f17570B;
            }
            this.f17639z = typeface4;
            K(true);
        }
    }

    public void J() {
        K(false);
    }

    public void K(boolean z5) {
        if ((this.f17595a.getHeight() <= 0 || this.f17595a.getWidth() <= 0) && !z5) {
            return;
        }
        b(z5);
        c();
    }

    public void M(ColorStateList colorStateList) {
        if (this.f17623o == colorStateList && this.f17621n == colorStateList) {
            return;
        }
        this.f17623o = colorStateList;
        this.f17621n = colorStateList;
        J();
    }

    public void N(int i5, int i6, int i7, int i8) {
        if (L(this.f17609h, i5, i6, i7, i8)) {
            return;
        }
        this.f17609h.set(i5, i6, i7, i8);
        this.f17589U = true;
    }

    public void O(Rect rect) {
        N(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void P(int i5) {
        J4.d dVar = new J4.d(this.f17595a.getContext(), i5);
        if (dVar.i() != null) {
            this.f17623o = dVar.i();
        }
        if (dVar.j() != 0.0f) {
            this.f17619m = dVar.j();
        }
        ColorStateList colorStateList = dVar.f1111c;
        if (colorStateList != null) {
            this.f17600c0 = colorStateList;
        }
        this.f17596a0 = dVar.f1116h;
        this.f17598b0 = dVar.f1117i;
        this.f17594Z = dVar.f1118j;
        this.f17610h0 = dVar.f1120l;
        J4.a aVar = this.f17573E;
        if (aVar != null) {
            aVar.c();
        }
        this.f17573E = new J4.a(new C0190a(), dVar.e());
        dVar.g(this.f17595a.getContext(), this.f17573E);
        J();
    }

    public void R(ColorStateList colorStateList) {
        if (this.f17623o != colorStateList) {
            this.f17623o = colorStateList;
            J();
        }
    }

    public void S(int i5) {
        if (this.f17615k != i5) {
            this.f17615k = i5;
            J();
        }
    }

    public void T(Typeface typeface) {
        if (U(typeface)) {
            J();
        }
    }

    public void V(int i5, int i6, int i7, int i8) {
        if (L(this.f17607g, i5, i6, i7, i8)) {
            return;
        }
        this.f17607g.set(i5, i6, i7, i8);
        this.f17589U = true;
    }

    public void W(Rect rect) {
        V(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void X(float f5) {
        if (this.f17612i0 != f5) {
            this.f17612i0 = f5;
            J();
        }
    }

    public void Z(int i5) {
        if (this.f17613j != i5) {
            this.f17613j = i5;
            J();
        }
    }

    public void a0(float f5) {
        if (this.f17617l != f5) {
            this.f17617l = f5;
            J();
        }
    }

    public void c0(float f5) {
        float a5 = P.a.a(f5, 0.0f, 1.0f);
        if (a5 != this.f17597b) {
            this.f17597b = a5;
            c();
        }
    }

    public void e0(TimeInterpolator timeInterpolator) {
        this.f17592X = timeInterpolator;
        J();
    }

    public final boolean f0(int[] iArr) {
        this.f17588T = iArr;
        if (!E()) {
            return false;
        }
        J();
        return true;
    }

    public void g0(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.f17575G, charSequence)) {
            this.f17575G = charSequence;
            this.f17576H = null;
            j();
            J();
        }
    }

    public void h0(TimeInterpolator timeInterpolator) {
        this.f17593Y = timeInterpolator;
        J();
    }

    public void i0(Typeface typeface) {
        boolean U5 = U(typeface);
        boolean b02 = b0(typeface);
        if (U5 || b02) {
            J();
        }
    }

    public void l(Canvas canvas) {
        int save = canvas.save();
        if (this.f17576H == null || this.f17611i.width() <= 0.0f || this.f17611i.height() <= 0.0f) {
            return;
        }
        this.f17590V.setTextSize(this.f17583O);
        float f5 = this.f17634u;
        float f6 = this.f17635v;
        boolean z5 = this.f17579K && this.f17580L != null;
        float f7 = this.f17582N;
        if (f7 != 1.0f && !this.f17599c) {
            canvas.scale(f7, f7, f5, f6);
        }
        if (z5) {
            canvas.drawBitmap(this.f17580L, f5, f6, this.f17581M);
            canvas.restoreToCount(save);
            return;
        }
        if (!j0() || (this.f17599c && this.f17597b <= this.f17603e)) {
            canvas.translate(f5, f6);
            this.f17616k0.draw(canvas);
        } else {
            m(canvas, this.f17634u - this.f17616k0.getLineStart(0), f6);
        }
        canvas.restoreToCount(save);
    }

    public void o(RectF rectF, int i5, int i6) {
        this.f17577I = f(this.f17575G);
        rectF.left = Math.max(r(i5, i6), this.f17609h.left);
        rectF.top = this.f17609h.top;
        rectF.right = Math.min(s(rectF, i5, i6), this.f17609h.right);
        rectF.bottom = this.f17609h.top + q();
    }

    public ColorStateList p() {
        return this.f17623o;
    }

    public float q() {
        z(this.f17591W);
        return -this.f17591W.ascent();
    }

    public int t() {
        return u(this.f17623o);
    }

    public float w() {
        A(this.f17591W);
        return -this.f17591W.ascent();
    }

    public float x() {
        return this.f17597b;
    }
}
