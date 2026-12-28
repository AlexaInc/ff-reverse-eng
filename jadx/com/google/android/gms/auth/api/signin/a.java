package com.google.android.gms.auth.api.signin;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.tasks.AbstractC1429c;
import com.google.android.gms.tasks.Task;
import s3.C2360b;
import t3.AbstractC2388m;
import t3.C2389n;
import z3.AbstractC2536a;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class a {
    public static b a(Context context, GoogleSignInOptions googleSignInOptions) {
        return new b(context, (GoogleSignInOptions) AbstractC2546k.l(googleSignInOptions));
    }

    public static GoogleSignInAccount b(Context context) {
        return C2389n.b(context).a();
    }

    public static Task c(Intent intent) {
        C2360b d5 = AbstractC2388m.d(intent);
        GoogleSignInAccount i5 = d5.i();
        return (!d5.getStatus().N2() || i5 == null) ? AbstractC1429c.e(AbstractC2536a.a(d5.getStatus())) : AbstractC1429c.f(i5);
    }
}
