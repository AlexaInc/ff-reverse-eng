package Y1;

import Y1.h;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f3530a = new f();

    private f() {
    }

    private final void c() {
        h.b bVar = h.f3533s;
        j.e(bVar.d(), bVar.e());
        bVar.d().clear();
    }

    public static final void d(Context context) {
        h.b bVar;
        h c5;
        Intrinsics.checkNotNullParameter(context, "context");
        if (m.a("com.android.billingclient.api.Purchase") == null || (c5 = (bVar = h.f3533s).c(context)) == null || !bVar.f().get()) {
            return;
        }
        if (j.d()) {
            c5.p("inapp", new Runnable() { // from class: Y1.d
                @Override // java.lang.Runnable
                public final void run() {
                    f.e();
                }
            });
        } else {
            c5.o("inapp", new Runnable() { // from class: Y1.e
                @Override // java.lang.Runnable
                public final void run() {
                    f.f();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e() {
        f3530a.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f() {
        f3530a.c();
    }
}
