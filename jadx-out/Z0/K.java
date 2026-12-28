package Z0;

/* loaded from: /home/user/ff_apk/classes.dex */
public class K {

    /* renamed from: e, reason: collision with root package name */
    private static final java.lang.String f5912e = P0.AbstractC0581u.i("WorkTimer");

    /* renamed from: a, reason: collision with root package name */
    final P0.G f5913a;

    /* renamed from: b, reason: collision with root package name */
    final java.util.Map f5914b = new java.util.HashMap();

    /* renamed from: c, reason: collision with root package name */
    final java.util.Map f5915c = new java.util.HashMap();

    /* renamed from: d, reason: collision with root package name */
    final java.lang.Object f5916d = new java.lang.Object();

    public interface a {
        void a(Y0.n nVar);
    }

    public static class b implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final Z0.K f5917a;

        /* renamed from: b, reason: collision with root package name */
        private final Y0.n f5918b;

        b(Z0.K k9, Y0.n nVar) {
            this.f5917a = k9;
            this.f5918b = nVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f5917a.f5916d) {
                try {
                    if (((Z0.K.b) this.f5917a.f5914b.remove(this.f5918b)) != null) {
                        Z0.K.a aVar = (Z0.K.a) this.f5917a.f5915c.remove(this.f5918b);
                        if (aVar != null) {
                            aVar.a(this.f5918b);
                        }
                    } else {
                        P0.AbstractC0581u.e().a("WrkTimerRunnable", java.lang.String.format("Timer with %s is already marked as complete.", this.f5918b));
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }
    }

    public K(P0.G g9) {
        this.f5913a = g9;
    }

    public void a(Y0.n nVar, long j9, Z0.K.a aVar) {
        synchronized (this.f5916d) {
            P0.AbstractC0581u.e().a(f5912e, "Starting timer for " + nVar);
            b(nVar);
            Z0.K.b bVar = new Z0.K.b(this, nVar);
            this.f5914b.put(nVar, bVar);
            this.f5915c.put(nVar, aVar);
            this.f5913a.a(j9, bVar);
        }
    }

    public void b(Y0.n nVar) {
        synchronized (this.f5916d) {
            try {
                if (((Z0.K.b) this.f5914b.remove(nVar)) != null) {
                    P0.AbstractC0581u.e().a(f5912e, "Stopping timer for " + nVar);
                    this.f5915c.remove(nVar);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
