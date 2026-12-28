package androidx.emoji2.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class q extends j {

    /* renamed from: g, reason: collision with root package name */
    private static Paint f6838g;

    /* renamed from: f, reason: collision with root package name */
    private TextPaint f6839f;

    public q(p pVar) {
        super(pVar);
    }

    private TextPaint c(CharSequence charSequence, int i5, int i6, Paint paint) {
        if (!(charSequence instanceof Spanned)) {
            if (paint instanceof TextPaint) {
                return (TextPaint) paint;
            }
            return null;
        }
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i5, i6, CharacterStyle.class);
        if (characterStyleArr.length != 0) {
            if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                TextPaint textPaint = this.f6839f;
                if (textPaint == null) {
                    textPaint = new TextPaint();
                    this.f6839f = textPaint;
                }
                textPaint.set(paint);
                for (CharacterStyle characterStyle : characterStyleArr) {
                    characterStyle.updateDrawState(textPaint);
                }
                return textPaint;
            }
        }
        if (paint instanceof TextPaint) {
            return (TextPaint) paint;
        }
        return null;
    }

    private static Paint e() {
        if (f6838g == null) {
            TextPaint textPaint = new TextPaint();
            f6838g = textPaint;
            textPaint.setColor(f.c().d());
            f6838g.setStyle(Paint.Style.FILL);
        }
        return f6838g;
    }

    void d(Canvas canvas, TextPaint textPaint, float f5, float f6, float f7, float f8) {
        int color = textPaint.getColor();
        Paint.Style style = textPaint.getStyle();
        textPaint.setColor(textPaint.bgColor);
        textPaint.setStyle(Paint.Style.FILL);
        canvas.drawRect(f5, f7, f6, f8, textPaint);
        textPaint.setStyle(style);
        textPaint.setColor(color);
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i5, int i6, float f5, int i7, int i8, int i9, Paint paint) {
        TextPaint c5 = c(charSequence, i5, i6, paint);
        if (c5 != null && c5.bgColor != 0) {
            d(canvas, c5, f5, f5 + b(), i7, i9);
        }
        Paint paint2 = c5;
        if (f.c().j()) {
            canvas.drawRect(f5, i7, f5 + b(), i9, e());
        }
        p a5 = a();
        float f6 = i8;
        if (paint2 == null) {
            paint2 = paint;
        }
        a5.a(canvas, f5, f6, paint2);
    }
}
