package z3;

import android.util.Log;

/* renamed from: z3.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2540e {

    /* renamed from: a, reason: collision with root package name */
    private final String f24151a;

    /* renamed from: b, reason: collision with root package name */
    private final String f24152b;

    public C2540e(String str) {
        this(str, null);
    }

    private final String j(String str) {
        String str2 = this.f24152b;
        return str2 == null ? str : str2.concat(str);
    }

    private final String k(String str, Object... objArr) {
        String str2 = this.f24152b;
        String format = String.format(str, objArr);
        return str2 == null ? format : str2.concat(format);
    }

    public boolean a(int i5) {
        return Log.isLoggable(this.f24151a, i5);
    }

    public void b(String str, String str2) {
        if (a(3)) {
            Log.d(str, j(str2));
        }
    }

    public void c(String str, String str2, Throwable th) {
        if (a(3)) {
            Log.d(str, j(str2), th);
        }
    }

    public void d(String str, String str2) {
        if (a(6)) {
            Log.e(str, j(str2));
        }
    }

    public void e(String str, String str2, Throwable th) {
        if (a(6)) {
            Log.e(str, j(str2), th);
        }
    }

    public void f(String str, String str2) {
        if (a(2)) {
            Log.v(str, j(str2));
        }
    }

    public void g(String str, String str2) {
        if (a(5)) {
            Log.w(str, j(str2));
        }
    }

    public void h(String str, String str2, Throwable th) {
        if (a(5)) {
            Log.w(str, j(str2), th);
        }
    }

    public void i(String str, String str2, Object... objArr) {
        if (a(5)) {
            Log.w(this.f24151a, k(str2, objArr));
        }
    }

    public C2540e(String str, String str2) {
        AbstractC2546k.m(str, "log tag cannot be null");
        AbstractC2546k.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.f24151a = str;
        this.f24152b = (str2 == null || str2.length() <= 0) ? null : str2;
    }
}
