package androidx.concurrent.futures;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class e {

    static final class a extends G7.n implements kotlin.jvm.functions.Function1 {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Y4.d f8416b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Y4.d dVar) {
            super(1);
            this.f8416b = dVar;
        }

        public final void a(java.lang.Throwable th) {
            this.f8416b.cancel(false);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            a((java.lang.Throwable) obj);
            return kotlin.Unit.f27331a;
        }
    }

    public static final java.lang.Object b(Y4.d dVar, v7.InterfaceC3351c interfaceC3351c) {
        try {
            if (dVar.isDone()) {
                return androidx.concurrent.futures.a.l(dVar);
            }
            O7.C0540m c0540m = new O7.C0540m(w7.b.c(interfaceC3351c), 1);
            dVar.a(new androidx.concurrent.futures.g(dVar, c0540m), androidx.concurrent.futures.d.INSTANCE);
            c0540m.p(new androidx.concurrent.futures.e.a(dVar));
            java.lang.Object x9 = c0540m.x();
            if (x9 == w7.b.e()) {
                x7.h.c(interfaceC3351c);
            }
            return x9;
        } catch (java.util.concurrent.ExecutionException e9) {
            throw c(e9);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Throwable c(java.util.concurrent.ExecutionException executionException) {
        java.lang.Throwable cause = executionException.getCause();
        if (cause == null) {
            kotlin.jvm.internal.Intrinsics.m();
        }
        return cause;
    }
}
