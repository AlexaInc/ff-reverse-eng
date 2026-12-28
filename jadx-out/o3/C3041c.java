package o3;

/* renamed from: o3.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C3041c extends java.lang.Thread {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.ref.WeakReference f29747a;

    /* renamed from: b, reason: collision with root package name */
    private final long f29748b;

    /* renamed from: c, reason: collision with root package name */
    final java.util.concurrent.CountDownLatch f29749c = new java.util.concurrent.CountDownLatch(1);

    /* renamed from: d, reason: collision with root package name */
    boolean f29750d = false;

    public C3041c(o3.C3039a c3039a, long j9) {
        this.f29747a = new java.lang.ref.WeakReference(c3039a);
        this.f29748b = j9;
        start();
    }

    private final void a() {
        o3.C3039a c3039a = (o3.C3039a) this.f29747a.get();
        if (c3039a != null) {
            c3039a.c();
            this.f29750d = true;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            if (this.f29749c.await(this.f29748b, java.util.concurrent.TimeUnit.MILLISECONDS)) {
                return;
            }
            a();
        } catch (java.lang.InterruptedException unused) {
            a();
        }
    }
}
