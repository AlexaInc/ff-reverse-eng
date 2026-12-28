package T7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class D extends T7.AbstractC0639e implements O7.G0 {

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ java.util.concurrent.atomic.AtomicIntegerFieldUpdater f4614d = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(T7.D.class, "cleanedAndPointers$volatile");

    /* renamed from: c, reason: collision with root package name */
    public final long f4615c;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    public D(long j9, T7.D d9, int i9) {
        super(d9);
        this.f4615c = j9;
        this.cleanedAndPointers$volatile = i9 << 16;
    }

    @Override // T7.AbstractC0639e
    public boolean k() {
        return f4614d.get(this) == r() && !l();
    }

    public final boolean p() {
        return f4614d.addAndGet(this, -65536) == r() && !l();
    }

    public abstract int r();

    public abstract void s(int i9, java.lang.Throwable th, kotlin.coroutines.CoroutineContext coroutineContext);

    public final void t() {
        if (f4614d.incrementAndGet(this) == r()) {
            n();
        }
    }

    public final boolean u() {
        int i9;
        java.util.concurrent.atomic.AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f4614d;
        do {
            i9 = atomicIntegerFieldUpdater.get(this);
            if (i9 == r() && !l()) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i9, 65536 + i9));
        return true;
    }
}
