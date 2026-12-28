package V4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class D extends V4.A {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.tasks.TaskCompletionSource f5074b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ V4.A f5075c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ V4.C0658f f5076d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    D(V4.C0658f c0658f, com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource, com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource2, V4.A a9) {
        super(taskCompletionSource);
        this.f5076d = c0658f;
        this.f5074b = taskCompletionSource2;
        this.f5075c = a9;
    }

    @Override // V4.A
    public final void b() {
        java.lang.Object obj;
        java.util.concurrent.atomic.AtomicInteger atomicInteger;
        V4.z zVar;
        obj = this.f5076d.f5090f;
        synchronized (obj) {
            try {
                V4.C0658f.o(this.f5076d, this.f5074b);
                atomicInteger = this.f5076d.f5096l;
                if (atomicInteger.getAndIncrement() > 0) {
                    zVar = this.f5076d.f5086b;
                    zVar.c("Already connected to the service.", new java.lang.Object[0]);
                }
                V4.C0658f.q(this.f5076d, this.f5075c);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
