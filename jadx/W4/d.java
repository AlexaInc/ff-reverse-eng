package W4;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class d extends Thread {

    /* renamed from: a, reason: collision with root package name */
    public Handler f3320a;

    /* renamed from: b, reason: collision with root package name */
    public final ReentrantLock f3321b;

    /* renamed from: c, reason: collision with root package name */
    public final Condition f3322c;

    public d() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f3321b = reentrantLock;
        this.f3322c = reentrantLock.newCondition();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Log.i("SwappyDisplayManager", "Starting looper thread");
        this.f3321b.lock();
        Looper.prepare();
        this.f3320a = new Handler();
        this.f3322c.signal();
        this.f3321b.unlock();
        Looper.loop();
        Log.i("SwappyDisplayManager", "Terminating looper thread");
    }

    @Override // java.lang.Thread
    public final void start() {
        this.f3321b.lock();
        super.start();
        try {
            this.f3322c.await();
        } catch (InterruptedException e5) {
            e5.printStackTrace();
        }
        this.f3321b.unlock();
    }
}
