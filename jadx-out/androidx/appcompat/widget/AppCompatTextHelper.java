package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
class AppCompatTextHelper {

    /* renamed from: a, reason: collision with root package name */
    private final android.widget.TextView f7744a;

    /* renamed from: b, reason: collision with root package name */
    private androidx.appcompat.widget.U f7745b;

    /* renamed from: c, reason: collision with root package name */
    private androidx.appcompat.widget.U f7746c;

    /* renamed from: d, reason: collision with root package name */
    private androidx.appcompat.widget.U f7747d;

    /* renamed from: e, reason: collision with root package name */
    private androidx.appcompat.widget.U f7748e;

    /* renamed from: f, reason: collision with root package name */
    private androidx.appcompat.widget.U f7749f;

    /* renamed from: g, reason: collision with root package name */
    private androidx.appcompat.widget.U f7750g;

    /* renamed from: h, reason: collision with root package name */
    private androidx.appcompat.widget.U f7751h;

    /* renamed from: i, reason: collision with root package name */
    private final androidx.appcompat.widget.C0805x f7752i;

    /* renamed from: j, reason: collision with root package name */
    private int f7753j = 0;

    /* renamed from: k, reason: collision with root package name */
    private int f7754k = -1;

    /* renamed from: l, reason: collision with root package name */
    private android.graphics.Typeface f7755l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f7756m;

    class a extends L.h.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f7757a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f7758b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ java.lang.ref.WeakReference f7759c;

        a(int i9, int i10, java.lang.ref.WeakReference weakReference) {
            this.f7757a = i9;
            this.f7758b = i10;
            this.f7759c = weakReference;
        }

        @Override // L.h.e
        public void f(int i9) {
        }

