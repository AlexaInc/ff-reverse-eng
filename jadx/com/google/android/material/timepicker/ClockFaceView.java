package com.google.android.material.timepicker;

import W.C0352a;
import W.X;
import X.I;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.google.android.material.timepicker.ClockHandView;
import java.util.Arrays;
import o.AbstractC2242a;
import w4.AbstractC2443a;
import w4.AbstractC2444b;
import w4.AbstractC2445c;
import w4.g;
import w4.i;
import w4.j;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class ClockFaceView extends e implements ClockHandView.b {

    /* renamed from: g1, reason: collision with root package name */
    private final ClockHandView f18060g1;

    /* renamed from: h1, reason: collision with root package name */
    private final Rect f18061h1;

    /* renamed from: i1, reason: collision with root package name */
    private final RectF f18062i1;

    /* renamed from: j1, reason: collision with root package name */
    private final Rect f18063j1;

    /* renamed from: k1, reason: collision with root package name */
    private final SparseArray f18064k1;

    /* renamed from: l1, reason: collision with root package name */
    private final C0352a f18065l1;

    /* renamed from: m1, reason: collision with root package name */
    private final int[] f18066m1;

    /* renamed from: n1, reason: collision with root package name */
    private final float[] f18067n1;

    /* renamed from: o1, reason: collision with root package name */
    private final int f18068o1;

    /* renamed from: p1, reason: collision with root package name */
    private final int f18069p1;

    /* renamed from: q1, reason: collision with root package name */
    private final int f18070q1;

    /* renamed from: r1, reason: collision with root package name */
    private final int f18071r1;

    /* renamed from: s1, reason: collision with root package name */
    private String[] f18072s1;

    /* renamed from: t1, reason: collision with root package name */
    private float f18073t1;

    /* renamed from: u1, reason: collision with root package name */
    private final ColorStateList f18074u1;

    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!ClockFaceView.this.isShown()) {
                return true;
            }
            ClockFaceView.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ClockFaceView.this.x(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.f18060g1.i()) - ClockFaceView.this.f18068o1);
            return true;
        }
    }

    class b extends C0352a {
        b() {
        }

        @Override // W.C0352a
        public void g(View view, I i5) {
            super.g(view, i5);
            int intValue = ((Integer) view.getTag(w4.e.f23435p)).intValue();
            if (intValue > 0) {
                i5.H0((View) ClockFaceView.this.f18064k1.get(intValue - 1));
            }
            i5.n0(I.f.a(0, 1, intValue, 1, false, view.isSelected()));
            i5.l0(true);
            i5.b(I.a.f3353i);
        }

        @Override // W.C0352a
        public boolean j(View view, int i5, Bundle bundle) {
            if (i5 != 16) {
                return super.j(view, i5, bundle);
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            view.getHitRect(ClockFaceView.this.f18061h1);
            float centerX = ClockFaceView.this.f18061h1.centerX();
            float centerY = ClockFaceView.this.f18061h1.centerY();
            ClockFaceView.this.f18060g1.onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, centerX, centerY, 0));
            ClockFaceView.this.f18060g1.onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 1, centerX, centerY, 0));
            return true;
        }
    }

    public ClockFaceView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC2443a.f23327x);
    }

    private void F() {
        RectF e5 = this.f18060g1.e();
        TextView H5 = H(e5);
        for (int i5 = 0; i5 < this.f18064k1.size(); i5++) {
            TextView textView = (TextView) this.f18064k1.get(i5);
            if (textView != null) {
                textView.setSelected(textView == H5);
                textView.getPaint().setShader(G(e5, textView));
                textView.invalidate();
            }
        }
    }

    private RadialGradient G(RectF rectF, TextView textView) {
        textView.getHitRect(this.f18061h1);
        this.f18062i1.set(this.f18061h1);
        textView.getLineBounds(0, this.f18063j1);
        RectF rectF2 = this.f18062i1;
        Rect rect = this.f18063j1;
        rectF2.inset(rect.left, rect.top);
        if (RectF.intersects(rectF, this.f18062i1)) {
            return new RadialGradient(rectF.centerX() - this.f18062i1.left, rectF.centerY() - this.f18062i1.top, rectF.width() * 0.5f, this.f18066m1, this.f18067n1, Shader.TileMode.CLAMP);
        }
        return null;
    }

    private TextView H(RectF rectF) {
        float f5 = Float.MAX_VALUE;
        TextView textView = null;
        for (int i5 = 0; i5 < this.f18064k1.size(); i5++) {
            TextView textView2 = (TextView) this.f18064k1.get(i5);
            if (textView2 != null) {
                textView2.getHitRect(this.f18061h1);
                this.f18062i1.set(this.f18061h1);
                this.f18062i1.union(rectF);
                float width = this.f18062i1.width() * this.f18062i1.height();
                if (width < f5) {
                    textView = textView2;
                    f5 = width;
                }
            }
        }
        return textView;
    }

    private static float I(float f5, float f6, float f7) {
        return Math.max(Math.max(f5, f6), f7);
    }

    private void K(int i5) {
        LayoutInflater from = LayoutInflater.from(getContext());
        int size = this.f18064k1.size();
        boolean z5 = false;
        for (int i6 = 0; i6 < Math.max(this.f18072s1.length, size); i6++) {
            TextView textView = (TextView) this.f18064k1.get(i6);
            if (i6 >= this.f18072s1.length) {
                removeView(textView);
                this.f18064k1.remove(i6);
            } else {
                if (textView == null) {
                    textView = (TextView) from.inflate(g.f23451d, (ViewGroup) this, false);
                    this.f18064k1.put(i6, textView);
                    addView(textView);
                }
                textView.setText(this.f18072s1[i6]);
                textView.setTag(w4.e.f23435p, Integer.valueOf(i6));
                int i7 = (i6 / 12) + 1;
                textView.setTag(w4.e.f23430k, Integer.valueOf(i7));
                if (i7 > 1) {
                    z5 = true;
                }
                X.o0(textView, this.f18065l1);
                textView.setTextColor(this.f18074u1);
                if (i5 != 0) {
                    textView.setContentDescription(getResources().getString(i5, this.f18072s1[i6]));
                }
            }
        }
        this.f18060g1.p(z5);
    }

    public void J(String[] strArr, int i5) {
        this.f18072s1 = strArr;
        K(i5);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.b
    public void a(float f5, boolean z5) {
        if (Math.abs(this.f18073t1 - f5) > 0.001f) {
            this.f18073t1 = f5;
            F();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        I.K0(accessibilityNodeInfo).m0(I.e.a(1, this.f18072s1.length, false, 1));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        super.onLayout(z5, i5, i6, i7, i8);
        F();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int i5, int i6) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int I5 = (int) (this.f18071r1 / I(this.f18069p1 / displayMetrics.heightPixels, this.f18070q1 / displayMetrics.widthPixels, 1.0f));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(I5, 1073741824);
        setMeasuredDimension(I5, I5);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }

    @Override // com.google.android.material.timepicker.e
    public void x(int i5) {
        if (i5 != w()) {
            super.x(i5);
            this.f18060g1.l(w());
        }
    }

    @Override // com.google.android.material.timepicker.e
    protected void z() {
        super.z();
        for (int i5 = 0; i5 < this.f18064k1.size(); i5++) {
            ((TextView) this.f18064k1.get(i5)).setVisibility(0);
        }
    }

    public ClockFaceView(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        this.f18061h1 = new Rect();
        this.f18062i1 = new RectF();
        this.f18063j1 = new Rect();
        this.f18064k1 = new SparseArray();
        this.f18067n1 = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f23714f1, i5, i.f23525r);
        Resources resources = getResources();
        ColorStateList a5 = J4.c.a(context, obtainStyledAttributes, j.f23726h1);
        this.f18074u1 = a5;
        LayoutInflater.from(context).inflate(g.f23452e, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(w4.e.f23429j);
        this.f18060g1 = clockHandView;
        this.f18068o1 = resources.getDimensionPixelSize(AbstractC2445c.f23384t);
        int colorForState = a5.getColorForState(new int[]{R.attr.state_selected}, a5.getDefaultColor());
        this.f18066m1 = new int[]{colorForState, colorForState, a5.getDefaultColor()};
        clockHandView.b(this);
        int defaultColor = AbstractC2242a.a(context, AbstractC2444b.f23331b).getDefaultColor();
        ColorStateList a6 = J4.c.a(context, obtainStyledAttributes, j.f23720g1);
        setBackgroundColor(a6 != null ? a6.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new a());
        setFocusable(true);
        obtainStyledAttributes.recycle();
        this.f18065l1 = new b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        J(strArr, 0);
        this.f18069p1 = resources.getDimensionPixelSize(AbstractC2445c.f23342G);
        this.f18070q1 = resources.getDimensionPixelSize(AbstractC2445c.f23343H);
        this.f18071r1 = resources.getDimensionPixelSize(AbstractC2445c.f23386v);
    }
}
