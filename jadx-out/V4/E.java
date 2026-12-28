package V4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class E extends V4.A {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ V4.C0658f f5077b;

    E(V4.C0658f c0658f) {
        this.f5077b = c0658f;
    }

    @Override // V4.A
    public final void b() {
        java.lang.Object obj;
        java.util.concurrent.atomic.AtomicInteger atomicInteger;
        android.os.IInterface iInterface;
        V4.z zVar;
        android.content.Context context;
        android.content.ServiceConnection serviceConnection;
        java.util.concurrent.atomic.AtomicInteger atomicInteger2;
        V4.z zVar2;
        obj = this.f5077b.f5090f;
        synchronized (obj) {
            try {
                atomicInteger = this.f5077b.f5096l;
                if (atomicInteger.get() > 0) {
                    atomicInteger2 = this.f5077b.f5096l;
                    if (atomicInteger2.decrementAndGet() > 0) {
                        zVar2 = this.f5077b.f5086b;
                        zVar2.c("Leaving the connection open for other ongoing calls.", new java.lang.Object[0]);
                        return;
                    }
                }
                V4.C0658f c0658f = this.f5077b;
                iInterface = c0658f.f5098n;
                if (iInterface != null) {
                    zVar = c0658f.f5086b;
                    zVar.c("Unbind from service.", new java.lang.Object[0]);
                    V4.C0658f c0658f2 = this.f5077b;
                    context = c0658f2.f5085a;
                    serviceConnection = c0658f2.f5097m;
                    context.unbindService(serviceConnection);
                    this.f5077b.f5091g = false;
                    this.f5077b.f5098n = null;
                    this.f5077b.f5097m = null;
                }
                this.f5077b.x();
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
