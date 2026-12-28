package androidx.lifecycle;

import O7.v0;
import androidx.lifecycle.AbstractC0515k;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.lifecycle.m, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0517m extends AbstractC0516l implements InterfaceC0519o {

    /* renamed from: a, reason: collision with root package name */
    private final AbstractC0515k f7343a;

    /* renamed from: b, reason: collision with root package name */
    private final CoroutineContext f7344b;

    /* renamed from: androidx.lifecycle.m$a */
    static final class a extends x7.l implements Function2 {

        /* renamed from: a, reason: collision with root package name */
        int f7345a;

        /* renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f7346b;

        a(v7.c cVar) {
            super(2, cVar);
        }

        public final v7.c create(Object obj, v7.c cVar) {
            a aVar = C0517m.this.new a(cVar);
            aVar.f7346b = obj;
            return aVar;
        }

        public final Object invoke(O7.H h5, v7.c cVar) {
            return create(h5, cVar).invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            w7.b.e();
            if (this.f7345a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s7.q.b(obj);
            O7.H h5 = (O7.H) this.f7346b;
            if (C0517m.this.c().b().compareTo(AbstractC0515k.b.INITIALIZED) >= 0) {
                C0517m.this.c().a(C0517m.this);
            } else {
                v0.d(h5.t(), (CancellationException) null, 1, (Object) null);
            }
            return Unit.a;
        }
    }

    public C0517m(AbstractC0515k abstractC0515k, CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(abstractC0515k, "lifecycle");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.f7343a = abstractC0515k;
        this.f7344b = coroutineContext;
        if (c().b() == AbstractC0515k.b.DESTROYED) {
            v0.d(t(), (CancellationException) null, 1, (Object) null);
        }
    }

    public AbstractC0515k c() {
        return this.f7343a;
    }

    @Override // androidx.lifecycle.InterfaceC0519o
    public void d(r rVar, AbstractC0515k.a aVar) {
        Intrinsics.checkNotNullParameter(rVar, "source");
        Intrinsics.checkNotNullParameter(aVar, "event");
        if (c().b().compareTo(AbstractC0515k.b.DESTROYED) <= 0) {
            c().d(this);
            v0.d(t(), (CancellationException) null, 1, (Object) null);
        }
    }

    public final void i() {
        O7.g.d(this, O7.X.c().Q(), (O7.J) null, new a(null), 2, (Object) null);
    }

    public CoroutineContext t() {
        return this.f7344b;
    }
}
