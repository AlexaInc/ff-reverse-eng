package f0;

import O7.H;
import O7.J;
import O7.r0;
import Q7.h;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    private final H f18686a;

    /* renamed from: b, reason: collision with root package name */
    private final Function2 f18687b;

    /* renamed from: c, reason: collision with root package name */
    private final Q7.d f18688c;

    /* renamed from: d, reason: collision with root package name */
    private final C1474a f18689d;

    static final class a extends G7.n implements Function1 {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1 f18690b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ t f18691c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2 f18692d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function1 function1, t tVar, Function2 function2) {
            super(1);
            this.f18690b = function1;
            this.f18691c = tVar;
            this.f18692d = function2;
        }

        public final void a(Throwable th) {
            Unit unit;
            this.f18690b.invoke(th);
            this.f18691c.f18688c.s(th);
            do {
                Object f5 = Q7.h.f(this.f18691c.f18688c.m());
                if (f5 != null) {
                    this.f18692d.invoke(f5, th);
                    unit = Unit.a;
                } else {
                    unit = null;
                }
            } while (unit != null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return Unit.a;
        }
    }

    static final class b extends x7.l implements Function2 {

        /* renamed from: a, reason: collision with root package name */
        Object f18693a;

        /* renamed from: b, reason: collision with root package name */
        int f18694b;

        b(v7.c cVar) {
            super(2, cVar);
        }

        public final v7.c create(Object obj, v7.c cVar) {
            return t.this.new b(cVar);
        }

        public final Object invoke(H h5, v7.c cVar) {
            return create(h5, cVar).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x005a, code lost:
        
            if (r1.invoke(r6, r5) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x005c, code lost:
        
            return r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x004e, code lost:
        
            if (r6 != r0) goto L15;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x005a -> B:6:0x005d). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = w7.b.e()
                int r1 = r5.f18694b
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                s7.q.b(r6)
                goto L5d
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                java.lang.Object r1 = r5.f18693a
                kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
                s7.q.b(r6)
                goto L51
            L22:
                s7.q.b(r6)
                f0.t r6 = f0.t.this
                f0.a r6 = f0.t.c(r6)
                int r6 = r6.b()
                if (r6 <= 0) goto L6c
            L31:
                f0.t r6 = f0.t.this
                O7.H r6 = f0.t.d(r6)
                O7.I.c(r6)
                f0.t r6 = f0.t.this
                kotlin.jvm.functions.Function2 r1 = f0.t.a(r6)
                f0.t r6 = f0.t.this
                Q7.d r6 = f0.t.b(r6)
                r5.f18693a = r1
                r5.f18694b = r3
                java.lang.Object r6 = r6.e(r5)
                if (r6 != r0) goto L51
                goto L5c
            L51:
                r4 = 0
                r5.f18693a = r4
                r5.f18694b = r2
                java.lang.Object r6 = r1.invoke(r6, r5)
                if (r6 != r0) goto L5d
            L5c:
                return r0
            L5d:
                f0.t r6 = f0.t.this
                f0.a r6 = f0.t.c(r6)
                int r6 = r6.a()
                if (r6 != 0) goto L31
                kotlin.Unit r6 = kotlin.Unit.a
                return r6
            L6c:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "Check failed."
                r6.<init>(r0)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: f0.t.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public t(H h5, Function1 function1, Function2 function2, Function2 function22) {
        Intrinsics.checkNotNullParameter(h5, "scope");
        Intrinsics.checkNotNullParameter(function1, "onComplete");
        Intrinsics.checkNotNullParameter(function2, "onUndeliveredElement");
        Intrinsics.checkNotNullParameter(function22, "consumeMessage");
        this.f18686a = h5;
        this.f18687b = function22;
        this.f18688c = Q7.g.b(Integer.MAX_VALUE, (Q7.a) null, (Function1) null, 6, (Object) null);
        this.f18689d = new C1474a(0);
        r0 b5 = h5.t().b(r0.o);
        if (b5 != null) {
            b5.u(new a(function1, this, function2));
        }
    }

    public final void e(Object obj) {
        Object B5 = this.f18688c.B(obj);
        if (B5 instanceof h.a) {
            Throwable e5 = Q7.h.e(B5);
            if (e5 != null) {
                throw e5;
            }
            throw new Q7.n("Channel was closed normally");
        }
        if (!Q7.h.i(B5)) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.f18689d.c() == 0) {
            O7.g.d(this.f18686a, (CoroutineContext) null, (J) null, new b(null), 3, (Object) null);
        }
    }
}
