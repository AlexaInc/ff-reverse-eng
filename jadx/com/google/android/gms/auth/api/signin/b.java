package com.google.android.gms.auth.api.signin;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.AbstractC0820j;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.tasks.Task;
import p3.AbstractC2280a;
import t3.AbstractC2388m;
import x3.C2474a;
import z3.AbstractC2545j;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class b extends GoogleApi {

    /* renamed from: l, reason: collision with root package name */
    private static final f f12601l = new f(null);

    /* renamed from: m, reason: collision with root package name */
    static int f12602m = 1;

    b(Context context, GoogleSignInOptions googleSignInOptions) {
        super(context, AbstractC2280a.f22823b, googleSignInOptions, new GoogleApi.a.C0183a().b(new C2474a()).a());
    }

    private final synchronized int z() {
        int i5;
        try {
            i5 = f12602m;
            if (i5 == 1) {
                Context o5 = o();
                GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
                int isGooglePlayServicesAvailable = googleApiAvailability.isGooglePlayServicesAvailable(o5, AbstractC0820j.f12944a);
                if (isGooglePlayServicesAvailable == 0) {
                    i5 = 4;
                    f12602m = 4;
                } else if (googleApiAvailability.getErrorResolutionIntent(o5, isGooglePlayServicesAvailable, null) != null || DynamiteModule.a(o5, "com.google.android.gms.auth.api.fallback") == 0) {
                    i5 = 2;
                    f12602m = 2;
                } else {
                    i5 = 3;
                    f12602m = 3;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return i5;
    }

    public Intent w() {
        Context o5 = o();
        int z5 = z();
        int i5 = z5 - 1;
        if (z5 != 0) {
            return i5 != 2 ? i5 != 3 ? AbstractC2388m.b(o5, (GoogleSignInOptions) n()) : AbstractC2388m.c(o5, (GoogleSignInOptions) n()) : AbstractC2388m.a(o5, (GoogleSignInOptions) n());
        }
        throw null;
    }

    public Task x() {
        return AbstractC2545j.b(AbstractC2388m.e(g(), o(), z() == 3));
    }

    public Task y() {
        return AbstractC2545j.b(AbstractC2388m.f(g(), o(), z() == 3));
    }
}
