package Q0;

/* loaded from: /home/user/ff_apk/classes.dex */
final class D implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final Y4.d f3357a;

    /* renamed from: b, reason: collision with root package name */
    private final O7.InterfaceC0538l f3358b;

    public D(Y4.d futureToObserve, O7.InterfaceC0538l continuation) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(futureToObserve, "futureToObserve");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(continuation, "continuation");
        this.f3357a = futureToObserve;
        this.f3358b = continuation;
    }

    @Override // java.lang.Runnable
    public void run() {
        java.lang.Throwable f9;
        java.lang.Object e9;
        if (this.f3357a.isCancelled()) {
            O7.InterfaceC0538l.a.a(this.f3358b, null, 1, null);
            return;
        }
        try {
            O7.InterfaceC0538l interfaceC0538l = this.f3358b;
            s7.C3243p.a aVar = s7.C3243p.f30730b;
            e9 = Q0.Z.e(this.f3357a);
            interfaceC0538l.resumeWith(s7.C3243p.b(e9));
        } catch (java.util.concurrent.ExecutionException e10) {
            O7.InterfaceC0538l interfaceC0538l2 = this.f3358b;
            s7.C3243p.a aVar2 = s7.C3243p.f30730b;
            f9 = Q0.Z.f(e10);
            interfaceC0538l2.resumeWith(s7.C3243p.b(s7.AbstractC3244q.a(f9)));
        }
    }
}
