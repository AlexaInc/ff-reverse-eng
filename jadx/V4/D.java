package V4;

import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class D extends A {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f2993b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ A f2994c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ C0350f f2995d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    D(C0350f c0350f, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, A a5) {
        super(taskCompletionSource);
        this.f2995d = c0350f;
        this.f2993b = taskCompletionSource2;
        this.f2994c = a5;
    }

    @Override // V4.A
    public final void b() {
        Object obj;
        AtomicInteger atomicInteger;
        z zVar;
        obj = this.f2995d.f3009f;
        synchronized (obj) {
            try {
                C0350f.o(this.f2995d, this.f2993b);
                atomicInteger = this.f2995d.f3015l;
                if (atomicInteger.getAndIncrement() > 0) {
                    zVar = this.f2995d.f3005b;
                    zVar.c("Already connected to the service.", new Object[0]);
                }
                C0350f.q(this.f2995d, this.f2994c);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
