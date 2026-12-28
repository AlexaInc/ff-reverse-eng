package Q0;

import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface A {

    /* renamed from: a, reason: collision with root package name */
    public static final a f1952a = a.f1953a;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f1953a = new a();

        private a() {
        }

        public static /* synthetic */ A c(a aVar, boolean z5, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                z5 = true;
            }
            return aVar.b(z5);
        }

        public final A a() {
            return c(this, false, 1, null);
        }

        public final A b(boolean z5) {
            B b5 = new B();
            return z5 ? new C(b5) : b5;
        }
    }

    C0324y a(Y0.n nVar);

    boolean b(Y0.n nVar);

    C0324y c(Y0.w wVar);

    C0324y d(Y0.n nVar);

    List remove(String str);
}
