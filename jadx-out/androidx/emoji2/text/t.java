package androidx.emoji2.text;

/* loaded from: /home/user/ff_apk/classes.dex */
class t implements android.text.Spannable {

    /* renamed from: a, reason: collision with root package name */
    private boolean f9806a = false;

    /* renamed from: b, reason: collision with root package name */
    private android.text.Spannable f9807b;

    private static class a {
        static j$.util.stream.IntStream a(java.lang.CharSequence charSequence) {
            j$.util.stream.IntStream convert;
            convert = j$.util.stream.IntStream.VivifiedWrapper.convert(charSequence.chars());
            return convert;
        }

        static j$.util.stream.IntStream b(java.lang.CharSequence charSequence) {
            j$.util.stream.IntStream convert;
            convert = j$.util.stream.IntStream.VivifiedWrapper.convert(charSequence.codePoints());
            return convert;
        }
    }

    static class b {
        b() {
        }

        boolean a(java.lang.CharSequence charSequence) {
            return charSequence instanceof androidx.core.text.PrecomputedTextCompat;
        }
    }

    static class c extends androidx.emoji2.text.t.b {
        c() {
        }

        @Override // androidx.emoji2.text.t.b
        boolean a(java.lang.CharSequence charSequence) {
            return U.b.a(charSequence) || (charSequence instanceof androidx.core.text.PrecomputedTextCompat);
        }
    }

    t(android.text.Spannable spannable) {
        this.f9807b = spannable;
    }

    private void a() {
        android.text.Spannable spannable = this.f9807b;
        if (!this.f9806a && c().a(spannable)) {
            this.f9807b = new android.text.SpannableString(spannable);
        }
        this.f9806a = true;
    }

    static androidx.emoji2.text.t.b c() {
        return android.os.Build.VERSION.SDK_INT < 28 ? new androidx.emoji2.text.t.b() : new androidx.emoji2.text.t.c();
    }

    android.text.Spannable b() {
        return this.f9807b;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i9) {
        return this.f9807b.charAt(i9);
    }

    @Override // java.lang.CharSequence
    public /* synthetic */ java.util.stream.IntStream chars() {
        return j$.util.stream.IntStream.Wrapper.convert(chars());
    }

    @Override // java.lang.CharSequence
    public /* synthetic */ java.util.stream.IntStream codePoints() {
        return j$.util.stream.IntStream.Wrapper.convert(codePoints());
    }

    @Override // android.text.Spanned
    public int getSpanEnd(java.lang.Object obj) {
        return this.f9807b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(java.lang.Object obj) {
        return this.f9807b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(java.lang.Object obj) {
        return this.f9807b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public java.lang.Object[] getSpans(int i9, int i10, java.lang.Class cls) {
        return this.f9807b.getSpans(i9, i10, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f9807b.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i9, int i10, java.lang.Class cls) {
        return this.f9807b.nextSpanTransition(i9, i10, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(java.lang.Object obj) {
        a();
        this.f9807b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public void setSpan(java.lang.Object obj, int i9, int i10, int i11) {
        a();
        this.f9807b.setSpan(obj, i9, i10, i11);
    }

    @Override // java.lang.CharSequence
    public java.lang.CharSequence subSequence(int i9, int i10) {
        return this.f9807b.subSequence(i9, i10);
    }

    @Override // java.lang.CharSequence
    public java.lang.String toString() {
        return this.f9807b.toString();
    }

    @Override // java.lang.CharSequence
    public j$.util.stream.IntStream chars() {
        return androidx.emoji2.text.t.a.a(this.f9807b);
    }

    @Override // java.lang.CharSequence
    public j$.util.stream.IntStream codePoints() {
        return androidx.emoji2.text.t.a.b(this.f9807b);
    }

    t(java.lang.CharSequence charSequence) {
        this.f9807b = new android.text.SpannableString(charSequence);
    }
}
