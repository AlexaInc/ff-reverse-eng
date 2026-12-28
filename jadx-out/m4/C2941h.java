package m4;

/* renamed from: m4.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2941h extends m4.AbstractRunnableC2938e {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.tasks.TaskCompletionSource f28801b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ m4.AbstractRunnableC2938e f28802c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ m4.o f28803d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C2941h(m4.o oVar, com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource, com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource2, m4.AbstractRunnableC2938e abstractRunnableC2938e) {
        super(taskCompletionSource);
        this.f28801b = taskCompletionSource2;
        this.f28802c = abstractRunnableC2938e;
        j$.util.Objects.requireNonNull(oVar);
        this.f28803d = oVar;
    }

    @Override // m4.AbstractRunnableC2938e
    public final void b() {
        java.lang.Object obj;
        java.util.concurrent.atomic.AtomicInteger atomicInteger;
        m4.C2937d c2937d;
        m4.o oVar = this.f28803d;
        obj = oVar.f28815f;
        synchronized (obj) {
            try {
                m4.o.o(oVar, this.f28801b);
                atomicInteger = oVar.f28820k;
                if (atomicInteger.getAndIncrement() > 0) {
                    c2937d = oVar.f28811b;
                    c2937d.c("Already connected to the service.", new java.lang.Object[0]);
                }
                m4.o.q(oVar, this.f28802c);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
