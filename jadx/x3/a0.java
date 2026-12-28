package x3;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f23933a;

    public a0(int i5) {
        this.f23933a = i5;
    }

    static /* bridge */ /* synthetic */ Status e(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage());
    }

    public abstract void a(Status status);

    public abstract void b(Exception exc);

    public abstract void c(C2457D c2457d);

    public abstract void d(C2494u c2494u, boolean z5);
}
