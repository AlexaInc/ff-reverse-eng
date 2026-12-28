package androidx.work;

import O7.E;
import O7.H;
import O7.X;
import O7.r0;
import O7.v0;
import P0.AbstractC0298t;
import Y4.d;
import android.content.Context;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s7.q;
import x7.l;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class CoroutineWorker extends androidx.work.c {

    /* renamed from: e, reason: collision with root package name */
    private final WorkerParameters f8664e;

    /* renamed from: f, reason: collision with root package name */
    private final E f8665f;

    private static final class a extends E {

        /* renamed from: c, reason: collision with root package name */
        public static final a f8666c = new a();

        /* renamed from: d, reason: collision with root package name */
        private static final E f8667d = X.a();

        private a() {
        }

        public void o(CoroutineContext coroutineContext, Runnable runnable) {
            Intrinsics.checkNotNullParameter(coroutineContext, "context");
            Intrinsics.checkNotNullParameter(runnable, "block");
            f8667d.o(coroutineContext, runnable);
        }

        public boolean t(CoroutineContext coroutineContext) {
            Intrinsics.checkNotNullParameter(coroutineContext, "context");
            return f8667d.t(coroutineContext);
        }
    }

    static final class b extends l implements Function2 {

        /* renamed from: a, reason: collision with root package name */
        int f8668a;

        b(v7.c cVar) {
            super(2, cVar);
        }

        public final v7.c create(Object obj, v7.c cVar) {
            return CoroutineWorker.this.new b(cVar);
        }

        public final Object invoke(H h5, v7.c cVar) {
            return create(h5, cVar).invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object e5 = w7.b.e();
            int i5 = this.f8668a;
            if (i5 != 0) {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
                return obj;
            }
            q.b(obj);
            CoroutineWorker coroutineWorker = CoroutineWorker.this;
            this.f8668a = 1;
            Object p5 = coroutineWorker.p(this);
            return p5 == e5 ? e5 : p5;
        }
    }

    static final class c extends l implements Function2 {

        /* renamed from: a, reason: collision with root package name */
        int f8670a;

        c(v7.c cVar) {
            super(2, cVar);
        }

        public final v7.c create(Object obj, v7.c cVar) {
            return CoroutineWorker.this.new c(cVar);
        }

        public final Object invoke(H h5, v7.c cVar) {
            return create(h5, cVar).invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object e5 = w7.b.e();
            int i5 = this.f8670a;
            if (i5 != 0) {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
                return obj;
            }
            q.b(obj);
            CoroutineWorker coroutineWorker = CoroutineWorker.this;
            this.f8670a = 1;
            Object n5 = coroutineWorker.n(this);
            return n5 == e5 ? e5 : n5;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        Intrinsics.checkNotNullParameter(context, "appContext");
        Intrinsics.checkNotNullParameter(workerParameters, "params");
        this.f8664e = workerParameters;
        this.f8665f = a.f8666c;
    }

    static /* synthetic */ Object q(CoroutineWorker coroutineWorker, v7.c cVar) {
        throw new IllegalStateException("Not implemented");
    }

    @Override // androidx.work.c
    public final d c() {
        return AbstractC0298t.k(o().h(v0.b((r0) null, 1, (Object) null)), null, new b(null), 2, null);
    }

    @Override // androidx.work.c
    public final void j() {
        super.j();
    }

    @Override // androidx.work.c
    public final d l() {
        E o5 = !Intrinsics.a(o(), a.f8666c) ? o() : this.f8664e.f();
        Intrinsics.checkNotNullExpressionValue(o5, "if (coroutineContext != …rkerContext\n            }");
        return AbstractC0298t.k(o5.h(v0.b((r0) null, 1, (Object) null)), null, new c(null), 2, null);
    }

    public abstract Object n(v7.c cVar);

    public E o() {
        return this.f8665f;
    }

    public Object p(v7.c cVar) {
        return q(this, cVar);
    }
}
