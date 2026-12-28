package Z0;

import P0.AbstractC0299u;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class K {

    /* renamed from: e, reason: collision with root package name */
    private static final String f3628e = AbstractC0299u.i("WorkTimer");

    /* renamed from: a, reason: collision with root package name */
    final P0.G f3629a;

    /* renamed from: b, reason: collision with root package name */
    final Map f3630b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    final Map f3631c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    final Object f3632d = new Object();

    public interface a {
        void a(Y0.n nVar);
    }

    public static class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final K f3633a;

        /* renamed from: b, reason: collision with root package name */
        private final Y0.n f3634b;

        b(K k5, Y0.n nVar) {
            this.f3633a = k5;
            this.f3634b = nVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f3633a.f3632d) {
                try {
                    if (((b) this.f3633a.f3630b.remove(this.f3634b)) != null) {
                        a aVar = (a) this.f3633a.f3631c.remove(this.f3634b);
                        if (aVar != null) {
                            aVar.a(this.f3634b);
                        }
                    } else {
                        AbstractC0299u.e().a("WrkTimerRunnable", String.format("Timer with %s is already marked as complete.", this.f3634b));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public K(P0.G g5) {
        this.f3629a = g5;
    }

    public void a(Y0.n nVar, long j5, a aVar) {
        synchronized (this.f3632d) {
            AbstractC0299u.e().a(f3628e, "Starting timer for " + nVar);
            b(nVar);
            b bVar = new b(this, nVar);
            this.f3630b.put(nVar, bVar);
            this.f3631c.put(nVar, aVar);
            this.f3629a.a(j5, bVar);
        }
    }

    public void b(Y0.n nVar) {
        synchronized (this.f3632d) {
            try {
                if (((b) this.f3630b.remove(nVar)) != null) {
                    AbstractC0299u.e().a(f3628e, "Stopping timer for " + nVar);
                    this.f3631c.remove(nVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
