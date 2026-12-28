package m4;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.IInterface;
import j$.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: m4.i, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C2180i extends AbstractRunnableC2176e {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ o f21886b;

    C2180i(o oVar) {
        Objects.requireNonNull(oVar);
        this.f21886b = oVar;
    }

    @Override // m4.AbstractRunnableC2176e
    public final void b() {
        Object obj;
        AtomicInteger atomicInteger;
        IInterface iInterface;
        C2175d c2175d;
        Context context;
        ServiceConnection serviceConnection;
        AtomicInteger atomicInteger2;
        C2175d c2175d2;
        o oVar = this.f21886b;
        obj = oVar.f21897f;
        synchronized (obj) {
            try {
                atomicInteger = oVar.f21902k;
                if (atomicInteger.get() > 0) {
                    atomicInteger2 = oVar.f21902k;
                    if (atomicInteger2.decrementAndGet() > 0) {
                        c2175d2 = oVar.f21893b;
                        c2175d2.c("Leaving the connection open for other ongoing calls.", new Object[0]);
                        return;
                    }
                }
                iInterface = oVar.f21904m;
                if (iInterface != null) {
                    c2175d = oVar.f21893b;
                    c2175d.c("Unbind from service.", new Object[0]);
                    context = oVar.f21892a;
                    serviceConnection = oVar.f21903l;
                    context.unbindService(serviceConnection);
                    oVar.f21898g = false;
                    oVar.f21904m = null;
                    oVar.f21903l = null;
                }
                oVar.w();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
