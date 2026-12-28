package R;

import android.os.LocaleList;
import java.util.Locale;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class r implements k {

    /* renamed from: a, reason: collision with root package name */
    private final LocaleList f2164a;

    r(Object obj) {
        this.f2164a = q.a(obj);
    }

    @Override // R.k
    public String a() {
        String languageTags;
        languageTags = this.f2164a.toLanguageTags();
        return languageTags;
    }

    @Override // R.k
    public Object b() {
        return this.f2164a;
    }

    public boolean equals(Object obj) {
        boolean equals;
        equals = this.f2164a.equals(((k) obj).b());
        return equals;
    }

    @Override // R.k
    public Locale get(int i5) {
        Locale locale;
        locale = this.f2164a.get(i5);
        return locale;
    }

    public int hashCode() {
        int hashCode;
        hashCode = this.f2164a.hashCode();
        return hashCode;
    }

    @Override // R.k
    public boolean isEmpty() {
        boolean isEmpty;
        isEmpty = this.f2164a.isEmpty();
        return isEmpty;
    }

    @Override // R.k
    public int size() {
        int size;
        size = this.f2164a.size();
        return size;
    }

    public String toString() {
        String localeList;
        localeList = this.f2164a.toString();
        return localeList;
    }
}
