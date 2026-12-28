package h0;

/* renamed from: h0.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2013a {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicBoolean f24250a;

    public C2013a(boolean z9) {
        this.f24250a = new java.util.concurrent.atomic.AtomicBoolean(z9);
    }

    public final boolean a() {
        return this.f24250a.get();
    }

    public final void b(boolean z9) {
        this.f24250a.set(z9);
    }
}
