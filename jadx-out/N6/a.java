package N6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class a implements N6.e {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicInteger f2821a = new java.util.concurrent.atomic.AtomicInteger(0);

    @Override // N6.e
    public java.lang.String a() {
        return java.lang.String.valueOf(this.f2821a.getAndIncrement());
    }
}
