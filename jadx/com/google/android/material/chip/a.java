package com.google.android.material.chip;

import J4.c;
import J4.d;
import K4.b;
import M4.g;
import N.e;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.appff.haptic.base.Utils;
import com.google.android.material.drawable.f;
import com.google.android.material.internal.q;
import com.google.android.material.internal.s;
import com.google.android.material.internal.v;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import o.AbstractC2242a;
import w4.j;
import x4.C2502c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class a extends g implements e, Drawable.Callback, q.b {

    /* renamed from: m2, reason: collision with root package name */
    private static final int[] f17273m2 = {R.attr.state_enabled};

    /* renamed from: n2, reason: collision with root package name */
    private static final ShapeDrawable f17274n2 = new ShapeDrawable(new OvalShape());

    /* renamed from: A1, reason: collision with root package name */
    private C2502c f17275A1;

    /* renamed from: B1, reason: collision with root package name */
    private float f17276B1;

    /* renamed from: C1, reason: collision with root package name */
    private float f17277C1;

    /* renamed from: D1, reason: collision with root package name */
    private float f17278D1;

    /* renamed from: E1, reason: collision with root package name */
    private float f17279E1;

    /* renamed from: F1, reason: collision with root package name */
    private float f17280F1;

    /* renamed from: G1, reason: collision with root package name */
    private float f17281G1;

    /* renamed from: H1, reason: collision with root package name */
    private float f17282H1;

    /* renamed from: I1, reason: collision with root package name */
    private float f17283I1;

    /* renamed from: J1, reason: collision with root package name */
    private final Context f17284J1;

    /* renamed from: K1, reason: collision with root package name */
    private final Paint f17285K1;

    /* renamed from: L1, reason: collision with root package name */
    private final Paint f17286L1;

    /* renamed from: M1, reason: collision with root package name */
    private final Paint.FontMetrics f17287M1;

    /* renamed from: N1, reason: collision with root package name */
    private final RectF f17288N1;

    /* renamed from: O1, reason: collision with root package name */
    private final PointF f17289O1;

    /* renamed from: P1, reason: collision with root package name */
    private final Path f17290P1;

    /* renamed from: Q1, reason: collision with root package name */
    private final q f17291Q1;

    /* renamed from: R1, reason: collision with root package name */
    private int f17292R1;

    /* renamed from: S1, reason: collision with root package name */
    private int f17293S1;

    /* renamed from: T1, reason: collision with root package name */
    private int f17294T1;

    /* renamed from: U1, reason: collision with root package name */
    private int f17295U1;

    /* renamed from: V1, reason: collision with root package name */
    private int f17296V1;

    /* renamed from: W1, reason: collision with root package name */
    private int f17297W1;

    /* renamed from: X1, reason: collision with root package name */
    private boolean f17298X1;

    /* renamed from: Y1, reason: collision with root package name */
    private int f17299Y1;

    /* renamed from: Z1, reason: collision with root package name */
    private int f17300Z1;

    /* renamed from: a2, reason: collision with root package name */
    private ColorFilter f17301a2;

    /* renamed from: b2, reason: collision with root package name */
    private PorterDuffColorFilter f17302b2;

    /* renamed from: c1, reason: collision with root package name */
    private ColorStateList f17303c1;

    /* renamed from: c2, reason: collision with root package name */
    private ColorStateList f17304c2;

    /* renamed from: d1, reason: collision with root package name */
    private ColorStateList f17305d1;

    /* renamed from: d2, reason: collision with root package name */
    private PorterDuff.Mode f17306d2;

    /* renamed from: e1, reason: collision with root package name */
    private float f17307e1;

    /* renamed from: e2, reason: collision with root package name */
    private int[] f17308e2;

    /* renamed from: f1, reason: collision with root package name */
    private float f17309f1;

    /* renamed from: f2, reason: collision with root package name */
    private boolean f17310f2;

    /* renamed from: g1, reason: collision with root package name */
    private ColorStateList f17311g1;

    /* renamed from: g2, reason: collision with root package name */
    private ColorStateList f17312g2;

    /* renamed from: h1, reason: collision with root package name */
    private float f17313h1;

    /* renamed from: h2, reason: collision with root package name */
    private WeakReference f17314h2;

    /* renamed from: i1, reason: collision with root package name */
    private ColorStateList f17315i1;

    /* renamed from: i2, reason: collision with root package name */
    private TextUtils.TruncateAt f17316i2;

    /* renamed from: j1, reason: collision with root package name */
    private CharSequence f17317j1;

    /* renamed from: j2, reason: collision with root package name */
    private boolean f17318j2;

    /* renamed from: k1, reason: collision with root package name */
    private boolean f17319k1;

    /* renamed from: k2, reason: collision with root package name */
    private int f17320k2;

    /* renamed from: l1, reason: collision with root package name */
    private Drawable f17321l1;

    /* renamed from: l2, reason: collision with root package name */
    private boolean f17322l2;

    /* renamed from: m1, reason: collision with root package name */
    private ColorStateList f17323m1;

    /* renamed from: n1, reason: collision with root package name */
    private float f17324n1;

    /* renamed from: o1, reason: collision with root package name */
    private boolean f17325o1;

    /* renamed from: p1, reason: collision with root package name */
    private boolean f17326p1;

    /* renamed from: q1, reason: collision with root package name */
    private Drawable f17327q1;

    /* renamed from: r1, reason: collision with root package name */
    private Drawable f17328r1;

    /* renamed from: s1, reason: collision with root package name */
    private ColorStateList f17329s1;

    /* renamed from: t1, reason: collision with root package name */
    private float f17330t1;

    /* renamed from: u1, reason: collision with root package name */
    private CharSequence f17331u1;

    /* renamed from: v1, reason: collision with root package name */
    private boolean f17332v1;

    /* renamed from: w1, reason: collision with root package name */
    private boolean f17333w1;

    /* renamed from: x1, reason: collision with root package name */
    private Drawable f17334x1;

    /* renamed from: y1, reason: collision with root package name */
    private ColorStateList f17335y1;

    /* renamed from: z1, reason: collision with root package name */
    private C2502c f17336z1;

    /* renamed from: com.google.android.material.chip.a$a, reason: collision with other inner class name */
    public interface InterfaceC0188a {
        void a();
    }

    private a(Context context, AttributeSet attributeSet, int i5, int i6) {
        super(context, attributeSet, i5, i6);
        this.f17309f1 = -1.0f;
        this.f17285K1 = new Paint(1);
        this.f17287M1 = new Paint.FontMetrics();
        this.f17288N1 = new RectF();
        this.f17289O1 = new PointF();
        this.f17290P1 = new Path();
        this.f17300Z1 = Utils.MAX_STRENGTH_VALUE;
        this.f17306d2 = PorterDuff.Mode.SRC_IN;
        this.f17314h2 = new WeakReference(null);
        K(context);
        this.f17284J1 = context;
        q qVar = new q(this);
        this.f17291Q1 = qVar;
        this.f17317j1 = "";
        qVar.f().density = context.getResources().getDisplayMetrics().density;
        this.f17286L1 = null;
        int[] iArr = f17273m2;
        setState(iArr);
        g2(iArr);
        this.f17318j2 = true;
        if (b.f1173a) {
            f17274n2.setTint(-1);
        }
    }

    private boolean I2() {
        return this.f17333w1 && this.f17334x1 != null && this.f17298X1;
    }

    private boolean J2() {
        return this.f17319k1 && this.f17321l1 != null;
    }

    private boolean K2() {
        return this.f17326p1 && this.f17327q1 != null;
    }

    private void L2(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    private void M2() {
        this.f17312g2 = this.f17310f2 ? b.e(this.f17315i1) : null;
    }

    private void N2() {
        this.f17328r1 = new RippleDrawable(b.e(a1()), this.f17327q1, f17274n2);
    }

    private float U0() {
        Drawable drawable = this.f17298X1 ? this.f17334x1 : this.f17321l1;
        float f5 = this.f17324n1;
        if (f5 <= 0.0f && drawable != null) {
            f5 = (float) Math.ceil(v.c(this.f17284J1, 24));
            if (drawable.getIntrinsicHeight() <= f5) {
                return drawable.getIntrinsicHeight();
            }
        }
        return f5;
    }

    private float V0() {
        Drawable drawable = this.f17298X1 ? this.f17334x1 : this.f17321l1;
        float f5 = this.f17324n1;
        return (f5 > 0.0f || drawable == null) ? f5 : drawable.getIntrinsicWidth();
    }

    private void W1(ColorStateList colorStateList) {
        if (this.f17303c1 != colorStateList) {
            this.f17303c1 = colorStateList;
            onStateChange(getState());
        }
    }

    private void f0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        N.a.m(drawable, N.a.f(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f17327q1) {
            if (drawable.isStateful()) {
                drawable.setState(R0());
            }
            N.a.o(drawable, this.f17329s1);
            return;
        }
        Drawable drawable2 = this.f17321l1;
        if (drawable == drawable2 && this.f17325o1) {
            N.a.o(drawable2, this.f17323m1);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    private void g0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (J2() || I2()) {
            float f5 = this.f17276B1 + this.f17277C1;
            float V02 = V0();
            if (N.a.f(this) == 0) {
                float f6 = rect.left + f5;
                rectF.left = f6;
                rectF.right = f6 + V02;
            } else {
                float f7 = rect.right - f5;
                rectF.right = f7;
                rectF.left = f7 - V02;
            }
            float U02 = U0();
            float exactCenterY = rect.exactCenterY() - (U02 / 2.0f);
            rectF.top = exactCenterY;
            rectF.bottom = exactCenterY + U02;
        }
    }

    private ColorFilter g1() {
        ColorFilter colorFilter = this.f17301a2;
        return colorFilter != null ? colorFilter : this.f17302b2;
    }

    private void i0(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (K2()) {
            float f5 = this.f17283I1 + this.f17282H1 + this.f17330t1 + this.f17281G1 + this.f17280F1;
            if (N.a.f(this) == 0) {
                rectF.right = rect.right - f5;
            } else {
                rectF.left = rect.left + f5;
            }
        }
    }

    private static boolean i1(int[] iArr, int i5) {
        if (iArr == null) {
            return false;
        }
        for (int i6 : iArr) {
            if (i6 == i5) {
                return true;
            }
        }
        return false;
    }

    private void j0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (K2()) {
            float f5 = this.f17283I1 + this.f17282H1;
            if (N.a.f(this) == 0) {
                float f6 = rect.right - f5;
                rectF.right = f6;
                rectF.left = f6 - this.f17330t1;
            } else {
                float f7 = rect.left + f5;
                rectF.left = f7;
                rectF.right = f7 + this.f17330t1;
            }
            float exactCenterY = rect.exactCenterY();
            float f8 = this.f17330t1;
            float f9 = exactCenterY - (f8 / 2.0f);
            rectF.top = f9;
            rectF.bottom = f9 + f8;
        }
    }

    private void k0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (K2()) {
            float f5 = this.f17283I1 + this.f17282H1 + this.f17330t1 + this.f17281G1 + this.f17280F1;
            if (N.a.f(this) == 0) {
                float f6 = rect.right;
                rectF.right = f6;
                rectF.left = f6 - f5;
            } else {
                int i5 = rect.left;
                rectF.left = i5;
                rectF.right = i5 + f5;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private void m0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.f17317j1 != null) {
            float h02 = this.f17276B1 + h0() + this.f17279E1;
            float l02 = this.f17283I1 + l0() + this.f17280F1;
            if (N.a.f(this) == 0) {
                rectF.left = rect.left + h02;
                rectF.right = rect.right - l02;
            } else {
                rectF.left = rect.left + l02;
                rectF.right = rect.right - h02;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private static boolean m1(d dVar) {
        return (dVar == null || dVar.i() == null || !dVar.i().isStateful()) ? false : true;
    }

    private float n0() {
        this.f17291Q1.f().getFontMetrics(this.f17287M1);
        Paint.FontMetrics fontMetrics = this.f17287M1;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    private static boolean n1(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    private static boolean o1(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    private boolean p0() {
        return this.f17333w1 && this.f17334x1 != null && this.f17332v1;
    }

    private void p1(AttributeSet attributeSet, int i5, int i6) {
        TypedArray i7 = s.i(this.f17284J1, attributeSet, j.f23761n0, i5, i6, new int[0]);
        this.f17322l2 = i7.hasValue(j.f23678Z0);
        W1(c.a(this.f17284J1, i7, j.f23600M0));
        A1(c.a(this.f17284J1, i7, j.f23833z0));
        O1(i7.getDimension(j.f23570H0, 0.0f));
        if (i7.hasValue(j.f23528A0)) {
            C1(i7.getDimension(j.f23528A0, 0.0f));
        }
        S1(c.a(this.f17284J1, i7, j.f23588K0));
        U1(i7.getDimension(j.f23594L0, 0.0f));
        t2(c.a(this.f17284J1, i7, j.f23672Y0));
        y2(i7.getText(j.f23797t0));
        d f5 = c.f(this.f17284J1, i7, j.f23767o0);
        f5.l(i7.getDimension(j.f23773p0, f5.j()));
        if (Build.VERSION.SDK_INT < 23) {
            f5.k(c.a(this.f17284J1, i7, j.f23779q0));
        }
        z2(f5);
        int i8 = i7.getInt(j.f23785r0, 0);
        if (i8 == 1) {
            l2(TextUtils.TruncateAt.START);
        } else if (i8 == 2) {
            l2(TextUtils.TruncateAt.MIDDLE);
        } else if (i8 == 3) {
            l2(TextUtils.TruncateAt.END);
        }
        N1(i7.getBoolean(j.f23564G0, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            N1(i7.getBoolean(j.f23546D0, false));
        }
        G1(c.d(this.f17284J1, i7, j.f23540C0));
        if (i7.hasValue(j.f23558F0)) {
            K1(c.a(this.f17284J1, i7, j.f23558F0));
        }
        I1(i7.getDimension(j.f23552E0, -1.0f));
        j2(i7.getBoolean(j.f23642T0, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            j2(i7.getBoolean(j.f23612O0, false));
        }
        X1(c.d(this.f17284J1, i7, j.f23606N0));
        h2(c.a(this.f17284J1, i7, j.f23636S0));
        c2(i7.getDimension(j.f23624Q0, 0.0f));
        s1(i7.getBoolean(j.f23803u0, false));
        z1(i7.getBoolean(j.f23827y0, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            z1(i7.getBoolean(j.f23815w0, false));
        }
        u1(c.d(this.f17284J1, i7, j.f23809v0));
        if (i7.hasValue(j.f23821x0)) {
            w1(c.a(this.f17284J1, i7, j.f23821x0));
        }
        w2(C2502c.b(this.f17284J1, i7, j.f23684a1));
        m2(C2502c.b(this.f17284J1, i7, j.f23654V0));
        Q1(i7.getDimension(j.f23582J0, 0.0f));
        q2(i7.getDimension(j.f23666X0, 0.0f));
        o2(i7.getDimension(j.f23660W0, 0.0f));
        E2(i7.getDimension(j.f23696c1, 0.0f));
        B2(i7.getDimension(j.f23690b1, 0.0f));
        e2(i7.getDimension(j.f23630R0, 0.0f));
        Z1(i7.getDimension(j.f23618P0, 0.0f));
        E1(i7.getDimension(j.f23534B0, 0.0f));
        s2(i7.getDimensionPixelSize(j.f23791s0, Integer.MAX_VALUE));
        i7.recycle();
    }

    public static a q0(Context context, AttributeSet attributeSet, int i5, int i6) {
        a aVar = new a(context, attributeSet, i5, i6);
        aVar.p1(attributeSet, i5, i6);
        return aVar;
    }

    private void r0(Canvas canvas, Rect rect) {
        if (I2()) {
            g0(rect, this.f17288N1);
            RectF rectF = this.f17288N1;
            float f5 = rectF.left;
            float f6 = rectF.top;
            canvas.translate(f5, f6);
            this.f17334x1.setBounds(0, 0, (int) this.f17288N1.width(), (int) this.f17288N1.height());
            this.f17334x1.draw(canvas);
            canvas.translate(-f5, -f6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean r1(int[] r7, int[] r8) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.a.r1(int[], int[]):boolean");
    }

    private void s0(Canvas canvas, Rect rect) {
        if (this.f17322l2) {
            return;
        }
        this.f17285K1.setColor(this.f17293S1);
        this.f17285K1.setStyle(Paint.Style.FILL);
        this.f17285K1.setColorFilter(g1());
        this.f17288N1.set(rect);
        canvas.drawRoundRect(this.f17288N1, D0(), D0(), this.f17285K1);
    }

    private void t0(Canvas canvas, Rect rect) {
        if (J2()) {
            g0(rect, this.f17288N1);
            RectF rectF = this.f17288N1;
            float f5 = rectF.left;
            float f6 = rectF.top;
            canvas.translate(f5, f6);
            this.f17321l1.setBounds(0, 0, (int) this.f17288N1.width(), (int) this.f17288N1.height());
            this.f17321l1.draw(canvas);
            canvas.translate(-f5, -f6);
        }
    }

    private void u0(Canvas canvas, Rect rect) {
        if (this.f17313h1 <= 0.0f || this.f17322l2) {
            return;
        }
        this.f17285K1.setColor(this.f17295U1);
        this.f17285K1.setStyle(Paint.Style.STROKE);
        if (!this.f17322l2) {
            this.f17285K1.setColorFilter(g1());
        }
        RectF rectF = this.f17288N1;
        float f5 = rect.left;
        float f6 = this.f17313h1;
        rectF.set(f5 + (f6 / 2.0f), rect.top + (f6 / 2.0f), rect.right - (f6 / 2.0f), rect.bottom - (f6 / 2.0f));
        float f7 = this.f17309f1 - (this.f17313h1 / 2.0f);
        canvas.drawRoundRect(this.f17288N1, f7, f7, this.f17285K1);
    }

    private void v0(Canvas canvas, Rect rect) {
        if (this.f17322l2) {
            return;
        }
        this.f17285K1.setColor(this.f17292R1);
        this.f17285K1.setStyle(Paint.Style.FILL);
        this.f17288N1.set(rect);
        canvas.drawRoundRect(this.f17288N1, D0(), D0(), this.f17285K1);
    }

    private void w0(Canvas canvas, Rect rect) {
        if (K2()) {
            j0(rect, this.f17288N1);
            RectF rectF = this.f17288N1;
            float f5 = rectF.left;
            float f6 = rectF.top;
            canvas.translate(f5, f6);
            this.f17327q1.setBounds(0, 0, (int) this.f17288N1.width(), (int) this.f17288N1.height());
            if (b.f1173a) {
                this.f17328r1.setBounds(this.f17327q1.getBounds());
                this.f17328r1.jumpToCurrentState();
                this.f17328r1.draw(canvas);
            } else {
                this.f17327q1.draw(canvas);
            }
            canvas.translate(-f5, -f6);
        }
    }

    private void x0(Canvas canvas, Rect rect) {
        this.f17285K1.setColor(this.f17296V1);
        this.f17285K1.setStyle(Paint.Style.FILL);
        this.f17288N1.set(rect);
        if (!this.f17322l2) {
            canvas.drawRoundRect(this.f17288N1, D0(), D0(), this.f17285K1);
        } else {
            h(new RectF(rect), this.f17290P1);
            super.q(canvas, this.f17285K1, this.f17290P1, s());
        }
    }

    private void y0(Canvas canvas, Rect rect) {
        Canvas canvas2;
        Paint paint = this.f17286L1;
        if (paint != null) {
            paint.setColor(M.a.k(-16777216, 127));
            canvas.drawRect(rect, this.f17286L1);
            if (J2() || I2()) {
                g0(rect, this.f17288N1);
                canvas.drawRect(this.f17288N1, this.f17286L1);
            }
            if (this.f17317j1 != null) {
                canvas2 = canvas;
                canvas2.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.f17286L1);
            } else {
                canvas2 = canvas;
            }
            if (K2()) {
                j0(rect, this.f17288N1);
                canvas2.drawRect(this.f17288N1, this.f17286L1);
            }
            this.f17286L1.setColor(M.a.k(-65536, 127));
            i0(rect, this.f17288N1);
            canvas2.drawRect(this.f17288N1, this.f17286L1);
            this.f17286L1.setColor(M.a.k(-16711936, 127));
            k0(rect, this.f17288N1);
            canvas2.drawRect(this.f17288N1, this.f17286L1);
        }
    }

    private void z0(Canvas canvas, Rect rect) {
        if (this.f17317j1 != null) {
            Paint.Align o02 = o0(rect, this.f17289O1);
            m0(rect, this.f17288N1);
            if (this.f17291Q1.e() != null) {
                this.f17291Q1.f().drawableState = getState();
                this.f17291Q1.l(this.f17284J1);
            }
            this.f17291Q1.f().setTextAlign(o02);
            int i5 = 0;
            boolean z5 = Math.round(this.f17291Q1.g(c1().toString())) > Math.round(this.f17288N1.width());
            if (z5) {
                i5 = canvas.save();
                canvas.clipRect(this.f17288N1);
            }
            CharSequence charSequence = this.f17317j1;
            if (z5 && this.f17316i2 != null) {
                charSequence = TextUtils.ellipsize(charSequence, this.f17291Q1.f(), this.f17288N1.width(), this.f17316i2);
            }
            CharSequence charSequence2 = charSequence;
            int length = charSequence2.length();
            PointF pointF = this.f17289O1;
            canvas.drawText(charSequence2, 0, length, pointF.x, pointF.y, this.f17291Q1.f());
            if (z5) {
                canvas.restoreToCount(i5);
            }
        }
    }

    public Drawable A0() {
        return this.f17334x1;
    }

    public void A1(ColorStateList colorStateList) {
        if (this.f17305d1 != colorStateList) {
            this.f17305d1 = colorStateList;
            onStateChange(getState());
        }
    }

    public void A2(int i5) {
        z2(new d(this.f17284J1, i5));
    }

    public ColorStateList B0() {
        return this.f17335y1;
    }

    public void B1(int i5) {
        A1(AbstractC2242a.a(this.f17284J1, i5));
    }

    public void B2(float f5) {
        if (this.f17280F1 != f5) {
            this.f17280F1 = f5;
            invalidateSelf();
            q1();
        }
    }

    public ColorStateList C0() {
        return this.f17305d1;
    }

    public void C1(float f5) {
        if (this.f17309f1 != f5) {
            this.f17309f1 = f5;
            setShapeAppearanceModel(B().w(f5));
        }
    }

    public void C2(int i5) {
        B2(this.f17284J1.getResources().getDimension(i5));
    }

    public float D0() {
        return this.f17322l2 ? D() : this.f17309f1;
    }

    public void D1(int i5) {
        C1(this.f17284J1.getResources().getDimension(i5));
    }

    public void D2(float f5) {
        d d12 = d1();
        if (d12 != null) {
            d12.l(f5);
            this.f17291Q1.f().setTextSize(f5);
            a();
        }
    }

    public float E0() {
        return this.f17283I1;
    }

    public void E1(float f5) {
        if (this.f17283I1 != f5) {
            this.f17283I1 = f5;
            invalidateSelf();
            q1();
        }
    }

    public void E2(float f5) {
        if (this.f17279E1 != f5) {
            this.f17279E1 = f5;
            invalidateSelf();
            q1();
        }
    }

    public Drawable F0() {
        Drawable drawable = this.f17321l1;
        if (drawable != null) {
            return N.a.q(drawable);
        }
        return null;
    }

    public void F1(int i5) {
        E1(this.f17284J1.getResources().getDimension(i5));
    }

    public void F2(int i5) {
        E2(this.f17284J1.getResources().getDimension(i5));
    }

    public float G0() {
        return this.f17324n1;
    }

    public void G1(Drawable drawable) {
        Drawable F02 = F0();
        if (F02 != drawable) {
            float h02 = h0();
            this.f17321l1 = drawable != null ? N.a.r(drawable).mutate() : null;
            float h03 = h0();
            L2(F02);
            if (J2()) {
                f0(this.f17321l1);
            }
            invalidateSelf();
            if (h02 != h03) {
                q1();
            }
        }
    }

    public void G2(boolean z5) {
        if (this.f17310f2 != z5) {
            this.f17310f2 = z5;
            M2();
            onStateChange(getState());
        }
    }

    public ColorStateList H0() {
        return this.f17323m1;
    }

    public void H1(int i5) {
        G1(AbstractC2242a.b(this.f17284J1, i5));
    }

    boolean H2() {
        return this.f17318j2;
    }

    public float I0() {
        return this.f17307e1;
    }

    public void I1(float f5) {
        if (this.f17324n1 != f5) {
            float h02 = h0();
            this.f17324n1 = f5;
            float h03 = h0();
            invalidateSelf();
            if (h02 != h03) {
                q1();
            }
        }
    }

    public float J0() {
        return this.f17276B1;
    }

    public void J1(int i5) {
        I1(this.f17284J1.getResources().getDimension(i5));
    }

    public ColorStateList K0() {
        return this.f17311g1;
    }

    public void K1(ColorStateList colorStateList) {
        this.f17325o1 = true;
        if (this.f17323m1 != colorStateList) {
            this.f17323m1 = colorStateList;
            if (J2()) {
                N.a.o(this.f17321l1, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public float L0() {
        return this.f17313h1;
    }

    public void L1(int i5) {
        K1(AbstractC2242a.a(this.f17284J1, i5));
    }

    public Drawable M0() {
        Drawable drawable = this.f17327q1;
        if (drawable != null) {
            return N.a.q(drawable);
        }
        return null;
    }

    public void M1(int i5) {
        N1(this.f17284J1.getResources().getBoolean(i5));
    }

    public CharSequence N0() {
        return this.f17331u1;
    }

    public void N1(boolean z5) {
        if (this.f17319k1 != z5) {
            boolean J22 = J2();
            this.f17319k1 = z5;
            boolean J23 = J2();
            if (J22 != J23) {
                if (J23) {
                    f0(this.f17321l1);
                } else {
                    L2(this.f17321l1);
                }
                invalidateSelf();
                q1();
            }
        }
    }

    public float O0() {
        return this.f17282H1;
    }

    public void O1(float f5) {
        if (this.f17307e1 != f5) {
            this.f17307e1 = f5;
            invalidateSelf();
            q1();
        }
    }

    public float P0() {
        return this.f17330t1;
    }

    public void P1(int i5) {
        O1(this.f17284J1.getResources().getDimension(i5));
    }

    public float Q0() {
        return this.f17281G1;
    }

    public void Q1(float f5) {
        if (this.f17276B1 != f5) {
            this.f17276B1 = f5;
            invalidateSelf();
            q1();
        }
    }

    public int[] R0() {
        return this.f17308e2;
    }

    public void R1(int i5) {
        Q1(this.f17284J1.getResources().getDimension(i5));
    }

    public ColorStateList S0() {
        return this.f17329s1;
    }

    public void S1(ColorStateList colorStateList) {
        if (this.f17311g1 != colorStateList) {
            this.f17311g1 = colorStateList;
            if (this.f17322l2) {
                a0(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void T0(RectF rectF) {
        k0(getBounds(), rectF);
    }

    public void T1(int i5) {
        S1(AbstractC2242a.a(this.f17284J1, i5));
    }

    public void U1(float f5) {
        if (this.f17313h1 != f5) {
            this.f17313h1 = f5;
            this.f17285K1.setStrokeWidth(f5);
            if (this.f17322l2) {
                super.b0(f5);
            }
            invalidateSelf();
        }
    }

    public void V1(int i5) {
        U1(this.f17284J1.getResources().getDimension(i5));
    }

    public TextUtils.TruncateAt W0() {
        return this.f17316i2;
    }

    public C2502c X0() {
        return this.f17275A1;
    }

    public void X1(Drawable drawable) {
        Drawable M02 = M0();
        if (M02 != drawable) {
            float l02 = l0();
            this.f17327q1 = drawable != null ? N.a.r(drawable).mutate() : null;
            if (b.f1173a) {
                N2();
            }
            float l03 = l0();
            L2(M02);
            if (K2()) {
                f0(this.f17327q1);
            }
            invalidateSelf();
            if (l02 != l03) {
                q1();
            }
        }
    }

    public float Y0() {
        return this.f17278D1;
    }

    public void Y1(CharSequence charSequence) {
        if (this.f17331u1 != charSequence) {
            this.f17331u1 = U.a.c().h(charSequence);
            invalidateSelf();
        }
    }

    public float Z0() {
        return this.f17277C1;
    }

    public void Z1(float f5) {
        if (this.f17282H1 != f5) {
            this.f17282H1 = f5;
            invalidateSelf();
            if (K2()) {
                q1();
            }
        }
    }

    @Override // com.google.android.material.internal.q.b
    public void a() {
        q1();
        invalidateSelf();
    }

    public ColorStateList a1() {
        return this.f17315i1;
    }

    public void a2(int i5) {
        Z1(this.f17284J1.getResources().getDimension(i5));
    }

    public C2502c b1() {
        return this.f17336z1;
    }

    public void b2(int i5) {
        X1(AbstractC2242a.b(this.f17284J1, i5));
    }

    public CharSequence c1() {
        return this.f17317j1;
    }

    public void c2(float f5) {
        if (this.f17330t1 != f5) {
            this.f17330t1 = f5;
            invalidateSelf();
            if (K2()) {
                q1();
            }
        }
    }

    public d d1() {
        return this.f17291Q1.e();
    }

    public void d2(int i5) {
        c2(this.f17284J1.getResources().getDimension(i5));
    }

    @Override // M4.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Canvas canvas2;
        int i5;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i6 = this.f17300Z1;
        if (i6 < 255) {
            canvas2 = canvas;
            i5 = z4.a.a(canvas2, bounds.left, bounds.top, bounds.right, bounds.bottom, i6);
        } else {
            canvas2 = canvas;
            i5 = 0;
        }
        v0(canvas2, bounds);
        s0(canvas2, bounds);
        if (this.f17322l2) {
            super.draw(canvas2);
        }
        u0(canvas2, bounds);
        x0(canvas2, bounds);
        t0(canvas2, bounds);
        r0(canvas2, bounds);
        if (this.f17318j2) {
            z0(canvas2, bounds);
        }
        w0(canvas2, bounds);
        y0(canvas2, bounds);
        if (this.f17300Z1 < 255) {
            canvas2.restoreToCount(i5);
        }
    }

    public float e1() {
        return this.f17280F1;
    }

    public void e2(float f5) {
        if (this.f17281G1 != f5) {
            this.f17281G1 = f5;
            invalidateSelf();
            if (K2()) {
                q1();
            }
        }
    }

    public float f1() {
        return this.f17279E1;
    }

    public void f2(int i5) {
        e2(this.f17284J1.getResources().getDimension(i5));
    }

    public boolean g2(int[] iArr) {
        if (Arrays.equals(this.f17308e2, iArr)) {
            return false;
        }
        this.f17308e2 = iArr;
        if (K2()) {
            return r1(getState(), iArr);
        }
        return false;
    }

    @Override // M4.g, android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f17300Z1;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f17301a2;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.f17307e1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.f17276B1 + h0() + this.f17279E1 + this.f17291Q1.g(c1().toString()) + this.f17280F1 + l0() + this.f17283I1), this.f17320k2);
    }

    @Override // M4.g, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // M4.g, android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Outline outline2;
        if (this.f17322l2) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.f17309f1);
        } else {
            outline.setRoundRect(bounds, this.f17309f1);
            outline2 = outline;
        }
        outline2.setAlpha(getAlpha() / 255.0f);
    }

    float h0() {
        if (J2() || I2()) {
            return this.f17277C1 + V0() + this.f17278D1;
        }
        return 0.0f;
    }

    public boolean h1() {
        return this.f17310f2;
    }

    public void h2(ColorStateList colorStateList) {
        if (this.f17329s1 != colorStateList) {
            this.f17329s1 = colorStateList;
            if (K2()) {
                N.a.o(this.f17327q1, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void i2(int i5) {
        h2(AbstractC2242a.a(this.f17284J1, i5));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // M4.g, android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (n1(this.f17303c1) || n1(this.f17305d1) || n1(this.f17311g1)) {
            return true;
        }
        return (this.f17310f2 && n1(this.f17312g2)) || m1(this.f17291Q1.e()) || p0() || o1(this.f17321l1) || o1(this.f17334x1) || n1(this.f17304c2);
    }

    public boolean j1() {
        return this.f17332v1;
    }

    public void j2(boolean z5) {
        if (this.f17326p1 != z5) {
            boolean K22 = K2();
            this.f17326p1 = z5;
            boolean K23 = K2();
            if (K22 != K23) {
                if (K23) {
                    f0(this.f17327q1);
                } else {
                    L2(this.f17327q1);
                }
                invalidateSelf();
                q1();
            }
        }
    }

    public boolean k1() {
        return o1(this.f17327q1);
    }

    public void k2(InterfaceC0188a interfaceC0188a) {
        this.f17314h2 = new WeakReference(interfaceC0188a);
    }

    float l0() {
        if (K2()) {
            return this.f17281G1 + this.f17330t1 + this.f17282H1;
        }
        return 0.0f;
    }

    public boolean l1() {
        return this.f17326p1;
    }

    public void l2(TextUtils.TruncateAt truncateAt) {
        this.f17316i2 = truncateAt;
    }

    public void m2(C2502c c2502c) {
        this.f17275A1 = c2502c;
    }

    public void n2(int i5) {
        m2(C2502c.c(this.f17284J1, i5));
    }

    Paint.Align o0(Rect rect, PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.f17317j1 != null) {
            float h02 = this.f17276B1 + h0() + this.f17279E1;
            if (N.a.f(this) == 0) {
                pointF.x = rect.left + h02;
            } else {
                pointF.x = rect.right - h02;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - n0();
        }
        return align;
    }

    public void o2(float f5) {
        if (this.f17278D1 != f5) {
            float h02 = h0();
            this.f17278D1 = f5;
            float h03 = h0();
            invalidateSelf();
            if (h02 != h03) {
                q1();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i5) {
        boolean onLayoutDirectionChanged = super.onLayoutDirectionChanged(i5);
        if (J2()) {
            onLayoutDirectionChanged |= N.a.m(this.f17321l1, i5);
        }
        if (I2()) {
            onLayoutDirectionChanged |= N.a.m(this.f17334x1, i5);
        }
        if (K2()) {
            onLayoutDirectionChanged |= N.a.m(this.f17327q1, i5);
        }
        if (!onLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i5) {
        boolean onLevelChange = super.onLevelChange(i5);
        if (J2()) {
            onLevelChange |= this.f17321l1.setLevel(i5);
        }
        if (I2()) {
            onLevelChange |= this.f17334x1.setLevel(i5);
        }
        if (K2()) {
            onLevelChange |= this.f17327q1.setLevel(i5);
        }
        if (onLevelChange) {
            invalidateSelf();
        }
        return onLevelChange;
    }

    @Override // M4.g, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        if (this.f17322l2) {
            super.onStateChange(iArr);
        }
        return r1(iArr, R0());
    }

    public void p2(int i5) {
        o2(this.f17284J1.getResources().getDimension(i5));
    }

    protected void q1() {
        InterfaceC0188a interfaceC0188a = (InterfaceC0188a) this.f17314h2.get();
        if (interfaceC0188a != null) {
            interfaceC0188a.a();
        }
    }

    public void q2(float f5) {
        if (this.f17277C1 != f5) {
            float h02 = h0();
            this.f17277C1 = f5;
            float h03 = h0();
            invalidateSelf();
            if (h02 != h03) {
                q1();
            }
        }
    }

    public void r2(int i5) {
        q2(this.f17284J1.getResources().getDimension(i5));
    }

    public void s1(boolean z5) {
        if (this.f17332v1 != z5) {
            this.f17332v1 = z5;
            float h02 = h0();
            if (!z5 && this.f17298X1) {
                this.f17298X1 = false;
            }
            float h03 = h0();
            invalidateSelf();
            if (h02 != h03) {
                q1();
            }
        }
    }

    public void s2(int i5) {
        this.f17320k2 = i5;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j5) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j5);
        }
    }

    @Override // M4.g, android.graphics.drawable.Drawable
    public void setAlpha(int i5) {
        if (this.f17300Z1 != i5) {
            this.f17300Z1 = i5;
            invalidateSelf();
        }
    }

    @Override // M4.g, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f17301a2 != colorFilter) {
            this.f17301a2 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // M4.g, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.f17304c2 != colorStateList) {
            this.f17304c2 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // M4.g, android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.f17306d2 != mode) {
            this.f17306d2 = mode;
            this.f17302b2 = f.k(this, this.f17304c2, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z5, boolean z6) {
        boolean visible = super.setVisible(z5, z6);
        if (J2()) {
            visible |= this.f17321l1.setVisible(z5, z6);
        }
        if (I2()) {
            visible |= this.f17334x1.setVisible(z5, z6);
        }
        if (K2()) {
            visible |= this.f17327q1.setVisible(z5, z6);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public void t1(int i5) {
        s1(this.f17284J1.getResources().getBoolean(i5));
    }

    public void t2(ColorStateList colorStateList) {
        if (this.f17315i1 != colorStateList) {
            this.f17315i1 = colorStateList;
            M2();
            onStateChange(getState());
        }
    }

    public void u1(Drawable drawable) {
        if (this.f17334x1 != drawable) {
            float h02 = h0();
            this.f17334x1 = drawable;
            float h03 = h0();
            L2(this.f17334x1);
            f0(this.f17334x1);
            invalidateSelf();
            if (h02 != h03) {
                q1();
            }
        }
    }

    public void u2(int i5) {
        t2(AbstractC2242a.a(this.f17284J1, i5));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public void v1(int i5) {
        u1(AbstractC2242a.b(this.f17284J1, i5));
    }

    void v2(boolean z5) {
        this.f17318j2 = z5;
    }

    public void w1(ColorStateList colorStateList) {
        if (this.f17335y1 != colorStateList) {
            this.f17335y1 = colorStateList;
            if (p0()) {
                N.a.o(this.f17334x1, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void w2(C2502c c2502c) {
        this.f17336z1 = c2502c;
    }

    public void x1(int i5) {
        w1(AbstractC2242a.a(this.f17284J1, i5));
    }

    public void x2(int i5) {
        w2(C2502c.c(this.f17284J1, i5));
    }

    public void y1(int i5) {
        z1(this.f17284J1.getResources().getBoolean(i5));
    }

    public void y2(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.f17317j1, charSequence)) {
            return;
        }
        this.f17317j1 = charSequence;
        this.f17291Q1.k(true);
        invalidateSelf();
        q1();
    }

    public void z1(boolean z5) {
        if (this.f17333w1 != z5) {
            boolean I22 = I2();
            this.f17333w1 = z5;
            boolean I23 = I2();
            if (I22 != I23) {
                if (I23) {
                    f0(this.f17334x1);
                } else {
                    L2(this.f17334x1);
                }
                invalidateSelf();
                q1();
            }
        }
    }

    public void z2(d dVar) {
        this.f17291Q1.j(dVar, this.f17284J1);
    }
}
