package androidx.emoji2.text;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class q extends androidx.emoji2.text.j {

    /* renamed from: g, reason: collision with root package name */
    private static android.graphics.Paint f9804g;

    /* renamed from: f, reason: collision with root package name */
    private android.text.TextPaint f9805f;

    public q(androidx.emoji2.text.p pVar) {
        super(pVar);
    }

    private android.text.TextPaint c(java.lang.CharSequence charSequence, int i9, int i10, android.graphics.Paint paint) {
        if (!(charSequence instanceof android.text.Spanned)) {
            if (paint instanceof android.text.TextPaint) {
                return (android.text.TextPaint) paint;
            }
            return null;
        }
        android.text.style.CharacterStyle[] characterStyleArr = (android.text.style.CharacterStyle[]) ((android.text.Spanned) charSequence).getSpans(i9, i10, android.text.style.CharacterStyle.class);
        if (characterStyleArr.length != 0) {
            if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                android.text.TextPaint textPaint = this.f9805f;
                if (textPaint == null) {
                    textPaint = new android.text.TextPaint();
                    this.f9805f = textPaint;
                }
                textPaint.set(paint);
                for (android.text.style.CharacterStyle characterStyle : characterStyleArr) {
                    characterStyle.updateDrawState(textPaint);
                }
                return textPaint;
            }
        }
        if (paint instanceof android.text.TextPaint) {
            return (android.text.TextPaint) paint;
        }
        return null;
    }

    private static android.graphics.Paint e() {
        if (f9804g == null) {
            android.text.TextPaint textPaint = new android.text.TextPaint();
            f9804g = textPaint;
            textPaint.setColor(androidx.emoji2.text.f.c().d());
            f9804g.setStyle(android.graphics.Paint.Style.FILL);
        }
        return f9804g;
    }

    void d(android.graphics.Canvas canvas, android.text.TextPaint textPaint, float f9, float f10, float f11, float f12) {
        int color = textPaint.getColor();
        android.graphics.Paint.Style style = textPaint.getStyle();
        textPaint.setColor(textPaint.bgColor);
        textPaint.setStyle(android.graphics.Paint.Style.FILL);
        canvas.drawRect(f9, f11, f10, f12, textPaint);
        textPaint.setStyle(style);
        textPaint.setColor(color);
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(android.graphics.Canvas canvas, java.lang.CharSequence charSequence, int i9, int i10, float f9, int i11, int i12, int i13, android.graphics.Paint paint) {
        android.text.TextPaint c9 = c(charSequence, i9, i10, paint);
        if (c9 != null && c9.bgColor != 0) {
            d(canvas, c9, f9, f9 + b(), i11, i13);
        }
        android.graphics.Paint paint2 = c9;
        if (androidx.emoji2.text.f.c().j()) {
            canvas.drawRect(f9, i11, f9 + b(), i13, e());
        }
        androidx.emoji2.text.p a9 = a();
        float f10 = i12;
        if (paint2 == null) {
            paint2 = paint;
        }
        a9.a(canvas, f9, f10, paint2);
    }
}
