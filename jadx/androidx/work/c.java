package androidx.work;

import P0.P;
import Y4.d;
import android.content.Context;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private Context f8735a;

    /* renamed from: b, reason: collision with root package name */
    private WorkerParameters f8736b;

    /* renamed from: c, reason: collision with root package name */
    private final AtomicInteger f8737c = new AtomicInteger(-256);

    /* renamed from: d, reason: collision with root package name */
    private boolean f8738d;

    public static abstract class a {

        /* renamed from: androidx.work.c$a$a, reason: collision with other inner class name */
        public static final class C0134a extends a {

            /* renamed from: a, reason: collision with root package name */
            private final androidx.work.b f8739a;

            public C0134a() {
                this(androidx.work.b.f8731c);
            }

            public androidx.work.b d() {
                return this.f8739a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || C0134a.class != obj.getClass()) {
                    return false;
                }
                return this.f8739a.equals(((C0134a) obj).f8739a);
            }

            public int hashCode() {
                return (C0134a.class.getName().hashCode() * 31) + this.f8739a.hashCode();
            }

            public String toString() {
                return "Failure {mOutputData=" + this.f8739a + '}';
            }

            public C0134a(androidx.work.b bVar) {
                this.f8739a = bVar;
            }
        }

        public static final class b extends a {
            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return obj != null && b.class == obj.getClass();
            }

            public int hashCode() {
                return b.class.getName().hashCode();
            }

            public String toString() {
                return "Retry";
            }
        }

        /* renamed from: androidx.work.c$a$c, reason: collision with other inner class name */
        public static final class C0135c extends a {

            /* renamed from: a, reason: collision with root package name */
            private final androidx.work.b f8740a;

            public C0135c() {
                this(androidx.work.b.f8731c);
            }

            public androidx.work.b d() {
                return this.f8740a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || C0135c.class != obj.getClass()) {
                    return false;
                }
                return this.f8740a.equals(((C0135c) obj).f8740a);
            }

            public int hashCode() {
                return (C0135c.class.getName().hashCode() * 31) + this.f8740a.hashCode();
            }

            public String toString() {
                return "Success {mOutputData=" + this.f8740a + '}';
            }

            public C0135c(androidx.work.b bVar) {
                this.f8740a = bVar;
            }
        }

        a() {
        }

        public static a a() {
            return new C0134a();
        }

        public static a b() {
            return new b();
        }

        public static a c() {
            return new C0135c();
        }
    }

    public c(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        }
        if (workerParameters == null) {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        this.f8735a = context;
        this.f8736b = workerParameters;
    }

    public final Context a() {
        return this.f8735a;
    }

    public Executor b() {
        return this.f8736b.a();
    }

    public abstract d c();

    public final UUID d() {
        return this.f8736b.c();
    }

    public final b e() {
        return this.f8736b.d();
    }

    public final int f() {
        return this.f8737c.get();
    }

    public P g() {
        return this.f8736b.g();
    }

    public final boolean h() {
        return this.f8737c.get() != -256;
    }

    public final boolean i() {
        return this.f8738d;
    }

    public void j() {
    }

    public final void k() {
        this.f8738d = true;
    }

    public abstract d l();

    public final void m(int i5) {
        if (this.f8737c.compareAndSet(-256, i5)) {
            j();
        }
    }
}
