package t3;

/* renamed from: t3.m, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC3277m {

    /* renamed from: a, reason: collision with root package name */
    private static final C3.a f30810a = new C3.a("GoogleSignInCommon", new java.lang.String[0]);

    public static android.content.Intent a(android.content.Context context, com.google.android.gms.auth.api.signin.GoogleSignInOptions googleSignInOptions) {
        f30810a.a("getFallbackSignInIntent()", new java.lang.Object[0]);
        android.content.Intent c9 = c(context, googleSignInOptions);
        c9.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
        return c9;
    }

    public static android.content.Intent b(android.content.Context context, com.google.android.gms.auth.api.signin.GoogleSignInOptions googleSignInOptions) {
        f30810a.a("getNoImplementationSignInIntent()", new java.lang.Object[0]);
        android.content.Intent c9 = c(context, googleSignInOptions);
        c9.setAction("com.google.android.gms.auth.NO_IMPL");
        return c9;
    }

    public static android.content.Intent c(android.content.Context context, com.google.android.gms.auth.api.signin.GoogleSignInOptions googleSignInOptions) {
        f30810a.a("getSignInIntent()", new java.lang.Object[0]);
        com.google.android.gms.auth.api.signin.internal.SignInConfiguration signInConfiguration = new com.google.android.gms.auth.api.signin.internal.SignInConfiguration(context.getPackageName(), googleSignInOptions);
        android.content.Intent intent = new android.content.Intent("com.google.android.gms.auth.GOOGLE_SIGN_IN");
        intent.setPackage(context.getPackageName());
        intent.setClass(context, com.google.android.gms.auth.api.signin.internal.SignInHubActivity.class);
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putParcelable("config", signInConfiguration);
        intent.putExtra("config", bundle);
        return intent;
    }

    public static s3.C3216b d(android.content.Intent intent) {
        if (intent == null) {
            return new s3.C3216b(null, com.google.android.gms.common.api.Status.f15804h);
        }
        com.google.android.gms.common.api.Status status = (com.google.android.gms.common.api.Status) intent.getParcelableExtra("googleSignInStatus");
        com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount = (com.google.android.gms.auth.api.signin.GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
        if (googleSignInAccount != null) {
            return new s3.C3216b(googleSignInAccount, com.google.android.gms.common.api.Status.f15802f);
        }
        if (status == null) {
            status = com.google.android.gms.common.api.Status.f15804h;
        }
        return new s3.C3216b(null, status);
    }

    public static w3.AbstractC3364e e(com.google.android.gms.common.api.c cVar, android.content.Context context, boolean z9) {
        f30810a.a("Revoking access", new java.lang.Object[0]);
        java.lang.String e9 = t3.C3266b.b(context).e();
        g(context);
        return z9 ? t3.RunnableC3268d.a(e9) : cVar.a(new t3.C3275k(cVar));
    }

    public static w3.AbstractC3364e f(com.google.android.gms.common.api.c cVar, android.content.Context context, boolean z9) {
        f30810a.a("Signing out", new java.lang.Object[0]);
        g(context);
        return z9 ? w3.f.b(com.google.android.gms.common.api.Status.f15802f, cVar) : cVar.a(new t3.C3273i(cVar));
    }

    private static void g(android.content.Context context) {
        t3.C3278n.b(context).c();
        java.util.Iterator it = com.google.android.gms.common.api.c.b().iterator();
        while (it.hasNext()) {
            ((com.google.android.gms.common.api.c) it.next()).f();
        }
        x3.C3423f.a();
    }
}
