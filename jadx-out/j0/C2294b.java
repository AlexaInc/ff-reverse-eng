package j0;

/* renamed from: j0.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2294b {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicBoolean f25898a;

    public C2294b(boolean z9) {
        this.f25898a = new java.util.concurrent.atomic.AtomicBoolean(z9);
    }

    public final boolean a() {
        return this.f25898a.get();
    }

    public final void b(boolean z9) {
        this.f25898a.set(z9);
    }
}
