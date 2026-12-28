package Z7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class x {

    /* renamed from: e, reason: collision with root package name */
    public static final Z7.x.a f6387e = new Z7.x.a(null);

    /* renamed from: f, reason: collision with root package name */
    private static final java.util.regex.Pattern f6388f = java.util.regex.Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* renamed from: g, reason: collision with root package name */
    private static final java.util.regex.Pattern f6389g = java.util.regex.Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f6390a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f6391b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f6392c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String[] f6393d;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Z7.x a(java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
            java.util.regex.Matcher matcher = Z7.x.f6388f.matcher(str);
            if (!matcher.lookingAt()) {
                throw new java.lang.IllegalArgumentException(("No subtype found for: \"" + str + '\"').toString());
            }
            java.lang.String group = matcher.group(1);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(group, "typeSubtype.group(1)");
            java.util.Locale US = java.util.Locale.US;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(US, "US");
            java.lang.String lowerCase = group.toLowerCase(US);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            java.lang.String group2 = matcher.group(2);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(group2, "typeSubtype.group(2)");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(US, "US");
            java.lang.String lowerCase2 = group2.toLowerCase(US);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            java.util.ArrayList arrayList = new java.util.ArrayList();
            java.util.regex.Matcher matcher2 = Z7.x.f6389g.matcher(str);
            int end = matcher.end();
            while (end < str.length()) {
                matcher2.region(end, str.length());
                if (!matcher2.lookingAt()) {
                    java.lang.StringBuilder sb = new java.lang.StringBuilder();
                    sb.append("Parameter is not formatted correctly: \"");
                    java.lang.String substring = str.substring(end);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String).substring(startIndex)");
                    sb.append(substring);
                    sb.append("\" for: \"");
                    sb.append(str);
                    sb.append('\"');
                    throw new java.lang.IllegalArgumentException(sb.toString().toString());
                }
                java.lang.String group3 = matcher2.group(1);
                if (group3 == null) {
                    end = matcher2.end();
                } else {
                    java.lang.String group4 = matcher2.group(2);
                    if (group4 == null) {
                        group4 = matcher2.group(3);
                    } else if (kotlin.text.StringsKt.J(group4, "'", false, 2, null) && kotlin.text.StringsKt.x(group4, "'", false, 2, null) && group4.length() > 2) {
                        group4 = group4.substring(1, group4.length() - 1);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(group4, "this as java.lang.String…ing(startIndex, endIndex)");
                    }
                    arrayList.add(group3);
                    arrayList.add(group4);
                    end = matcher2.end();
                }
            }
            return new Z7.x(str, lowerCase, lowerCase2, (java.lang.String[]) arrayList.toArray(new java.lang.String[0]), null);
        }

        public final Z7.x b(java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
            try {
                return a(str);
            } catch (java.lang.IllegalArgumentException unused) {
                return null;
            }
        }

        private a() {
        }
    }

    public /* synthetic */ x(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String[] strArr, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, strArr);
    }

    public static /* synthetic */ java.nio.charset.Charset d(Z7.x xVar, java.nio.charset.Charset charset, int i9, java.lang.Object obj) {
        if ((i9 & 1) != 0) {
            charset = null;
        }
        return xVar.c(charset);
    }

    public static final Z7.x e(java.lang.String str) {
        return f6387e.a(str);
    }

    public static final Z7.x g(java.lang.String str) {
        return f6387e.b(str);
    }

    public final java.nio.charset.Charset c(java.nio.charset.Charset charset) {
        java.lang.String f9 = f("charset");
        if (f9 == null) {
            return charset;
        }
        try {
            return java.nio.charset.Charset.forName(f9);
        } catch (java.lang.IllegalArgumentException unused) {
            return charset;
        }
    }

    public boolean equals(java.lang.Object obj) {
        return (obj instanceof Z7.x) && kotlin.jvm.internal.Intrinsics.a(((Z7.x) obj).f6390a, this.f6390a);
    }

    public final java.lang.String f(java.lang.String name) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        int i9 = 0;
        int b9 = z7.AbstractC3528c.b(0, this.f6393d.length - 1, 2);
        if (b9 < 0) {
            return null;
        }
        while (!kotlin.text.StringsKt.y(this.f6393d[i9], name, true)) {
            if (i9 == b9) {
                return null;
            }
            i9 += 2;
        }
        return this.f6393d[i9 + 1];
    }

    public final java.lang.String h() {
        return this.f6391b;
    }

    public int hashCode() {
        return this.f6390a.hashCode();
    }

    public java.lang.String toString() {
        return this.f6390a;
    }

    private x(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String[] strArr) {
        this.f6390a = str;
        this.f6391b = str2;
        this.f6392c = str3;
        this.f6393d = strArr;
    }
}
