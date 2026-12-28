package x3;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import w3.C2438a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class W extends AbstractC2463J {

    /* renamed from: b, reason: collision with root package name */
    protected final TaskCompletionSource f23927b;

    public W(int i5, TaskCompletionSource taskCompletionSource) {
        super(i5);
        this.f23927b = taskCompletionSource;
    }

    @Override // x3.a0
    public final void a(Status status) {
        this.f23927b.d(new C2438a(status));
    }

    @Override // x3.a0
    public final void b(Exception exc) {
        this.f23927b.d(exc);
    }

    @Override // x3.a0
    public final void c(C2457D c2457d) {
        try {
            h(c2457d);
        } catch (DeadObjectException e5) {
            a(a0.e(e5));
            throw e5;
        } catch (RemoteException e6) {
            a(a0.e(e6));
        } catch (RuntimeException e7) {
            this.f23927b.d(e7);
        }
    }

    protected abstract void h(C2457D c2457d);
}
