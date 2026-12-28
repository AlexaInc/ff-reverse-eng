package t3;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import com.google.android.gms.common.api.Status;
import java.util.Iterator;
import s3.C2360b;
import w3.AbstractC2442e;
import x3.C2479f;

/* renamed from: t3.m, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC2388m {

    /* renamed from: a, reason: collision with root package name */
    private static final C3.a f23101a = new C3.a("GoogleSignInCommon", new String[0]);

    public static Intent a(Context context, GoogleSignInOptions googleSignInOptions) {
        f23101a.a("getFallbackSignInIntent()", new Object[0]);
        Intent c5 = c(context, googleSignInOptions);
        c5.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
        return c5;
    }

    public static Intent b(Context context, GoogleSignInOptions googleSignInOptions) {
        f23101a.a("getNoImplementationSignInIntent()", new Object[0]);
        Intent c5 = c(context, googleSignInOptions);
        c5.setAction("com.google.android.gms.auth.NO_IMPL");
        return c5;
    }

    public static Intent c(Context context, GoogleSignInOptions googleSignInOptions) {
        f23101a.a("getSignInIntent()", new Object[0]);
        SignInConfiguration signInConfiguration = new SignInConfiguration(context.getPackageName(), googleSignInOptions);
        Intent intent = new Intent("com.google.android.gms.auth.GOOGLE_SIGN_IN");
        intent.setPackage(context.getPackageName());
        intent.setClass(context, SignInHubActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("config", signInConfiguration);
        intent.putExtra("config", bundle);
        return intent;
    }

    public static C2360b d(Intent intent) {
        if (intent == null) {
            return new C2360b(null, Status.f12721h);
        }
        Status status = (Status) intent.getParcelableExtra("googleSignInStatus");
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
        if (googleSignInAccount != null) {
            return new C2360b(googleSignInAccount, Status.f12719f);
        }
        if (status == null) {
            status = Status.f12721h;
        }
        return new C2360b(null, status);
    }

    public static AbstractC2442e e(com.google.android.gms.common.api.c cVar, Context context, boolean z5) {
        f23101a.a("Revoking access", new Object[0]);
        String e5 = C2377b.b(context).e();
        g(context);
        return z5 ? RunnableC2379d.a(e5) : cVar.a(new C2386k(cVar));
    }

    public static AbstractC2442e f(com.google.android.gms.common.api.c cVar, Context context, boolean z5) {
        f23101a.a("Signing out", new Object[0]);
        g(context);
        return z5 ? w3.f.b(Status.f12719f, cVar) : cVar.a(new C2384i(cVar));
    }

    private static void g(Context context) {
        C2389n.b(context).c();
        Iterator it = com.google.android.gms.common.api.c.b().iterator();
        while (it.hasNext()) {
            ((com.google.android.gms.common.api.c) it.next()).f();
        }
        C2479f.a();
    }
}
