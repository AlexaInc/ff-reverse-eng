package T7;

/* renamed from: T7.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C0641g implements O7.H {

    /* renamed from: a, reason: collision with root package name */
    private final kotlin.coroutines.CoroutineContext f4640a;

    public C0641g(kotlin.coroutines.CoroutineContext coroutineContext) {
        this.f4640a = coroutineContext;
    }

    @Override // O7.H
    public kotlin.coroutines.CoroutineContext t() {
        return this.f4640a;
    }

    public java.lang.String toString() {
        return "CoroutineScope(coroutineContext=" + t() + ')';
    }
}
