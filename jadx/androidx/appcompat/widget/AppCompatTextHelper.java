package androidx.appcompat.widget;

import L.h;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class AppCompatTextHelper {

    /* renamed from: a, reason: collision with root package name */
    private final TextView f4801a;

    /* renamed from: b, reason: collision with root package name */
    private U f4802b;

    /* renamed from: c, reason: collision with root package name */
    private U f4803c;

    /* renamed from: d, reason: collision with root package name */
    private U f4804d;

    /* renamed from: e, reason: collision with root package name */
    private U f4805e;

    /* renamed from: f, reason: collision with root package name */
    private U f4806f;

    /* renamed from: g, reason: collision with root package name */
    private U f4807g;

    /* renamed from: h, reason: collision with root package name */
    private U f4808h;

    /* renamed from: i, reason: collision with root package name */
    private final C0467x f4809i;

    /* renamed from: j, reason: collision with root package name */
    private int f4810j = 0;

    /* renamed from: k, reason: collision with root package name */
    private int f4811k = -1;

    /* renamed from: l, reason: collision with root package name */
    private Typeface f4812l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f4813m;

    class a extends h.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f4814a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4815b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ WeakReference f4816c;

        a(int i5, int i6, WeakReference weakReference) {
            this.f4814a = i5;
            this.f4815b = i6;
            this.f4816c = weakReference;
        }

        @Override // L.h.e
        public void f(int i5) {
        }

        @Override // L.h.e
        public void g(Typeface typeface) {
            int i5;
            if (Build.VERSION.SDK_INT >= 28 && (i5 = this.f4814a) != -1) {
                typeface = f.a(typeface, i5, (this.f4815b & 2) != 0);
            }
            AppCompatTextHelper.this.n(this.f4816c, typeface);
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextView f4818a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Typeface f4819b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f4820c;

        b(TextView textView, Typeface typeface, int i5) {
            this.f4818a = textView;
            this.f4819b = typeface;
            this.f4820c = i5;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f4818a.setTypeface(this.f4819b, this.f4820c);
        }
    }

    static class c {
        static Locale a(String str) {
            return Locale.forLanguageTag(str);
        }
    }

    static class d {
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        static void b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    static class e {
        static int a(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        static void b(TextView textView, int i5, int i6, int i7, int i8) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i5, i6, i7, i8);
        }

        static void c(TextView textView, int[] iArr, int i5) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i5);
        }

        static boolean d(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    static class f {
        static Typeface a(Typeface typeface, int i5, boolean z5) {
            return Typeface.create(typeface, i5, z5);
        }
    }

    AppCompatTextHelper(TextView textView) {
        this.f4801a = textView;
        this.f4809i = new C0467x(textView);
    }

    private void B(int i5, float f5) {
        this.f4809i.t(i5, f5);
    }

    private void C(Context context, W w5) {
        String o5;
        this.f4810j = w5.k(n.j.f22198V2, this.f4810j);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 28) {
            int k5 = w5.k(n.j.f22219a3, -1);
            this.f4811k = k5;
            if (k5 != -1) {
                this.f4810j &= 2;
            }
        }
        if (!w5.s(n.j.f22214Z2) && !w5.s(n.j.f22224b3)) {
            if (w5.s(n.j.f22194U2)) {
                this.f4813m = false;
                int k6 = w5.k(n.j.f22194U2, 1);
                if (k6 == 1) {
                    this.f4812l = Typeface.SANS_SERIF;
                    return;
                } else if (k6 == 2) {
                    this.f4812l = Typeface.SERIF;
                    return;
                } else {
                    if (k6 != 3) {
                        return;
                    }
                    this.f4812l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f4812l = null;
        int i6 = w5.s(n.j.f22224b3) ? n.j.f22224b3 : n.j.f22214Z2;
        int i7 = this.f4811k;
        int i8 = this.f4810j;
        if (!context.isRestricted()) {
            try {
                Typeface j5 = w5.j(i6, this.f4810j, new a(i7, i8, new WeakReference(this.f4801a)));
                if (j5 != null) {
                    if (i5 < 28 || this.f4811k == -1) {
                        this.f4812l = j5;
                    } else {
                        this.f4812l = f.a(Typeface.create(j5, 0), this.f4811k, (this.f4810j & 2) != 0);
                    }
                }
                this.f4813m = this.f4812l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f4812l != null || (o5 = w5.o(i6)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f4811k == -1) {
            this.f4812l = Typeface.create(o5, this.f4810j);
        } else {
            this.f4812l = f.a(Typeface.create(o5, 0), this.f4811k, (this.f4810j & 2) != 0);
        }
    }

    private void a(Drawable drawable, U u5) {
        if (drawable == null || u5 == null) {
            return;
        }
        C0452h.i(drawable, u5, this.f4801a.getDrawableState());
    }

    private static U d(Context context, C0452h c0452h, int i5) {
        ColorStateList f5 = c0452h.f(context, i5);
        if (f5 == null) {
            return null;
        }
        U u5 = new U();
        u5.f5174d = true;
        u5.f5171a = f5;
        return u5;
    }

    private void y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] compoundDrawablesRelative = this.f4801a.getCompoundDrawablesRelative();
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            TextView textView = this.f4801a;
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative2 = this.f4801a.getCompoundDrawablesRelative();
        Drawable drawable7 = compoundDrawablesRelative2[0];
        if (drawable7 != null || compoundDrawablesRelative2[2] != null) {
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            this.f4801a.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, compoundDrawablesRelative2[2], drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.f4801a.getCompoundDrawables();
        TextView textView2 = this.f4801a;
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
        U u5 = this.f4808h;
        this.f4802b = u5;
        this.f4803c = u5;
        this.f4804d = u5;
        this.f4805e = u5;
        this.f4806f = u5;
        this.f4807g = u5;
    }

    void A(int i5, float f5) {
        if (h0.f5278c || l()) {
            return;
        }
        B(i5, f5);
    }

    void b() {
        if (this.f4802b != null || this.f4803c != null || this.f4804d != null || this.f4805e != null) {
            Drawable[] compoundDrawables = this.f4801a.getCompoundDrawables();
            a(compoundDrawables[0], this.f4802b);
            a(compoundDrawables[1], this.f4803c);
            a(compoundDrawables[2], this.f4804d);
            a(compoundDrawables[3], this.f4805e);
        }
        if (this.f4806f == null && this.f4807g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.f4801a.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f4806f);
        a(compoundDrawablesRelative[2], this.f4807g);
    }

    void c() {
        this.f4809i.a();
    }

    int e() {
        return this.f4809i.f();
    }

    int f() {
        return this.f4809i.g();
    }

    int g() {
        return this.f4809i.h();
    }

    int[] h() {
        return this.f4809i.i();
    }

    int i() {
        return this.f4809i.j();
    }

    ColorStateList j() {
        U u5 = this.f4808h;
        if (u5 != null) {
            return u5.f5171a;
        }
        return null;
    }

    PorterDuff.Mode k() {
        U u5 = this.f4808h;
        if (u5 != null) {
            return u5.f5172b;
        }
        return null;
    }

    boolean l() {
        return this.f4809i.n();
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

    void n(WeakReference weakReference, Typeface typeface) {
        if (this.f4813m) {
            this.f4812l = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new b(textView, typeface, this.f4810j));
                } else {
                    textView.setTypeface(typeface, this.f4810j);
                }
            }
        }
    }

    void o(boolean z5, int i5, int i6, int i7, int i8) {
        if (h0.f5278c) {
            return;
        }
        c();
    }

    void p() {
        b();
    }

    void q(Context context, int i5) {
        String o5;
        ColorStateList c5;
        ColorStateList c6;
        ColorStateList c7;
        W t5 = W.t(context, i5, n.j.f22184S2);
        if (t5.s(n.j.f22234d3)) {
            s(t5.a(n.j.f22234d3, false));
        }
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 23) {
            if (t5.s(n.j.f22202W2) && (c7 = t5.c(n.j.f22202W2)) != null) {
                this.f4801a.setTextColor(c7);
            }
            if (t5.s(n.j.f22210Y2) && (c6 = t5.c(n.j.f22210Y2)) != null) {
                this.f4801a.setLinkTextColor(c6);
            }
            if (t5.s(n.j.f22206X2) && (c5 = t5.c(n.j.f22206X2)) != null) {
                this.f4801a.setHintTextColor(c5);
            }
        }
        if (t5.s(n.j.f22189T2) && t5.f(n.j.f22189T2, -1) == 0) {
            this.f4801a.setTextSize(0, 0.0f);
        }
        C(context, t5);
        if (i6 >= 26 && t5.s(n.j.f22229c3) && (o5 = t5.o(n.j.f22229c3)) != null) {
            e.d(this.f4801a, o5);
        }
        t5.x();
        Typeface typeface = this.f4812l;
        if (typeface != null) {
            this.f4801a.setTypeface(typeface, this.f4810j);
        }
    }

    void r(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        Z.c.f(editorInfo, textView.getText());
    }

    void s(boolean z5) {
        this.f4801a.setAllCaps(z5);
    }

    void t(int i5, int i6, int i7, int i8) {
        this.f4809i.p(i5, i6, i7, i8);
    }

    void u(int[] iArr, int i5) {
        this.f4809i.q(iArr, i5);
    }

    void v(int i5) {
        this.f4809i.r(i5);
    }

    void w(ColorStateList colorStateList) {
        if (this.f4808h == null) {
            this.f4808h = new U();
        }
        U u5 = this.f4808h;
        u5.f5171a = colorStateList;
        u5.f5174d = colorStateList != null;
        z();
    }

    void x(PorterDuff.Mode mode) {
        if (this.f4808h == null) {
            this.f4808h = new U();
        }
        U u5 = this.f4808h;
        u5.f5172b = mode;
        u5.f5173c = mode != null;
        z();
    }
}
