package androidx.core.text;

/* loaded from: /home/user/ff_apk/classes.dex */
public class PrecomputedTextCompat implements android.text.Spannable {

    /* renamed from: d, reason: collision with root package name */
    private static final java.lang.Object f9228d = new java.lang.Object();

    /* renamed from: a, reason: collision with root package name */
    private final android.text.Spannable f9229a;

    /* renamed from: b, reason: collision with root package name */
    private final androidx.core.text.PrecomputedTextCompat.Params f9230b;

    /* renamed from: c, reason: collision with root package name */
    private final android.text.PrecomputedText f9231c;

    public androidx.core.text.PrecomputedTextCompat.Params a() {
        return this.f9230b;
    }

    public android.text.PrecomputedText b() {
        if (U.b.a(this.f9229a)) {
            return U.c.a(this.f9229a);
        }
        return null;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i9) {
        return this.f9229a.charAt(i9);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(java.lang.Object obj) {
        return this.f9229a.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(java.lang.Object obj) {
        return this.f9229a.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(java.lang.Object obj) {
        return this.f9229a.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public java.lang.Object[] getSpans(int i9, int i10, java.lang.Class cls) {
        java.lang.Object[] spans;
        if (android.os.Build.VERSION.SDK_INT < 29) {
            return this.f9229a.getSpans(i9, i10, cls);
        }
        spans = this.f9231c.getSpans(i9, i10, cls);
        return spans;
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f9229a.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i9, int i10, java.lang.Class cls) {
        return this.f9229a.nextSpanTransition(i9, i10, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(java.lang.Object obj) {
        if (obj instanceof android.text.style.MetricAffectingSpan) {
            throw new java.lang.IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        }
        if (android.os.Build.VERSION.SDK_INT >= 29) {
            this.f9231c.removeSpan(obj);
        } else {
            this.f9229a.removeSpan(obj);
        }
    }

    @Override // android.text.Spannable
    public void setSpan(java.lang.Object obj, int i9, int i10, int i11) {
        if (obj instanceof android.text.style.MetricAffectingSpan) {
            throw new java.lang.IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        }
        if (android.os.Build.VERSION.SDK_INT >= 29) {
            this.f9231c.setSpan(obj, i9, i10, i11);
        } else {
            this.f9229a.setSpan(obj, i9, i10, i11);
        }
    }

    @Override // java.lang.CharSequence
    public java.lang.CharSequence subSequence(int i9, int i10) {
        return this.f9229a.subSequence(i9, i10);
    }

    @Override // java.lang.CharSequence
    public java.lang.String toString() {
        return this.f9229a.toString();
    }

    public static final class Params {

        /* renamed from: a, reason: collision with root package name */
        private final android.text.TextPaint f9232a;

        /* renamed from: b, reason: collision with root package name */
        private final android.text.TextDirectionHeuristic f9233b;

        /* renamed from: c, reason: collision with root package name */
        private final int f9234c;

        /* renamed from: d, reason: collision with root package name */
        private final int f9235d;

        /* renamed from: e, reason: collision with root package name */
        final android.text.PrecomputedText.Params f9236e;

        public static class a {

            /* renamed from: a, reason: collision with root package name */
            private final android.text.TextPaint f9237a;

            /* renamed from: b, reason: collision with root package name */
            private android.text.TextDirectionHeuristic f9238b;

            /* renamed from: c, reason: collision with root package name */
            private int f9239c;

            /* renamed from: d, reason: collision with root package name */
            private int f9240d;

            public a(android.text.TextPaint textPaint) {
                this.f9237a = textPaint;
                if (android.os.Build.VERSION.SDK_INT >= 23) {
                    this.f9239c = 1;
                    this.f9240d = 1;
                } else {
                    this.f9240d = 0;
                    this.f9239c = 0;
                }
                this.f9238b = android.text.TextDirectionHeuristics.FIRSTSTRONG_LTR;
            }

            public androidx.core.text.PrecomputedTextCompat.Params a() {
                return new androidx.core.text.PrecomputedTextCompat.Params(this.f9237a, this.f9238b, this.f9239c, this.f9240d);
            }

            public androidx.core.text.PrecomputedTextCompat.Params.a b(int i9) {
                this.f9239c = i9;
                return this;
            }

            public androidx.core.text.PrecomputedTextCompat.Params.a c(int i9) {
                this.f9240d = i9;
                return this;
            }

            public androidx.core.text.PrecomputedTextCompat.Params.a d(android.text.TextDirectionHeuristic textDirectionHeuristic) {
                this.f9238b = textDirectionHeuristic;
                return this;
            }
        }

        Params(android.text.TextPaint textPaint, android.text.TextDirectionHeuristic textDirectionHeuristic, int i9, int i10) {
            android.text.PrecomputedText.Params.Builder breakStrategy;
            android.text.PrecomputedText.Params.Builder hyphenationFrequency;
            android.text.PrecomputedText.Params.Builder textDirection;
            android.text.PrecomputedText.Params build;
            if (android.os.Build.VERSION.SDK_INT >= 29) {
                breakStrategy = U.h.a(textPaint).setBreakStrategy(i9);
                hyphenationFrequency = breakStrategy.setHyphenationFrequency(i10);
                textDirection = hyphenationFrequency.setTextDirection(textDirectionHeuristic);
                build = textDirection.build();
                this.f9236e = build;
            } else {
                this.f9236e = null;
            }
            this.f9232a = textPaint;
            this.f9233b = textDirectionHeuristic;
            this.f9234c = i9;
            this.f9235d = i10;
        }

        public boolean a(androidx.core.text.PrecomputedTextCompat.Params params) {
            android.os.LocaleList textLocales;
            android.os.LocaleList textLocales2;
            boolean equals;
            int i9 = android.os.Build.VERSION.SDK_INT;
            if ((i9 >= 23 && (this.f9234c != params.b() || this.f9235d != params.c())) || this.f9232a.getTextSize() != params.e().getTextSize() || this.f9232a.getTextScaleX() != params.e().getTextScaleX() || this.f9232a.getTextSkewX() != params.e().getTextSkewX() || this.f9232a.getLetterSpacing() != params.e().getLetterSpacing() || !android.text.TextUtils.equals(this.f9232a.getFontFeatureSettings(), params.e().getFontFeatureSettings()) || this.f9232a.getFlags() != params.e().getFlags()) {
                return false;
            }
            if (i9 >= 24) {
                textLocales = this.f9232a.getTextLocales();
                textLocales2 = params.e().getTextLocales();
                equals = textLocales.equals(textLocales2);
                if (!equals) {
                    return false;
                }
            } else if (!this.f9232a.getTextLocale().equals(params.e().getTextLocale())) {
                return false;
            }
            return this.f9232a.getTypeface() == null ? params.e().getTypeface() == null : this.f9232a.getTypeface().equals(params.e().getTypeface());
        }

        public int b() {
            return this.f9234c;
        }

        public int c() {
            return this.f9235d;
        }

        public android.text.TextDirectionHeuristic d() {
            return this.f9233b;
        }

        public android.text.TextPaint e() {
            return this.f9232a;
        }

        public boolean equals(java.lang.Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof androidx.core.text.PrecomputedTextCompat.Params)) {
                return false;
            }
            androidx.core.text.PrecomputedTextCompat.Params params = (androidx.core.text.PrecomputedTextCompat.Params) obj;
            return a(params) && this.f9233b == params.d();
        }

        public int hashCode() {
            android.os.LocaleList textLocales;
            if (android.os.Build.VERSION.SDK_INT < 24) {
                return V.b.b(java.lang.Float.valueOf(this.f9232a.getTextSize()), java.lang.Float.valueOf(this.f9232a.getTextScaleX()), java.lang.Float.valueOf(this.f9232a.getTextSkewX()), java.lang.Float.valueOf(this.f9232a.getLetterSpacing()), java.lang.Integer.valueOf(this.f9232a.getFlags()), this.f9232a.getTextLocale(), this.f9232a.getTypeface(), java.lang.Boolean.valueOf(this.f9232a.isElegantTextHeight()), this.f9233b, java.lang.Integer.valueOf(this.f9234c), java.lang.Integer.valueOf(this.f9235d));
            }
            java.lang.Float valueOf = java.lang.Float.valueOf(this.f9232a.getTextSize());
            java.lang.Float valueOf2 = java.lang.Float.valueOf(this.f9232a.getTextScaleX());
            java.lang.Float valueOf3 = java.lang.Float.valueOf(this.f9232a.getTextSkewX());
            java.lang.Float valueOf4 = java.lang.Float.valueOf(this.f9232a.getLetterSpacing());
            java.lang.Integer valueOf5 = java.lang.Integer.valueOf(this.f9232a.getFlags());
            textLocales = this.f9232a.getTextLocales();
            return V.b.b(valueOf, valueOf2, valueOf3, valueOf4, valueOf5, textLocales, this.f9232a.getTypeface(), java.lang.Boolean.valueOf(this.f9232a.isElegantTextHeight()), this.f9233b, java.lang.Integer.valueOf(this.f9234c), java.lang.Integer.valueOf(this.f9235d));
        }

        public java.lang.String toString() {
            java.lang.String fontVariationSettings;
            android.os.LocaleList textLocales;
            java.lang.StringBuilder sb = new java.lang.StringBuilder("{");
            sb.append("textSize=" + this.f9232a.getTextSize());
            sb.append(", textScaleX=" + this.f9232a.getTextScaleX());
            sb.append(", textSkewX=" + this.f9232a.getTextSkewX());
            int i9 = android.os.Build.VERSION.SDK_INT;
            sb.append(", letterSpacing=" + this.f9232a.getLetterSpacing());
            sb.append(", elegantTextHeight=" + this.f9232a.isElegantTextHeight());
            if (i9 >= 24) {
                java.lang.StringBuilder sb2 = new java.lang.StringBuilder();
                sb2.append(", textLocale=");
                textLocales = this.f9232a.getTextLocales();
                sb2.append(textLocales);
                sb.append(sb2.toString());
            } else {
                sb.append(", textLocale=" + this.f9232a.getTextLocale());
            }
            sb.append(", typeface=" + this.f9232a.getTypeface());
            if (i9 >= 26) {
                java.lang.StringBuilder sb3 = new java.lang.StringBuilder();
                sb3.append(", variationSettings=");
                fontVariationSettings = this.f9232a.getFontVariationSettings();
                sb3.append(fontVariationSettings);
                sb.append(sb3.toString());
            }
            sb.append(", textDir=" + this.f9233b);
            sb.append(", breakStrategy=" + this.f9234c);
            sb.append(", hyphenationFrequency=" + this.f9235d);
            sb.append("}");
            return sb.toString();
        }

        public Params(android.text.PrecomputedText.Params params) {
            android.text.TextPaint textPaint;
            android.text.TextDirectionHeuristic textDirection;
            int breakStrategy;
            int hyphenationFrequency;
            textPaint = params.getTextPaint();
            this.f9232a = textPaint;
            textDirection = params.getTextDirection();
            this.f9233b = textDirection;
            breakStrategy = params.getBreakStrategy();
            this.f9234c = breakStrategy;
            hyphenationFrequency = params.getHyphenationFrequency();
            this.f9235d = hyphenationFrequency;
            this.f9236e = android.os.Build.VERSION.SDK_INT < 29 ? null : params;
        }
    }
}
