package N5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static N5.d f2820a = a().a();

    public static abstract class a {
        public abstract N5.d a();

        public abstract N5.d.a b(java.lang.String str);

        public abstract N5.d.a c(long j9);

        public abstract N5.d.a d(java.lang.String str);

        public abstract N5.d.a e(java.lang.String str);

        public abstract N5.d.a f(java.lang.String str);

        public abstract N5.d.a g(N5.c.a aVar);

        public abstract N5.d.a h(long j9);
    }

    public static N5.d.a a() {
        return new N5.a.b().h(0L).g(N5.c.a.ATTEMPT_MIGRATION).c(0L);
    }

    public abstract java.lang.String b();

    public abstract long c();

    public abstract java.lang.String d();

    public abstract java.lang.String e();

    public abstract java.lang.String f();

    public abstract N5.c.a g();

    public abstract long h();

    public boolean i() {
        return g() == N5.c.a.REGISTER_ERROR;
    }

    public boolean j() {
        return g() == N5.c.a.NOT_GENERATED || g() == N5.c.a.ATTEMPT_MIGRATION;
    }

    public boolean k() {
        return g() == N5.c.a.REGISTERED;
    }

    public boolean l() {
        return g() == N5.c.a.UNREGISTERED;
    }

    public boolean m() {
        return g() == N5.c.a.ATTEMPT_MIGRATION;
    }

    public abstract N5.d.a n();

    public N5.d o(java.lang.String str, long j9, long j10) {
        return n().b(str).c(j9).h(j10).a();
    }

    public N5.d p() {
        return n().b(null).a();
    }

    public N5.d q(java.lang.String str) {
        return n().e(str).g(N5.c.a.REGISTER_ERROR).a();
    }

    public N5.d r() {
        return n().g(N5.c.a.NOT_GENERATED).a();
    }

    public N5.d s(java.lang.String str, java.lang.String str2, long j9, java.lang.String str3, long j10) {
        return n().d(str).g(N5.c.a.REGISTERED).b(str3).f(str2).c(j10).h(j9).a();
    }

    public N5.d t(java.lang.String str) {
        return n().d(str).g(N5.c.a.UNREGISTERED).a();
    }
}
