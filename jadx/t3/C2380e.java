package t3;

import android.content.Context;
import android.util.Log;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import v0.AbstractC2420a;
import x3.InterfaceC2486m;

/* renamed from: t3.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2380e extends AbstractC2420a implements InterfaceC2486m {

    /* renamed from: o, reason: collision with root package name */
    private final Semaphore f23096o;

    /* renamed from: p, reason: collision with root package name */
    private final Set f23097p;

    public C2380e(Context context, Set set) {
        super(context);
        this.f23096o = new Semaphore(0);
        this.f23097p = set;
    }

    @Override // v0.AbstractC2420a
    public final /* bridge */ /* synthetic */ Object C() {
        Iterator it = this.f23097p.iterator();
        int i5 = 0;
        while (it.hasNext()) {
            if (((com.google.android.gms.common.api.c) it.next()).e(this)) {
                i5++;
            }
        }
        try {
            this.f23096o.tryAcquire(i5, 5L, TimeUnit.SECONDS);
            return null;
        } catch (InterruptedException e5) {
            Log.i("GACSignInLoader", "Unexpected InterruptedException", e5);
            Thread.currentThread().interrupt();
            return null;
        }
    }

    @Override // v0.AbstractC2421b
    protected final void p() {
        this.f23096o.drainPermits();
        h();
    }
}
