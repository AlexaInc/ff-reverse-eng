package androidx.concurrent.futures;

import O7.l;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.Intrinsics;
import s7.p;
import s7.q;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class g implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final Y4.d f5474a;

    /* renamed from: b, reason: collision with root package name */
    private final l f5475b;

    public g(Y4.d dVar, l lVar) {
        Intrinsics.e(dVar, "futureToObserve");
        Intrinsics.e(lVar, "continuation");
        this.f5474a = dVar;
        this.f5475b = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Throwable c5;
        if (this.f5474a.isCancelled()) {
            l.a.a(this.f5475b, (Throwable) null, 1, (Object) null);
            return;
        }
        try {
            l lVar = this.f5475b;
            p.a aVar = p.b;
            lVar.resumeWith(p.b(a.l(this.f5474a)));
        } catch (ExecutionException e5) {
            l lVar2 = this.f5475b;
            c5 = e.c(e5);
            p.a aVar2 = p.b;
            lVar2.resumeWith(p.b(q.a(c5)));
        }
    }
}
