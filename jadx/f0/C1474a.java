package f0;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: f0.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1474a {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicInteger f18501a;

    public C1474a(int i5) {
        this.f18501a = new AtomicInteger(i5);
    }

    public final int a() {
        return this.f18501a.decrementAndGet();
    }

    public final int b() {
        return this.f18501a.get();
    }

    public final int c() {
        return this.f18501a.getAndIncrement();
    }

    public final int d() {
        return this.f18501a.incrementAndGet();
    }
}
