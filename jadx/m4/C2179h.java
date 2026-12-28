package m4;

import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: m4.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C2179h extends AbstractRunnableC2176e {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f21883b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ AbstractRunnableC2176e f21884c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ o f21885d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C2179h(o oVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, AbstractRunnableC2176e abstractRunnableC2176e) {
        super(taskCompletionSource);
        this.f21883b = taskCompletionSource2;
        this.f21884c = abstractRunnableC2176e;
        Objects.requireNonNull(oVar);
        this.f21885d = oVar;
    }

    @Override // m4.AbstractRunnableC2176e
    public final void b() {
        Object obj;
        AtomicInteger atomicInteger;
        C2175d c2175d;
        o oVar = this.f21885d;
        obj = oVar.f21897f;
        synchronized (obj) {
            try {
                o.o(oVar, this.f21883b);
                atomicInteger = oVar.f21902k;
                if (atomicInteger.getAndIncrement() > 0) {
                    c2175d = oVar.f21893b;
                    c2175d.c("Already connected to the service.", new Object[0]);
                }
                o.q(oVar, this.f21884c);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
