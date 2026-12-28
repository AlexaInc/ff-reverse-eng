package Q0;

/* loaded from: /home/user/ff_apk/classes.dex */
public interface A {

    /* renamed from: a, reason: collision with root package name */
    public static final Q0.A.a f3352a = Q0.A.a.f3353a;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Q0.A.a f3353a = new Q0.A.a();

        private a() {
        }

        public static /* synthetic */ Q0.A c(Q0.A.a aVar, boolean z9, int i9, java.lang.Object obj) {
            if ((i9 & 1) != 0) {
                z9 = true;
            }
            return aVar.b(z9);
        }

        public final Q0.A a() {
            return c(this, false, 1, null);
        }

        public final Q0.A b(boolean z9) {
            Q0.B b9 = new Q0.B();
            return z9 ? new Q0.C(b9) : b9;
        }
    }

    Q0.C0606y a(Y0.n nVar);

    boolean b(Y0.n nVar);

    Q0.C0606y c(Y0.w wVar);

    Q0.C0606y d(Y0.n nVar);

    java.util.List remove(java.lang.String str);
}
