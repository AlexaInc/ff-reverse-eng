package S6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public static final S6.o f4201a = new S6.o();

    /* renamed from: b, reason: collision with root package name */
    private static final java.util.concurrent.locks.ReentrantLock f4202b;

    /* renamed from: c, reason: collision with root package name */
    private static final java.util.concurrent.locks.Condition f4203c;

    static {
        java.util.concurrent.locks.ReentrantLock reentrantLock = new java.util.concurrent.locks.ReentrantLock();
        f4202b = reentrantLock;
        java.util.concurrent.locks.Condition newCondition = reentrantLock.newCondition();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(newCondition, "locker.newCondition()");
        f4203c = newCondition;
    }

    private o() {
    }

    public final void a() {
        try {
            java.util.concurrent.locks.ReentrantLock reentrantLock = f4202b;
            reentrantLock.lock();
            try {
                f4203c.await();
                kotlin.Unit unit = kotlin.Unit.f27331a;
            } finally {
                reentrantLock.unlock();
            }
        } catch (java.lang.InterruptedException unused) {
        }
    }

    public final void b() {
        java.util.concurrent.locks.ReentrantLock reentrantLock = f4202b;
        reentrantLock.lock();
        try {
            f4203c.signalAll();
            kotlin.Unit unit = kotlin.Unit.f27331a;
        } finally {
            reentrantLock.unlock();
        }
    }
}
