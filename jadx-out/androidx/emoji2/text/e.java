package androidx.emoji2.text;

/* loaded from: /home/user/ff_apk/classes.dex */
class e implements androidx.emoji2.text.f.e {

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.ThreadLocal f9715b = new java.lang.ThreadLocal();

    /* renamed from: a, reason: collision with root package name */
    private final android.text.TextPaint f9716a;

    e() {
        android.text.TextPaint textPaint = new android.text.TextPaint();
        this.f9716a = textPaint;
        textPaint.setTextSize(10.0f);
    }

    private static java.lang.StringBuilder b() {
        java.lang.ThreadLocal threadLocal = f9715b;
        if (threadLocal.get() == null) {
            threadLocal.set(new java.lang.StringBuilder());
        }
        return (java.lang.StringBuilder) threadLocal.get();
    }

    @Override // androidx.emoji2.text.f.e
    public boolean a(java.lang.CharSequence charSequence, int i9, int i10, int i11) {
        int i12 = android.os.Build.VERSION.SDK_INT;
        if (i12 < 23 && i11 > i12) {
            return false;
        }
        java.lang.StringBuilder b9 = b();
        b9.setLength(0);
        while (i9 < i10) {
            b9.append(charSequence.charAt(i9));
            i9++;
        }
        return M.c.a(this.f9716a, b9.toString());
    }
}
