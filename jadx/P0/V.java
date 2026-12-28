package P0;

import androidx.concurrent.futures.c;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class V {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Y4.d e(final Executor executor, final Function0 function0) {
        Y4.d a5 = androidx.concurrent.futures.c.a(new c.InterfaceC0089c() { // from class: P0.S
            @Override // androidx.concurrent.futures.c.InterfaceC0089c
            public final Object a(c.a aVar) {
                Unit f5;
                f5 = V.f(executor, function0, aVar);
                return f5;
            }
        });
        Intrinsics.checkNotNullExpressionValue(a5, "getFuture {\n        val …        }\n        }\n    }");
        return a5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(Executor executor, final Function0 function0, final c.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "it");
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        aVar.a(new Runnable() { // from class: P0.T
            @Override // java.lang.Runnable
            public final void run() {
                V.g(atomicBoolean);
            }
        }, EnumC0287h.INSTANCE);
        executor.execute(new Runnable() { // from class: P0.U
            @Override // java.lang.Runnable
            public final void run() {
                V.h(atomicBoolean, aVar, function0);
            }
        });
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(AtomicBoolean atomicBoolean) {
        atomicBoolean.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(AtomicBoolean atomicBoolean, c.a aVar, Function0 function0) {
        if (atomicBoolean.get()) {
            return;
        }
        try {
            aVar.c(function0.invoke());
        } catch (Throwable th) {
            aVar.f(th);
        }
    }
}
