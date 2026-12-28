package androidx.emoji2.text;

import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class j extends ReplacementSpan {

    /* renamed from: b, reason: collision with root package name */
    private final p f6805b;

    /* renamed from: a, reason: collision with root package name */
    private final Paint.FontMetricsInt f6804a = new Paint.FontMetricsInt();

    /* renamed from: c, reason: collision with root package name */
    private short f6806c = -1;

    /* renamed from: d, reason: collision with root package name */
    private short f6807d = -1;

    /* renamed from: e, reason: collision with root package name */
    private float f6808e = 1.0f;

    j(p pVar) {
        V.g.h(pVar, "rasterizer cannot be null");
        this.f6805b = pVar;
    }

    public final p a() {
        return this.f6805b;
    }

    final int b() {
        return this.f6806c;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i5, int i6, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f6804a);
        Paint.FontMetricsInt fontMetricsInt2 = this.f6804a;
        this.f6808e = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.f6805b.e();
        this.f6807d = (short) (this.f6805b.e() * this.f6808e);
        short i7 = (short) (this.f6805b.i() * this.f6808e);
        this.f6806c = i7;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f6804a;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return i7;
    }
}
