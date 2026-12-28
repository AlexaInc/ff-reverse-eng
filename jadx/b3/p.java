package b3;

import android.util.Base64;
import b3.C0559d;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class p {

    public static abstract class a {
        public abstract p a();

        public abstract a b(String str);

        public abstract a c(byte[] bArr);

        public abstract a d(Z2.f fVar);
    }

    public static a a() {
        return new C0559d.b().d(Z2.f.DEFAULT);
    }

    public abstract String b();

    public abstract byte[] c();

    public abstract Z2.f d();

    public boolean e() {
        return c() != null;
    }

    public p f(Z2.f fVar) {
        return a().b(b()).d(fVar).c(c()).a();
    }

    public final String toString() {
        return String.format("TransportContext(%s, %s, %s)", b(), d(), c() == null ? "" : Base64.encodeToString(c(), 2));
    }
}
