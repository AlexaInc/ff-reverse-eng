package t3;

/* renamed from: t3.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C3266b {

    /* renamed from: c, reason: collision with root package name */
    private static final java.util.concurrent.locks.Lock f30798c = new java.util.concurrent.locks.ReentrantLock();

    /* renamed from: d, reason: collision with root package name */
    private static t3.C3266b f30799d;

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.locks.Lock f30800a = new java.util.concurrent.locks.ReentrantLock();

    /* renamed from: b, reason: collision with root package name */
    private final android.content.SharedPreferences f30801b;

    C3266b(android.content.Context context) {
        this.f30801b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    public static t3.C3266b b(android.content.Context context) {
        z3.AbstractC3519k.l(context);
        java.util.concurrent.locks.Lock lock = f30798c;
        lock.lock();
        try {
            if (f30799d == null) {
                f30799d = new t3.C3266b(context.getApplicationContext());
            }
            t3.C3266b c3266b = f30799d;
            lock.unlock();
            return c3266b;
        } catch (java.lang.Throwable th) {
            f30798c.unlock();
            throw th;
        }
    }

    private static final java.lang.String i(java.lang.String str, java.lang.String str2) {
        return str + ":" + str2;
    }

    public void a() {
        this.f30800a.lock();
        try {
            this.f30801b.edit().clear().apply();
        } finally {
            this.f30800a.unlock();
        }
    }

    public com.google.android.gms.auth.api.signin.GoogleSignInAccount c() {
        java.lang.String g9;
        java.lang.String g10 = g("defaultGoogleSignInAccount");
        if (!android.text.TextUtils.isEmpty(g10) && (g9 = g(i("googleSignInAccount", g10))) != null) {
            try {
                return com.google.android.gms.auth.api.signin.GoogleSignInAccount.U2(g9);
            } catch (org.json.JSONException unused) {
            }
        }
        return null;
    }

    public com.google.android.gms.auth.api.signin.GoogleSignInOptions d() {
        java.lang.String g9;
        java.lang.String g10 = g("defaultGoogleSignInAccount");
        if (!android.text.TextUtils.isEmpty(g10) && (g9 = g(i("googleSignInOptions", g10))) != null) {
            try {
                return com.google.android.gms.auth.api.signin.GoogleSignInOptions.R2(g9);
            } catch (org.json.JSONException unused) {
            }
        }
        return null;
    }

    public java.lang.String e() {
        return g("refreshToken");
    }

    public void f(com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount, com.google.android.gms.auth.api.signin.GoogleSignInOptions googleSignInOptions) {
        z3.AbstractC3519k.l(googleSignInAccount);
        z3.AbstractC3519k.l(googleSignInOptions);
        h("defaultGoogleSignInAccount", googleSignInAccount.V2());
        z3.AbstractC3519k.l(googleSignInAccount);
        z3.AbstractC3519k.l(googleSignInOptions);
        java.lang.String V22 = googleSignInAccount.V2();
        h(i("googleSignInAccount", V22), googleSignInAccount.W2());
        h(i("googleSignInOptions", V22), googleSignInOptions.V2());
    }

    protected final java.lang.String g(java.lang.String str) {
        this.f30800a.lock();
        try {
            return this.f30801b.getString(str, null);
        } finally {
            this.f30800a.unlock();
        }
    }

    protected final void h(java.lang.String str, java.lang.String str2) {
        this.f30800a.lock();
        try {
            this.f30801b.edit().putString(str, str2).apply();
        } finally {
            this.f30800a.unlock();
        }
    }
}
