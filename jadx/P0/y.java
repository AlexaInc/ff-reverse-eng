package P0;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface y {

    /* renamed from: a, reason: collision with root package name */
    public static final b.c f1901a;

    /* renamed from: b, reason: collision with root package name */
    public static final b.C0036b f1902b;

    public static abstract class b {

        public static final class a extends b {

            /* renamed from: a, reason: collision with root package name */
            private final Throwable f1903a;

            public a(Throwable th) {
                this.f1903a = th;
            }

            public String toString() {
                return "FAILURE (" + this.f1903a.getMessage() + ")";
            }
        }

        /* renamed from: P0.y$b$b, reason: collision with other inner class name */
        public static final class C0036b extends b {
            public String toString() {
                return "IN_PROGRESS";
            }

            private C0036b() {
            }
        }

        public static final class c extends b {
            public String toString() {
                return "SUCCESS";
            }

            private c() {
            }
        }

        b() {
        }
    }

    static {
        f1901a = new b.c();
        f1902b = new b.C0036b();
    }
}
