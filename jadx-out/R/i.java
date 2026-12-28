package R;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class i {

    /* renamed from: b, reason: collision with root package name */
    private static final R.i f3679b = a(new java.util.Locale[0]);

    /* renamed from: a, reason: collision with root package name */
    private final R.k f3680a;

    static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final java.util.Locale[] f3681a = {new java.util.Locale("en", "XA"), new java.util.Locale("ar", "XB")};

        static java.util.Locale a(java.lang.String str) {
            return java.util.Locale.forLanguageTag(str);
        }
    }

    static class b {
        static android.os.LocaleList a(java.util.Locale... localeArr) {
            return new android.os.LocaleList(localeArr);
        }
    }

    private i(R.k kVar) {
        this.f3680a = kVar;
    }

    public static R.i a(java.util.Locale... localeArr) {
        return android.os.Build.VERSION.SDK_INT >= 24 ? i(R.i.b.a(localeArr)) : new R.i(new R.j(localeArr));
    }

    static java.util.Locale b(java.lang.String str) {
        if (str.contains("-")) {
            java.lang.String[] split = str.split("-", -1);
            if (split.length > 2) {
                return new java.util.Locale(split[0], split[1], split[2]);
            }
            if (split.length > 1) {
                return new java.util.Locale(split[0], split[1]);
            }
            if (split.length == 1) {
                return new java.util.Locale(split[0]);
            }
        } else {
            if (!str.contains("_")) {
                return new java.util.Locale(str);
            }
            java.lang.String[] split2 = str.split("_", -1);
            if (split2.length > 2) {
                return new java.util.Locale(split2[0], split2[1], split2[2]);
            }
            if (split2.length > 1) {
                return new java.util.Locale(split2[0], split2[1]);
            }
            if (split2.length == 1) {
                return new java.util.Locale(split2[0]);
            }
        }
        throw new java.lang.IllegalArgumentException("Can not parse language tag: [" + str + "]");
    }

    public static R.i c(java.lang.String str) {
        if (str == null || str.isEmpty()) {
            return e();
        }
        java.lang.String[] split = str.split(",", -1);
        int length = split.length;
        java.util.Locale[] localeArr = new java.util.Locale[length];
        for (int i9 = 0; i9 < length; i9++) {
            localeArr[i9] = R.i.a.a(split[i9]);
        }
        return a(localeArr);
    }

    public static R.i e() {
        return f3679b;
    }

    public static R.i i(android.os.LocaleList localeList) {
        return new R.i(new R.r(localeList));
    }

    public java.util.Locale d(int i9) {
        return this.f3680a.get(i9);
    }

    public boolean equals(java.lang.Object obj) {
        return (obj instanceof R.i) && this.f3680a.equals(((R.i) obj).f3680a);
    }

    public boolean f() {
        return this.f3680a.isEmpty();
    }

    public int g() {
        return this.f3680a.size();
    }

    public java.lang.String h() {
        return this.f3680a.a();
    }

    public int hashCode() {
        return this.f3680a.hashCode();
    }

    public java.lang.String toString() {
        return this.f3680a.toString();
    }
}
