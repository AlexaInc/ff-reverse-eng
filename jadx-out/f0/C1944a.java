package f0;

/* renamed from: f0.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1944a {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicInteger f23658a;

    public C1944a(int i9) {
        this.f23658a = new java.util.concurrent.atomic.AtomicInteger(i9);
    }

    public final int a() {
        return this.f23658a.decrementAndGet();
    }

    public final int b() {
        return this.f23658a.get();
    }

    public final int c() {
        return this.f23658a.getAndIncrement();
    }

    public final int d() {
        return this.f23658a.incrementAndGet();
    }
}
