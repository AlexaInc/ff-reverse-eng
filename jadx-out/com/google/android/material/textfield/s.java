package com.google.android.material.textfield;

/* loaded from: /home/user/ff_apk/classes.dex */
class s extends android.widget.LinearLayout {

    /* renamed from: W0, reason: collision with root package name */
    private final android.widget.TextView f21053W0;

    /* renamed from: X0, reason: collision with root package name */
    private boolean f21054X0;

    /* renamed from: Y0, reason: collision with root package name */
    private android.widget.EditText f21055Y0;

    /* renamed from: Z0, reason: collision with root package name */
    private final android.view.accessibility.AccessibilityManager f21056Z0;

    /* renamed from: a, reason: collision with root package name */
    final com.google.android.material.textfield.TextInputLayout f21057a;

    /* renamed from: a1, reason: collision with root package name */
    private X.AbstractC0711c.a f21058a1;

    /* renamed from: b, reason: collision with root package name */
    private final android.widget.FrameLayout f21059b;

    /* renamed from: b1, reason: collision with root package name */
    private final android.text.TextWatcher f21060b1;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.material.internal.CheckableImageButton f21061c;

    /* renamed from: c1, reason: collision with root package name */
    private final com.google.android.material.textfield.TextInputLayout.f f21062c1;

    /* renamed from: d, reason: collision with root package name */
    private android.content.res.ColorStateList f21063d;

    /* renamed from: e, reason: collision with root package name */
    private android.graphics.PorterDuff.Mode f21064e;

    /* renamed from: f, reason: collision with root package name */
    private android.view.View.OnLongClickListener f21065f;

    /* renamed from: g, reason: collision with root package name */
    private final com.google.android.material.internal.CheckableImageButton f21066g;

    /* renamed from: h, reason: collision with root package name */
    private final com.google.android.material.textfield.s.d f21067h;

    /* renamed from: i, reason: collision with root package name */
    private int f21068i;

    /* renamed from: j, reason: collision with root package name */
    private final java.util.LinkedHashSet f21069j;

    /* renamed from: k, reason: collision with root package name */
    private android.content.res.ColorStateList f21070k;

    /* renamed from: l, reason: collision with root package name */
    private android.graphics.PorterDuff.Mode f21071l;

    /* renamed from: v, reason: collision with root package name */
    private int f21072v;

    /* renamed from: w, reason: collision with root package name */
    private android.widget.ImageView.ScaleType f21073w;

    /* renamed from: x, reason: collision with root package name */
    private android.view.View.OnLongClickListener f21074x;

    /* renamed from: y, reason: collision with root package name */
    private java.lang.CharSequence f21075y;

    class a extends com.google.android.material.internal.r {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(android.text.Editable editable) {
            com.google.android.material.textfield.s.this.m().a(editable);
        }

        @Override // com.google.android.material.internal.r, android.text.TextWatcher
        public void beforeTextChanged(java.lang.CharSequence charSequence, int i9, int i10, int i11) {
            com.google.android.material.textfield.s.this.m().b(charSequence, i9, i10, i11);
        }
    }

    class b implements com.google.android.material.textfield.TextInputLayout.f {
        b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.f
        public void a(com.google.android.material.textfield.TextInputLayout textInputLayout) {
            if (com.google.android.material.textfield.s.this.f21055Y0 == textInputLayout.getEditText()) {
                return;
            }
            if (com.google.android.material.textfield.s.this.f21055Y0 != null) {
                com.google.android.material.textfield.s.this.f21055Y0.removeTextChangedListener(com.google.android.material.textfield.s.this.f21060b1);
                if (com.google.android.material.textfield.s.this.f21055Y0.getOnFocusChangeListener() == com.google.android.material.textfield.s.this.m().e()) {
                    com.google.android.material.textfield.s.this.f21055Y0.setOnFocusChangeListener(null);
                }
            }
            com.google.android.material.textfield.s.this.f21055Y0 = textInputLayout.getEditText();
            if (com.google.android.material.textfield.s.this.f21055Y0 != null) {
                com.google.android.material.textfield.s.this.f21055Y0.addTextChangedListener(com.google.android.material.textfield.s.this.f21060b1);
            }
            com.google.android.material.textfield.s.this.m().n(com.google.android.material.textfield.s.this.f21055Y0);
            com.google.android.material.textfield.s sVar = com.google.android.material.textfield.s.this;
            sVar.h0(sVar.m());
        }
    }

