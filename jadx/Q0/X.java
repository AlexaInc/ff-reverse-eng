package Q0;

import O7.r0;
import O7.v0;
import P0.AbstractC0298t;
import P0.AbstractC0299u;
import P0.InterfaceC0281b;
import P0.InterfaceC0290k;
import Q0.X;
import Y0.InterfaceC0414b;
import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.c;
import androidx.work.impl.WorkDatabase;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class X {

    /* renamed from: a, reason: collision with root package name */
    private final Y0.w f2008a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f2009b;

    /* renamed from: c, reason: collision with root package name */
    private final String f2010c;

    /* renamed from: d, reason: collision with root package name */
    private final WorkerParameters.a f2011d;

    /* renamed from: e, reason: collision with root package name */
    private final androidx.work.c f2012e;

    /* renamed from: f, reason: collision with root package name */
    private final a1.c f2013f;

    /* renamed from: g, reason: collision with root package name */
    private final androidx.work.a f2014g;

    /* renamed from: h, reason: collision with root package name */
    private final InterfaceC0281b f2015h;

    /* renamed from: i, reason: collision with root package name */
    private final X0.a f2016i;

    /* renamed from: j, reason: collision with root package name */
    private final WorkDatabase f2017j;

    /* renamed from: k, reason: collision with root package name */
    private final Y0.x f2018k;

    /* renamed from: l, reason: collision with root package name */
    private final InterfaceC0414b f2019l;

    /* renamed from: m, reason: collision with root package name */
    private final List f2020m;

    /* renamed from: n, reason: collision with root package name */
    private final String f2021n;

    /* renamed from: o, reason: collision with root package name */
    private final O7.x f2022o;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final androidx.work.a f2023a;

        /* renamed from: b, reason: collision with root package name */
        private final a1.c f2024b;

        /* renamed from: c, reason: collision with root package name */
        private final X0.a f2025c;

        /* renamed from: d, reason: collision with root package name */
        private final WorkDatabase f2026d;

        /* renamed from: e, reason: collision with root package name */
        private final Y0.w f2027e;

        /* renamed from: f, reason: collision with root package name */
        private final List f2028f;

        /* renamed from: g, reason: collision with root package name */
        private final Context f2029g;

        /* renamed from: h, reason: collision with root package name */
        private androidx.work.c f2030h;

        /* renamed from: i, reason: collision with root package name */
        private WorkerParameters.a f2031i;

        public a(Context context, androidx.work.a aVar, a1.c cVar, X0.a aVar2, WorkDatabase workDatabase, Y0.w wVar, List list) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(aVar, "configuration");
            Intrinsics.checkNotNullParameter(cVar, "workTaskExecutor");
            Intrinsics.checkNotNullParameter(aVar2, "foregroundProcessor");
            Intrinsics.checkNotNullParameter(workDatabase, "workDatabase");
            Intrinsics.checkNotNullParameter(wVar, "workSpec");
            Intrinsics.checkNotNullParameter(list, "tags");
            this.f2023a = aVar;
            this.f2024b = cVar;
            this.f2025c = aVar2;
            this.f2026d = workDatabase;
            this.f2027e = wVar;
            this.f2028f = list;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            this.f2029g = applicationContext;
            this.f2031i = new WorkerParameters.a();
        }

        public final X a() {
            return new X(this);
        }

        public final Context b() {
            return this.f2029g;
        }

        public final androidx.work.a c() {
            return this.f2023a;
        }

        public final X0.a d() {
            return this.f2025c;
        }

        public final WorkerParameters.a e() {
            return this.f2031i;
        }

        public final List f() {
            return this.f2028f;
        }

        public final WorkDatabase g() {
            return this.f2026d;
        }

        public final Y0.w h() {
            return this.f2027e;
        }

        public final a1.c i() {
            return this.f2024b;
        }

        public final androidx.work.c j() {
            return this.f2030h;
        }

        public final a k(WorkerParameters.a aVar) {
            if (aVar != null) {
                this.f2031i = aVar;
            }
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static abstract class b {

        public static final class a extends b {

            /* renamed from: a, reason: collision with root package name */
            private final c.a f2032a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(c.a aVar) {
                super(null);
                Intrinsics.checkNotNullParameter(aVar, "result");
                this.f2032a = aVar;
            }

            public final c.a a() {
                return this.f2032a;
            }

            public /* synthetic */ a(c.a aVar, int i5, DefaultConstructorMarker defaultConstructorMarker) {
                this((i5 & 1) != 0 ? new c.a.C0134a() : aVar);
            }
        }

        /* renamed from: Q0.X$b$b, reason: collision with other inner class name */
        public static final class C0039b extends b {

            /* renamed from: a, reason: collision with root package name */
            private final c.a f2033a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0039b(c.a aVar) {
                super(null);
                Intrinsics.checkNotNullParameter(aVar, "result");
                this.f2033a = aVar;
            }

            public final c.a a() {
                return this.f2033a;
            }
        }

        public static final class c extends b {

            /* renamed from: a, reason: collision with root package name */
            private final int f2034a;

            public c(int i5) {
                super(null);
                this.f2034a = i5;
            }

            public final int a() {
                return this.f2034a;
            }

            public /* synthetic */ c(int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
                this((i6 & 1) != 0 ? -256 : i5);
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    static final class c extends x7.l implements Function2 {

        /* renamed from: a, reason: collision with root package name */
        int f2035a;

        static final class a extends x7.l implements Function2 {

            /* renamed from: a, reason: collision with root package name */
            int f2037a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ X f2038b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(X x5, v7.c cVar) {
                super(2, cVar);
                this.f2038b = x5;
            }

            public final v7.c create(Object obj, v7.c cVar) {
                return new a(this.f2038b, cVar);
            }

            public final Object invoke(O7.H h5, v7.c cVar) {
                return create(h5, cVar).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                Object e5 = w7.b.e();
                int i5 = this.f2037a;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s7.q.b(obj);
                    return obj;
                }
                s7.q.b(obj);
                X x5 = this.f2038b;
                this.f2037a = 1;
                Object v5 = x5.v(this);
                return v5 == e5 ? e5 : v5;
            }
        }

        c(v7.c cVar) {
            super(2, cVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Boolean h(b bVar, X x5) {
            boolean u5;
            if (bVar instanceof b.C0039b) {
                u5 = x5.r(((b.C0039b) bVar).a());
            } else if (bVar instanceof b.a) {
                x5.x(((b.a) bVar).a());
                u5 = false;
            } else {
                if (!(bVar instanceof b.c)) {
                    throw new s7.n();
                }
                u5 = x5.u(((b.c) bVar).a());
            }
            return Boolean.valueOf(u5);
        }

        public final v7.c create(Object obj, v7.c cVar) {
            return X.this.new c(cVar);
        }

        public final Object invoke(O7.H h5, v7.c cVar) {
            return create(h5, cVar).invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            String str;
            final b aVar;
            Object e5 = w7.b.e();
            int i5 = this.f2035a;
            int i6 = 1;
            c.a aVar2 = null;
            try {
                if (i5 == 0) {
                    s7.q.b(obj);
                    O7.x xVar = X.this.f2022o;
                    a aVar3 = new a(X.this, null);
                    this.f2035a = 1;
                    obj = O7.g.g(xVar, aVar3, this);
                    if (obj == e5) {
                        return e5;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s7.q.b(obj);
                }
                aVar = (b) obj;
            } catch (U e6) {
                aVar = new b.c(e6.a());
            } catch (CancellationException unused) {
                aVar = new b.a(aVar2, i6, aVar2);
            } catch (Throwable th) {
                str = Z.f2054a;
                AbstractC0299u.e().d(str, "Unexpected error in WorkerWrapper", th);
                aVar = new b.a(aVar2, i6, aVar2);
            }
            WorkDatabase workDatabase = X.this.f2017j;
            final X x5 = X.this;
            Object B5 = workDatabase.B(new Callable() { // from class: Q0.Y
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Boolean h5;
                    h5 = X.c.h(X.b.this, x5);
                    return h5;
                }
            });
            Intrinsics.checkNotNullExpressionValue(B5, "workDatabase.runInTransa…          }\n            )");
            return B5;
        }
    }

    static final class d extends x7.d {

        /* renamed from: a, reason: collision with root package name */
        Object f2039a;

        /* renamed from: b, reason: collision with root package name */
        Object f2040b;

        /* renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f2041c;

        /* renamed from: e, reason: collision with root package name */
        int f2043e;

        d(v7.c cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.f2041c = obj;
            this.f2043e |= Integer.MIN_VALUE;
            return X.this.v(this);
        }
    }

    static final class e extends G7.n implements Function1 {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.work.c f2044b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f2045c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f2046d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ X f2047e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(androidx.work.c cVar, boolean z5, String str, X x5) {
            super(1);
            this.f2044b = cVar;
            this.f2045c = z5;
            this.f2046d = str;
            this.f2047e = x5;
        }

        public final void a(Throwable th) {
            if (th instanceof U) {
                this.f2044b.m(((U) th).a());
            }
            if (!this.f2045c || this.f2046d == null) {
                return;
            }
            this.f2047e.f2014g.n().c(this.f2046d, this.f2047e.m().hashCode());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return Unit.a;
        }
    }

    static final class f extends x7.l implements Function2 {

        /* renamed from: a, reason: collision with root package name */
        int f2048a;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.work.c f2050c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC0290k f2051d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(androidx.work.c cVar, InterfaceC0290k interfaceC0290k, v7.c cVar2) {
            super(2, cVar2);
            this.f2050c = cVar;
            this.f2051d = interfaceC0290k;
        }

        public final v7.c create(Object obj, v7.c cVar) {
            return X.this.new f(this.f2050c, this.f2051d, cVar);
        }

        public final Object invoke(O7.H h5, v7.c cVar) {
            return create(h5, cVar).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x003f, code lost:
        
            if (Z0.G.b(r4, r5, r6, r7, r8, r9) == r0) goto L16;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = w7.b.e()
                int r1 = r10.f2048a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                s7.q.b(r11)
                return r11
            L12:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L1a:
                s7.q.b(r11)
                r9 = r10
                goto L42
            L1f:
                s7.q.b(r11)
                Q0.X r11 = Q0.X.this
                android.content.Context r4 = Q0.X.c(r11)
                Q0.X r11 = Q0.X.this
                Y0.w r5 = r11.m()
                androidx.work.c r6 = r10.f2050c
                P0.k r7 = r10.f2051d
                Q0.X r11 = Q0.X.this
                a1.c r8 = Q0.X.f(r11)
                r10.f2048a = r3
                r9 = r10
                java.lang.Object r11 = Z0.G.b(r4, r5, r6, r7, r8, r9)
                if (r11 != r0) goto L42
                goto L7b
            L42:
                java.lang.String r11 = Q0.Z.a()
                Q0.X r1 = Q0.X.this
                P0.u r3 = P0.AbstractC0299u.e()
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                java.lang.String r5 = "Starting work for "
                r4.append(r5)
                Y0.w r1 = r1.m()
                java.lang.String r1 = r1.f3460c
                r4.append(r1)
                java.lang.String r1 = r4.toString()
                r3.a(r11, r1)
                androidx.work.c r11 = r9.f2050c
                Y4.d r11 = r11.l()
                java.lang.String r1 = "worker.startWork()"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r1)
                androidx.work.c r1 = r9.f2050c
                r9.f2048a = r2
                java.lang.Object r11 = Q0.Z.d(r11, r1, r10)
                if (r11 != r0) goto L7c
            L7b:
                return r0
            L7c:
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: Q0.X.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public X(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "builder");
        Y0.w h5 = aVar.h();
        this.f2008a = h5;
        this.f2009b = aVar.b();
        this.f2010c = h5.f3458a;
        this.f2011d = aVar.e();
        this.f2012e = aVar.j();
        this.f2013f = aVar.i();
        androidx.work.a c5 = aVar.c();
        this.f2014g = c5;
        this.f2015h = c5.a();
        this.f2016i = aVar.d();
        WorkDatabase g5 = aVar.g();
        this.f2017j = g5;
        this.f2018k = g5.K();
        this.f2019l = g5.F();
        List f5 = aVar.f();
        this.f2020m = f5;
        this.f2021n = k(f5);
        this.f2022o = v0.b((r0) null, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean A(X x5) {
        boolean z5;
        if (x5.f2018k.q(x5.f2010c) == P0.L.ENQUEUED) {
            x5.f2018k.n(P0.L.RUNNING, x5.f2010c);
            x5.f2018k.v(x5.f2010c);
            x5.f2018k.i(x5.f2010c, -256);
            z5 = true;
        } else {
            z5 = false;
        }
        return Boolean.valueOf(z5);
    }

    private final String k(List list) {
        return "Work [ id=" + this.f2010c + ", tags={ " + CollectionsKt.V(list, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + " } ]";
    }

    private final boolean n(c.a aVar) {
        String str;
        String str2;
        String str3;
        if (aVar instanceof c.a.C0135c) {
            str3 = Z.f2054a;
            AbstractC0299u.e().f(str3, "Worker result SUCCESS for " + this.f2021n);
            return this.f2008a.n() ? t() : y(aVar);
        }
        if (aVar instanceof c.a.b) {
            str2 = Z.f2054a;
            AbstractC0299u.e().f(str2, "Worker result RETRY for " + this.f2021n);
            return s(-256);
        }
        str = Z.f2054a;
        AbstractC0299u.e().f(str, "Worker result FAILURE for " + this.f2021n);
        if (this.f2008a.n()) {
            return t();
        }
        if (aVar == null) {
            aVar = new c.a.C0134a();
        }
        return x(aVar);
    }

    private final void p(String str) {
        List q5 = CollectionsKt.q(new String[]{str});
        while (!q5.isEmpty()) {
            String str2 = (String) CollectionsKt.B(q5);
            if (this.f2018k.q(str2) != P0.L.CANCELLED) {
                this.f2018k.n(P0.L.FAILED, str2);
            }
            q5.addAll(this.f2019l.b(str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean r(c.a aVar) {
        P0.L q5 = this.f2018k.q(this.f2010c);
        this.f2017j.J().a(this.f2010c);
        if (q5 == null) {
            return false;
        }
        if (q5 == P0.L.RUNNING) {
            return n(aVar);
        }
        if (q5.b()) {
            return false;
        }
        return s(-512);
    }

    private final boolean s(int i5) {
        this.f2018k.n(P0.L.ENQUEUED, this.f2010c);
        this.f2018k.l(this.f2010c, this.f2015h.a());
        this.f2018k.x(this.f2010c, this.f2008a.h());
        this.f2018k.d(this.f2010c, -1L);
        this.f2018k.i(this.f2010c, i5);
        return true;
    }

    private final boolean t() {
        this.f2018k.l(this.f2010c, this.f2015h.a());
        this.f2018k.n(P0.L.ENQUEUED, this.f2010c);
        this.f2018k.s(this.f2010c);
        this.f2018k.x(this.f2010c, this.f2008a.h());
        this.f2018k.c(this.f2010c);
        this.f2018k.d(this.f2010c, -1L);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean u(int i5) {
        String str;
        String str2;
        P0.L q5 = this.f2018k.q(this.f2010c);
        if (q5 == null || q5.b()) {
            str = Z.f2054a;
            AbstractC0299u.e().a(str, "Status for " + this.f2010c + " is " + q5 + " ; not doing any work");
            return false;
        }
        str2 = Z.f2054a;
        AbstractC0299u.e().a(str2, "Status for " + this.f2010c + " is " + q5 + "; not doing any work and rescheduling for later execution");
        this.f2018k.n(P0.L.ENQUEUED, this.f2010c);
        this.f2018k.i(this.f2010c, i5);
        this.f2018k.d(this.f2010c, -1L);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object v(v7.c r23) {
        /*
            Method dump skipped, instructions count: 601
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Q0.X.v(v7.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean w(X x5) {
        String str;
        String str2;
        Y0.w wVar = x5.f2008a;
        if (wVar.f3459b != P0.L.ENQUEUED) {
            str2 = Z.f2054a;
            AbstractC0299u.e().a(str2, x5.f2008a.f3460c + " is not in ENQUEUED state. Nothing more to do");
            return Boolean.TRUE;
        }
        if ((!wVar.n() && !x5.f2008a.m()) || x5.f2015h.a() >= x5.f2008a.c()) {
            return Boolean.FALSE;
        }
        AbstractC0299u e5 = AbstractC0299u.e();
        str = Z.f2054a;
        e5.a(str, "Delaying execution for " + x5.f2008a.f3460c + " because it is being executed before schedule.");
        return Boolean.TRUE;
    }

    private final boolean y(c.a aVar) {
        String str;
        this.f2018k.n(P0.L.SUCCEEDED, this.f2010c);
        Intrinsics.d(aVar, "null cannot be cast to non-null type androidx.work.ListenableWorker.Result.Success");
        androidx.work.b d5 = ((c.a.C0135c) aVar).d();
        Intrinsics.checkNotNullExpressionValue(d5, "success.outputData");
        this.f2018k.k(this.f2010c, d5);
        long a5 = this.f2015h.a();
        for (String str2 : this.f2019l.b(this.f2010c)) {
            if (this.f2018k.q(str2) == P0.L.BLOCKED && this.f2019l.c(str2)) {
                str = Z.f2054a;
                AbstractC0299u.e().f(str, "Setting status to enqueued for " + str2);
                this.f2018k.n(P0.L.ENQUEUED, str2);
                this.f2018k.l(str2, a5);
            }
        }
        return false;
    }

    private final boolean z() {
        Object B5 = this.f2017j.B(new Callable() { // from class: Q0.W
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Boolean A5;
                A5 = X.A(X.this);
                return A5;
            }
        });
        Intrinsics.checkNotNullExpressionValue(B5, "workDatabase.runInTransa…e\n            }\n        )");
        return ((Boolean) B5).booleanValue();
    }

    public final Y0.n l() {
        return Y0.z.a(this.f2008a);
    }

    public final Y0.w m() {
        return this.f2008a;
    }

    public final void o(int i5) {
        this.f2022o.c(new U(i5));
    }

    public final Y4.d q() {
        return AbstractC0298t.k(this.f2013f.a().h(v0.b((r0) null, 1, (Object) null)), null, new c(null), 2, null);
    }

    public final boolean x(c.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "result");
        p(this.f2010c);
        androidx.work.b d5 = ((c.a.C0134a) aVar).d();
        Intrinsics.checkNotNullExpressionValue(d5, "failure.outputData");
        this.f2018k.x(this.f2010c, this.f2008a.h());
        this.f2018k.k(this.f2010c, d5);
        return false;
    }
}
