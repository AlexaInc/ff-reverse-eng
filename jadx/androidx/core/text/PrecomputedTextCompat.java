package androidx.core.text;

import U.b;
import U.c;
import U.h;
import android.os.Build;
import android.os.LocaleList;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class PrecomputedTextCompat implements Spannable {

    /* renamed from: d, reason: collision with root package name */
    private static final Object f6262d = new Object();

    /* renamed from: a, reason: collision with root package name */
    private final Spannable f6263a;

    /* renamed from: b, reason: collision with root package name */
    private final Params f6264b;

    /* renamed from: c, reason: collision with root package name */
    private final PrecomputedText f6265c;

    public Params a() {
        return this.f6264b;
    }

    public PrecomputedText b() {
        if (b.a(this.f6263a)) {
            return c.a(this.f6263a);
        }
        return null;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i5) {
        return this.f6263a.charAt(i5);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f6263a.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f6263a.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f6263a.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public Object[] getSpans(int i5, int i6, Class cls) {
        Object[] spans;
        if (Build.VERSION.SDK_INT < 29) {
            return this.f6263a.getSpans(i5, i6, cls);
        }
        spans = this.f6265c.getSpans(i5, i6, cls);
        return spans;
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f6263a.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i5, int i6, Class cls) {
        return this.f6263a.nextSpanTransition(i5, i6, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f6265c.removeSpan(obj);
        } else {
            this.f6263a.removeSpan(obj);
        }
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i5, int i6, int i7) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f6265c.setSpan(obj, i5, i6, i7);
        } else {
            this.f6263a.setSpan(obj, i5, i6, i7);
        }
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i5, int i6) {
        return this.f6263a.subSequence(i5, i6);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f6263a.toString();
    }

    public static final class Params {

        /* renamed from: a, reason: collision with root package name */
        private final TextPaint f6266a;

        /* renamed from: b, reason: collision with root package name */
        private final TextDirectionHeuristic f6267b;

        /* renamed from: c, reason: collision with root package name */
        private final int f6268c;

        /* renamed from: d, reason: collision with root package name */
        private final int f6269d;

        /* renamed from: e, reason: collision with root package name */
        final PrecomputedText.Params f6270e;

        public static class a {

            /* renamed from: a, reason: collision with root package name */
            private final TextPaint f6271a;

            /* renamed from: b, reason: collision with root package name */
            private TextDirectionHeuristic f6272b;

            /* renamed from: c, reason: collision with root package name */
            private int f6273c;

            /* renamed from: d, reason: collision with root package name */
            private int f6274d;

            public a(TextPaint textPaint) {
                this.f6271a = textPaint;
                if (Build.VERSION.SDK_INT >= 23) {
                    this.f6273c = 1;
                    this.f6274d = 1;
                } else {
                    this.f6274d = 0;
                    this.f6273c = 0;
                }
                this.f6272b = TextDirectionHeuristics.FIRSTSTRONG_LTR;
            }

            public Params a() {
                return new Params(this.f6271a, this.f6272b, this.f6273c, this.f6274d);
            }

            public a b(int i5) {
                this.f6273c = i5;
                return this;
            }

            public a c(int i5) {
                this.f6274d = i5;
                return this;
            }

            public a d(TextDirectionHeuristic textDirectionHeuristic) {
                this.f6272b = textDirectionHeuristic;
                return this;
            }
        }

        Params(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i5, int i6) {
            PrecomputedText.Params.Builder breakStrategy;
            PrecomputedText.Params.Builder hyphenationFrequency;
            PrecomputedText.Params.Builder textDirection;
            PrecomputedText.Params build;
            if (Build.VERSION.SDK_INT >= 29) {
                breakStrategy = h.a(textPaint).setBreakStrategy(i5);
                hyphenationFrequency = breakStrategy.setHyphenationFrequency(i6);
                textDirection = hyphenationFrequency.setTextDirection(textDirectionHeuristic);
                build = textDirection.build();
                this.f6270e = build;
            } else {
                this.f6270e = null;
            }
            this.f6266a = textPaint;
            this.f6267b = textDirectionHeuristic;
            this.f6268c = i5;
            this.f6269d = i6;
        }

        public boolean a(Params params) {
            LocaleList textLocales;
            LocaleList textLocales2;
            boolean equals;
            int i5 = Build.VERSION.SDK_INT;
            if ((i5 >= 23 && (this.f6268c != params.b() || this.f6269d != params.c())) || this.f6266a.getTextSize() != params.e().getTextSize() || this.f6266a.getTextScaleX() != params.e().getTextScaleX() || this.f6266a.getTextSkewX() != params.e().getTextSkewX() || this.f6266a.getLetterSpacing() != params.e().getLetterSpacing() || !TextUtils.equals(this.f6266a.getFontFeatureSettings(), params.e().getFontFeatureSettings()) || this.f6266a.getFlags() != params.e().getFlags()) {
                return false;
            }
            if (i5 >= 24) {
                textLocales = this.f6266a.getTextLocales();
                textLocales2 = params.e().getTextLocales();
                equals = textLocales.equals(textLocales2);
                if (!equals) {
                    return false;
                }
            } else if (!this.f6266a.getTextLocale().equals(params.e().getTextLocale())) {
                return false;
            }
            return this.f6266a.getTypeface() == null ? params.e().getTypeface() == null : this.f6266a.getTypeface().equals(params.e().getTypeface());
        }

        public int b() {
            return this.f6268c;
        }

        public int c() {
            return this.f6269d;
        }

        public TextDirectionHeuristic d() {
            return this.f6267b;
        }

        public TextPaint e() {
            return this.f6266a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Params)) {
                return false;
            }
            Params params = (Params) obj;
            return a(params) && this.f6267b == params.d();
        }

        public int hashCode() {
            LocaleList textLocales;
            if (Build.VERSION.SDK_INT < 24) {
                return V.b.b(Float.valueOf(this.f6266a.getTextSize()), Float.valueOf(this.f6266a.getTextScaleX()), Float.valueOf(this.f6266a.getTextSkewX()), Float.valueOf(this.f6266a.getLetterSpacing()), Integer.valueOf(this.f6266a.getFlags()), this.f6266a.getTextLocale(), this.f6266a.getTypeface(), Boolean.valueOf(this.f6266a.isElegantTextHeight()), this.f6267b, Integer.valueOf(this.f6268c), Integer.valueOf(this.f6269d));
            }
            Float valueOf = Float.valueOf(this.f6266a.getTextSize());
            Float valueOf2 = Float.valueOf(this.f6266a.getTextScaleX());
            Float valueOf3 = Float.valueOf(this.f6266a.getTextSkewX());
            Float valueOf4 = Float.valueOf(this.f6266a.getLetterSpacing());
            Integer valueOf5 = Integer.valueOf(this.f6266a.getFlags());
            textLocales = this.f6266a.getTextLocales();
            return V.b.b(valueOf, valueOf2, valueOf3, valueOf4, valueOf5, textLocales, this.f6266a.getTypeface(), Boolean.valueOf(this.f6266a.isElegantTextHeight()), this.f6267b, Integer.valueOf(this.f6268c), Integer.valueOf(this.f6269d));
        }

        public String toString() {
            String fontVariationSettings;
            LocaleList textLocales;
            StringBuilder sb = new StringBuilder("{");
            sb.append("textSize=" + this.f6266a.getTextSize());
            sb.append(", textScaleX=" + this.f6266a.getTextScaleX());
            sb.append(", textSkewX=" + this.f6266a.getTextSkewX());
            int i5 = Build.VERSION.SDK_INT;
            sb.append(", letterSpacing=" + this.f6266a.getLetterSpacing());
            sb.append(", elegantTextHeight=" + this.f6266a.isElegantTextHeight());
            if (i5 >= 24) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(", textLocale=");
                textLocales = this.f6266a.getTextLocales();
                sb2.append(textLocales);
                sb.append(sb2.toString());
            } else {
                sb.append(", textLocale=" + this.f6266a.getTextLocale());
            }
            sb.append(", typeface=" + this.f6266a.getTypeface());
            if (i5 >= 26) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(", variationSettings=");
                fontVariationSettings = this.f6266a.getFontVariationSettings();
                sb3.append(fontVariationSettings);
                sb.append(sb3.toString());
            }
            sb.append(", textDir=" + this.f6267b);
            sb.append(", breakStrategy=" + this.f6268c);
            sb.append(", hyphenationFrequency=" + this.f6269d);
            sb.append("}");
            return sb.toString();
        }

        public Params(PrecomputedText.Params params) {
            TextPaint textPaint;
            TextDirectionHeuristic textDirection;
            int breakStrategy;
            int hyphenationFrequency;
            textPaint = params.getTextPaint();
            this.f6266a = textPaint;
            textDirection = params.getTextDirection();
            this.f6267b = textDirection;
            breakStrategy = params.getBreakStrategy();
            this.f6268c = breakStrategy;
            hyphenationFrequency = params.getHyphenationFrequency();
            this.f6269d = hyphenationFrequency;
            this.f6270e = Build.VERSION.SDK_INT < 29 ? null : params;
        }
    }
}
