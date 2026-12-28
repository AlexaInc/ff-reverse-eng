package androidx.concurrent.futures;

/* loaded from: /home/user/ff_apk/classes.dex */
final class g implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final Y4.d f8417a;

    /* renamed from: b, reason: collision with root package name */
    private final O7.InterfaceC0538l f8418b;

    public g(Y4.d futureToObserve, O7.InterfaceC0538l continuation) {
        kotlin.jvm.internal.Intrinsics.e(futureToObserve, "futureToObserve");
        kotlin.jvm.internal.Intrinsics.e(continuation, "continuation");
        this.f8417a = futureToObserve;
        this.f8418b = continuation;
    }

    @Override // java.lang.Runnable
    public void run() {
        java.lang.Throwable c9;
        if (this.f8417a.isCancelled()) {
            O7.InterfaceC0538l.a.a(this.f8418b, null, 1, null);
            return;
        }
        try {
            O7.InterfaceC0538l interfaceC0538l = this.f8418b;
            s7.C3243p.a aVar = s7.C3243p.f30730b;
            interfaceC0538l.resumeWith(s7.C3243p.b(androidx.concurrent.futures.a.l(this.f8417a)));
        } catch (java.util.concurrent.ExecutionException e9) {
            O7.InterfaceC0538l interfaceC0538l2 = this.f8418b;
            c9 = androidx.concurrent.futures.e.c(e9);
            s7.C3243p.a aVar2 = s7.C3243p.f30730b;
            interfaceC0538l2.resumeWith(s7.C3243p.b(s7.AbstractC3244q.a(c9)));
        }
    }
}
