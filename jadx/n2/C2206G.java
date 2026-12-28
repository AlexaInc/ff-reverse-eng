package n2;

import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.FutureTask;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: n2.G, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2206G {

    /* renamed from: a, reason: collision with root package name */
    private Object f22395a;

    /* renamed from: b, reason: collision with root package name */
    private CountDownLatch f22396b;

    public C2206G(final Callable callable) {
        Intrinsics.checkNotNullParameter(callable, "callable");
        this.f22396b = new CountDownLatch(1);
        com.facebook.e.t().execute(new FutureTask(new Callable() { // from class: n2.F
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Void b5;
                b5 = C2206G.b(C2206G.this, callable);
                return b5;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void b(C2206G c2206g, Callable callable) {
        Intrinsics.checkNotNullParameter(c2206g, "this$0");
        Intrinsics.checkNotNullParameter(callable, "$callable");
        try {
            c2206g.f22395a = callable.call();
        } finally {
            CountDownLatch countDownLatch = c2206g.f22396b;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }
}
