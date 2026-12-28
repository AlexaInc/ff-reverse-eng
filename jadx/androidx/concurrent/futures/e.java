package androidx.concurrent.futures;

import G7.n;
import O7.m;
import java.util.concurrent.ExecutionException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import x7.h;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class e {

    static final class a extends n implements Function1 {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Y4.d f5473b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Y4.d dVar) {
            super(1);
            this.f5473b = dVar;
        }

        public final void a(Throwable th) {
            this.f5473b.cancel(false);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return Unit.a;
        }
    }

    public static final Object b(Y4.d dVar, v7.c cVar) {
        try {
            if (dVar.isDone()) {
                return androidx.concurrent.futures.a.l(dVar);
            }
            m mVar = new m(w7.b.c(cVar), 1);
            dVar.a(new g(dVar, mVar), d.INSTANCE);
            mVar.p(new a(dVar));
            Object x5 = mVar.x();
            if (x5 == w7.b.e()) {
                h.c(cVar);
            }
            return x5;
        } catch (ExecutionException e5) {
            throw c(e5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable c(ExecutionException executionException) {
        Throwable cause = executionException.getCause();
        if (cause == null) {
            Intrinsics.m();
        }
        return cause;
    }
}
