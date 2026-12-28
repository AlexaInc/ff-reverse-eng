package x3;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class Y extends AbstractC2463J {

    /* renamed from: b, reason: collision with root package name */
    private final AbstractC2489p f23929b;

    /* renamed from: c, reason: collision with root package name */
    private final TaskCompletionSource f23930c;

    /* renamed from: d, reason: collision with root package name */
    private final InterfaceC2487n f23931d;

    public Y(int i5, AbstractC2489p abstractC2489p, TaskCompletionSource taskCompletionSource, InterfaceC2487n interfaceC2487n) {
        super(i5);
        this.f23930c = taskCompletionSource;
        this.f23929b = abstractC2489p;
        this.f23931d = interfaceC2487n;
        if (i5 == 2 && abstractC2489p.c()) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // x3.a0
    public final void a(Status status) {
        this.f23930c.d(this.f23931d.a(status));
    }

    @Override // x3.a0
    public final void b(Exception exc) {
        this.f23930c.d(exc);
    }

    @Override // x3.a0
    public final void c(C2457D c2457d) {
        try {
            this.f23929b.b(c2457d.w(), this.f23930c);
        } catch (DeadObjectException e5) {
            throw e5;
        } catch (RemoteException e6) {
            a(a0.e(e6));
        } catch (RuntimeException e7) {
            this.f23930c.d(e7);
        }
    }

    @Override // x3.a0
    public final void d(C2494u c2494u, boolean z5) {
        c2494u.d(this.f23930c, z5);
    }

    @Override // x3.AbstractC2463J
    public final boolean f(C2457D c2457d) {
        return this.f23929b.c();
    }

    @Override // x3.AbstractC2463J
    public final Feature[] g(C2457D c2457d) {
        return this.f23929b.e();
    }
}
