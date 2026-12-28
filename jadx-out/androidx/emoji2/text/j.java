package androidx.emoji2.text;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class j extends android.text.style.ReplacementSpan {

    /* renamed from: b, reason: collision with root package name */
    private final androidx.emoji2.text.p f9771b;

    /* renamed from: a, reason: collision with root package name */
    private final android.graphics.Paint.FontMetricsInt f9770a = new android.graphics.Paint.FontMetricsInt();

    /* renamed from: c, reason: collision with root package name */
    private short f9772c = -1;

    /* renamed from: d, reason: collision with root package name */
    private short f9773d = -1;

    /* renamed from: e, reason: collision with root package name */
    private float f9774e = 1.0f;

    j(androidx.emoji2.text.p pVar) {
        V.g.h(pVar, "rasterizer cannot be null");
        this.f9771b = pVar;
    }

    public final androidx.emoji2.text.p a() {
        return this.f9771b;
    }

    final int b() {
        return this.f9772c;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(android.graphics.Paint paint, java.lang.CharSequence charSequence, int i9, int i10, android.graphics.Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f9770a);
        android.graphics.Paint.FontMetricsInt fontMetricsInt2 = this.f9770a;
        this.f9774e = (java.lang.Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.f9771b.e();
        this.f9773d = (short) (this.f9771b.e() * this.f9774e);
        short i11 = (short) (this.f9771b.i() * this.f9774e);
        this.f9772c = i11;
        if (fontMetricsInt != null) {
            android.graphics.Paint.FontMetricsInt fontMetricsInt3 = this.f9770a;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return i11;
    }
}