    class c implements android.view.View.OnAttachStateChangeListener {
        c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(android.view.View view) {
            com.google.android.material.textfield.s.this.g();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(android.view.View view) {
            com.google.android.material.textfield.s.this.M();
        }
    }

    private static class d {

        /* renamed from: a, reason: collision with root package name */
        private final android.util.SparseArray f21079a = new android.util.SparseArray();

        /* renamed from: b, reason: collision with root package name */
        private final com.google.android.material.textfield.s f21080b;

        /* renamed from: c, reason: collision with root package name */
        private final int f21081c;

        /* renamed from: d, reason: collision with root package name */
        private final int f21082d;

        d(com.google.android.material.textfield.s sVar, androidx.appcompat.widget.W w9) {
            this.f21080b = sVar;
            this.f21081c = w9.n(w4.j.f31473D6, 0);
            this.f21082d = w9.n(w4.j.f31672b7, 0);
        }

        private com.google.android.material.textfield.t b(int i9) {
            if (i9 == -1) {
                return new com.google.android.material.textfield.C1799g(this.f21080b);
            }
            if (i9 == 0) {
                return new com.google.android.material.textfield.x(this.f21080b);
            }
            if (i9 == 1) {
                return new com.google.android.material.textfield.z(this.f21080b, this.f21082d);
            }
            if (i9 == 2) {
                return new com.google.android.material.textfield.C1798f(this.f21080b);
            }
            if (i9 == 3) {
                return new com.google.android.material.textfield.q(this.f21080b);
            }
            throw new java.lang.IllegalArgumentException("Invalid end icon mode: " + i9);
        }

        com.google.android.material.textfield.t c(int i9) {
            com.google.android.material.textfield.t tVar = (com.google.android.material.textfield.t) this.f21079a.get(i9);
            if (tVar != null) {
                return tVar;
            }
            com.google.android.material.textfield.t b9 = b(i9);
            this.f21079a.append(i9, b9);
            return b9;
        }
    }

