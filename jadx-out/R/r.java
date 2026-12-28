package R;

/* loaded from: /home/user/ff_apk/classes.dex */
final class r implements R.k {

    /* renamed from: a, reason: collision with root package name */
    private final android.os.LocaleList f3688a;

    r(java.lang.Object obj) {
        this.f3688a = R.q.a(obj);
    }

    @Override // R.k
    public java.lang.String a() {
        java.lang.String languageTags;
        languageTags = this.f3688a.toLanguageTags();
        return languageTags;
    }

    @Override // R.k
    public java.lang.Object b() {
        return this.f3688a;
    }

    public boolean equals(java.lang.Object obj) {
        boolean equals;
        equals = this.f3688a.equals(((R.k) obj).b());
        return equals;
    }

    @Override // R.k
    public java.util.Locale get(int i9) {
        java.util.Locale locale;
        locale = this.f3688a.get(i9);
        return locale;
    }

    public int hashCode() {
        int hashCode;
        hashCode = this.f3688a.hashCode();
        return hashCode;
    }

    @Override // R.k
    public boolean isEmpty() {
        boolean isEmpty;
        isEmpty = this.f3688a.isEmpty();
        return isEmpty;
    }

    @Override // R.k
    public int size() {
        int size;
        size = this.f3688a.size();
        return size;
    }

    public java.lang.String toString() {
        java.lang.String localeList;
        localeList = this.f3688a.toString();
        return localeList;
    }
}