        @Override // L.h.e
        public void g(android.graphics.Typeface typeface) {
            int i9;
            if (android.os.Build.VERSION.SDK_INT >= 28 && (i9 = this.f7757a) != -1) {
                typeface = androidx.appcompat.widget.AppCompatTextHelper.f.a(typeface, i9, (this.f7758b & 2) != 0);
            }
            androidx.appcompat.widget.AppCompatTextHelper.this.n(this.f7759c, typeface);
        }
    }

    class b implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ android.widget.TextView f7761a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ android.graphics.Typeface f7762b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f7763c;

        b(android.widget.TextView textView, android.graphics.Typeface typeface, int i9) {
            this.f7761a = textView;
            this.f7762b = typeface;
            this.f7763c = i9;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f7761a.setTypeface(this.f7762b, this.f7763c);
        }
    }

    static class c {
        static java.util.Locale a(java.lang.String str) {
            return java.util.Locale.forLanguageTag(str);
        }
    }

    static class d {
        static android.os.LocaleList a(java.lang.String str) {
            return android.os.LocaleList.forLanguageTags(str);
        }

        static void b(android.widget.TextView textView, android.os.LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    static class e {
        static int a(android.widget.TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        static void b(android.widget.TextView textView, int i9, int i10, int i11, int i12) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i9, i10, i11, i12);
        }

        static void c(android.widget.TextView textView, int[] iArr, int i9) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i9);
        }

        static boolean d(android.widget.TextView textView, java.lang.String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    static class f {
        static android.graphics.Typeface a(android.graphics.Typeface typeface, int i9, boolean z9) {
            return android.graphics.Typeface.create(typeface, i9, z9);
        }
    }

    AppCompatTextHelper(android.widget.TextView textView) {
        this.f7744a = textView;
        this.f7752i = new androidx.appcompat.widget.C0805x(textView);
    }

    private void B(int i9, float f9) {
        this.f7752i.t(i9, f9);
    }

    private void C(android.content.Context context, androidx.appcompat.widget.W w9) {
        java.lang.String o9;
        this.f7753j = w9.k(n.j.f29206V2, this.f7753j);
        int i9 = android.os.Build.VERSION.SDK_INT;
        if (i9 >= 28) {
            int k9 = w9.k(n.j.f29227a3, -1);
            this.f7754k = k9;
            if (k9 != -1) {
                this.f7753j &= 2;
            }
        }
        if (!w9.s(n.j.f29222Z2) && !w9.s(n.j.f29232b3)) {
            if (w9.s(n.j.f29202U2)) {
                this.f7756m = false;
                int k10 = w9.k(n.j.f29202U2, 1);
                if (k10 == 1) {
                    this.f7755l = android.graphics.Typeface.SANS_SERIF;
                    return;
                } else if (k10 == 2) {
                    this.f7755l = android.graphics.Typeface.SERIF;
                    return;
                } else {
                    if (k10 != 3) {
                        return;
                    }
                    this.f7755l = android.graphics.Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f7755l = null;
        int i10 = w9.s(n.j.f29232b3) ? n.j.f29232b3 : n.j.f29222Z2;
        int i11 = this.f7754k;
        int i12 = this.f7753j;
        if (!context.isRestricted()) {
            try {
                android.graphics.Typeface j9 = w9.j(i10, this.f7753j, new androidx.appcompat.widget.AppCompatTextHelper.a(i11, i12, new java.lang.ref.WeakReference(this.f7744a)));
                if (j9 != null) {
                    if (i9 < 28 || this.f7754k == -1) {
                        this.f7755l = j9;
                    } else {
                        this.f7755l = androidx.appcompat.widget.AppCompatTextHelper.f.a(android.graphics.Typeface.create(j9, 0), this.f7754k, (this.f7753j & 2) != 0);
                    }
                }
                this.f7756m = this.f7755l == null;
            } catch (android.content.res.Resources.NotFoundException | java.lang.UnsupportedOperationException unused) {
            }
        }
        if (this.f7755l != null || (o9 = w9.o(i10)) == null) {
            return;
        }
        if (android.os.Build.VERSION.SDK_INT < 28 || this.f7754k == -1) {
            this.f7755l = android.graphics.Typeface.create(o9, this.f7753j);
        } else {
            this.f7755l = androidx.appcompat.widget.AppCompatTextHelper.f.a(android.graphics.Typeface.create(o9, 0), this.f7754k, (this.f7753j & 2) != 0);
        }
    }

    private void a(android.graphics.drawable.Drawable drawable, androidx.appcompat.widget.U u9) {
        if (drawable == null || u9 == null) {
            return;
        }
        androidx.appcompat.widget.C0790h.i(drawable, u9, this.f7744a.getDrawableState());
    }

    private static androidx.appcompat.widget.U d(android.content.Context context, androidx.appcompat.widget.C0790h c0790h, int i9) {
        android.content.res.ColorStateList f9 = c0790h.f(context, i9);
        if (f9 == null) {
            return null;
        }
        androidx.appcompat.widget.U u9 = new androidx.appcompat.widget.U();
        u9.f8117d = true;
        u9.f8114a = f9;
        return u9;
    }

    private void y(android.graphics.drawable.Drawable drawable, android.graphics.drawable.Drawable drawable2, android.graphics.drawable.Drawable drawable3, android.graphics.drawable.Drawable drawable4, android.graphics.drawable.Drawable drawable5, android.graphics.drawable.Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            android.graphics.drawable.Drawable[] compoundDrawablesRelative = this.f7744a.getCompoundDrawablesRelative();
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            android.widget.TextView textView = this.f7744a;
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        android.graphics.drawable.Drawable[] compoundDrawablesRelative2 = this.f7744a.getCompoundDrawablesRelative();
        android.graphics.drawable.Drawable drawable7 = compoundDrawablesRelative2[0];
        if (drawable7 != null || compoundDrawablesRelative2[2] != null) {
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            this.f7744a.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, compoundDrawablesRelative2[2], drawable4);
            return;
        }
        android.graphics.drawable.Drawable[] compoundDrawables = this.f7744a.getCompoundDrawables();
        android.widget.TextView textView2 = this.f7744a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    private void z() {
        androidx.appcompat.widget.U u9 = this.f7751h;
        this.f7745b = u9;
        this.f7746c = u9;
        this.f7747d = u9;
        this.f7748e = u9;
        this.f7749f = u9;
        this.f7750g = u9;
    }

    void A(int i9, float f9) {
        if (androidx.appcompat.widget.h0.f8221c || l()) {
            return;
        }
        B(i9, f9);
    }

    void b() {
        if (this.f7745b != null || this.f7746c != null || this.f7747d != null || this.f7748e != null) {
            android.graphics.drawable.Drawable[] compoundDrawables = this.f7744a.getCompoundDrawables();
            a(compoundDrawables[0], this.f7745b);
            a(compoundDrawables[1], this.f7746c);
            a(compoundDrawables[2], this.f7747d);
            a(compoundDrawables[3], this.f7748e);
        }
        if (this.f7749f == null && this.f7750g == null) {
            return;
        }
        android.graphics.drawable.Drawable[] compoundDrawablesRelative = this.f7744a.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f7749f);
        a(compoundDrawablesRelative[2], this.f7750g);
    }

    void c() {
        this.f7752i.a();
    }

    int e() {
        return this.f7752i.f();
    }

    int f() {
        return this.f7752i.g();
    }

    int g() {
        return this.f7752i.h();
    }

    int[] h() {
        return this.f7752i.i();
    }

    int i() {
        return this.f7752i.j();
    }

    android.content.res.ColorStateList j() {
        androidx.appcompat.widget.U u9 = this.f7751h;
        if (u9 != null) {
            return u9.f8114a;
        }
        return null;
    }

    android.graphics.PorterDuff.Mode k() {
        androidx.appcompat.widget.U u9 = this.f7751h;
        if (u9 != null) {
            return u9.f8115b;
        }
        return null;
    }

    boolean l() {
        return this.f7752i.n();
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0208  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void m(android.util.AttributeSet r21, int r22) {
        /*
            Method dump skipped, instructions count: 873
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatTextHelper.m(android.util.AttributeSet, int):void");
    }

    void n(java.lang.ref.WeakReference weakReference, android.graphics.Typeface typeface) {
        if (this.f7756m) {
            this.f7755l = typeface;
            android.widget.TextView textView = (android.widget.TextView) weakReference.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new androidx.appcompat.widget.AppCompatTextHelper.b(textView, typeface, this.f7753j));
                } else {
                    textView.setTypeface(typeface, this.f7753j);
                }
            }
        }
    }

    void o(boolean z9, int i9, int i10, int i11, int i12) {
        if (androidx.appcompat.widget.h0.f8221c) {
            return;
        }
        c();
    }

    void p() {
        b();
    }

    void q(android.content.Context context, int i9) {
        java.lang.String o9;
        android.content.res.ColorStateList c9;
        android.content.res.ColorStateList c10;
        android.content.res.ColorStateList c11;
        androidx.appcompat.widget.W t9 = androidx.appcompat.widget.W.t(context, i9, n.j.f29192S2);
        if (t9.s(n.j.f29242d3)) {
            s(t9.a(n.j.f29242d3, false));
        }
        int i10 = android.os.Build.VERSION.SDK_INT;
        if (i10 < 23) {
            if (t9.s(n.j.f29210W2) && (c11 = t9.c(n.j.f29210W2)) != null) {
                this.f7744a.setTextColor(c11);
            }
            if (t9.s(n.j.f29218Y2) && (c10 = t9.c(n.j.f29218Y2)) != null) {
                this.f7744a.setLinkTextColor(c10);
            }
            if (t9.s(n.j.f29214X2) && (c9 = t9.c(n.j.f29214X2)) != null) {
                this.f7744a.setHintTextColor(c9);
            }
        }
        if (t9.s(n.j.f29197T2) && t9.f(n.j.f29197T2, -1) == 0) {
            this.f7744a.setTextSize(0, 0.0f);
        }
        C(context, t9);
        if (i10 >= 26 && t9.s(n.j.f29237c3) && (o9 = t9.o(n.j.f29237c3)) != null) {
            androidx.appcompat.widget.AppCompatTextHelper.e.d(this.f7744a, o9);
        }
        t9.x();
        android.graphics.Typeface typeface = this.f7755l;
        if (typeface != null) {
            this.f7744a.setTypeface(typeface, this.f7753j);
        }
    }

    void r(android.widget.TextView textView, android.view.inputmethod.InputConnection inputConnection, android.view.inputmethod.EditorInfo editorInfo) {
        if (android.os.Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        Z.c.f(editorInfo, textView.getText());
    }

    void s(boolean z9) {
        this.f7744a.setAllCaps(z9);
    }

    void t(int i9, int i10, int i11, int i12) {
        this.f7752i.p(i9, i10, i11, i12);
    }

    void u(int[] iArr, int i9) {
        this.f7752i.q(iArr, i9);
    }

    void v(int i9) {
        this.f7752i.r(i9);
    }

    void w(android.content.res.ColorStateList colorStateList) {
        if (this.f7751h == null) {
            this.f7751h = new androidx.appcompat.widget.U();
        }
        androidx.appcompat.widget.U u9 = this.f7751h;
        u9.f8114a = colorStateList;
        u9.f8117d = colorStateList != null;
        z();
    }

    void x(android.graphics.PorterDuff.Mode mode) {
        if (this.f7751h == null) {
            this.f7751h = new androidx.appcompat.widget.U();
        }
        androidx.appcompat.widget.U u9 = this.f7751h;
        u9.f8115b = mode;
        u9.f8116c = mode != null;
        z();
    }
}
