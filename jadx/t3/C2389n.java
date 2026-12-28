package t3;

import android.content.Context;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* renamed from: t3.n, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2389n {

    /* renamed from: d, reason: collision with root package name */
    private static C2389n f23102d;

    /* renamed from: a, reason: collision with root package name */
    final C2377b f23103a;

    /* renamed from: b, reason: collision with root package name */
    GoogleSignInAccount f23104b;

    /* renamed from: c, reason: collision with root package name */
    GoogleSignInOptions f23105c;

    private C2389n(Context context) {
        C2377b b5 = C2377b.b(context);
        this.f23103a = b5;
        this.f23104b = b5.c();
        this.f23105c = b5.d();
    }

    public static synchronized C2389n b(Context context) {
        C2389n e5;
        synchronized (C2389n.class) {
            e5 = e(context.getApplicationContext());
        }
        return e5;
    }

    private static synchronized C2389n e(Context context) {
        synchronized (C2389n.class) {
            C2389n c2389n = f23102d;
            if (c2389n != null) {
                return c2389n;
            }
            C2389n c2389n2 = new C2389n(context);
            f23102d = c2389n2;
            return c2389n2;
        }
    }

    public final synchronized GoogleSignInAccount a() {
        return this.f23104b;
    }

    public final synchronized void c() {
        this.f23103a.a();
        this.f23104b = null;
        this.f23105c = null;
    }

    public final synchronized void d(GoogleSignInOptions googleSignInOptions, GoogleSignInAccount googleSignInAccount) {
        this.f23103a.f(googleSignInAccount, googleSignInOptions);
        this.f23104b = googleSignInAccount;
        this.f23105c = googleSignInOptions;
    }
}
