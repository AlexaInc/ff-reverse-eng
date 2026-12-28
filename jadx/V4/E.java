package V4;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.IInterface;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class E extends A {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ C0350f f2996b;

    E(C0350f c0350f) {
        this.f2996b = c0350f;
    }

    @Override // V4.A
    public final void b() {
        Object obj;
        AtomicInteger atomicInteger;
        IInterface iInterface;
        z zVar;
        Context context;
        ServiceConnection serviceConnection;
        AtomicInteger atomicInteger2;
        z zVar2;
        obj = this.f2996b.f3009f;
        synchronized (obj) {
            try {
                atomicInteger = this.f2996b.f3015l;
                if (atomicInteger.get() > 0) {
                    atomicInteger2 = this.f2996b.f3015l;
                    if (atomicInteger2.decrementAndGet() > 0) {
                        zVar2 = this.f2996b.f3005b;
                        zVar2.c("Leaving the connection open for other ongoing calls.", new Object[0]);
                        return;
                    }
                }
                C0350f c0350f = this.f2996b;
                iInterface = c0350f.f3017n;
                if (iInterface != null) {
                    zVar = c0350f.f3005b;
                    zVar.c("Unbind from service.", new Object[0]);
                    C0350f c0350f2 = this.f2996b;
                    context = c0350f2.f3004a;
                    serviceConnection = c0350f2.f3016m;
                    context.unbindService(serviceConnection);
                    this.f2996b.f3010g = false;
                    this.f2996b.f3017n = null;
                    this.f2996b.f3016m = null;
                }
                this.f2996b.x();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
