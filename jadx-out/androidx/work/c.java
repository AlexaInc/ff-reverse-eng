package androidx.work;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private android.content.Context f11701a;

    /* renamed from: b, reason: collision with root package name */
    private androidx.work.WorkerParameters f11702b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicInteger f11703c = new java.util.concurrent.atomic.AtomicInteger(-256);

    /* renamed from: d, reason: collision with root package name */
    private boolean f11704d;

    public static abstract class a {

        /* renamed from: androidx.work.c$a$a, reason: collision with other inner class name */
        public static final class C0198a extends androidx.work.c.a {

            /* renamed from: a, reason: collision with root package name */
            private final androidx.work.b f11705a;

            public C0198a() {
                this(androidx.work.b.f11697c);
            }

            public androidx.work.b d() {
                return this.f11705a;
            }

            public boolean equals(java.lang.Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || androidx.work.c.a.C0198a.class != obj.getClass()) {
                    return false;
                }
                return this.f11705a.equals(((androidx.work.c.a.C0198a) obj).f11705a);
            }

            public int hashCode() {
                return (androidx.work.c.a.C0198a.class.getName().hashCode() * 31) + this.f11705a.hashCode();
            }

            public java.lang.String toString() {
                return "Failure {mOutputData=" + this.f11705a + '}';
            }

            public C0198a(androidx.work.b bVar) {
                this.f11705a = bVar;
            }
        }

        public static final class b extends androidx.work.c.a {
            public boolean equals(java.lang.Object obj) {
                if (this == obj) {
                    return true;
                }
                return obj != null && androidx.work.c.a.b.class == obj.getClass();
            }

            public int hashCode() {
                return androidx.work.c.a.b.class.getName().hashCode();
            }

            public java.lang.String toString() {
                return "Retry";
            }
        }

        /* renamed from: androidx.work.c$a$c, reason: collision with other inner class name */
        public static final class C0199c extends androidx.work.c.a {

            /* renamed from: a, reason: collision with root package name */
            private final androidx.work.b f11706a;

            public C0199c() {
                this(androidx.work.b.f11697c);
            }

            public androidx.work.b d() {
                return this.f11706a;
            }

            public boolean equals(java.lang.Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || androidx.work.c.a.C0199c.class != obj.getClass()) {
                    return false;
                }
                return this.f11706a.equals(((androidx.work.c.a.C0199c) obj).f11706a);
            }

            public int hashCode() {
                return (androidx.work.c.a.C0199c.class.getName().hashCode() * 31) + this.f11706a.hashCode();
            }

            public java.lang.String toString() {
                return "Success {mOutputData=" + this.f11706a + '}';
            }

            public C0199c(androidx.work.b bVar) {
                this.f11706a = bVar;
            }
        }

        a() {
        }

        public static androidx.work.c.a a() {
            return new androidx.work.c.a.C0198a();
        }

        public static androidx.work.c.a b() {
            return new androidx.work.c.a.b();
        }

        public static androidx.work.c.a c() {
            return new androidx.work.c.a.C0199c();
        }
    }

    public c(android.content.Context context, androidx.work.WorkerParameters workerParameters) {
        if (context == null) {
            throw new java.lang.IllegalArgumentException("Application Context is null");
        }
        if (workerParameters == null) {
            throw new java.lang.IllegalArgumentException("WorkerParameters is null");
        }
        this.f11701a = context;
        this.f11702b = workerParameters;
    }

    public final android.content.Context a() {
        return this.f11701a;
    }

    public java.util.concurrent.Executor b() {
        return this.f11702b.a();
    }

    public abstract Y4.d c();

    public final java.util.UUID d() {
        return this.f11702b.c();
    }

    public final androidx.work.b e() {
        return this.f11702b.d();
    }

    public final int f() {
        return this.f11703c.get();
    }

    public P0.P g() {
        return this.f11702b.g();
    }

    public final boolean h() {
        return this.f11703c.get() != -256;
    }

    public final boolean i() {
        return this.f11704d;
    }

    public void j() {
    }

    public final void k() {
        this.f11704d = true;
    }

    public abstract Y4.d l();

    public final void m(int i9) {
        if (this.f11703c.compareAndSet(-256, i9)) {
            j();
        }
    }
}
