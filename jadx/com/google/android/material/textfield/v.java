package com.google.android.material.textfield;

import W.X;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.ArrayList;
import java.util.List;
import w4.AbstractC2443a;
import w4.AbstractC2445c;
import x4.AbstractC2500a;
import x4.AbstractC2501b;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class v {

    /* renamed from: A, reason: collision with root package name */
    private ColorStateList f18004A;

    /* renamed from: B, reason: collision with root package name */
    private Typeface f18005B;

    /* renamed from: a, reason: collision with root package name */
    private final int f18006a;

    /* renamed from: b, reason: collision with root package name */
    private final int f18007b;

    /* renamed from: c, reason: collision with root package name */
    private final int f18008c;

    /* renamed from: d, reason: collision with root package name */
    private final TimeInterpolator f18009d;

    /* renamed from: e, reason: collision with root package name */
    private final TimeInterpolator f18010e;

    /* renamed from: f, reason: collision with root package name */
    private final TimeInterpolator f18011f;

    /* renamed from: g, reason: collision with root package name */
    private final Context f18012g;

    /* renamed from: h, reason: collision with root package name */
    private final TextInputLayout f18013h;

    /* renamed from: i, reason: collision with root package name */
    private LinearLayout f18014i;

    /* renamed from: j, reason: collision with root package name */
    private int f18015j;

    /* renamed from: k, reason: collision with root package name */
    private FrameLayout f18016k;

    /* renamed from: l, reason: collision with root package name */
    private Animator f18017l;

    /* renamed from: m, reason: collision with root package name */
    private final float f18018m;

    /* renamed from: n, reason: collision with root package name */
    private int f18019n;

    /* renamed from: o, reason: collision with root package name */
    private int f18020o;

    /* renamed from: p, reason: collision with root package name */
    private CharSequence f18021p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f18022q;

    /* renamed from: r, reason: collision with root package name */
    private TextView f18023r;

    /* renamed from: s, reason: collision with root package name */
    private CharSequence f18024s;

    /* renamed from: t, reason: collision with root package name */
    private int f18025t;

    /* renamed from: u, reason: collision with root package name */
    private int f18026u;

    /* renamed from: v, reason: collision with root package name */
    private ColorStateList f18027v;

    /* renamed from: w, reason: collision with root package name */
    private CharSequence f18028w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f18029x;

    /* renamed from: y, reason: collision with root package name */
    private TextView f18030y;

    /* renamed from: z, reason: collision with root package name */
    private int f18031z;

    class a extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f18032a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextView f18033b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f18034c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ TextView f18035d;

        a(int i5, TextView textView, int i6, TextView textView2) {
            this.f18032a = i5;
            this.f18033b = textView;
            this.f18034c = i6;
            this.f18035d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            v.this.f18019n = this.f18032a;
            v.this.f18017l = null;
            TextView textView = this.f18033b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f18034c == 1 && v.this.f18023r != null) {
                    v.this.f18023r.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f18035d;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                this.f18035d.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f18035d;
            if (textView != null) {
                textView.setVisibility(0);
                this.f18035d.setAlpha(0.0f);
            }
        }
    }

    class b extends View.AccessibilityDelegate {
        b() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            EditText editText = v.this.f18013h.getEditText();
            if (editText != null) {
                accessibilityNodeInfo.setLabeledBy(editText);
            }
        }
    }

    public v(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f18012g = context;
        this.f18013h = textInputLayout;
        this.f18018m = context.getResources().getDimensionPixelSize(AbstractC2445c.f23372h);
        this.f18006a = H4.d.f(context, AbstractC2443a.f23282E, 217);
        this.f18007b = H4.d.f(context, AbstractC2443a.f23279B, 167);
        this.f18008c = H4.d.f(context, AbstractC2443a.f23282E, 167);
        this.f18009d = H4.d.g(context, AbstractC2443a.f23283F, AbstractC2500a.f24012d);
        int i5 = AbstractC2443a.f23283F;
        TimeInterpolator timeInterpolator = AbstractC2500a.f24009a;
        this.f18010e = H4.d.g(context, i5, timeInterpolator);
        this.f18011f = H4.d.g(context, AbstractC2443a.f23285H, timeInterpolator);
    }

    private void D(int i5, int i6) {
        TextView m5;
        TextView m6;
        if (i5 == i6) {
            return;
        }
        if (i6 != 0 && (m6 = m(i6)) != null) {
            m6.setVisibility(0);
            m6.setAlpha(1.0f);
        }
        if (i5 != 0 && (m5 = m(i5)) != null) {
            m5.setVisibility(4);
            if (i5 == 1) {
                m5.setText((CharSequence) null);
            }
        }
        this.f18019n = i6;
    }

    private void M(TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    private void O(ViewGroup viewGroup, int i5) {
        if (i5 == 0) {
            viewGroup.setVisibility(8);
        }
    }

    private boolean P(TextView textView, CharSequence charSequence) {
        if (X.T(this.f18013h) && this.f18013h.isEnabled()) {
            return (this.f18020o == this.f18019n && textView != null && TextUtils.equals(textView.getText(), charSequence)) ? false : true;
        }
        return false;
    }

    private void S(int i5, int i6, boolean z5) {
        v vVar;
        if (i5 == i6) {
            return;
        }
        if (z5) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f18017l = animatorSet;
            ArrayList arrayList = new ArrayList();
            vVar = this;
            vVar.i(arrayList, this.f18029x, this.f18030y, 2, i5, i6);
            vVar.i(arrayList, vVar.f18022q, vVar.f18023r, 1, i5, i6);
            AbstractC2501b.a(animatorSet, arrayList);
            animatorSet.addListener(vVar.new a(i6, m(i5), i5, m(i6)));
            animatorSet.start();
        } else {
            vVar = this;
            D(i5, i6);
        }
        vVar.f18013h.n0();
        vVar.f18013h.s0(z5);
        vVar.f18013h.y0();
    }

    private boolean g() {
        return (this.f18014i == null || this.f18013h.getEditText() == null) ? false : true;
    }

    private void i(List list, boolean z5, TextView textView, int i5, int i6, int i7) {
        if (textView == null || !z5) {
            return;
        }
        if (i5 == i7 || i5 == i6) {
            ObjectAnimator j5 = j(textView, i7 == i5);
            if (i5 == i7 && i6 != 0) {
                j5.setStartDelay(this.f18008c);
            }
            list.add(j5);
            if (i7 != i5 || i6 == 0) {
                return;
            }
            ObjectAnimator k5 = k(textView);
            k5.setStartDelay(this.f18008c);
            list.add(k5);
        }
    }

    private ObjectAnimator j(TextView textView, boolean z5) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, z5 ? 1.0f : 0.0f);
        ofFloat.setDuration(z5 ? this.f18007b : this.f18008c);
        ofFloat.setInterpolator(z5 ? this.f18010e : this.f18011f);
        return ofFloat;
    }

    private ObjectAnimator k(TextView textView) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.f18018m, 0.0f);
        ofFloat.setDuration(this.f18006a);
        ofFloat.setInterpolator(this.f18009d);
        return ofFloat;
    }

    private TextView m(int i5) {
        if (i5 == 1) {
            return this.f18023r;
        }
        if (i5 != 2) {
            return null;
        }
        return this.f18030y;
    }

    private int v(boolean z5, int i5, int i6) {
        return z5 ? this.f18012g.getResources().getDimensionPixelSize(i5) : i6;
    }

    private boolean y(int i5) {
        return (i5 != 1 || this.f18023r == null || TextUtils.isEmpty(this.f18021p)) ? false : true;
    }

    boolean A() {
        return this.f18022q;
    }

    boolean B() {
        return this.f18029x;
    }

    void C(TextView textView, int i5) {
        FrameLayout frameLayout;
        if (this.f18014i == null) {
            return;
        }
        if (!z(i5) || (frameLayout = this.f18016k) == null) {
            this.f18014i.removeView(textView);
        } else {
            frameLayout.removeView(textView);
        }
        int i6 = this.f18015j - 1;
        this.f18015j = i6;
        O(this.f18014i, i6);
    }

    void E(int i5) {
        this.f18025t = i5;
        TextView textView = this.f18023r;
        if (textView != null) {
            X.q0(textView, i5);
        }
    }

    void F(CharSequence charSequence) {
        this.f18024s = charSequence;
        TextView textView = this.f18023r;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    void G(boolean z5) {
        if (this.f18022q == z5) {
            return;
        }
        h();
        if (z5) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f18012g);
            this.f18023r = appCompatTextView;
            appCompatTextView.setId(w4.e.f23414N);
            this.f18023r.setTextAlignment(5);
            Typeface typeface = this.f18005B;
            if (typeface != null) {
                this.f18023r.setTypeface(typeface);
            }
            H(this.f18026u);
            I(this.f18027v);
            F(this.f18024s);
            E(this.f18025t);
            this.f18023r.setVisibility(4);
            e(this.f18023r, 0);
        } else {
            w();
            C(this.f18023r, 0);
            this.f18023r = null;
            this.f18013h.n0();
            this.f18013h.y0();
        }
        this.f18022q = z5;
    }

    void H(int i5) {
        this.f18026u = i5;
        TextView textView = this.f18023r;
        if (textView != null) {
            this.f18013h.a0(textView, i5);
        }
    }

    void I(ColorStateList colorStateList) {
        this.f18027v = colorStateList;
        TextView textView = this.f18023r;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    void J(int i5) {
        this.f18031z = i5;
        TextView textView = this.f18030y;
        if (textView != null) {
            androidx.core.widget.i.o(textView, i5);
        }
    }

    void K(boolean z5) {
        if (this.f18029x == z5) {
            return;
        }
        h();
        if (z5) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f18012g);
            this.f18030y = appCompatTextView;
            appCompatTextView.setId(w4.e.f23415O);
            this.f18030y.setTextAlignment(5);
            Typeface typeface = this.f18005B;
            if (typeface != null) {
                this.f18030y.setTypeface(typeface);
            }
            this.f18030y.setVisibility(4);
            X.q0(this.f18030y, 1);
            J(this.f18031z);
            L(this.f18004A);
            e(this.f18030y, 1);
            this.f18030y.setAccessibilityDelegate(new b());
        } else {
            x();
            C(this.f18030y, 1);
            this.f18030y = null;
            this.f18013h.n0();
            this.f18013h.y0();
        }
        this.f18029x = z5;
    }

    void L(ColorStateList colorStateList) {
        this.f18004A = colorStateList;
        TextView textView = this.f18030y;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    void N(Typeface typeface) {
        if (typeface != this.f18005B) {
            this.f18005B = typeface;
            M(this.f18023r, typeface);
            M(this.f18030y, typeface);
        }
    }

    void Q(CharSequence charSequence) {
        h();
        this.f18021p = charSequence;
        this.f18023r.setText(charSequence);
        int i5 = this.f18019n;
        if (i5 != 1) {
            this.f18020o = 1;
        }
        S(i5, this.f18020o, P(this.f18023r, charSequence));
    }

    void R(CharSequence charSequence) {
        h();
        this.f18028w = charSequence;
        this.f18030y.setText(charSequence);
        int i5 = this.f18019n;
        if (i5 != 2) {
            this.f18020o = 2;
        }
        S(i5, this.f18020o, P(this.f18030y, charSequence));
    }

    void e(TextView textView, int i5) {
        if (this.f18014i == null && this.f18016k == null) {
            LinearLayout linearLayout = new LinearLayout(this.f18012g);
            this.f18014i = linearLayout;
            linearLayout.setOrientation(0);
            this.f18013h.addView(this.f18014i, -1, -2);
            this.f18016k = new FrameLayout(this.f18012g);
            this.f18014i.addView(this.f18016k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f18013h.getEditText() != null) {
                f();
            }
        }
        if (z(i5)) {
            this.f18016k.setVisibility(0);
            this.f18016k.addView(textView);
        } else {
            this.f18014i.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f18014i.setVisibility(0);
        this.f18015j++;
    }

    void f() {
        if (g()) {
            EditText editText = this.f18013h.getEditText();
            boolean g5 = J4.c.g(this.f18012g);
            X.C0(this.f18014i, v(g5, AbstractC2445c.f23339D, X.H(editText)), v(g5, AbstractC2445c.f23340E, this.f18012g.getResources().getDimensionPixelSize(AbstractC2445c.f23338C)), v(g5, AbstractC2445c.f23339D, X.G(editText)), 0);
        }
    }

    void h() {
        Animator animator = this.f18017l;
        if (animator != null) {
            animator.cancel();
        }
    }

    boolean l() {
        return y(this.f18020o);
    }

    int n() {
        return this.f18025t;
    }

    CharSequence o() {
        return this.f18024s;
    }

    CharSequence p() {
        return this.f18021p;
    }

    int q() {
        TextView textView = this.f18023r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    ColorStateList r() {
        TextView textView = this.f18023r;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    CharSequence s() {
        return this.f18028w;
    }

    View t() {
        return this.f18030y;
    }

    int u() {
        TextView textView = this.f18030y;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    void w() {
        this.f18021p = null;
        h();
        if (this.f18019n == 1) {
            if (!this.f18029x || TextUtils.isEmpty(this.f18028w)) {
                this.f18020o = 0;
            } else {
                this.f18020o = 2;
            }
        }
        S(this.f18019n, this.f18020o, P(this.f18023r, ""));
    }

    void x() {
        h();
        int i5 = this.f18019n;
        if (i5 == 2) {
            this.f18020o = 0;
        }
        S(i5, this.f18020o, P(this.f18030y, ""));
    }

    boolean z(int i5) {
        return i5 == 0 || i5 == 1;
    }
}
