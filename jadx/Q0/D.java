package Q0;

import O7.l;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.Intrinsics;
import s7.p;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class D implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final Y4.d f1957a;

    /* renamed from: b, reason: collision with root package name */
    private final O7.l f1958b;

    public D(Y4.d dVar, O7.l lVar) {
        Intrinsics.checkNotNullParameter(dVar, "futureToObserve");
        Intrinsics.checkNotNullParameter(lVar, "continuation");
        this.f1957a = dVar;
        this.f1958b = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Throwable f5;
        Object e5;
        if (this.f1957a.isCancelled()) {
            l.a.a(this.f1958b, (Throwable) null, 1, (Object) null);
            return;
        }
        try {
            O7.l lVar = this.f1958b;
            p.a aVar = s7.p.b;
            e5 = Z.e(this.f1957a);
            lVar.resumeWith(s7.p.b(e5));
        } catch (ExecutionException e6) {
            O7.l lVar2 = this.f1958b;
            p.a aVar2 = s7.p.b;
            f5 = Z.f(e6);
            lVar2.resumeWith(s7.p.b(s7.q.a(f5)));
        }
    }
}
