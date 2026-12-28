package o3;

import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* renamed from: o3.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C2259c extends Thread {

    /* renamed from: a, reason: collision with root package name */
    private final WeakReference f22715a;

    /* renamed from: b, reason: collision with root package name */
    private final long f22716b;

    /* renamed from: c, reason: collision with root package name */
    final CountDownLatch f22717c = new CountDownLatch(1);

    /* renamed from: d, reason: collision with root package name */
    boolean f22718d = false;

    public C2259c(C2257a c2257a, long j5) {
        this.f22715a = new WeakReference(c2257a);
        this.f22716b = j5;
        start();
    }

    private final void a() {
        C2257a c2257a = (C2257a) this.f22715a.get();
        if (c2257a != null) {
            c2257a.c();
            this.f22718d = true;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            if (this.f22717c.await(this.f22716b, TimeUnit.MILLISECONDS)) {
                return;
            }
            a();
        } catch (InterruptedException unused) {
            a();
        }
    }
}
