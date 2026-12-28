package c3;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class g {

    public enum a {
        OK,
        TRANSIENT_ERROR,
        FATAL_ERROR,
        INVALID_PAYLOAD
    }

    public static c3.g a() {
        return new c3.b(c3.g.a.FATAL_ERROR, -1L);
    }

    public static c3.g d() {
        return new c3.b(c3.g.a.INVALID_PAYLOAD, -1L);
    }

    public static c3.g e(long j9) {
        return new c3.b(c3.g.a.OK, j9);
    }

    public static c3.g f() {
        return new c3.b(c3.g.a.TRANSIENT_ERROR, -1L);
    }

    public abstract long b();

    public abstract c3.g.a c();
}
