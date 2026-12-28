package kotlin.text;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class Regex implements java.io.Serializable {

    /* renamed from: b, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    public static final kotlin.text.Regex.a f27402b = new kotlin.text.Regex.a(null);

    /* renamed from: a, reason: collision with root package name */
    private final java.util.regex.Pattern f27403a;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int b(int i9) {
            return (i9 & 2) != 0 ? i9 | 64 : i9;
        }

        private a() {
        }
    }

    private static final class b implements java.io.Serializable {

        /* renamed from: c, reason: collision with root package name */
        @org.jetbrains.annotations.NotNull
        public static final kotlin.text.Regex.b.a f27404c = new kotlin.text.Regex.b.a(null);
        private static final long serialVersionUID = 0;

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f27405a;

        /* renamed from: b, reason: collision with root package name */
        private final int f27406b;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        public b(java.lang.String pattern, int i9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pattern, "pattern");
            this.f27405a = pattern;
            this.f27406b = i9;
        }

        private final java.lang.Object readResolve() {
            java.util.regex.Pattern compile = java.util.regex.Pattern.compile(this.f27405a, this.f27406b);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(compile, "compile(...)");
            return new kotlin.text.Regex(compile);
        }
    }

    /* synthetic */ class c extends G7.k implements kotlin.jvm.functions.Function1 {

        /* renamed from: a, reason: collision with root package name */
        public static final kotlin.text.Regex.c f27407a = new kotlin.text.Regex.c();

        c() {
            super(1, kotlin.text.MatchResult.class, "next", "next()Lkotlin/text/MatchResult;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final kotlin.text.MatchResult invoke(kotlin.text.MatchResult p02) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p02, "p0");
            return p02.next();
        }
    }

    public Regex(java.util.regex.Pattern nativePattern) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(nativePattern, "nativePattern");
        this.f27403a = nativePattern;
    }

    public static /* synthetic */ kotlin.text.MatchResult c(kotlin.text.Regex regex, java.lang.CharSequence charSequence, int i9, int i10, java.lang.Object obj) {
        if ((i10 & 2) != 0) {
            i9 = 0;
        }
        return regex.b(charSequence, i9);
    }

    public static /* synthetic */ kotlin.sequences.Sequence e(kotlin.text.Regex regex, java.lang.CharSequence charSequence, int i9, int i10, java.lang.Object obj) {
        if ((i10 & 2) != 0) {
            i9 = 0;
        }
        return regex.d(charSequence, i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.text.MatchResult f(kotlin.text.Regex regex, java.lang.CharSequence charSequence, int i9) {
        return regex.b(charSequence, i9);
    }

    private final java.lang.Object writeReplace() {
        java.lang.String pattern = this.f27403a.pattern();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(pattern, "pattern(...)");
        return new kotlin.text.Regex.b(pattern, this.f27403a.flags());
    }

    public final kotlin.text.MatchResult b(java.lang.CharSequence input, int i9) {
        kotlin.text.MatchResult e9;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(input, "input");
        java.util.regex.Matcher matcher = this.f27403a.matcher(input);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
        e9 = kotlin.text.h.e(matcher, i9, input);
        return e9;
    }

    public final kotlin.sequences.Sequence d(final java.lang.CharSequence input, final int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(input, "input");
        if (i9 >= 0 && i9 <= input.length()) {
            return M7.i.h(new kotlin.jvm.functions.Function0() { // from class: kotlin.text.g
                @Override // kotlin.jvm.functions.Function0
                public final java.lang.Object invoke() {
                    kotlin.text.MatchResult f9;
                    f9 = kotlin.text.Regex.f(kotlin.text.Regex.this, input, i9);
                    return f9;
                }
            }, kotlin.text.Regex.c.f27407a);
        }
        throw new java.lang.IndexOutOfBoundsException("Start index out of bounds: " + i9 + ", input length: " + input.length());
    }

    public final kotlin.text.MatchResult g(java.lang.CharSequence input) {
        kotlin.text.MatchResult f9;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(input, "input");
        java.util.regex.Matcher matcher = this.f27403a.matcher(input);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
        f9 = kotlin.text.h.f(matcher, input);
        return f9;
    }

    public final boolean h(java.lang.CharSequence input) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(input, "input");
        return this.f27403a.matcher(input).matches();
    }

    public final java.lang.String i(java.lang.CharSequence input, kotlin.jvm.functions.Function1 transform) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(input, "input");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(transform, "transform");
        int i9 = 0;
        kotlin.text.MatchResult c9 = c(this, input, 0, 2, null);
        if (c9 == null) {
            return input.toString();
        }
        int length = input.length();
        java.lang.StringBuilder sb = new java.lang.StringBuilder(length);
        do {
            sb.append(input, i9, c9.c().h().intValue());
            sb.append((java.lang.CharSequence) transform.invoke(c9));
            i9 = c9.c().g().intValue() + 1;
            c9 = c9.next();
            if (i9 >= length) {
                break;
            }
        } while (c9 != null);
        if (i9 < length) {
            sb.append(input, i9, length);
        }
        java.lang.String sb2 = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    public final java.util.List j(java.lang.CharSequence input, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(input, "input");
        kotlin.text.StringsKt__StringsKt.u0(i9);
        java.util.regex.Matcher matcher = this.f27403a.matcher(input);
        if (i9 == 1 || !matcher.find()) {
            return kotlin.collections.CollectionsKt.e(input.toString());
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(i9 > 0 ? kotlin.ranges.d.d(i9, 10) : 10);
        int i10 = i9 - 1;
        int i11 = 0;
        do {
            arrayList.add(input.subSequence(i11, matcher.start()).toString());
            i11 = matcher.end();
            if (i10 >= 0 && arrayList.size() == i10) {
                break;
            }
        } while (matcher.find());
        arrayList.add(input.subSequence(i11, input.length()).toString());
        return arrayList;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String replace(@org.jetbrains.annotations.NotNull java.lang.CharSequence input, @org.jetbrains.annotations.NotNull java.lang.String replacement) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(input, "input");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(replacement, "replacement");
        java.lang.String replaceAll = this.f27403a.matcher(input).replaceAll(replacement);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(replaceAll, "replaceAll(...)");
        return replaceAll;
    }

    public java.lang.String toString() {
        java.lang.String pattern = this.f27403a.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(pattern, "toString(...)");
        return pattern;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public Regex(@org.jetbrains.annotations.NotNull java.lang.String r2) {
        /*
            r1 = this;
            java.lang.String r0 = "pattern"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2)
            java.lang.String r0 = "compile(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.text.Regex.<init>(java.lang.String):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public Regex(java.lang.String r2, kotlin.text.i r3) {
        /*
            r1 = this;
            java.lang.String r0 = "pattern"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "option"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            kotlin.text.Regex$a r0 = kotlin.text.Regex.f27402b
            int r3 = r3.b()
            int r3 = kotlin.text.Regex.a.a(r0, r3)
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2, r3)
            java.lang.String r3 = "compile(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.text.Regex.<init>(java.lang.String, kotlin.text.i):void");
    }
}
