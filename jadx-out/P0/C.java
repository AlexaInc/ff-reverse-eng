package P0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class C {
    public static final P0.y c(final P0.I tracer, final java.lang.String label, final java.util.concurrent.Executor executor, final kotlin.jvm.functions.Function0 block) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tracer, "tracer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(label, "label");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(executor, "executor");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(block, "block");
        final androidx.lifecycle.A a9 = new androidx.lifecycle.A(P0.y.f3290b);
        Y4.d a10 = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0153c() { // from class: P0.A
            @Override // androidx.concurrent.futures.c.InterfaceC0153c
            public final java.lang.Object a(androidx.concurrent.futures.c.a aVar) {
                kotlin.Unit d9;
                d9 = P0.C.d(executor, tracer, label, block, a9, aVar);
                return d9;
            }
        });
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(a10, "getFuture { completer ->…}\n            }\n        }");
        return new P0.z(a9, a10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit d(java.util.concurrent.Executor executor, final P0.I i9, final java.lang.String str, final kotlin.jvm.functions.Function0 function0, final androidx.lifecycle.A a9, final androidx.concurrent.futures.c.a completer) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(completer, "completer");
        executor.execute(new java.lang.Runnable() { // from class: P0.B
            @Override // java.lang.Runnable
            public final void run() {
                P0.C.e(P0.I.this, str, function0, a9, completer);
            }
        });
        return kotlin.Unit.f27331a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(P0.I i9, java.lang.String str, kotlin.jvm.functions.Function0 function0, androidx.lifecycle.A a9, androidx.concurrent.futures.c.a aVar) {
        boolean isEnabled = i9.isEnabled();
        if (isEnabled) {
            try {
                i9.a(str);
            } finally {
                if (isEnabled) {
                    i9.b();
                }
            }
        }
        try {
            function0.invoke();
            P0.y.b.c cVar = P0.y.f3289a;
            a9.m(cVar);
            aVar.c(cVar);
        } catch (java.lang.Throwable th) {
            a9.m(new P0.y.b.a(th));
            aVar.f(th);
        }
        kotlin.Unit unit = kotlin.Unit.f27331a;
    }
}
