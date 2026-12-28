package z3;

/* renamed from: z3.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3513e {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f33069a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f33070b;

    public C3513e(java.lang.String str) {
        this(str, null);
    }

    private final java.lang.String j(java.lang.String str) {
        java.lang.String str2 = this.f33070b;
        return str2 == null ? str : str2.concat(str);
    }

    private final java.lang.String k(java.lang.String str, java.lang.Object... objArr) {
        java.lang.String str2 = this.f33070b;
        java.lang.String format = java.lang.String.format(str, objArr);
        return str2 == null ? format : str2.concat(format);
    }

    public boolean a(int i9) {
        return android.util.Log.isLoggable(this.f33069a, i9);
    }

    public void b(java.lang.String str, java.lang.String str2) {
        if (a(3)) {
            android.util.Log.d(str, j(str2));
        }
    }

    public void c(java.lang.String str, java.lang.String str2, java.lang.Throwable th) {
        if (a(3)) {
            android.util.Log.d(str, j(str2), th);
        }
    }

    public void d(java.lang.String str, java.lang.String str2) {
        if (a(6)) {
            android.util.Log.e(str, j(str2));
        }
    }

    public void e(java.lang.String str, java.lang.String str2, java.lang.Throwable th) {
        if (a(6)) {
            android.util.Log.e(str, j(str2), th);
        }
    }

    public void f(java.lang.String str, java.lang.String str2) {
        if (a(2)) {
            android.util.Log.v(str, j(str2));
        }
    }

    public void g(java.lang.String str, java.lang.String str2) {
        if (a(5)) {
            android.util.Log.w(str, j(str2));
        }
    }

    public void h(java.lang.String str, java.lang.String str2, java.lang.Throwable th) {
        if (a(5)) {
            android.util.Log.w(str, j(str2), th);
        }
    }

    public void i(java.lang.String str, java.lang.String str2, java.lang.Object... objArr) {
        if (a(5)) {
            android.util.Log.w(this.f33069a, k(str2, objArr));
        }
    }

    public C3513e(java.lang.String str, java.lang.String str2) {
        z3.AbstractC3519k.m(str, "log tag cannot be null");
        z3.AbstractC3519k.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.f33069a = str;
        this.f33070b = (str2 == null || str2.length() <= 0) ? null : str2;
    }
}
