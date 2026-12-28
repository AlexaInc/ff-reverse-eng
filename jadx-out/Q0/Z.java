package Q0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class Z {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.String f3454a;

    static final class a extends G7.n implements kotlin.jvm.functions.Function1 {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.work.c f3455b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Y4.d f3456c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.work.c cVar, Y4.d dVar) {
            super(1);
            this.f3455b = cVar;
            this.f3456c = dVar;
        }

        public final void a(java.lang.Throwable th) {
            if (th instanceof Q0.U) {
                this.f3455b.m(((Q0.U) th).a());
            }
            this.f3456c.cancel(false);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            a((java.lang.Throwable) obj);
            return kotlin.Unit.f27331a;
        }
    }

    static {
        java.lang.String i9 = P0.AbstractC0581u.i("WorkerWrapper");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(i9, "tagWithPrefix(\"WorkerWrapper\")");
        f3454a = i9;
    }

    public static final java.lang.Object d(Y4.d dVar, androidx.work.c cVar, v7.InterfaceC3351c interfaceC3351c) {
        try {
            if (dVar.isDone()) {
                return e(dVar);
            }
            O7.C0540m c0540m = new O7.C0540m(w7.b.c(interfaceC3351c), 1);
            c0540m.D();
            dVar.a(new Q0.D(dVar, c0540m), P0.EnumC0569h.INSTANCE);
            c0540m.p(new Q0.Z.a(cVar, dVar));
            java.lang.Object x9 = c0540m.x();
            if (x9 == w7.b.e()) {
                x7.h.c(interfaceC3351c);
            }
            return x9;
        } catch (java.util.concurrent.ExecutionException e9) {
            throw f(e9);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Object e(java.util.concurrent.Future future) {
        java.lang.Object obj;
        boolean z9 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (java.lang.InterruptedException unused) {
                z9 = true;
            } catch (java.lang.Throwable th) {
                if (z9) {
                    java.lang.Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z9) {
            java.lang.Thread.currentThread().interrupt();
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Throwable f(java.util.concurrent.ExecutionException executionException) {
        java.lang.Throwable cause = executionException.getCause();
        kotlin.jvm.internal.Intrinsics.c(cause);
        return cause;
    }
}
