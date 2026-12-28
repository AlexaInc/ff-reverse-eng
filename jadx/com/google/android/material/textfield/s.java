package com.google.android.material.textfield;

import W.AbstractC0393v;
import W.X;
import X.AbstractC0403c;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.W;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Iterator;
import java.util.LinkedHashSet;
import o.AbstractC2242a;
import w4.AbstractC2445c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class s extends LinearLayout {

    /* renamed from: W0, reason: collision with root package name */
    private final TextView f17970W0;

    /* renamed from: X0, reason: collision with root package name */
    private boolean f17971X0;

    /* renamed from: Y0, reason: collision with root package name */
    private EditText f17972Y0;

    /* renamed from: Z0, reason: collision with root package name */
    private final AccessibilityManager f17973Z0;

    /* renamed from: a, reason: collision with root package name */
    final TextInputLayout f17974a;

    /* renamed from: a1, reason: collision with root package name */
    private AbstractC0403c.a f17975a1;

    /* renamed from: b, reason: collision with root package name */
    private final FrameLayout f17976b;

    /* renamed from: b1, reason: collision with root package name */
    private final TextWatcher f17977b1;

    /* renamed from: c, reason: collision with root package name */
    private final CheckableImageButton f17978c;

    /* renamed from: c1, reason: collision with root package name */
    private final TextInputLayout.f f17979c1;

    /* renamed from: d, reason: collision with root package name */
    private ColorStateList f17980d;

    /* renamed from: e, reason: collision with root package name */
    private PorterDuff.Mode f17981e;

    /* renamed from: f, reason: collision with root package name */
    private View.OnLongClickListener f17982f;

    /* renamed from: g, reason: collision with root package name */
    private final CheckableImageButton f17983g;

    /* renamed from: h, reason: collision with root package name */
    private final d f17984h;

    /* renamed from: i, reason: collision with root package name */
    private int f17985i;

    /* renamed from: j, reason: collision with root package name */
    private final LinkedHashSet f17986j;

    /* renamed from: k, reason: collision with root package name */
    private ColorStateList f17987k;

    /* renamed from: l, reason: collision with root package name */
    private PorterDuff.Mode f17988l;

    /* renamed from: v, reason: collision with root package name */
    private int f17989v;

    /* renamed from: w, reason: collision with root package name */
    private ImageView.ScaleType f17990w;

    /* renamed from: x, reason: collision with root package name */
    private View.OnLongClickListener f17991x;

    /* renamed from: y, reason: collision with root package name */
    private CharSequence f17992y;

    class a extends com.google.android.material.internal.r {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            s.this.m().a(editable);
        }

        @Override // com.google.android.material.internal.r, android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
            s.this.m().b(charSequence, i5, i6, i7);
        }
    }

    class b implements TextInputLayout.f {
        b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.f
        public void a(TextInputLayout textInputLayout) {
            if (s.this.f17972Y0 == textInputLayout.getEditText()) {
                return;
            }
            if (s.this.f17972Y0 != null) {
                s.this.f17972Y0.removeTextChangedListener(s.this.f17977b1);
                if (s.this.f17972Y0.getOnFocusChangeListener() == s.this.m().e()) {
                    s.this.f17972Y0.setOnFocusChangeListener(null);
                }
            }
            s.this.f17972Y0 = textInputLayout.getEditText();
            if (s.this.f17972Y0 != null) {
                s.this.f17972Y0.addTextChangedListener(s.this.f17977b1);
            }
            s.this.m().n(s.this.f17972Y0);
            s sVar = s.this;
            sVar.h0(sVar.m());
        }
    }

    class c implements View.OnAttachStateChangeListener {
        c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            s.this.g();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            s.this.M();
        }
    }

    private static class d {

        /* renamed from: a, reason: collision with root package name */
        private final SparseArray f17996a = new SparseArray();

        /* renamed from: b, reason: collision with root package name */
        private final s f17997b;

        /* renamed from: c, reason: collision with root package name */
        private final int f17998c;

        /* renamed from: d, reason: collision with root package name */
        private final int f17999d;

        d(s sVar, W w5) {
            this.f17997b = sVar;
            this.f17998c = w5.n(w4.j.D6, 0);
            this.f17999d = w5.n(w4.j.b7, 0);
        }

        private t b(int i5) {
            if (i5 == -1) {
                return new C1439g(this.f17997b);
            }
            if (i5 == 0) {
                return new x(this.f17997b);
            }
            if (i5 == 1) {
                return new z(this.f17997b, this.f17999d);
            }
            if (i5 == 2) {
                return new C1438f(this.f17997b);
            }
            if (i5 == 3) {
                return new q(this.f17997b);
            }
            throw new IllegalArgumentException("Invalid end icon mode: " + i5);
        }

        t c(int i5) {
            t tVar = (t) this.f17996a.get(i5);
            if (tVar != null) {
                return tVar;
            }
            t b5 = b(i5);
            this.f17996a.append(i5, b5);
            return b5;
        }
    }

    s(TextInputLayout textInputLayout, W w5) {
        super(textInputLayout.getContext());
        this.f17985i = 0;
        this.f17986j = new LinkedHashSet();
        this.f17977b1 = new a();
        b bVar = new b();
        this.f17979c1 = bVar;
        this.f17973Z0 = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f17974a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f17976b = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater from = LayoutInflater.from(getContext());
        CheckableImageButton i5 = i(this, from, w4.e.f23412L);
        this.f17978c = i5;
        CheckableImageButton i6 = i(frameLayout, from, w4.e.f23411K);
        this.f17983g = i6;
        this.f17984h = new d(this, w5);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f17970W0 = appCompatTextView;
        C(w5);
        B(w5);
        D(w5);
        frameLayout.addView(i6);
        addView(appCompatTextView);
        addView(frameLayout);
        addView(i5);
        textInputLayout.i(bVar);
        addOnAttachStateChangeListener(new c());
    }

    private void B(W w5) {
        if (!w5.s(w4.j.c7)) {
            if (w5.s(w4.j.H6)) {
                this.f17987k = J4.c.b(getContext(), w5, w4.j.H6);
            }
            if (w5.s(w4.j.I6)) {
                this.f17988l = com.google.android.material.internal.v.i(w5.k(w4.j.I6, -1), null);
            }
        }
        if (w5.s(w4.j.F6)) {
            U(w5.k(w4.j.F6, 0));
            if (w5.s(w4.j.C6)) {
                Q(w5.p(w4.j.C6));
            }
            O(w5.a(w4.j.B6, true));
        } else if (w5.s(w4.j.c7)) {
            if (w5.s(w4.j.d7)) {
                this.f17987k = J4.c.b(getContext(), w5, w4.j.d7);
            }
            if (w5.s(w4.j.e7)) {
                this.f17988l = com.google.android.material.internal.v.i(w5.k(w4.j.e7, -1), null);
            }
            U(w5.a(w4.j.c7, false) ? 1 : 0);
            Q(w5.p(w4.j.a7));
        }
        T(w5.f(w4.j.E6, getResources().getDimensionPixelSize(AbstractC2445c.f23358W)));
        if (w5.s(w4.j.G6)) {
            X(u.b(w5.k(w4.j.G6, -1)));
        }
    }

    private void C(W w5) {
        if (w5.s(w4.j.N6)) {
            this.f17980d = J4.c.b(getContext(), w5, w4.j.N6);
        }
        if (w5.s(w4.j.O6)) {
            this.f17981e = com.google.android.material.internal.v.i(w5.k(w4.j.O6, -1), null);
        }
        if (w5.s(w4.j.M6)) {
            c0(w5.g(w4.j.M6));
        }
        this.f17978c.setContentDescription(getResources().getText(w4.h.f23487f));
        X.x0(this.f17978c, 2);
        this.f17978c.setClickable(false);
        this.f17978c.setPressable(false);
        this.f17978c.setFocusable(false);
    }

    private void D(W w5) {
        this.f17970W0.setVisibility(8);
        this.f17970W0.setId(w4.e.f23418R);
        this.f17970W0.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        X.q0(this.f17970W0, 1);
        q0(w5.n(w4.j.t7, 0));
        if (w5.s(w4.j.u7)) {
            r0(w5.c(w4.j.u7));
        }
        p0(w5.p(w4.j.s7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        AccessibilityManager accessibilityManager;
        AbstractC0403c.a aVar = this.f17975a1;
        if (aVar == null || (accessibilityManager = this.f17973Z0) == null) {
            return;
        }
        AbstractC0403c.b(accessibilityManager, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.f17975a1 == null || this.f17973Z0 == null || !X.S(this)) {
            return;
        }
        AbstractC0403c.a(this.f17973Z0, this.f17975a1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0(t tVar) {
        if (this.f17972Y0 == null) {
            return;
        }
        if (tVar.e() != null) {
            this.f17972Y0.setOnFocusChangeListener(tVar.e());
        }
        if (tVar.g() != null) {
            this.f17983g.setOnFocusChangeListener(tVar.g());
        }
    }

    private CheckableImageButton i(ViewGroup viewGroup, LayoutInflater layoutInflater, int i5) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(w4.g.f23449b, viewGroup, false);
        checkableImageButton.setId(i5);
        u.e(checkableImageButton);
        if (J4.c.g(getContext())) {
            AbstractC0393v.d((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        return checkableImageButton;
    }

    private void j(int i5) {
        Iterator it = this.f17986j.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
    }

    private void s0(t tVar) {
        tVar.s();
        this.f17975a1 = tVar.h();
        g();
    }

    private int t(t tVar) {
        int i5 = this.f17984h.f17998c;
        return i5 == 0 ? tVar.d() : i5;
    }

    private void t0(t tVar) {
        M();
        this.f17975a1 = null;
        tVar.u();
    }

    private void u0(boolean z5) {
        if (!z5 || n() == null) {
            u.a(this.f17974a, this.f17983g, this.f17987k, this.f17988l);
            return;
        }
        Drawable mutate = N.a.r(n()).mutate();
        N.a.n(mutate, this.f17974a.getErrorCurrentTextColors());
        this.f17983g.setImageDrawable(mutate);
    }

    private void v0() {
        this.f17976b.setVisibility((this.f17983g.getVisibility() != 0 || G()) ? 8 : 0);
        setVisibility((F() || G() || ((this.f17992y == null || this.f17971X0) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    private void w0() {
        this.f17978c.setVisibility(s() != null && this.f17974a.N() && this.f17974a.b0() ? 0 : 8);
        v0();
        x0();
        if (A()) {
            return;
        }
        this.f17974a.m0();
    }

    private void y0() {
        int visibility = this.f17970W0.getVisibility();
        int i5 = (this.f17992y == null || this.f17971X0) ? 8 : 0;
        if (visibility != i5) {
            m().q(i5 == 0);
        }
        v0();
        this.f17970W0.setVisibility(i5);
        this.f17974a.m0();
    }

    boolean A() {
        return this.f17985i != 0;
    }

    boolean E() {
        return A() && this.f17983g.isChecked();
    }

    boolean F() {
        return this.f17976b.getVisibility() == 0 && this.f17983g.getVisibility() == 0;
    }

    boolean G() {
        return this.f17978c.getVisibility() == 0;
    }

    void H(boolean z5) {
        this.f17971X0 = z5;
        y0();
    }

    void I() {
        w0();
        K();
        J();
        if (m().t()) {
            u0(this.f17974a.b0());
        }
    }

    void J() {
        u.d(this.f17974a, this.f17983g, this.f17987k);
    }

    void K() {
        u.d(this.f17974a, this.f17978c, this.f17980d);
    }

    void L(boolean z5) {
        boolean z6;
        boolean isActivated;
        boolean isChecked;
        t m5 = m();
        boolean z7 = true;
        if (!m5.l() || (isChecked = this.f17983g.isChecked()) == m5.m()) {
            z6 = false;
        } else {
            this.f17983g.setChecked(!isChecked);
            z6 = true;
        }
        if (!m5.j() || (isActivated = this.f17983g.isActivated()) == m5.k()) {
            z7 = z6;
        } else {
            N(!isActivated);
        }
        if (z5 || z7) {
            J();
        }
    }

    void N(boolean z5) {
        this.f17983g.setActivated(z5);
    }

    void O(boolean z5) {
        this.f17983g.setCheckable(z5);
    }

    void P(int i5) {
        Q(i5 != 0 ? getResources().getText(i5) : null);
    }

    void Q(CharSequence charSequence) {
        if (l() != charSequence) {
            this.f17983g.setContentDescription(charSequence);
        }
    }

    void R(int i5) {
        S(i5 != 0 ? AbstractC2242a.b(getContext(), i5) : null);
    }

    void S(Drawable drawable) {
        this.f17983g.setImageDrawable(drawable);
        if (drawable != null) {
            u.a(this.f17974a, this.f17983g, this.f17987k, this.f17988l);
            J();
        }
    }

    void T(int i5) {
        if (i5 < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i5 != this.f17989v) {
            this.f17989v = i5;
            u.g(this.f17983g, i5);
            u.g(this.f17978c, i5);
        }
    }

    void U(int i5) {
        if (this.f17985i == i5) {
            return;
        }
        t0(m());
        int i6 = this.f17985i;
        this.f17985i = i5;
        j(i6);
        a0(i5 != 0);
        t m5 = m();
        R(t(m5));
        P(m5.c());
        O(m5.l());
        if (!m5.i(this.f17974a.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + this.f17974a.getBoxBackgroundMode() + " is not supported by the end icon mode " + i5);
        }
        s0(m5);
        V(m5.f());
        EditText editText = this.f17972Y0;
        if (editText != null) {
            m5.n(editText);
            h0(m5);
        }
        u.a(this.f17974a, this.f17983g, this.f17987k, this.f17988l);
        L(true);
    }

    void V(View.OnClickListener onClickListener) {
        u.h(this.f17983g, onClickListener, this.f17991x);
    }

    void W(View.OnLongClickListener onLongClickListener) {
        this.f17991x = onLongClickListener;
        u.i(this.f17983g, onLongClickListener);
    }

    void X(ImageView.ScaleType scaleType) {
        this.f17990w = scaleType;
        u.j(this.f17983g, scaleType);
        u.j(this.f17978c, scaleType);
    }

    void Y(ColorStateList colorStateList) {
        if (this.f17987k != colorStateList) {
            this.f17987k = colorStateList;
            u.a(this.f17974a, this.f17983g, colorStateList, this.f17988l);
        }
    }

    void Z(PorterDuff.Mode mode) {
        if (this.f17988l != mode) {
            this.f17988l = mode;
            u.a(this.f17974a, this.f17983g, this.f17987k, mode);
        }
    }

    void a0(boolean z5) {
        if (F() != z5) {
            this.f17983g.setVisibility(z5 ? 0 : 8);
            v0();
            x0();
            this.f17974a.m0();
        }
    }

    void b0(int i5) {
        c0(i5 != 0 ? AbstractC2242a.b(getContext(), i5) : null);
        K();
    }

    void c0(Drawable drawable) {
        this.f17978c.setImageDrawable(drawable);
        w0();
        u.a(this.f17974a, this.f17978c, this.f17980d, this.f17981e);
    }

    void d0(View.OnClickListener onClickListener) {
        u.h(this.f17978c, onClickListener, this.f17982f);
    }

    void e0(View.OnLongClickListener onLongClickListener) {
        this.f17982f = onLongClickListener;
        u.i(this.f17978c, onLongClickListener);
    }

    void f0(ColorStateList colorStateList) {
        if (this.f17980d != colorStateList) {
            this.f17980d = colorStateList;
            u.a(this.f17974a, this.f17978c, colorStateList, this.f17981e);
        }
    }

    void g0(PorterDuff.Mode mode) {
        if (this.f17981e != mode) {
            this.f17981e = mode;
            u.a(this.f17974a, this.f17978c, this.f17980d, mode);
        }
    }

    void h() {
        this.f17983g.performClick();
        this.f17983g.jumpDrawablesToCurrentState();
    }

    void i0(int i5) {
        j0(i5 != 0 ? getResources().getText(i5) : null);
    }

    void j0(CharSequence charSequence) {
        this.f17983g.setContentDescription(charSequence);
    }

    CheckableImageButton k() {
        if (G()) {
            return this.f17978c;
        }
        if (A() && F()) {
            return this.f17983g;
        }
        return null;
    }

    void k0(int i5) {
        l0(i5 != 0 ? AbstractC2242a.b(getContext(), i5) : null);
    }

    CharSequence l() {
        return this.f17983g.getContentDescription();
    }

    void l0(Drawable drawable) {
        this.f17983g.setImageDrawable(drawable);
    }

    t m() {
        return this.f17984h.c(this.f17985i);
    }

    void m0(boolean z5) {
        if (z5 && this.f17985i != 1) {
            U(1);
        } else {
            if (z5) {
                return;
            }
            U(0);
        }
    }

    Drawable n() {
        return this.f17983g.getDrawable();
    }

    void n0(ColorStateList colorStateList) {
        this.f17987k = colorStateList;
        u.a(this.f17974a, this.f17983g, colorStateList, this.f17988l);
    }

    int o() {
        return this.f17989v;
    }

    void o0(PorterDuff.Mode mode) {
        this.f17988l = mode;
        u.a(this.f17974a, this.f17983g, this.f17987k, mode);
    }

    int p() {
        return this.f17985i;
    }

    void p0(CharSequence charSequence) {
        this.f17992y = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f17970W0.setText(charSequence);
        y0();
    }

    ImageView.ScaleType q() {
        return this.f17990w;
    }

    void q0(int i5) {
        androidx.core.widget.i.o(this.f17970W0, i5);
    }

    CheckableImageButton r() {
        return this.f17983g;
    }

    void r0(ColorStateList colorStateList) {
        this.f17970W0.setTextColor(colorStateList);
    }

    Drawable s() {
        return this.f17978c.getDrawable();
    }

    CharSequence u() {
        return this.f17983g.getContentDescription();
    }

    Drawable v() {
        return this.f17983g.getDrawable();
    }

    CharSequence w() {
        return this.f17992y;
    }

    ColorStateList x() {
        return this.f17970W0.getTextColors();
    }

    void x0() {
        if (this.f17974a.f17883d == null) {
            return;
        }
        X.C0(this.f17970W0, getContext().getResources().getDimensionPixelSize(AbstractC2445c.f23341F), this.f17974a.f17883d.getPaddingTop(), (F() || G()) ? 0 : X.G(this.f17974a.f17883d), this.f17974a.f17883d.getPaddingBottom());
    }

    int y() {
        return X.G(this) + X.G(this.f17970W0) + ((F() || G()) ? this.f17983g.getMeasuredWidth() + AbstractC0393v.b((ViewGroup.MarginLayoutParams) this.f17983g.getLayoutParams()) : 0);
    }

    TextView z() {
        return this.f17970W0;
    }
}
