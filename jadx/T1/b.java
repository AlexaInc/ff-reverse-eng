package T1;

import android.app.Activity;
import kotlin.jvm.internal.Intrinsics;
import n2.C2200A;
import n2.C2215b;
import n2.C2235w;
import n2.W;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f2495a = new b();

    /* renamed from: b, reason: collision with root package name */
    private static final String f2496b = b.class.getCanonicalName();

    /* renamed from: c, reason: collision with root package name */
    private static boolean f2497c;

    private b() {
    }

    public static final void b() {
        try {
            com.facebook.e.t().execute(new Runnable() { // from class: T1.a
                @Override // java.lang.Runnable
                public final void run() {
                    b.c();
                }
            });
        } catch (Exception e5) {
            W.j0(f2496b, e5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c() {
        if (C2215b.f22468f.h(com.facebook.e.l())) {
            return;
        }
        f2495a.e();
        f2497c = true;
    }

    public static final void d(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            if (f2497c && !d.f2499d.c().isEmpty()) {
                f.f2506e.e(activity);
            }
        } catch (Exception unused) {
        }
    }

    private final void e() {
        String i5;
        C2235w o5 = C2200A.o(com.facebook.e.m(), false);
        if (o5 == null || (i5 = o5.i()) == null) {
            return;
        }
        d.f2499d.d(i5);
    }
}
