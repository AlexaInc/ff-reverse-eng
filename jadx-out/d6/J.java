package d6;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class J implements java.io.Closeable, java.lang.AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ d6.n f23326a;

    /* synthetic */ J(d6.n nVar, d6.I i9) {
        java.util.concurrent.atomic.AtomicReference atomicReference;
        this.f23326a = nVar;
        atomicReference = nVar.f23377d;
        z3.AbstractC3519k.p(((java.lang.Thread) atomicReference.getAndSet(java.lang.Thread.currentThread())) == null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        java.util.concurrent.atomic.AtomicReference atomicReference;
        atomicReference = this.f23326a.f23377d;
        atomicReference.set(null);
        this.f23326a.d();
    }
}
