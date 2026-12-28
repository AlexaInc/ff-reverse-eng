package androidx.lifecycle;

import kotlin.jvm.internal.Intrinsics;
import u0.AbstractC2405b;
import u0.C2404a;
import u0.C2408e;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class W {

    /* renamed from: a, reason: collision with root package name */
    private static final C2408e f7308a = new C2408e();

    public static final O7.H a(V v5) {
        C2404a c2404a;
        Intrinsics.checkNotNullParameter(v5, "<this>");
        synchronized (f7308a) {
            c2404a = (C2404a) v5.c("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
            if (c2404a == null) {
                c2404a = AbstractC2405b.a();
                v5.a("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", c2404a);
            }
        }
        return c2404a;
    }
}
