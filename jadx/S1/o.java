package S1;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public static final o f2437a = new o();

    /* renamed from: b, reason: collision with root package name */
    private static final String f2438b = o.class.getName();

    private o() {
    }

    public static final synchronized void a(C0332a c0332a, H h5) {
        synchronized (o.class) {
            Intrinsics.checkNotNullParameter(c0332a, "accessTokenAppIdPair");
            Intrinsics.checkNotNullParameter(h5, "appEvents");
            a2.g.b();
            G a5 = C0338g.a();
            a5.a(c0332a, h5.d());
            C0338g.b(a5);
        }
    }

    public static final synchronized void b(C0337f c0337f) {
        synchronized (o.class) {
            try {
                Intrinsics.checkNotNullParameter(c0337f, "eventsToPersist");
                a2.g.b();
                G a5 = C0338g.a();
                for (C0332a c0332a : c0337f.f()) {
                    H c5 = c0337f.c(c0332a);
                    if (c5 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    a5.a(c0332a, c5.d());
                }
                C0338g.b(a5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
