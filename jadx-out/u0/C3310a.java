package u0;

/* renamed from: u0.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3310a implements O7.H, java.lang.AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    private final kotlin.coroutines.CoroutineContext f30932a;

    public C3310a(kotlin.coroutines.CoroutineContext coroutineContext) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.f30932a = coroutineContext;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        O7.x0.d(t(), null, 1, null);
    }

    @Override // O7.H
    public kotlin.coroutines.CoroutineContext t() {
        return this.f30932a;
    }
}
