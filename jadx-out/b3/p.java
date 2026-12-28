package b3;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class p {

    public static abstract class a {
        public abstract b3.p a();

        public abstract b3.p.a b(java.lang.String str);

        public abstract b3.p.a c(byte[] bArr);

        public abstract b3.p.a d(Z2.f fVar);
    }

    public static b3.p.a a() {
        return new b3.C0897d.b().d(Z2.f.DEFAULT);
    }

    public abstract java.lang.String b();

    public abstract byte[] c();

    public abstract Z2.f d();

    public boolean e() {
        return c() != null;
    }

    public b3.p f(Z2.f fVar) {
        return a().b(b()).d(fVar).c(c()).a();
    }

    public final java.lang.String toString() {
        return java.lang.String.format("TransportContext(%s, %s, %s)", b(), d(), c() == null ? "" : android.util.Base64.encodeToString(c(), 2));
    }
}
