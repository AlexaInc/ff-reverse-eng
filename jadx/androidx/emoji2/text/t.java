package androidx.emoji2.text;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import androidx.core.text.PrecomputedTextCompat;
import j$.util.stream.IntStream;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class t implements Spannable {

    /* renamed from: a, reason: collision with root package name */
    private boolean f6840a = false;

    /* renamed from: b, reason: collision with root package name */
    private Spannable f6841b;

    private static class a {
        static IntStream a(CharSequence charSequence) {
            IntStream convert;
            convert = IntStream.VivifiedWrapper.convert(charSequence.chars());
            return convert;
        }

        static IntStream b(CharSequence charSequence) {
            IntStream convert;
            convert = IntStream.VivifiedWrapper.convert(charSequence.codePoints());
            return convert;
        }
    }

    static class b {
        b() {
        }

        boolean a(CharSequence charSequence) {
            return charSequence instanceof PrecomputedTextCompat;
        }
    }

    static class c extends b {
        c() {
        }

        @Override // androidx.emoji2.text.t.b
        boolean a(CharSequence charSequence) {
            return U.b.a(charSequence) || (charSequence instanceof PrecomputedTextCompat);
        }
    }

    t(Spannable spannable) {
        this.f6841b = spannable;
    }

    private void a() {
        Spannable spannable = this.f6841b;
        if (!this.f6840a && c().a(spannable)) {
            this.f6841b = new SpannableString(spannable);
        }
        this.f6840a = true;
    }

    static b c() {
        return Build.VERSION.SDK_INT < 28 ? new b() : new c();
    }

    Spannable b() {
        return this.f6841b;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i5) {
        return this.f6841b.charAt(i5);
    }

    @Override // java.lang.CharSequence
    public /* synthetic */ java.util.stream.IntStream chars() {
        return IntStream.Wrapper.convert(chars());
    }

    @Override // java.lang.CharSequence
    public /* synthetic */ java.util.stream.IntStream codePoints() {
        return IntStream.Wrapper.convert(codePoints());
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f6841b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f6841b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f6841b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public Object[] getSpans(int i5, int i6, Class cls) {
        return this.f6841b.getSpans(i5, i6, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f6841b.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i5, int i6, Class cls) {
        return this.f6841b.nextSpanTransition(i5, i6, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        a();
        this.f6841b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i5, int i6, int i7) {
        a();
        this.f6841b.setSpan(obj, i5, i6, i7);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i5, int i6) {
        return this.f6841b.subSequence(i5, i6);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f6841b.toString();
    }

    @Override // java.lang.CharSequence
    public IntStream chars() {
        return a.a(this.f6841b);
    }

    @Override // java.lang.CharSequence
    public IntStream codePoints() {
        return a.b(this.f6841b);
    }

    t(CharSequence charSequence) {
        this.f6841b = new SpannableString(charSequence);
    }
}
