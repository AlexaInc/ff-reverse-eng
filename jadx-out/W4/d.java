package W4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class d extends java.lang.Thread {

    /* renamed from: a, reason: collision with root package name */
    public android.os.Handler f5464a;

    /* renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.locks.ReentrantLock f5465b;

    /* renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.locks.Condition f5466c;

    public d() {
        java.util.concurrent.locks.ReentrantLock reentrantLock = new java.util.concurrent.locks.ReentrantLock();
        this.f5465b = reentrantLock;
        this.f5466c = reentrantLock.newCondition();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        android.util.Log.i("SwappyDisplayManager", "Starting looper thread");
        this.f5465b.lock();
        android.os.Looper.prepare();
        this.f5464a = new android.os.Handler();
        this.f5466c.signal();
        this.f5465b.unlock();
        android.os.Looper.loop();
        android.util.Log.i("SwappyDisplayManager", "Terminating looper thread");
    }

    @Override // java.lang.Thread
    public final void start() {
        this.f5465b.lock();
        super.start();
        try {
            this.f5466c.await();
        } catch (java.lang.InterruptedException e9) {
            e9.printStackTrace();
        }
        this.f5465b.unlock();
    }
}
