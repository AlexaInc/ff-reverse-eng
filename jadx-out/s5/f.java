package s5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class f {

    /* renamed from: c, reason: collision with root package name */
    static final s5.f f30659c = new s5.f("FirebaseCrashlytics");

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f30660a;

    /* renamed from: b, reason: collision with root package name */
    private int f30661b = 4;

    public f(java.lang.String str) {
        this.f30660a = str;
    }

    private boolean a(int i9) {
        return this.f30661b <= i9 || android.util.Log.isLoggable(this.f30660a, i9);
    }

    public static s5.f f() {
        return f30659c;
    }

    public void b(java.lang.String str) {
        c(str, null);
    }

    public void c(java.lang.String str, java.lang.Throwable th) {
        if (a(3)) {
            android.util.Log.d(this.f30660a, str, th);
        }
    }

    public void d(java.lang.String str) {
        e(str, null);
    }

    public void e(java.lang.String str, java.lang.Throwable th) {
        if (a(6)) {
            android.util.Log.e(this.f30660a, str, th);
        }
    }

    public void g(java.lang.String str) {
        h(str, null);
    }

    public void h(java.lang.String str, java.lang.Throwable th) {
        if (a(4)) {
            android.util.Log.i(this.f30660a, str, th);
        }
    }

    public void i(java.lang.String str) {
        j(str, null);
    }

    public void j(java.lang.String str, java.lang.Throwable th) {
        if (a(2)) {
            android.util.Log.v(this.f30660a, str, th);
        }
    }

    public void k(java.lang.String str) {
        l(str, null);
    }

    public void l(java.lang.String str, java.lang.Throwable th) {
        if (a(5)) {
            android.util.Log.w(this.f30660a, str, th);
        }
    }
}
