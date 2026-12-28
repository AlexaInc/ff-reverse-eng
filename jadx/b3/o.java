package b3;

import b3.C0558c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class o {

    public static abstract class a {
        public abstract o a();

        abstract a b(Z2.c cVar);

        abstract a c(Z2.d dVar);

        abstract a d(Z2.h hVar);

        public abstract a e(p pVar);

        public abstract a f(String str);
    }

    o() {
    }

    public static a a() {
        return new C0558c.b();
    }

    public abstract Z2.c b();

    abstract Z2.d c();

    public byte[] d() {
        return (byte[]) e().apply(c().c());
    }

    abstract Z2.h e();

    public abstract p f();

    public abstract String g();
}
