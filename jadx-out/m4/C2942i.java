package m4;

/* renamed from: m4.i, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2942i extends m4.AbstractRunnableC2938e {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ m4.o f28804b;

    C2942i(m4.o oVar) {
        j$.util.Objects.requireNonNull(oVar);
        this.f28804b = oVar;
    }

    @Override // m4.AbstractRunnableC2938e
    public final void b() {
        java.lang.Object obj;
        java.util.concurrent.atomic.AtomicInteger atomicInteger;
        android.os.IInterface iInterface;
        m4.C2937d c2937d;
        android.content.Context context;
        android.content.ServiceConnection serviceConnection;
        java.util.concurrent.atomic.AtomicInteger atomicInteger2;
        m4.C2937d c2937d2;
        m4.o oVar = this.f28804b;
        obj = oVar.f28815f;
        synchronized (obj) {
            try {
                atomicInteger = oVar.f28820k;
                if (atomicInteger.get() > 0) {
                    atomicInteger2 = oVar.f28820k;
                    if (atomicInteger2.decrementAndGet() > 0) {
                        c2937d2 = oVar.f28811b;
                        c2937d2.c("Leaving the connection open for other ongoing calls.", new java.lang.Object[0]);
                        return;
                    }
                }
                iInterface = oVar.f28822m;
                if (iInterface != null) {
                    c2937d = oVar.f28811b;
                    c2937d.c("Unbind from service.", new java.lang.Object[0]);
                    context = oVar.f28810a;
                    serviceConnection = oVar.f28821l;
                    context.unbindService(serviceConnection);
                    oVar.f28816g = false;
                    oVar.f28822m = null;
                    oVar.f28821l = null;
                }
                oVar.w();
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
