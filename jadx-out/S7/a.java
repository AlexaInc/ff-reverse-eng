package S7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class a extends java.util.concurrent.CancellationException {

    /* renamed from: a, reason: collision with root package name */
    public final transient java.lang.Object f4204a;

    public a(java.lang.Object obj) {
        super("Flow was aborted, no more elements needed");
        this.f4204a = obj;
    }

    @Override // java.lang.Throwable
    public java.lang.Throwable fillInStackTrace() {
        setStackTrace(new java.lang.StackTraceElement[0]);
        return this;
    }
}
