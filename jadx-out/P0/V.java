package P0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class V {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Y4.d e(final java.util.concurrent.Executor executor, final kotlin.jvm.functions.Function0 function0) {
        Y4.d a9 = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0153c() { // from class: P0.S
            @Override // androidx.concurrent.futures.c.InterfaceC0153c
            public final java.lang.Object a(androidx.concurrent.futures.c.a aVar) {
                kotlin.Unit f9;
                f9 = P0.V.f(executor, function0, aVar);
                return f9;
            }
        });
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(a9, "getFuture {\n        val …        }\n        }\n    }");
        return a9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit f(java.util.concurrent.Executor executor, final kotlin.jvm.functions.Function0 function0, final androidx.concurrent.futures.c.a it) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(it, "it");
        final java.util.concurrent.atomic.AtomicBoolean atomicBoolean = new java.util.concurrent.atomic.AtomicBoolean(false);
        it.a(new java.lang.Runnable() { // from class: P0.T
            @Override // java.lang.Runnable
            public final void run() {
                P0.V.g(atomicBoolean);
            }
        }, P0.EnumC0569h.INSTANCE);
        executor.execute(new java.lang.Runnable() { // from class: P0.U
            @Override // java.lang.Runnable
            public final void run() {
                P0.V.h(atomicBoolean, it, function0);
            }
        });
        return kotlin.Unit.f27331a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(java.util.concurrent.atomic.AtomicBoolean atomicBoolean) {
        atomicBoolean.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(java.util.concurrent.atomic.AtomicBoolean atomicBoolean, androidx.concurrent.futures.c.a aVar, kotlin.jvm.functions.Function0 function0) {
        if (atomicBoolean.get()) {
            return;
        }
        try {
            aVar.c(function0.invoke());
        } catch (java.lang.Throwable th) {
            aVar.f(th);
        }
    }
}
