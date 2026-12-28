package androidx.lifecycle;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class W {

    /* renamed from: a, reason: collision with root package name */
    private static final u0.C3314e f10274a = new u0.C3314e();

    public static final O7.H a(androidx.lifecycle.V v9) {
        u0.C3310a c3310a;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v9, "<this>");
        synchronized (f10274a) {
            c3310a = (u0.C3310a) v9.c("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
            if (c3310a == null) {
                c3310a = u0.AbstractC3311b.a();
                v9.a("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", c3310a);
            }
        }
        return c3310a;
    }
}
