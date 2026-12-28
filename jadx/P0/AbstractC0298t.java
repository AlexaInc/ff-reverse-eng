package P0;

import O7.r0;
import androidx.concurrent.futures.c;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: P0.t, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0298t {

    /* renamed from: P0.t$a */
    static final class a extends x7.l implements Function2 {

        /* renamed from: a, reason: collision with root package name */
        int f1884a;

        /* renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f1885b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2 f1886c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ c.a f1887d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function2 function2, c.a aVar, v7.c cVar) {
            super(2, cVar);
            this.f1886c = function2;
            this.f1887d = aVar;
        }

        public final v7.c create(Object obj, v7.c cVar) {
            a aVar = new a(this.f1886c, this.f1887d, cVar);
            aVar.f1885b = obj;
            return aVar;
        }

        public final Object invoke(O7.H h5, v7.c cVar) {
            return create(h5, cVar).invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object e5 = w7.b.e();
            int i5 = this.f1884a;
            try {
                if (i5 == 0) {
                    s7.q.b(obj);
                    O7.H h5 = (O7.H) this.f1885b;
                    Function2 function2 = this.f1886c;
                    this.f1884a = 1;
                    obj = function2.invoke(h5, this);
                    if (obj == e5) {
                        return e5;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s7.q.b(obj);
                }
                this.f1887d.c(obj);
            } catch (CancellationException unused) {
                this.f1887d.d();
            } catch (Throwable th) {
                this.f1887d.f(th);
            }
            return Unit.a;
        }
    }

    public static final Y4.d f(final Executor executor, final String str, final Function0 function0) {
        Intrinsics.checkNotNullParameter(executor, "<this>");
        Intrinsics.checkNotNullParameter(str, "debugTag");
        Intrinsics.checkNotNullParameter(function0, "block");
        Y4.d a5 = androidx.concurrent.futures.c.a(new c.InterfaceC0089c() { // from class: P0.q
            @Override // androidx.concurrent.futures.c.InterfaceC0089c
            public final Object a(c.a aVar) {
                Object g5;
                g5 = AbstractC0298t.g(executor, str, function0, aVar);
                return g5;
            }
        });
        Intrinsics.checkNotNullExpressionValue(a5, "getFuture { completer ->… }\n        debugTag\n    }");
        return a5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object g(Executor executor, String str, final Function0 function0, final c.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "completer");
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        aVar.a(new Runnable() { // from class: P0.r
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC0298t.h(atomicBoolean);
            }
        }, EnumC0287h.INSTANCE);
        executor.execute(new Runnable() { // from class: P0.s
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC0298t.i(atomicBoolean, aVar, function0);
            }
        });
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(AtomicBoolean atomicBoolean) {
        atomicBoolean.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(AtomicBoolean atomicBoolean, c.a aVar, Function0 function0) {
        if (atomicBoolean.get()) {
            return;
        }
        try {
            aVar.c(function0.invoke());
        } catch (Throwable th) {
            aVar.f(th);
        }
    }

    public static final Y4.d j(final CoroutineContext coroutineContext, final O7.J j5, final Function2 function2) {
        Intrinsics.checkNotNullParameter(coroutineContext, "context");
        Intrinsics.checkNotNullParameter(j5, "start");
        Intrinsics.checkNotNullParameter(function2, "block");
        Y4.d a5 = androidx.concurrent.futures.c.a(new c.InterfaceC0089c() { // from class: P0.o
            @Override // androidx.concurrent.futures.c.InterfaceC0089c
            public final Object a(c.a aVar) {
                Object l5;
                l5 = AbstractC0298t.l(coroutineContext, j5, function2, aVar);
                return l5;
            }
        });
        Intrinsics.checkNotNullExpressionValue(a5, "getFuture { completer ->…owable)\n        }\n    }\n}");
        return a5;
    }

    public static /* synthetic */ Y4.d k(CoroutineContext coroutineContext, O7.J j5, Function2 function2, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            coroutineContext = kotlin.coroutines.e.a;
        }
        if ((i5 & 2) != 0) {
            j5 = O7.J.a;
        }
        return j(coroutineContext, j5, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object l(CoroutineContext coroutineContext, O7.J j5, Function2 function2, c.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "completer");
        final r0 b5 = coroutineContext.b(r0.o);
        aVar.a(new Runnable() { // from class: P0.p
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC0298t.m(b5);
            }
        }, EnumC0287h.INSTANCE);
        return O7.g.d(O7.I.a(coroutineContext), (CoroutineContext) null, j5, new a(function2, aVar, null), 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(r0 r0Var) {
        if (r0Var != null) {
            r0.a.a(r0Var, (CancellationException) null, 1, (Object) null);
        }
    }
}
