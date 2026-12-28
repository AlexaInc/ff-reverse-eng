package Q0;

import P0.AbstractC0299u;
import P0.EnumC0287h;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class Z {

    /* renamed from: a, reason: collision with root package name */
    private static final String f2054a;

    static final class a extends G7.n implements Function1 {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.work.c f2055b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Y4.d f2056c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.work.c cVar, Y4.d dVar) {
            super(1);
            this.f2055b = cVar;
            this.f2056c = dVar;
        }

        public final void a(Throwable th) {
            if (th instanceof U) {
                this.f2055b.m(((U) th).a());
            }
            this.f2056c.cancel(false);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return Unit.a;
        }
    }

    static {
        String i5 = AbstractC0299u.i("WorkerWrapper");
        Intrinsics.checkNotNullExpressionValue(i5, "tagWithPrefix(\"WorkerWrapper\")");
        f2054a = i5;
    }

    public static final Object d(Y4.d dVar, androidx.work.c cVar, v7.c cVar2) {
        try {
            if (dVar.isDone()) {
                return e(dVar);
            }
            O7.m mVar = new O7.m(w7.b.c(cVar2), 1);
            mVar.D();
            dVar.a(new D(dVar, mVar), EnumC0287h.INSTANCE);
            mVar.p(new a(cVar, dVar));
            Object x5 = mVar.x();
            if (x5 == w7.b.e()) {
                x7.h.c(cVar2);
            }
            return x5;
        } catch (ExecutionException e5) {
            throw f(e5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object e(Future future) {
        Object obj;
        boolean z5 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z5 = true;
            } catch (Throwable th) {
                if (z5) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z5) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable f(ExecutionException executionException) {
        Throwable cause = executionException.getCause();
        Intrinsics.c(cause);
        return cause;
    }
}
