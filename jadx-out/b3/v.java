package b3;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class v implements java.io.Closeable, java.lang.AutoCloseable {

    interface a {
        b3.v.a a(android.content.Context context);

        b3.v build();
    }

    v() {
    }

    abstract j3.InterfaceC2308d a();

    abstract b3.u b();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a().close();
    }
}