    s(com.google.android.material.textfield.TextInputLayout textInputLayout, androidx.appcompat.widget.W w9) {
        super(textInputLayout.getContext());
        this.f21068i = 0;
        this.f21069j = new java.util.LinkedHashSet();
        this.f21060b1 = new com.google.android.material.textfield.s.a();
        com.google.android.material.textfield.s.b bVar = new com.google.android.material.textfield.s.b();
        this.f21062c1 = bVar;
        this.f21056Z0 = (android.view.accessibility.AccessibilityManager) getContext().getSystemService("accessibility");
        this.f21057a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new android.widget.FrameLayout.LayoutParams(-2, -1, 8388613));
        android.widget.FrameLayout frameLayout = new android.widget.FrameLayout(getContext());
        this.f21059b = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new android.widget.LinearLayout.LayoutParams(-2, -1));
        android.view.LayoutInflater from = android.view.LayoutInflater.from(getContext());
        com.google.android.material.internal.CheckableImageButton i9 = i(this, from, w4.e.f31324L);
        this.f21061c = i9;
        com.google.android.material.internal.CheckableImageButton i10 = i(frameLayout, from, w4.e.f31323K);
        this.f21066g = i10;
        this.f21067h = new com.google.android.material.textfield.s.d(this, w9);
        androidx.appcompat.widget.AppCompatTextView appCompatTextView = new androidx.appcompat.widget.AppCompatTextView(getContext());
        this.f21053W0 = appCompatTextView;
        C(w9);
        B(w9);
        D(w9);
        frameLayout.addView(i10);
        addView(appCompatTextView);
        addView(frameLayout);
        addView(i9);
        textInputLayout.i(bVar);
        addOnAttachStateChangeListener(new com.google.android.material.textfield.s.c());
    }

    private void B(androidx.appcompat.widget.W w9) {
        if (!w9.s(w4.j.f31681c7)) {
            if (w9.s(w4.j.f31509H6)) {
                this.f21070k = J4.c.b(getContext(), w9, w4.j.f31509H6);
            }
            if (w9.s(w4.j.f31518I6)) {
                this.f21071l = com.google.android.material.internal.v.i(w9.k(w4.j.f31518I6, -1), null);
            }
        }
        if (w9.s(w4.j.f31491F6)) {
            U(w9.k(w4.j.f31491F6, 0));
            if (w9.s(w4.j.f31464C6)) {
                Q(w9.p(w4.j.f31464C6));
            }
            O(w9.a(w4.j.f31455B6, true));
        } else if (w9.s(w4.j.f31681c7)) {
            if (w9.s(w4.j.f31690d7)) {
                this.f21070k = J4.c.b(getContext(), w9, w4.j.f31690d7);
            }
            if (w9.s(w4.j.f31699e7)) {
                this.f21071l = com.google.android.material.internal.v.i(w9.k(w4.j.f31699e7, -1), null);
            }
            U(w9.a(w4.j.f31681c7, false) ? 1 : 0);
            Q(w9.p(w4.j.f31663a7));
        }
        T(w9.f(w4.j.f31482E6, getResources().getDimensionPixelSize(w4.AbstractC3367c.f31270W)));
        if (w9.s(w4.j.f31500G6)) {
            X(com.google.android.material.textfield.u.b(w9.k(w4.j.f31500G6, -1)));
        }
    }

    private void C(androidx.appcompat.widget.W w9) {
        if (w9.s(w4.j.f31558N6)) {
            this.f21063d = J4.c.b(getContext(), w9, w4.j.f31558N6);
        }
        if (w9.s(w4.j.f31566O6)) {
            this.f21064e = com.google.android.material.internal.v.i(w9.k(w4.j.f31566O6, -1), null);
        }
        if (w9.s(w4.j.f31550M6)) {
            c0(w9.g(w4.j.f31550M6));
        }
        this.f21061c.setContentDescription(getResources().getText(w4.h.f31399f));
        W.X.x0(this.f21061c, 2);
        this.f21061c.setClickable(false);
        this.f21061c.setPressable(false);
        this.f21061c.setFocusable(false);
    }

    private void D(androidx.appcompat.widget.W w9) {
        this.f21053W0.setVisibility(8);
        this.f21053W0.setId(w4.e.f31330R);
        this.f21053W0.setLayoutParams(new android.widget.LinearLayout.LayoutParams(-2, -2, 80.0f));
        W.X.q0(this.f21053W0, 1);
        q0(w9.n(w4.j.f31834t7, 0));
        if (w9.s(w4.j.f31843u7)) {
            r0(w9.c(w4.j.f31843u7));
        }
        p0(w9.p(w4.j.f31825s7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        android.view.accessibility.AccessibilityManager accessibilityManager;
        X.AbstractC0711c.a aVar = this.f21058a1;
        if (aVar == null || (accessibilityManager = this.f21056Z0) == null) {
            return;
        }
        X.AbstractC0711c.b(accessibilityManager, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.f21058a1 == null || this.f21056Z0 == null || !W.X.S(this)) {
            return;
        }
        X.AbstractC0711c.a(this.f21056Z0, this.f21058a1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0(com.google.android.material.textfield.t tVar) {
        if (this.f21055Y0 == null) {
            return;
        }
        if (tVar.e() != null) {
            this.f21055Y0.setOnFocusChangeListener(tVar.e());
        }
        if (tVar.g() != null) {
            this.f21066g.setOnFocusChangeListener(tVar.g());
        }
    }

    private com.google.android.material.internal.CheckableImageButton i(android.view.ViewGroup viewGroup, android.view.LayoutInflater layoutInflater, int i9) {
        com.google.android.material.internal.CheckableImageButton checkableImageButton = (com.google.android.material.internal.CheckableImageButton) layoutInflater.inflate(w4.g.f31361b, viewGroup, false);
        checkableImageButton.setId(i9);
        com.google.android.material.textfield.u.e(checkableImageButton);
        if (J4.c.g(getContext())) {
            W.AbstractC0701v.d((android.view.ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        return checkableImageButton;
    }

    private void j(int i9) {
        java.util.Iterator it = this.f21069j.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
    }

    private void s0(com.google.android.material.textfield.t tVar) {
        tVar.s();
        this.f21058a1 = tVar.h();
        g();
    }

    private int t(com.google.android.material.textfield.t tVar) {
        int i9 = this.f21067h.f21081c;
        return i9 == 0 ? tVar.d() : i9;
    }

    private void t0(com.google.android.material.textfield.t tVar) {
        M();
        this.f21058a1 = null;
        tVar.u();
    }

    private void u0(boolean z9) {
        if (!z9 || n() == null) {
            com.google.android.material.textfield.u.a(this.f21057a, this.f21066g, this.f21070k, this.f21071l);
            return;
        }
        android.graphics.drawable.Drawable mutate = N.a.r(n()).mutate();
        N.a.n(mutate, this.f21057a.getErrorCurrentTextColors());
        this.f21066g.setImageDrawable(mutate);
    }

    private void v0() {
        this.f21059b.setVisibility((this.f21066g.getVisibility() != 0 || G()) ? 8 : 0);
        setVisibility((F() || G() || ((this.f21075y == null || this.f21054X0) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    private void w0() {
        this.f21061c.setVisibility(s() != null && this.f21057a.N() && this.f21057a.b0() ? 0 : 8);
        v0();
        x0();
        if (A()) {
            return;
        }
        this.f21057a.m0();
    }

    private void y0() {
        int visibility = this.f21053W0.getVisibility();
        int i9 = (this.f21075y == null || this.f21054X0) ? 8 : 0;
        if (visibility != i9) {
            m().q(i9 == 0);
        }
        v0();
        this.f21053W0.setVisibility(i9);
        this.f21057a.m0();
    }

    boolean A() {
        return this.f21068i != 0;
    }

    boolean E() {
        return A() && this.f21066g.isChecked();
    }

    boolean F() {
        return this.f21059b.getVisibility() == 0 && this.f21066g.getVisibility() == 0;
    }

    boolean G() {
        return this.f21061c.getVisibility() == 0;
    }

    void H(boolean z9) {
        this.f21054X0 = z9;
        y0();
    }

    void I() {
        w0();
        K();
        J();
        if (m().t()) {
            u0(this.f21057a.b0());
        }
    }

    void J() {
        com.google.android.material.textfield.u.d(this.f21057a, this.f21066g, this.f21070k);
    }

    void K() {
        com.google.android.material.textfield.u.d(this.f21057a, this.f21061c, this.f21063d);
    }

    void L(boolean z9) {
        boolean z10;
        boolean isActivated;
        boolean isChecked;
        com.google.android.material.textfield.t m9 = m();
        boolean z11 = true;
        if (!m9.l() || (isChecked = this.f21066g.isChecked()) == m9.m()) {
            z10 = false;
        } else {
            this.f21066g.setChecked(!isChecked);
            z10 = true;
        }
        if (!m9.j() || (isActivated = this.f21066g.isActivated()) == m9.k()) {
            z11 = z10;
        } else {
            N(!isActivated);
        }
        if (z9 || z11) {
            J();
        }
    }

    void N(boolean z9) {
        this.f21066g.setActivated(z9);
    }

    void O(boolean z9) {
        this.f21066g.setCheckable(z9);
    }

    void P(int i9) {
        Q(i9 != 0 ? getResources().getText(i9) : null);
    }

    void Q(java.lang.CharSequence charSequence) {
        if (l() != charSequence) {
            this.f21066g.setContentDescription(charSequence);
        }
    }

    void R(int i9) {
        S(i9 != 0 ? o.AbstractC3024a.b(getContext(), i9) : null);
    }

    void S(android.graphics.drawable.Drawable drawable) {
        this.f21066g.setImageDrawable(drawable);
        if (drawable != null) {
            com.google.android.material.textfield.u.a(this.f21057a, this.f21066g, this.f21070k, this.f21071l);
            J();
        }
    }

    void T(int i9) {
        if (i9 < 0) {
            throw new java.lang.IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i9 != this.f21072v) {
            this.f21072v = i9;
            com.google.android.material.textfield.u.g(this.f21066g, i9);
            com.google.android.material.textfield.u.g(this.f21061c, i9);
        }
    }

    void U(int i9) {
        if (this.f21068i == i9) {
            return;
        }
        t0(m());
        int i10 = this.f21068i;
        this.f21068i = i9;
        j(i10);
        a0(i9 != 0);
        com.google.android.material.textfield.t m9 = m();
        R(t(m9));
        P(m9.c());
        O(m9.l());
        if (!m9.i(this.f21057a.getBoxBackgroundMode())) {
            throw new java.lang.IllegalStateException("The current box background mode " + this.f21057a.getBoxBackgroundMode() + " is not supported by the end icon mode " + i9);
        }
        s0(m9);
        V(m9.f());
        android.widget.EditText editText = this.f21055Y0;
        if (editText != null) {
            m9.n(editText);
            h0(m9);
        }
        com.google.android.material.textfield.u.a(this.f21057a, this.f21066g, this.f21070k, this.f21071l);
        L(true);
    }

    void V(android.view.View.OnClickListener onClickListener) {
        com.google.android.material.textfield.u.h(this.f21066g, onClickListener, this.f21074x);
    }

    void W(android.view.View.OnLongClickListener onLongClickListener) {
        this.f21074x = onLongClickListener;
        com.google.android.material.textfield.u.i(this.f21066g, onLongClickListener);
    }

    void X(android.widget.ImageView.ScaleType scaleType) {
        this.f21073w = scaleType;
        com.google.android.material.textfield.u.j(this.f21066g, scaleType);
        com.google.android.material.textfield.u.j(this.f21061c, scaleType);
    }

    void Y(android.content.res.ColorStateList colorStateList) {
        if (this.f21070k != colorStateList) {
            this.f21070k = colorStateList;
            com.google.android.material.textfield.u.a(this.f21057a, this.f21066g, colorStateList, this.f21071l);
        }
    }

    void Z(android.graphics.PorterDuff.Mode mode) {
        if (this.f21071l != mode) {
            this.f21071l = mode;
            com.google.android.material.textfield.u.a(this.f21057a, this.f21066g, this.f21070k, mode);
        }
    }

    void a0(boolean z9) {
        if (F() != z9) {
            this.f21066g.setVisibility(z9 ? 0 : 8);
            v0();
            x0();
            this.f21057a.m0();
        }
    }

    void b0(int i9) {
        c0(i9 != 0 ? o.AbstractC3024a.b(getContext(), i9) : null);
        K();
    }

    void c0(android.graphics.drawable.Drawable drawable) {
        this.f21061c.setImageDrawable(drawable);
        w0();
        com.google.android.material.textfield.u.a(this.f21057a, this.f21061c, this.f21063d, this.f21064e);
    }

    void d0(android.view.View.OnClickListener onClickListener) {
        com.google.android.material.textfield.u.h(this.f21061c, onClickListener, this.f21065f);
    }

    void e0(android.view.View.OnLongClickListener onLongClickListener) {
        this.f21065f = onLongClickListener;
        com.google.android.material.textfield.u.i(this.f21061c, onLongClickListener);
    }

    void f0(android.content.res.ColorStateList colorStateList) {
        if (this.f21063d != colorStateList) {
            this.f21063d = colorStateList;
            com.google.android.material.textfield.u.a(this.f21057a, this.f21061c, colorStateList, this.f21064e);
        }
    }

    void g0(android.graphics.PorterDuff.Mode mode) {
        if (this.f21064e != mode) {
            this.f21064e = mode;
            com.google.android.material.textfield.u.a(this.f21057a, this.f21061c, this.f21063d, mode);
        }
    }

    void h() {
        this.f21066g.performClick();
        this.f21066g.jumpDrawablesToCurrentState();
    }

    void i0(int i9) {
        j0(i9 != 0 ? getResources().getText(i9) : null);
    }

    void j0(java.lang.CharSequence charSequence) {
        this.f21066g.setContentDescription(charSequence);
    }

    com.google.android.material.internal.CheckableImageButton k() {
        if (G()) {
            return this.f21061c;
        }
        if (A() && F()) {
            return this.f21066g;
        }
        return null;
    }

    void k0(int i9) {
        l0(i9 != 0 ? o.AbstractC3024a.b(getContext(), i9) : null);
    }

    java.lang.CharSequence l() {
        return this.f21066g.getContentDescription();
    }

    void l0(android.graphics.drawable.Drawable drawable) {
        this.f21066g.setImageDrawable(drawable);
    }

    com.google.android.material.textfield.t m() {
        return this.f21067h.c(this.f21068i);
    }

    void m0(boolean z9) {
        if (z9 && this.f21068i != 1) {
            U(1);
        } else {
            if (z9) {
                return;
            }
            U(0);
        }
    }

    android.graphics.drawable.Drawable n() {
        return this.f21066g.getDrawable();
    }

    void n0(android.content.res.ColorStateList colorStateList) {
        this.f21070k = colorStateList;
        com.google.android.material.textfield.u.a(this.f21057a, this.f21066g, colorStateList, this.f21071l);
    }

    int o() {
        return this.f21072v;
    }

    void o0(android.graphics.PorterDuff.Mode mode) {
        this.f21071l = mode;
        com.google.android.material.textfield.u.a(this.f21057a, this.f21066g, this.f21070k, mode);
    }

    int p() {
        return this.f21068i;
    }

    void p0(java.lang.CharSequence charSequence) {
        this.f21075y = android.text.TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f21053W0.setText(charSequence);
        y0();
    }

    android.widget.ImageView.ScaleType q() {
        return this.f21073w;
    }

    void q0(int i9) {
        androidx.core.widget.i.o(this.f21053W0, i9);
    }

    com.google.android.material.internal.CheckableImageButton r() {
        return this.f21066g;
    }

    void r0(android.content.res.ColorStateList colorStateList) {
        this.f21053W0.setTextColor(colorStateList);
    }

    android.graphics.drawable.Drawable s() {
        return this.f21061c.getDrawable();
    }

    java.lang.CharSequence u() {
        return this.f21066g.getContentDescription();
    }

    android.graphics.drawable.Drawable v() {
        return this.f21066g.getDrawable();
    }

    java.lang.CharSequence w() {
        return this.f21075y;
    }

    android.content.res.ColorStateList x() {
        return this.f21053W0.getTextColors();
    }

    void x0() {
        if (this.f21057a.f20966d == null) {
            return;
        }
        W.X.C0(this.f21053W0, getContext().getResources().getDimensionPixelSize(w4.AbstractC3367c.f31253F), this.f21057a.f20966d.getPaddingTop(), (F() || G()) ? 0 : W.X.G(this.f21057a.f20966d), this.f21057a.f20966d.getPaddingBottom());
    }

    int y() {
        return W.X.G(this) + W.X.G(this.f21053W0) + ((F() || G()) ? this.f21066g.getMeasuredWidth() + W.AbstractC0701v.b((android.view.ViewGroup.MarginLayoutParams) this.f21066g.getLayoutParams()) : 0);
    }

    android.widget.TextView z() {
        return this.f21053W0;
    }
}
