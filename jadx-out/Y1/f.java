package Y1;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final Y1.f f5784a = new Y1.f();

    private f() {
    }

    private final void c() {
        Y1.h.b bVar = Y1.h.f5787s;
        Y1.j.e(bVar.d(), bVar.e());
        bVar.d().clear();
    }

    public static final void d(android.content.Context context) {
        Y1.h.b bVar;
        Y1.h c9;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        if (Y1.m.a("com.android.billingclient.api.Purchase") == null || (c9 = (bVar = Y1.h.f5787s).c(context)) == null || !bVar.f().get()) {
            return;
        }
        if (Y1.j.d()) {
            c9.p("inapp", new java.lang.Runnable() { // from class: Y1.d
                @Override // java.lang.Runnable
                public final void run() {
                    Y1.f.e();
                }
            });
        } else {
            c9.o("inapp", new java.lang.Runnable() { // from class: Y1.e
                @Override // java.lang.Runnable
                public final void run() {
                    Y1.f.f();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e() {
        f5784a.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f() {
        f5784a.c();
    }
}
