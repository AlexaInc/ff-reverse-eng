package T7;

/* renamed from: T7.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C0644j extends java.lang.RuntimeException {

    /* renamed from: a, reason: collision with root package name */
    private final transient kotlin.coroutines.CoroutineContext f4642a;

    public C0644j(kotlin.coroutines.CoroutineContext coroutineContext) {
        this.f4642a = coroutineContext;
    }

    @Override // java.lang.Throwable
    public java.lang.Throwable fillInStackTrace() {
        setStackTrace(new java.lang.StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public java.lang.String getLocalizedMessage() {
        return this.f4642a.toString();
    }
}
