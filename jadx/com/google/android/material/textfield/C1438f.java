package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import w4.AbstractC2443a;
import w4.AbstractC2446d;
import x4.AbstractC2500a;

/* renamed from: com.google.android.material.textfield.f, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class C1438f extends t {

    /* renamed from: e, reason: collision with root package name */
    private final int f17934e;

    /* renamed from: f, reason: collision with root package name */
    private final int f17935f;

    /* renamed from: g, reason: collision with root package name */
    private final TimeInterpolator f17936g;

    /* renamed from: h, reason: collision with root package name */
    private final TimeInterpolator f17937h;

    /* renamed from: i, reason: collision with root package name */
    private EditText f17938i;

    /* renamed from: j, reason: collision with root package name */
    private final View.OnClickListener f17939j;

    /* renamed from: k, reason: collision with root package name */
    private final View.OnFocusChangeListener f17940k;

    /* renamed from: l, reason: collision with root package name */
    private AnimatorSet f17941l;

    /* renamed from: m, reason: collision with root package name */
    private ValueAnimator f17942m;

    /* renamed from: com.google.android.material.textfield.f$a */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C1438f.this.f18001b.a0(true);
        }
    }

    /* renamed from: com.google.android.material.textfield.f$b */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1438f.this.f18001b.a0(false);
        }
    }

    C1438f(s sVar) {
        super(sVar);
        this.f17939j = new View.OnClickListener() { // from class: com.google.android.material.textfield.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C1438f.v(C1438f.this, view);
            }
        };
        this.f17940k = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z5) {
                r0.A(C1438f.this.E());
            }
        };
        this.f17934e = H4.d.f(sVar.getContext(), AbstractC2443a.f23281D, 100);
        this.f17935f = H4.d.f(sVar.getContext(), AbstractC2443a.f23281D, 150);
        this.f17936g = H4.d.g(sVar.getContext(), AbstractC2443a.f23285H, AbstractC2500a.f24009a);
        this.f17937h = H4.d.g(sVar.getContext(), AbstractC2443a.f23284G, AbstractC2500a.f24012d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(boolean z5) {
        boolean z6 = this.f18001b.F() == z5;
        if (z5 && !this.f17941l.isRunning()) {
            this.f17942m.cancel();
            this.f17941l.start();
            if (z6) {
                this.f17941l.end();
                return;
            }
            return;
        }
        if (z5) {
            return;
        }
        this.f17941l.cancel();
        this.f17942m.start();
        if (z6) {
            this.f17942m.end();
        }
    }

    private ValueAnimator B(float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(this.f17936g);
        ofFloat.setDuration(this.f17934e);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C1438f.x(C1438f.this, valueAnimator);
            }
        });
        return ofFloat;
    }

    private ValueAnimator C() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        ofFloat.setInterpolator(this.f17937h);
        ofFloat.setDuration(this.f17935f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.e
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C1438f.y(C1438f.this, valueAnimator);
            }
        });
        return ofFloat;
    }

    private void D() {
        ValueAnimator C5 = C();
        ValueAnimator B5 = B(0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f17941l = animatorSet;
        animatorSet.playTogether(C5, B5);
        this.f17941l.addListener(new a());
        ValueAnimator B6 = B(1.0f, 0.0f);
        this.f17942m = B6;
        B6.addListener(new b());
    }

    private boolean E() {
        EditText editText = this.f17938i;
        if (editText != null) {
            return (editText.hasFocus() || this.f18003d.hasFocus()) && this.f17938i.getText().length() > 0;
        }
        return false;
    }

    public static /* synthetic */ void v(C1438f c1438f, View view) {
        EditText editText = c1438f.f17938i;
        if (editText == null) {
            return;
        }
        Editable text = editText.getText();
        if (text != null) {
            text.clear();
        }
        c1438f.r();
    }

    public static /* synthetic */ void x(C1438f c1438f, ValueAnimator valueAnimator) {
        c1438f.getClass();
        c1438f.f18003d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static /* synthetic */ void y(C1438f c1438f, ValueAnimator valueAnimator) {
        c1438f.getClass();
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        c1438f.f18003d.setScaleX(floatValue);
        c1438f.f18003d.setScaleY(floatValue);
    }

    @Override // com.google.android.material.textfield.t
    void a(Editable editable) {
        if (this.f18001b.w() != null) {
            return;
        }
        A(E());
    }

    @Override // com.google.android.material.textfield.t
    int c() {
        return w4.h.f23486e;
    }

    @Override // com.google.android.material.textfield.t
    int d() {
        return AbstractC2446d.f23399i;
    }

    @Override // com.google.android.material.textfield.t
    View.OnFocusChangeListener e() {
        return this.f17940k;
    }

    @Override // com.google.android.material.textfield.t
    View.OnClickListener f() {
        return this.f17939j;
    }

    @Override // com.google.android.material.textfield.t
    View.OnFocusChangeListener g() {
        return this.f17940k;
    }

    @Override // com.google.android.material.textfield.t
    public void n(EditText editText) {
        this.f17938i = editText;
        this.f18000a.setEndIconVisible(E());
    }

    @Override // com.google.android.material.textfield.t
    void q(boolean z5) {
        if (this.f18001b.w() == null) {
            return;
        }
        A(z5);
    }

    @Override // com.google.android.material.textfield.t
    void s() {
        D();
    }

    @Override // com.google.android.material.textfield.t
    void u() {
        EditText editText = this.f17938i;
        if (editText != null) {
            editText.post(new Runnable() { // from class: com.google.android.material.textfield.d
                @Override // java.lang.Runnable
                public final void run() {
                    C1438f.this.A(true);
                }
            });
        }
    }
}
