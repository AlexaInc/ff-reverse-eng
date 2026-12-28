package N2;

import Z7.B;
import Z7.D;
import Z7.z;
import java.util.concurrent.TimeUnit;
import n8.a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    private static final z f1622a = b();

    private static z b() {
        n8.a aVar = new n8.a(new a.b() { // from class: N2.d
            public final void log(String str) {
                O8.a.f("OkHttp").a(P2.f.q(str), new Object[0]);
            }
        });
        aVar.d("Authorization");
        aVar.d("authorization");
        aVar.e(a.a.b);
        return new z.a().a(aVar).e(30L, TimeUnit.SECONDS).c();
    }

    public static D c(B b5) {
        return f1622a.a(b5).i();
    }

    public static z d() {
        return f1622a;
    }
}
