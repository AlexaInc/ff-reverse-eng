package R;

/* loaded from: /home/user/ff_apk/classes.dex */
final class f extends java.util.concurrent.atomic.AtomicBoolean implements android.os.OutcomeReceiver {

    /* renamed from: a, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    private final v7.InterfaceC3351c<java.lang.Object> f3677a;

    public f(v7.InterfaceC3351c interfaceC3351c) {
        super(false);
        this.f3677a = interfaceC3351c;
    }

    @Override // android.os.OutcomeReceiver
    public void onError(java.lang.Throwable th) {
        if (compareAndSet(false, true)) {
            v7.InterfaceC3351c<java.lang.Object> interfaceC3351c = this.f3677a;
            s7.C3243p.a aVar = s7.C3243p.f30730b;
            interfaceC3351c.resumeWith(s7.C3243p.b(s7.AbstractC3244q.a(th)));
        }
    }

    @Override // android.os.OutcomeReceiver
    public void onResult(java.lang.Object obj) {
        if (compareAndSet(false, true)) {
            this.f3677a.resumeWith(s7.C3243p.b(obj));
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    public java.lang.String toString() {
        return "ContinuationOutcomeReceiver(outcomeReceived = " + get() + ')';
    }
}
