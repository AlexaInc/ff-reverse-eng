package T3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class s {

    /* renamed from: f, reason: collision with root package name */
    private static final java.util.concurrent.atomic.AtomicInteger f4356f = new java.util.concurrent.atomic.AtomicInteger(0);

    /* renamed from: a, reason: collision with root package name */
    int f4357a = 4368;

    /* renamed from: b, reason: collision with root package name */
    final java.util.ArrayList f4358b = new java.util.ArrayList();

    /* renamed from: c, reason: collision with root package name */
    com.google.android.gms.auth.api.signin.GoogleSignInAccount f4359c = null;

    /* renamed from: d, reason: collision with root package name */
    java.lang.String f4360d = null;

    /* renamed from: e, reason: collision with root package name */
    U3.t f4361e = U3.t.f4953d;

    /* synthetic */ s(T3.r rVar) {
    }

    public final T3.s a(java.lang.String str) {
        this.f4360d = str;
        return this;
    }

    public final T3.s b(U3.t tVar) {
        this.f4361e = (U3.t) z3.AbstractC3519k.l(tVar);
        return this;
    }

    public final T3.s c(com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount) {
        this.f4359c = googleSignInAccount;
        return this;
    }

    public final T3.s d(int i9) {
        this.f4357a = 2101523;
        return this;
    }

    public final T3.u e() {
        return new T3.u(false, true, 17, false, this.f4357a, null, this.f4358b, false, false, false, this.f4359c, null, 0, 9, this.f4360d, this.f4361e, null);
    }
}
