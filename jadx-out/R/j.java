package R;

/* loaded from: /home/user/ff_apk/classes.dex */
final class j implements R.k {

    /* renamed from: c, reason: collision with root package name */
    private static final java.util.Locale[] f3682c = new java.util.Locale[0];

    /* renamed from: d, reason: collision with root package name */
    private static final java.util.Locale f3683d = new java.util.Locale("en", "XA");

    /* renamed from: e, reason: collision with root package name */
    private static final java.util.Locale f3684e = new java.util.Locale("ar", "XB");

    /* renamed from: f, reason: collision with root package name */
    private static final java.util.Locale f3685f = R.i.b("en-Latn");

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Locale[] f3686a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f3687b;

    j(java.util.Locale... localeArr) {
        if (localeArr.length == 0) {
            this.f3686a = f3682c;
            this.f3687b = "";
            return;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.HashSet hashSet = new java.util.HashSet();
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (int i9 = 0; i9 < localeArr.length; i9++) {
            java.util.Locale locale = localeArr[i9];
            if (locale == null) {
                throw new java.lang.NullPointerException("list[" + i9 + "] is null");
            }
            if (!hashSet.contains(locale)) {
                java.util.Locale locale2 = (java.util.Locale) locale.clone();
                arrayList.add(locale2);
                c(sb, locale2);
                if (i9 < localeArr.length - 1) {
                    sb.append(',');
                }
                hashSet.add(locale2);
            }
        }
        this.f3686a = (java.util.Locale[]) arrayList.toArray(new java.util.Locale[0]);
        this.f3687b = sb.toString();
    }

    static void c(java.lang.StringBuilder sb, java.util.Locale locale) {
        sb.append(locale.getLanguage());
        java.lang.String country = locale.getCountry();
        if (country == null || country.isEmpty()) {
            return;
        }
        sb.append('-');
        sb.append(locale.getCountry());
    }

    @Override // R.k
    public java.lang.String a() {
        return this.f3687b;
    }

    @Override // R.k
    public java.lang.Object b() {
        return null;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof R.j)) {
            return false;
        }
        java.util.Locale[] localeArr = ((R.j) obj).f3686a;
        if (this.f3686a.length != localeArr.length) {
            return false;
        }
        int i9 = 0;
        while (true) {
            java.util.Locale[] localeArr2 = this.f3686a;
            if (i9 >= localeArr2.length) {
                return true;
            }
            if (!localeArr2[i9].equals(localeArr[i9])) {
                return false;
            }
            i9++;
        }
    }

    @Override // R.k
    public java.util.Locale get(int i9) {
        if (i9 < 0) {
            return null;
        }
        java.util.Locale[] localeArr = this.f3686a;
        if (i9 < localeArr.length) {
            return localeArr[i9];
        }
        return null;
    }

    public int hashCode() {
        int i9 = 1;
        for (java.util.Locale locale : this.f3686a) {
            i9 = (i9 * 31) + locale.hashCode();
        }
        return i9;
    }

    @Override // R.k
    public boolean isEmpty() {
        return this.f3686a.length == 0;
    }

    @Override // R.k
    public int size() {
        return this.f3686a.length;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("[");
        int i9 = 0;
        while (true) {
            java.util.Locale[] localeArr = this.f3686a;
            if (i9 >= localeArr.length) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(localeArr[i9]);
            if (i9 < this.f3686a.length - 1) {
                sb.append(',');
            }
            i9++;
        }
    }
}
