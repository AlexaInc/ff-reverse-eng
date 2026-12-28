package t3;

/* renamed from: t3.n, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3278n {

    /* renamed from: d, reason: collision with root package name */
    private static t3.C3278n f30811d;

    /* renamed from: a, reason: collision with root package name */
    final t3.C3266b f30812a;

    /* renamed from: b, reason: collision with root package name */
    com.google.android.gms.auth.api.signin.GoogleSignInAccount f30813b;

    /* renamed from: c, reason: collision with root package name */
    com.google.android.gms.auth.api.signin.GoogleSignInOptions f30814c;

    private C3278n(android.content.Context context) {
        t3.C3266b b9 = t3.C3266b.b(context);
        this.f30812a = b9;
        this.f30813b = b9.c();
        this.f30814c = b9.d();
    }

    public static synchronized t3.C3278n b(android.content.Context context) {
        t3.C3278n e9;
        synchronized (t3.C3278n.class) {
            e9 = e(context.getApplicationContext());
        }
        return e9;
    }

    private static synchronized t3.C3278n e(android.content.Context context) {
        synchronized (t3.C3278n.class) {
            t3.C3278n c3278n = f30811d;
            if (c3278n != null) {
                return c3278n;
            }
            t3.C3278n c3278n2 = new t3.C3278n(context);
            f30811d = c3278n2;
            return c3278n2;
        }
    }

    public final synchronized com.google.android.gms.auth.api.signin.GoogleSignInAccount a() {
        return this.f30813b;
    }

    public final synchronized void c() {
        this.f30812a.a();
        this.f30813b = null;
        this.f30814c = null;
    }

    public final synchronized void d(com.google.android.gms.auth.api.signin.GoogleSignInOptions googleSignInOptions, com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount) {
        this.f30812a.f(googleSignInAccount, googleSignInOptions);
        this.f30813b = googleSignInAccount;
        this.f30814c = googleSignInOptions;
    }
}
