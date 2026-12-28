package P0;

/* loaded from: /home/user/ff_apk/classes.dex */
public interface y {

    /* renamed from: a, reason: collision with root package name */
    public static final P0.y.b.c f3289a;

    /* renamed from: b, reason: collision with root package name */
    public static final P0.y.b.C0059b f3290b;

    public static abstract class b {

        public static final class a extends P0.y.b {

            /* renamed from: a, reason: collision with root package name */
            private final java.lang.Throwable f3291a;

            public a(java.lang.Throwable th) {
                this.f3291a = th;
            }

            public java.lang.String toString() {
                return "FAILURE (" + this.f3291a.getMessage() + ")";
            }
        }

        /* renamed from: P0.y$b$b, reason: collision with other inner class name */
        public static final class C0059b extends P0.y.b {
            public java.lang.String toString() {
                return "IN_PROGRESS";
            }

            private C0059b() {
            }
        }

        public static final class c extends P0.y.b {
            public java.lang.String toString() {
                return "SUCCESS";
            }

            private c() {
            }
        }

        b() {
        }
    }

    static {
        f3289a = new P0.y.b.c();
        f3290b = new P0.y.b.C0059b();
    }
}
