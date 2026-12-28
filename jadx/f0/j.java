package f0;

import G7.C;
import O7.H;
import O7.r0;
import f0.C1472A;
import f0.p;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class j implements f0.h {

    /* renamed from: m, reason: collision with root package name */
    public static final a f18522m = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final f0.w f18523a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC1477d f18524b;

    /* renamed from: c, reason: collision with root package name */
    private final H f18525c;

    /* renamed from: d, reason: collision with root package name */
    private final R7.e f18526d;

    /* renamed from: e, reason: collision with root package name */
    private final X7.a f18527e;

    /* renamed from: f, reason: collision with root package name */
    private int f18528f;

    /* renamed from: g, reason: collision with root package name */
    private r0 f18529g;

    /* renamed from: h, reason: collision with root package name */
    private final f0.k f18530h;

    /* renamed from: i, reason: collision with root package name */
    private final b f18531i;

    /* renamed from: j, reason: collision with root package name */
    private final s7.i f18532j;

    /* renamed from: k, reason: collision with root package name */
    private final s7.i f18533k;

    /* renamed from: l, reason: collision with root package name */
    private final f0.t f18534l;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final class b extends f0.s {

        /* renamed from: c, reason: collision with root package name */
        private List f18535c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ j f18536d;

        static final class a extends x7.d {

            /* renamed from: a, reason: collision with root package name */
            Object f18537a;

            /* renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f18538b;

            /* renamed from: d, reason: collision with root package name */
            int f18540d;

            a(v7.c cVar) {
                super(cVar);
            }

            public final Object invokeSuspend(Object obj) {
                this.f18538b = obj;
                this.f18540d |= Integer.MIN_VALUE;
                return b.this.b(this);
            }
        }

        /* renamed from: f0.j$b$b, reason: collision with other inner class name */
        static final class C0208b extends x7.l implements Function1 {

            /* renamed from: a, reason: collision with root package name */
            Object f18541a;

            /* renamed from: b, reason: collision with root package name */
            Object f18542b;

            /* renamed from: c, reason: collision with root package name */
            Object f18543c;

            /* renamed from: d, reason: collision with root package name */
            Object f18544d;

            /* renamed from: e, reason: collision with root package name */
            Object f18545e;

            /* renamed from: f, reason: collision with root package name */
            int f18546f;

            /* renamed from: g, reason: collision with root package name */
            int f18547g;

            /* renamed from: h, reason: collision with root package name */
            final /* synthetic */ j f18548h;

            /* renamed from: i, reason: collision with root package name */
            final /* synthetic */ b f18549i;

            /* renamed from: f0.j$b$b$a */
            public static final class a implements f0.m {

                /* renamed from: a, reason: collision with root package name */
                final /* synthetic */ X7.a f18550a;

                /* renamed from: b, reason: collision with root package name */
                final /* synthetic */ G7.z f18551b;

                /* renamed from: c, reason: collision with root package name */
                final /* synthetic */ C f18552c;

                /* renamed from: d, reason: collision with root package name */
                final /* synthetic */ j f18553d;

                /* renamed from: f0.j$b$b$a$a, reason: collision with other inner class name */
                static final class C0209a extends x7.d {

                    /* renamed from: a, reason: collision with root package name */
                    Object f18554a;

                    /* renamed from: b, reason: collision with root package name */
                    Object f18555b;

                    /* renamed from: c, reason: collision with root package name */
                    Object f18556c;

                    /* renamed from: d, reason: collision with root package name */
                    Object f18557d;

                    /* renamed from: e, reason: collision with root package name */
                    Object f18558e;

                    /* renamed from: f, reason: collision with root package name */
                    /* synthetic */ Object f18559f;

                    /* renamed from: h, reason: collision with root package name */
                    int f18561h;

                    C0209a(v7.c cVar) {
                        super(cVar);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.f18559f = obj;
                        this.f18561h |= Integer.MIN_VALUE;
                        return a.this.a(null, this);
                    }
                }

                a(X7.a aVar, G7.z zVar, C c5, j jVar) {
                    this.f18550a = aVar;
                    this.f18551b = zVar;
                    this.f18552c = c5;
                    this.f18553d = jVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:30:0x00ba A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #0 {all -> 0x0056, blocks: (B:27:0x0052, B:28:0x00b2, B:30:0x00ba), top: B:26:0x0052 }] */
                /* JADX WARN: Removed duplicated region for block: B:35:0x00d1  */
                /* JADX WARN: Removed duplicated region for block: B:42:0x009a A[Catch: all -> 0x00d8, TRY_LEAVE, TryCatch #1 {all -> 0x00d8, blocks: (B:40:0x0096, B:42:0x009a, B:45:0x00db, B:46:0x00e2), top: B:39:0x0096 }] */
                /* JADX WARN: Removed duplicated region for block: B:45:0x00db A[Catch: all -> 0x00d8, TRY_ENTER, TryCatch #1 {all -> 0x00d8, blocks: (B:40:0x0096, B:42:0x009a, B:45:0x00db, B:46:0x00e2), top: B:39:0x0096 }] */
                /* JADX WARN: Removed duplicated region for block: B:49:0x0076  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
                @Override // f0.m
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public java.lang.Object a(kotlin.jvm.functions.Function2 r10, v7.c r11) {
                    /*
                        Method dump skipped, instructions count: 231
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: f0.j.b.C0208b.a.a(kotlin.jvm.functions.Function2, v7.c):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0208b(j jVar, b bVar, v7.c cVar) {
                super(1, cVar);
                this.f18548h = jVar;
                this.f18549i = bVar;
            }

            public final v7.c create(v7.c cVar) {
                return new C0208b(this.f18548h, this.f18549i, cVar);
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x00f2  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x010d  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x00af  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00e6  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                /*
                    Method dump skipped, instructions count: 287
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: f0.j.b.C0208b.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(v7.c cVar) {
                return create(cVar).invokeSuspend(Unit.a);
            }
        }

        public b(j jVar, List list) {
            Intrinsics.checkNotNullParameter(list, "initTasksList");
            this.f18536d = jVar;
            this.f18535c = CollectionsKt.m0(list);
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0040  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
        @Override // f0.s
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        protected java.lang.Object b(v7.c r7) {
            /*
                r6 = this;
                boolean r0 = r7 instanceof f0.j.b.a
                if (r0 == 0) goto L13
                r0 = r7
                f0.j$b$a r0 = (f0.j.b.a) r0
                int r1 = r0.f18540d
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f18540d = r1
                goto L18
            L13:
                f0.j$b$a r0 = new f0.j$b$a
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.f18538b
                java.lang.Object r1 = w7.b.e()
                int r2 = r0.f18540d
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L40
                if (r2 == r4) goto L38
                if (r2 != r3) goto L30
                java.lang.Object r0 = r0.f18537a
                f0.j$b r0 = (f0.j.b) r0
                s7.q.b(r7)
                goto L6b
            L30:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L38:
                java.lang.Object r0 = r0.f18537a
                f0.j$b r0 = (f0.j.b) r0
                s7.q.b(r7)
                goto L7d
            L40:
                s7.q.b(r7)
                java.util.List r7 = r6.f18535c
                if (r7 == 0) goto L6e
                kotlin.jvm.internal.Intrinsics.c(r7)
                boolean r7 = r7.isEmpty()
                if (r7 == 0) goto L51
                goto L6e
            L51:
                f0.j r7 = r6.f18536d
                f0.n r7 = f0.j.c(r7)
                f0.j$b$b r2 = new f0.j$b$b
                f0.j r4 = r6.f18536d
                r5 = 0
                r2.<init>(r4, r6, r5)
                r0.f18537a = r6
                r0.f18540d = r3
                java.lang.Object r7 = r7.e(r2, r0)
                if (r7 != r1) goto L6a
                goto L7b
            L6a:
                r0 = r6
            L6b:
                f0.e r7 = (f0.C1478e) r7
                goto L7f
            L6e:
                f0.j r7 = r6.f18536d
                r0.f18537a = r6
                r0.f18540d = r4
                r2 = 0
                java.lang.Object r7 = f0.j.n(r7, r2, r0)
                if (r7 != r1) goto L7c
            L7b:
                return r1
            L7c:
                r0 = r6
            L7d:
                f0.e r7 = (f0.C1478e) r7
            L7f:
                f0.j r0 = r0.f18536d
                f0.k r0 = f0.j.d(r0)
                r0.c(r7)
                kotlin.Unit r7 = kotlin.Unit.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: f0.j.b.b(v7.c):java.lang.Object");
        }
    }

    static final class c extends G7.n implements Function0 {
        c() {
            super(0);
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final f0.n invoke() {
            return j.this.s().b();
        }
    }

    static final class d extends x7.l implements Function2 {

        /* renamed from: a, reason: collision with root package name */
        Object f18563a;

        /* renamed from: b, reason: collision with root package name */
        int f18564b;

        /* renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f18565c;

        static final class a extends x7.l implements Function2 {

            /* renamed from: a, reason: collision with root package name */
            int f18567a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ j f18568b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(j jVar, v7.c cVar) {
                super(2, cVar);
                this.f18568b = jVar;
            }

            public final v7.c create(Object obj, v7.c cVar) {
                return new a(this.f18568b, cVar);
            }

            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object invoke(R7.f fVar, v7.c cVar) {
                return create(fVar, cVar).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                Object e5 = w7.b.e();
                int i5 = this.f18567a;
                if (i5 == 0) {
                    s7.q.b(obj);
                    j jVar = this.f18568b;
                    this.f18567a = 1;
                    if (jVar.u(this) == e5) {
                        return e5;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s7.q.b(obj);
                }
                return Unit.a;
            }
        }

        static final class b extends x7.l implements Function2 {

            /* renamed from: a, reason: collision with root package name */
            int f18569a;

            /* renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f18570b;

            b(v7.c cVar) {
                super(2, cVar);
            }

            public final v7.c create(Object obj, v7.c cVar) {
                b bVar = new b(cVar);
                bVar.f18570b = obj;
                return bVar;
            }

            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object invoke(f0.v vVar, v7.c cVar) {
                return create(vVar, cVar).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                w7.b.e();
                if (this.f18569a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s7.q.b(obj);
                return x7.b.a(!(((f0.v) this.f18570b) instanceof f0.l));
            }
        }

        static final class c extends x7.l implements Function2 {

            /* renamed from: a, reason: collision with root package name */
            int f18571a;

            /* renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f18572b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ f0.v f18573c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(f0.v vVar, v7.c cVar) {
                super(2, cVar);
                this.f18573c = vVar;
            }

            public final v7.c create(Object obj, v7.c cVar) {
                c cVar2 = new c(this.f18573c, cVar);
                cVar2.f18572b = obj;
                return cVar2;
            }

            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object invoke(f0.v vVar, v7.c cVar) {
                return create(vVar, cVar).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                w7.b.e();
                if (this.f18571a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s7.q.b(obj);
                f0.v vVar = (f0.v) this.f18572b;
                return x7.b.a((vVar instanceof C1478e) && vVar.a() <= this.f18573c.a());
            }
        }

        /* renamed from: f0.j$d$d, reason: collision with other inner class name */
        static final class C0210d extends x7.l implements F7.n {

            /* renamed from: a, reason: collision with root package name */
            int f18574a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ j f18575b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0210d(j jVar, v7.c cVar) {
                super(3, cVar);
                this.f18575b = jVar;
            }

            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object d(R7.f fVar, Throwable th, v7.c cVar) {
                return new C0210d(this.f18575b, cVar).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                Object e5 = w7.b.e();
                int i5 = this.f18574a;
                if (i5 == 0) {
                    s7.q.b(obj);
                    j jVar = this.f18575b;
                    this.f18574a = 1;
                    if (jVar.p(this) == e5) {
                        return e5;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s7.q.b(obj);
                }
                return Unit.a;
            }
        }

        public static final class e implements R7.e {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ R7.e f18576a;

            public static final class a implements R7.f {

                /* renamed from: a, reason: collision with root package name */
                final /* synthetic */ R7.f f18577a;

                /* renamed from: f0.j$d$e$a$a, reason: collision with other inner class name */
                public static final class C0211a extends x7.d {

                    /* renamed from: a, reason: collision with root package name */
                    /* synthetic */ Object f18578a;

                    /* renamed from: b, reason: collision with root package name */
                    int f18579b;

                    public C0211a(v7.c cVar) {
                        super(cVar);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.f18578a = obj;
                        this.f18579b |= Integer.MIN_VALUE;
                        return a.this.e(null, this);
                    }
                }

                public a(R7.f fVar) {
                    this.f18577a = fVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object e(java.lang.Object r5, v7.c r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof f0.j.d.e.a.C0211a
                        if (r0 == 0) goto L13
                        r0 = r6
                        f0.j$d$e$a$a r0 = (f0.j.d.e.a.C0211a) r0
                        int r1 = r0.f18579b
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f18579b = r1
                        goto L18
                    L13:
                        f0.j$d$e$a$a r0 = new f0.j$d$e$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.f18578a
                        java.lang.Object r1 = w7.b.e()
                        int r2 = r0.f18579b
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        s7.q.b(r6)
                        goto L4f
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        s7.q.b(r6)
                        R7.f r6 = r4.f18577a
                        f0.v r5 = (f0.v) r5
                        boolean r2 = r5 instanceof f0.q
                        if (r2 != 0) goto L69
                        boolean r2 = r5 instanceof f0.C1478e
                        if (r2 == 0) goto L52
                        f0.e r5 = (f0.C1478e) r5
                        java.lang.Object r5 = r5.c()
                        r0.f18579b = r3
                        java.lang.Object r5 = r6.e(r5, r0)
                        if (r5 != r1) goto L4f
                        return r1
                    L4f:
                        kotlin.Unit r5 = kotlin.Unit.a
                        return r5
                    L52:
                        boolean r6 = r5 instanceof f0.l
                        if (r6 == 0) goto L57
                        goto L59
                    L57:
                        boolean r3 = r5 instanceof f0.z
                    L59:
                        if (r3 == 0) goto L63
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"
                        r5.<init>(r6)
                        throw r5
                    L63:
                        s7.n r5 = new s7.n
                        r5.<init>()
                        throw r5
                    L69:
                        f0.q r5 = (f0.q) r5
                        java.lang.Throwable r5 = r5.b()
                        throw r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: f0.j.d.e.a.e(java.lang.Object, v7.c):java.lang.Object");
                }
            }

            public e(R7.e eVar) {
                this.f18576a = eVar;
            }

            public Object b(R7.f fVar, v7.c cVar) {
                Object b5 = this.f18576a.b(new a(fVar), cVar);
                return b5 == w7.b.e() ? b5 : Unit.a;
            }
        }

        d(v7.c cVar) {
            super(2, cVar);
        }

        public final v7.c create(Object obj, v7.c cVar) {
            d dVar = j.this.new d(cVar);
            dVar.f18565c = obj;
            return dVar;
        }

        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(R7.f fVar, v7.c cVar) {
            return create(fVar, cVar).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x00bb, code lost:
        
            if (R7.g.k(r1, r9, r8) == r0) goto L33;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = w7.b.e()
                int r1 = r8.f18564b
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L32
                if (r1 == r4) goto L2a
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                s7.q.b(r9)
                goto Lbe
            L16:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L1e:
                java.lang.Object r1 = r8.f18563a
                f0.v r1 = (f0.v) r1
                java.lang.Object r3 = r8.f18565c
                R7.f r3 = (R7.f) r3
                s7.q.b(r9)
                goto L67
            L2a:
                java.lang.Object r1 = r8.f18565c
                R7.f r1 = (R7.f) r1
                s7.q.b(r9)
                goto L4b
            L32:
                s7.q.b(r9)
                java.lang.Object r9 = r8.f18565c
                R7.f r9 = (R7.f) r9
                f0.j r1 = f0.j.this
                r8.f18565c = r9
                r8.f18564b = r4
                r4 = 0
                java.lang.Object r1 = f0.j.o(r1, r4, r8)
                if (r1 != r0) goto L48
                goto Lbd
            L48:
                r7 = r1
                r1 = r9
                r9 = r7
            L4b:
                f0.v r9 = (f0.v) r9
                boolean r4 = r9 instanceof f0.C1478e
                if (r4 == 0) goto L6a
                r4 = r9
                f0.e r4 = (f0.C1478e) r4
                java.lang.Object r4 = r4.c()
                r8.f18565c = r1
                r8.f18563a = r9
                r8.f18564b = r3
                java.lang.Object r3 = r1.e(r4, r8)
                if (r3 != r0) goto L65
                goto Lbd
            L65:
                r3 = r1
                r1 = r9
            L67:
                r9 = r1
                r1 = r3
                goto L79
            L6a:
                boolean r3 = r9 instanceof f0.z
                if (r3 != 0) goto Lc8
                boolean r3 = r9 instanceof f0.q
                if (r3 != 0) goto Lc1
                boolean r3 = r9 instanceof f0.l
                if (r3 == 0) goto L79
                kotlin.Unit r9 = kotlin.Unit.a
                return r9
            L79:
                f0.j r3 = f0.j.this
                f0.k r3 = f0.j.d(r3)
                R7.e r3 = r3.b()
                f0.j$d$a r4 = new f0.j$d$a
                f0.j r5 = f0.j.this
                r6 = 0
                r4.<init>(r5, r6)
                R7.e r3 = R7.g.r(r3, r4)
                f0.j$d$b r4 = new f0.j$d$b
                r4.<init>(r6)
                R7.e r3 = R7.g.t(r3, r4)
                f0.j$d$c r4 = new f0.j$d$c
                r4.<init>(r9, r6)
                R7.e r9 = R7.g.i(r3, r4)
                f0.j$d$e r3 = new f0.j$d$e
                r3.<init>(r9)
                f0.j$d$d r9 = new f0.j$d$d
                f0.j r4 = f0.j.this
                r9.<init>(r4, r6)
                R7.e r9 = R7.g.p(r3, r9)
                r8.f18565c = r6
                r8.f18563a = r6
                r8.f18564b = r2
                java.lang.Object r9 = R7.g.k(r1, r9, r8)
                if (r9 != r0) goto Lbe
            Lbd:
                return r0
            Lbe:
                kotlin.Unit r9 = kotlin.Unit.a
                return r9
            Lc1:
                f0.q r9 = (f0.q) r9
                java.lang.Throwable r9 = r9.b()
                throw r9
            Lc8:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"
                r9.<init>(r0)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: f0.j.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static final class e extends x7.d {

        /* renamed from: a, reason: collision with root package name */
        Object f18581a;

        /* renamed from: b, reason: collision with root package name */
        Object f18582b;

        /* renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f18583c;

        /* renamed from: e, reason: collision with root package name */
        int f18585e;

        e(v7.c cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.f18583c = obj;
            this.f18585e |= Integer.MIN_VALUE;
            return j.this.p(this);
        }
    }

    static final class f extends x7.l implements Function1 {

        /* renamed from: a, reason: collision with root package name */
        int f18586a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1 f18587b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Function1 function1, v7.c cVar) {
            super(1, cVar);
            this.f18587b = function1;
        }

        public final v7.c create(v7.c cVar) {
            return new f(this.f18587b, cVar);
        }

        public final Object invokeSuspend(Object obj) {
            Object e5 = w7.b.e();
            int i5 = this.f18586a;
            if (i5 != 0) {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s7.q.b(obj);
                return obj;
            }
            s7.q.b(obj);
            Function1 function1 = this.f18587b;
            this.f18586a = 1;
            Object invoke = function1.invoke(this);
            return invoke == e5 ? e5 : invoke;
        }

        public final Object invoke(v7.c cVar) {
            return create(cVar).invokeSuspend(Unit.a);
        }
    }

    static final class g extends x7.d {

        /* renamed from: a, reason: collision with root package name */
        Object f18588a;

        /* renamed from: b, reason: collision with root package name */
        Object f18589b;

        /* renamed from: c, reason: collision with root package name */
        Object f18590c;

        /* renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f18591d;

        /* renamed from: f, reason: collision with root package name */
        int f18593f;

        g(v7.c cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.f18591d = obj;
            this.f18593f |= Integer.MIN_VALUE;
            return j.this.t(null, this);
        }
    }

    static final class h extends x7.d {

        /* renamed from: a, reason: collision with root package name */
        Object f18594a;

        /* renamed from: b, reason: collision with root package name */
        Object f18595b;

        /* renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f18596c;

        /* renamed from: e, reason: collision with root package name */
        int f18598e;

        h(v7.c cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.f18596c = obj;
            this.f18598e |= Integer.MIN_VALUE;
            return j.this.u(this);
        }
    }

    static final class i extends x7.l implements Function2 {

        /* renamed from: a, reason: collision with root package name */
        int f18599a;

        static final class a implements R7.f {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ j f18601a;

            a(j jVar) {
                this.f18601a = jVar;
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object e(Unit unit, v7.c cVar) {
                if (this.f18601a.f18530h.a() instanceof f0.l) {
                    return Unit.a;
                }
                Object w5 = this.f18601a.w(true, cVar);
                return w5 == w7.b.e() ? w5 : Unit.a;
            }
        }

        i(v7.c cVar) {
            super(2, cVar);
        }

        public final v7.c create(Object obj, v7.c cVar) {
            return j.this.new i(cVar);
        }

        public final Object invoke(H h5, v7.c cVar) {
            return create(h5, cVar).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x004b, code lost:
        
            if (r5.b(r1, r4) == r0) goto L15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
        
            return r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
        
            if (r5.a(r4) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = w7.b.e()
                int r1 = r4.f18599a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                s7.q.b(r5)
                goto L4e
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                s7.q.b(r5)
                goto L30
            L1e:
                s7.q.b(r5)
                f0.j r5 = f0.j.this
                f0.j$b r5 = f0.j.e(r5)
                r4.f18599a = r3
                java.lang.Object r5 = r5.a(r4)
                if (r5 != r0) goto L30
                goto L4d
            L30:
                f0.j r5 = f0.j.this
                f0.n r5 = f0.j.c(r5)
                R7.e r5 = r5.c()
                R7.e r5 = R7.g.g(r5)
                f0.j$i$a r1 = new f0.j$i$a
                f0.j r3 = f0.j.this
                r1.<init>(r3)
                r4.f18599a = r2
                java.lang.Object r5 = r5.b(r1, r4)
                if (r5 != r0) goto L4e
            L4d:
                return r0
            L4e:
                kotlin.Unit r5 = kotlin.Unit.a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: f0.j.i.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* renamed from: f0.j$j, reason: collision with other inner class name */
    static final class C0212j extends x7.d {

        /* renamed from: a, reason: collision with root package name */
        Object f18602a;

        /* renamed from: b, reason: collision with root package name */
        int f18603b;

        /* renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f18604c;

        /* renamed from: e, reason: collision with root package name */
        int f18606e;

        C0212j(v7.c cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.f18604c = obj;
            this.f18606e |= Integer.MIN_VALUE;
            return j.this.v(this);
        }
    }

    static final class k extends x7.d {

        /* renamed from: a, reason: collision with root package name */
        Object f18607a;

        /* renamed from: b, reason: collision with root package name */
        Object f18608b;

        /* renamed from: c, reason: collision with root package name */
        boolean f18609c;

        /* renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f18610d;

        /* renamed from: f, reason: collision with root package name */
        int f18612f;

        k(v7.c cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.f18610d = obj;
            this.f18612f |= Integer.MIN_VALUE;
            return j.this.w(false, this);
        }
    }

    static final class l extends x7.l implements Function1 {

        /* renamed from: a, reason: collision with root package name */
        Object f18613a;

        /* renamed from: b, reason: collision with root package name */
        int f18614b;

        l(v7.c cVar) {
            super(1, cVar);
        }

        public final v7.c create(v7.c cVar) {
            return j.this.new l(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            Throwable th;
            f0.v vVar;
            Object e5 = w7.b.e();
            int i5 = this.f18614b;
            try {
            } catch (Throwable th2) {
                f0.n r5 = j.this.r();
                this.f18613a = th2;
                this.f18614b = 2;
                Object b5 = r5.b(this);
                if (b5 != e5) {
                    th = th2;
                    obj = b5;
                }
            }
            if (i5 == 0) {
                s7.q.b(obj);
                j jVar = j.this;
                this.f18614b = 1;
                obj = jVar.y(true, this);
                if (obj == e5) {
                    return e5;
                }
            } else {
                if (i5 != 1) {
                    if (i5 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th = (Throwable) this.f18613a;
                    s7.q.b(obj);
                    vVar = new f0.q(th, ((Number) obj).intValue());
                    return s7.u.a(vVar, x7.b.a(true));
                }
                s7.q.b(obj);
            }
            vVar = (f0.v) obj;
            return s7.u.a(vVar, x7.b.a(true));
        }

        public final Object invoke(v7.c cVar) {
            return create(cVar).invokeSuspend(Unit.a);
        }
    }

    static final class m extends x7.l implements Function2 {

        /* renamed from: a, reason: collision with root package name */
        Object f18616a;

        /* renamed from: b, reason: collision with root package name */
        int f18617b;

        /* renamed from: c, reason: collision with root package name */
        /* synthetic */ boolean f18618c;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f18620e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(int i5, v7.c cVar) {
            super(2, cVar);
            this.f18620e = i5;
        }

        public final v7.c create(Object obj, v7.c cVar) {
            m mVar = j.this.new m(this.f18620e, cVar);
            mVar.f18618c = ((Boolean) obj).booleanValue();
            return mVar;
        }

        public final Object g(boolean z5, v7.c cVar) {
            return create(Boolean.valueOf(z5), cVar).invokeSuspend(Unit.a);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return g(((Boolean) obj).booleanValue(), (v7.c) obj2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v15 */
        /* JADX WARN: Type inference failed for: r1v9 */
        public final Object invokeSuspend(Object obj) {
            Throwable th;
            int i5;
            boolean z5;
            f0.v vVar;
            boolean z6;
            Object e5 = w7.b.e();
            boolean z7 = this.f18617b;
            try {
            } catch (Throwable th2) {
                if (z7 != 0) {
                    f0.n r5 = j.this.r();
                    this.f18616a = th2;
                    this.f18618c = z7;
                    this.f18617b = 2;
                    Object b5 = r5.b(this);
                    if (b5 != e5) {
                        z5 = z7;
                        th = th2;
                        obj = b5;
                    }
                } else {
                    boolean z8 = z7;
                    th = th2;
                    i5 = this.f18620e;
                    z5 = z8;
                }
            }
            if (z7 == 0) {
                s7.q.b(obj);
                boolean z9 = this.f18618c;
                j jVar = j.this;
                this.f18618c = z9;
                this.f18617b = 1;
                obj = jVar.y(z9, this);
                z7 = z9;
                if (obj == e5) {
                    return e5;
                }
            } else {
                if (z7 != 1) {
                    if (z7 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z5 = this.f18618c;
                    th = (Throwable) this.f18616a;
                    s7.q.b(obj);
                    i5 = ((Number) obj).intValue();
                    f0.q qVar = new f0.q(th, i5);
                    z6 = z5;
                    vVar = qVar;
                    return s7.u.a(vVar, x7.b.a(z6));
                }
                boolean z10 = this.f18618c;
                s7.q.b(obj);
                z7 = z10;
            }
            vVar = (f0.v) obj;
            z6 = z7;
            return s7.u.a(vVar, x7.b.a(z6));
        }
    }

    static final class n extends x7.d {

        /* renamed from: a, reason: collision with root package name */
        Object f18621a;

        /* renamed from: b, reason: collision with root package name */
        Object f18622b;

        /* renamed from: c, reason: collision with root package name */
        Object f18623c;

        /* renamed from: d, reason: collision with root package name */
        Object f18624d;

        /* renamed from: e, reason: collision with root package name */
        boolean f18625e;

        /* renamed from: f, reason: collision with root package name */
        int f18626f;

        /* renamed from: g, reason: collision with root package name */
        /* synthetic */ Object f18627g;

        /* renamed from: i, reason: collision with root package name */
        int f18629i;

        n(v7.c cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.f18627g = obj;
            this.f18629i |= Integer.MIN_VALUE;
            return j.this.y(false, this);
        }
    }

    static final class o extends x7.l implements Function2 {

        /* renamed from: a, reason: collision with root package name */
        Object f18630a;

        /* renamed from: b, reason: collision with root package name */
        int f18631b;

        /* renamed from: c, reason: collision with root package name */
        /* synthetic */ boolean f18632c;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f18634e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(int i5, v7.c cVar) {
            super(2, cVar);
            this.f18634e = i5;
        }

        public final v7.c create(Object obj, v7.c cVar) {
            o oVar = j.this.new o(this.f18634e, cVar);
            oVar.f18632c = ((Boolean) obj).booleanValue();
            return oVar;
        }

        public final Object g(boolean z5, v7.c cVar) {
            return create(Boolean.valueOf(z5), cVar).invokeSuspend(Unit.a);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return g(((Boolean) obj).booleanValue(), (v7.c) obj2);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x0031, code lost:
        
            if (r6 == r0) goto L16;
         */
        /* JADX WARN: Removed duplicated region for block: B:13:0x005e  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0059  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = w7.b.e()
                int r1 = r5.f18631b
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1c
                if (r1 != r2) goto L14
                java.lang.Object r0 = r5.f18630a
                s7.q.b(r6)
                goto L49
            L14:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1c:
                boolean r1 = r5.f18632c
                s7.q.b(r6)
                goto L34
            L22:
                s7.q.b(r6)
                boolean r1 = r5.f18632c
                f0.j r6 = f0.j.this
                r5.f18632c = r1
                r5.f18631b = r3
                java.lang.Object r6 = f0.j.m(r6, r5)
                if (r6 != r0) goto L34
                goto L46
            L34:
                if (r1 == 0) goto L50
                f0.j r1 = f0.j.this
                f0.n r1 = f0.j.c(r1)
                r5.f18630a = r6
                r5.f18631b = r2
                java.lang.Object r1 = r1.b(r5)
                if (r1 != r0) goto L47
            L46:
                return r0
            L47:
                r0 = r6
                r6 = r1
            L49:
                java.lang.Number r6 = (java.lang.Number) r6
                int r6 = r6.intValue()
                goto L55
            L50:
                int r0 = r5.f18634e
                r4 = r0
                r0 = r6
                r6 = r4
            L55:
                f0.e r1 = new f0.e
                if (r0 == 0) goto L5e
                int r2 = r0.hashCode()
                goto L5f
            L5e:
                r2 = 0
            L5f:
                r1.<init>(r0, r2, r6)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: f0.j.o.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static final class p extends x7.l implements Function1 {

        /* renamed from: a, reason: collision with root package name */
        Object f18635a;

        /* renamed from: b, reason: collision with root package name */
        int f18636b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ C f18637c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ j f18638d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ G7.A f18639e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(C c5, j jVar, G7.A a5, v7.c cVar) {
            super(1, cVar);
            this.f18637c = c5;
            this.f18638d = jVar;
            this.f18639e = a5;
        }

        public final v7.c create(v7.c cVar) {
            return new p(this.f18637c, this.f18638d, this.f18639e, cVar);
        }

        public final Object invokeSuspend(Object obj) {
            G7.A a5;
            C c5;
            G7.A a6;
            Object e5 = w7.b.e();
            int i5 = this.f18636b;
            try {
            } catch (C1476c unused) {
                G7.A a7 = this.f18639e;
                j jVar = this.f18638d;
                Object obj2 = this.f18637c.a;
                this.f18635a = a7;
                this.f18636b = 3;
                Object B5 = jVar.B(obj2, true, this);
                if (B5 != e5) {
                    a5 = a7;
                    obj = B5;
                }
            }
            if (i5 == 0) {
                s7.q.b(obj);
                c5 = this.f18637c;
                j jVar2 = this.f18638d;
                this.f18635a = c5;
                this.f18636b = 1;
                obj = jVar2.x(this);
                if (obj == e5) {
                    return e5;
                }
            } else {
                if (i5 != 1) {
                    if (i5 == 2) {
                        a6 = (G7.A) this.f18635a;
                        s7.q.b(obj);
                        a6.a = ((Number) obj).intValue();
                        return Unit.a;
                    }
                    if (i5 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    a5 = (G7.A) this.f18635a;
                    s7.q.b(obj);
                    a5.a = ((Number) obj).intValue();
                    return Unit.a;
                }
                c5 = (C) this.f18635a;
                s7.q.b(obj);
            }
            c5.a = obj;
            a6 = this.f18639e;
            f0.n r5 = this.f18638d.r();
            this.f18635a = a6;
            this.f18636b = 2;
            obj = r5.b(this);
            if (obj == e5) {
                return e5;
            }
            a6.a = ((Number) obj).intValue();
            return Unit.a;
        }

        public final Object invoke(v7.c cVar) {
            return create(cVar).invokeSuspend(Unit.a);
        }
    }

    static final class q extends x7.l implements Function2 {

        /* renamed from: a, reason: collision with root package name */
        int f18640a;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f18642c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(boolean z5, v7.c cVar) {
            super(2, cVar);
            this.f18642c = z5;
        }

        public final v7.c create(Object obj, v7.c cVar) {
            return j.this.new q(this.f18642c, cVar);
        }

        public final Object invoke(H h5, v7.c cVar) {
            return create(h5, cVar).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0051, code lost:
        
            if (r5 == r0) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0053, code lost:
        
            return r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0044, code lost:
        
            if (r5.v(r4) == r0) goto L22;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = w7.b.e()
                int r1 = r4.f18640a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                s7.q.b(r5)
                goto L54
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                s7.q.b(r5)     // Catch: java.lang.Throwable -> L1e
                goto L47
            L1e:
                r5 = move-exception
                goto L57
            L20:
                s7.q.b(r5)
                f0.j r5 = f0.j.this
                f0.k r5 = f0.j.d(r5)
                f0.v r5 = r5.a()
                boolean r5 = r5 instanceof f0.l
                if (r5 == 0) goto L3c
                f0.j r5 = f0.j.this
                f0.k r5 = f0.j.d(r5)
                f0.v r5 = r5.a()
                return r5
            L3c:
                f0.j r5 = f0.j.this     // Catch: java.lang.Throwable -> L1e
                r4.f18640a = r3     // Catch: java.lang.Throwable -> L1e
                java.lang.Object r5 = f0.j.k(r5, r4)     // Catch: java.lang.Throwable -> L1e
                if (r5 != r0) goto L47
                goto L53
            L47:
                f0.j r5 = f0.j.this
                boolean r1 = r4.f18642c
                r4.f18640a = r2
                java.lang.Object r5 = f0.j.l(r5, r1, r4)
                if (r5 != r0) goto L54
            L53:
                return r0
            L54:
                f0.v r5 = (f0.v) r5
                return r5
            L57:
                f0.q r0 = new f0.q
                r1 = -1
                r0.<init>(r5, r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: f0.j.q.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static final class r extends G7.n implements Function0 {
        r() {
            super(0);
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final f0.x invoke() {
            return j.this.f18523a.a();
        }
    }

    static final class s extends x7.l implements Function1 {

        /* renamed from: a, reason: collision with root package name */
        Object f18644a;

        /* renamed from: b, reason: collision with root package name */
        int f18645b;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ CoroutineContext f18647d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2 f18648e;

        static final class a extends x7.l implements Function2 {

            /* renamed from: a, reason: collision with root package name */
            int f18649a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2 f18650b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ C1478e f18651c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Function2 function2, C1478e c1478e, v7.c cVar) {
                super(2, cVar);
                this.f18650b = function2;
                this.f18651c = c1478e;
            }

            public final v7.c create(Object obj, v7.c cVar) {
                return new a(this.f18650b, this.f18651c, cVar);
            }

            public final Object invoke(H h5, v7.c cVar) {
                return create(h5, cVar).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                Object e5 = w7.b.e();
                int i5 = this.f18649a;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s7.q.b(obj);
                    return obj;
                }
                s7.q.b(obj);
                Function2 function2 = this.f18650b;
                Object c5 = this.f18651c.c();
                this.f18649a = 1;
                Object invoke = function2.invoke(c5, this);
                return invoke == e5 ? e5 : invoke;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(CoroutineContext coroutineContext, Function2 function2, v7.c cVar) {
            super(1, cVar);
            this.f18647d = coroutineContext;
            this.f18648e = function2;
        }

        public final v7.c create(v7.c cVar) {
            return j.this.new s(this.f18647d, this.f18648e, cVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
        
            if (r9 == r0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0036, code lost:
        
            if (r9 == r0) goto L23;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = w7.b.e()
                int r1 = r8.f18645b
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L2b
                if (r1 == r4) goto L27
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                java.lang.Object r0 = r8.f18644a
                s7.q.b(r9)
                return r0
            L17:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L1f:
                java.lang.Object r1 = r8.f18644a
                f0.e r1 = (f0.C1478e) r1
                s7.q.b(r9)
                goto L51
            L27:
                s7.q.b(r9)
                goto L39
            L2b:
                s7.q.b(r9)
                f0.j r9 = f0.j.this
                r8.f18645b = r4
                java.lang.Object r9 = f0.j.n(r9, r4, r8)
                if (r9 != r0) goto L39
                goto L6a
            L39:
                r1 = r9
                f0.e r1 = (f0.C1478e) r1
                kotlin.coroutines.CoroutineContext r9 = r8.f18647d
                f0.j$s$a r5 = new f0.j$s$a
                kotlin.jvm.functions.Function2 r6 = r8.f18648e
                r7 = 0
                r5.<init>(r6, r1, r7)
                r8.f18644a = r1
                r8.f18645b = r3
                java.lang.Object r9 = O7.g.g(r9, r5, r8)
                if (r9 != r0) goto L51
                goto L6a
            L51:
                r1.b()
                java.lang.Object r1 = r1.c()
                boolean r1 = kotlin.jvm.internal.Intrinsics.a(r1, r9)
                if (r1 != 0) goto L6b
                f0.j r1 = f0.j.this
                r8.f18644a = r9
                r8.f18645b = r2
                java.lang.Object r1 = r1.B(r9, r4, r8)
                if (r1 != r0) goto L6b
            L6a:
                return r0
            L6b:
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: f0.j.s.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(v7.c cVar) {
            return create(cVar).invokeSuspend(Unit.a);
        }
    }

    static final class t extends x7.l implements Function2 {

        /* renamed from: a, reason: collision with root package name */
        int f18652a;

        /* renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f18653b;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2 f18655d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        t(Function2 function2, v7.c cVar) {
            super(2, cVar);
            this.f18655d = function2;
        }

        public final v7.c create(Object obj, v7.c cVar) {
            t tVar = j.this.new t(this.f18655d, cVar);
            tVar.f18653b = obj;
            return tVar;
        }

        public final Object invoke(H h5, v7.c cVar) {
            return create(h5, cVar).invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object e5 = w7.b.e();
            int i5 = this.f18652a;
            if (i5 != 0) {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s7.q.b(obj);
                return obj;
            }
            s7.q.b(obj);
            H h5 = (H) this.f18653b;
            O7.u b5 = O7.w.b((r0) null, 1, (Object) null);
            j.this.f18534l.e(new p.a(this.f18655d, b5, j.this.f18530h.a(), h5.t()));
            this.f18652a = 1;
            Object O5 = b5.O(this);
            return O5 == e5 ? e5 : O5;
        }
    }

    static final class u extends G7.n implements Function1 {
        u() {
            super(1);
        }

        public final void a(Throwable th) {
            if (th != null) {
                j.this.f18530h.c(new f0.l(th));
            }
            if (j.this.f18532j.isInitialized()) {
                j.this.s().close();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return Unit.a;
        }
    }

    static final class v extends G7.n implements Function2 {

        /* renamed from: b, reason: collision with root package name */
        public static final v f18657b = new v();

        v() {
            super(2);
        }

        public final void a(p.a aVar, Throwable th) {
            Intrinsics.checkNotNullParameter(aVar, "msg");
            O7.u a5 = aVar.a();
            if (th == null) {
                th = new CancellationException("DataStore scope was cancelled before updateData could complete");
            }
            a5.z(th);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p.a) obj, (Throwable) obj2);
            return Unit.a;
        }
    }

    static final class w extends x7.l implements Function2 {

        /* renamed from: a, reason: collision with root package name */
        int f18658a;

        /* renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f18659b;

        w(v7.c cVar) {
            super(2, cVar);
        }

        public final v7.c create(Object obj, v7.c cVar) {
            w wVar = j.this.new w(cVar);
            wVar.f18659b = obj;
            return wVar;
        }

        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(p.a aVar, v7.c cVar) {
            return create(aVar, cVar).invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object e5 = w7.b.e();
            int i5 = this.f18658a;
            if (i5 == 0) {
                s7.q.b(obj);
                p.a aVar = (p.a) this.f18659b;
                j jVar = j.this;
                this.f18658a = 1;
                if (jVar.t(aVar, this) == e5) {
                    return e5;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s7.q.b(obj);
            }
            return Unit.a;
        }
    }

    static final class x extends x7.d {

        /* renamed from: a, reason: collision with root package name */
        Object f18661a;

        /* renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f18662b;

        /* renamed from: d, reason: collision with root package name */
        int f18664d;

        x(v7.c cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.f18662b = obj;
            this.f18664d |= Integer.MIN_VALUE;
            return j.this.B(null, false, this);
        }
    }

    static final class y extends x7.l implements Function2 {

        /* renamed from: a, reason: collision with root package name */
        Object f18665a;

        /* renamed from: b, reason: collision with root package name */
        int f18666b;

        /* renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f18667c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ G7.A f18668d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ j f18669e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ Object f18670f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f18671g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        y(G7.A a5, j jVar, Object obj, boolean z5, v7.c cVar) {
            super(2, cVar);
            this.f18668d = a5;
            this.f18669e = jVar;
            this.f18670f = obj;
            this.f18671g = z5;
        }

        public final v7.c create(Object obj, v7.c cVar) {
            y yVar = new y(this.f18668d, this.f18669e, this.f18670f, this.f18671g, cVar);
            yVar.f18667c = obj;
            return yVar;
        }

        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC1473B interfaceC1473B, v7.c cVar) {
            return create(interfaceC1473B, cVar).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
        
            if (r3.c(r7, r6) == r0) goto L16;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = w7.b.e()
                int r1 = r6.f18666b
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L26
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                s7.q.b(r7)
                goto L5d
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                java.lang.Object r1 = r6.f18665a
                G7.A r1 = (G7.A) r1
                java.lang.Object r3 = r6.f18667c
                f0.B r3 = (f0.InterfaceC1473B) r3
                s7.q.b(r7)
                goto L45
            L26:
                s7.q.b(r7)
                java.lang.Object r7 = r6.f18667c
                f0.B r7 = (f0.InterfaceC1473B) r7
                G7.A r1 = r6.f18668d
                f0.j r4 = r6.f18669e
                f0.n r4 = f0.j.c(r4)
                r6.f18667c = r7
                r6.f18665a = r1
                r6.f18666b = r3
                java.lang.Object r3 = r4.a(r6)
                if (r3 != r0) goto L42
                goto L5c
            L42:
                r5 = r3
                r3 = r7
                r7 = r5
            L45:
                java.lang.Number r7 = (java.lang.Number) r7
                int r7 = r7.intValue()
                r1.a = r7
                java.lang.Object r7 = r6.f18670f
                r1 = 0
                r6.f18667c = r1
                r6.f18665a = r1
                r6.f18666b = r2
                java.lang.Object r7 = r3.c(r7, r6)
                if (r7 != r0) goto L5d
            L5c:
                return r0
            L5d:
                boolean r7 = r6.f18671g
                if (r7 == 0) goto L7d
                f0.j r7 = r6.f18669e
                f0.k r7 = f0.j.d(r7)
                f0.e r0 = new f0.e
                java.lang.Object r1 = r6.f18670f
                if (r1 == 0) goto L72
                int r2 = r1.hashCode()
                goto L73
            L72:
                r2 = 0
            L73:
                G7.A r3 = r6.f18668d
                int r3 = r3.a
                r0.<init>(r1, r2, r3)
                r7.c(r0)
            L7d:
                kotlin.Unit r7 = kotlin.Unit.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: f0.j.y.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public j(f0.w wVar, List list, InterfaceC1477d interfaceC1477d, H h5) {
        Intrinsics.checkNotNullParameter(wVar, "storage");
        Intrinsics.checkNotNullParameter(list, "initTasksList");
        Intrinsics.checkNotNullParameter(interfaceC1477d, "corruptionHandler");
        Intrinsics.checkNotNullParameter(h5, "scope");
        this.f18523a = wVar;
        this.f18524b = interfaceC1477d;
        this.f18525c = h5;
        this.f18526d = R7.g.n(new d(null));
        this.f18527e = X7.c.b(false, 1, (Object) null);
        this.f18530h = new f0.k();
        this.f18531i = new b(this, list);
        this.f18532j = s7.j.a(new r());
        this.f18533k = s7.j.a(new c());
        this.f18534l = new f0.t(h5, new u(), v.f18657b, new w(null));
    }

    private final Object A(Function2 function2, CoroutineContext coroutineContext, v7.c cVar) {
        return r().e(new s(coroutineContext, function2, null), cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0056 A[Catch: all -> 0x005e, TryCatch #0 {all -> 0x005e, blocks: (B:11:0x004e, B:13:0x0056, B:15:0x005a, B:16:0x0060, B:17:0x0062), top: B:10:0x004e }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object p(v7.c r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof f0.j.e
            if (r0 == 0) goto L13
            r0 = r6
            f0.j$e r0 = (f0.j.e) r0
            int r1 = r0.f18585e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f18585e = r1
            goto L18
        L13:
            f0.j$e r0 = new f0.j$e
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f18583c
            java.lang.Object r1 = w7.b.e()
            int r2 = r0.f18585e
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r1 = r0.f18582b
            X7.a r1 = (X7.a) r1
            java.lang.Object r0 = r0.f18581a
            f0.j r0 = (f0.j) r0
            s7.q.b(r6)
            goto L4e
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L3a:
            s7.q.b(r6)
            X7.a r6 = r5.f18527e
            r0.f18581a = r5
            r0.f18582b = r6
            r0.f18585e = r3
            java.lang.Object r0 = r6.d(r4, r0)
            if (r0 != r1) goto L4c
            return r1
        L4c:
            r0 = r5
            r1 = r6
        L4e:
            int r6 = r0.f18528f     // Catch: java.lang.Throwable -> L5e
            int r6 = r6 + (-1)
            r0.f18528f = r6     // Catch: java.lang.Throwable -> L5e
            if (r6 != 0) goto L62
            O7.r0 r6 = r0.f18529g     // Catch: java.lang.Throwable -> L5e
            if (r6 == 0) goto L60
            O7.r0.a.a(r6, r4, r3, r4)     // Catch: java.lang.Throwable -> L5e
            goto L60
        L5e:
            r6 = move-exception
            goto L6a
        L60:
            r0.f18529g = r4     // Catch: java.lang.Throwable -> L5e
        L62:
            kotlin.Unit r6 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L5e
            r1.c(r4)
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L6a:
            r1.c(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.j.p(v7.c):java.lang.Object");
    }

    private final Object q(boolean z5, Function1 function1, v7.c cVar) {
        return z5 ? function1.invoke(cVar) : r().e(new f(function1, null), cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f0.n r() {
        return (f0.n) this.f18533k.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(5:5|6|7|(5:(1:(1:(1:12)(2:19|20))(3:21|22|23))(1:28)|13|14|15|16)(5:29|30|31|(6:33|(1:35)|26|14|15|16)(3:36|(1:38)(1:54)|(2:40|(2:42|(1:44)(1:45))(2:46|47))(2:48|(2:50|51)(2:52|53)))|27)|24))|59|6|7|(0)(0)|24|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00b9, code lost:
    
        if (r9 != r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0034, code lost:
    
        r10 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(f0.p.a r9, v7.c r10) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.j.t(f0.p$a, v7.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0055 A[Catch: all -> 0x0067, TryCatch #0 {all -> 0x0067, blocks: (B:11:0x004e, B:13:0x0055, B:14:0x006a), top: B:10:0x004e }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object u(v7.c r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof f0.j.h
            if (r0 == 0) goto L13
            r0 = r12
            f0.j$h r0 = (f0.j.h) r0
            int r1 = r0.f18598e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f18598e = r1
            goto L18
        L13:
            f0.j$h r0 = new f0.j$h
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.f18596c
            java.lang.Object r1 = w7.b.e()
            int r2 = r0.f18598e
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r1 = r0.f18595b
            X7.a r1 = (X7.a) r1
            java.lang.Object r0 = r0.f18594a
            f0.j r0 = (f0.j) r0
            s7.q.b(r12)
            goto L4e
        L32:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L3a:
            s7.q.b(r12)
            X7.a r12 = r11.f18527e
            r0.f18594a = r11
            r0.f18595b = r12
            r0.f18598e = r3
            java.lang.Object r0 = r12.d(r4, r0)
            if (r0 != r1) goto L4c
            return r1
        L4c:
            r0 = r11
            r1 = r12
        L4e:
            int r12 = r0.f18528f     // Catch: java.lang.Throwable -> L67
            int r12 = r12 + r3
            r0.f18528f = r12     // Catch: java.lang.Throwable -> L67
            if (r12 != r3) goto L6a
            O7.H r5 = r0.f18525c     // Catch: java.lang.Throwable -> L67
            f0.j$i r8 = new f0.j$i     // Catch: java.lang.Throwable -> L67
            r8.<init>(r4)     // Catch: java.lang.Throwable -> L67
            r9 = 3
            r10 = 0
            r6 = 0
            r7 = 0
            O7.r0 r12 = O7.g.d(r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L67
            r0.f18529g = r12     // Catch: java.lang.Throwable -> L67
            goto L6a
        L67:
            r0 = move-exception
            r12 = r0
            goto L72
        L6a:
            kotlin.Unit r12 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L67
            r1.c(r4)
            kotlin.Unit r12 = kotlin.Unit.a
            return r12
        L72:
            r1.c(r4)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.j.u(v7.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0069, code lost:
    
        if (r4.c(r0) != r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object v(v7.c r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof f0.j.C0212j
            if (r0 == 0) goto L13
            r0 = r6
            f0.j$j r0 = (f0.j.C0212j) r0
            int r1 = r0.f18606e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f18606e = r1
            goto L18
        L13:
            f0.j$j r0 = new f0.j$j
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f18604c
            java.lang.Object r1 = w7.b.e()
            int r2 = r0.f18606e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L44
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            int r1 = r0.f18603b
            java.lang.Object r0 = r0.f18602a
            f0.j r0 = (f0.j) r0
            s7.q.b(r6)     // Catch: java.lang.Throwable -> L32
            goto L6c
        L32:
            r6 = move-exception
            goto L73
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L3c:
            java.lang.Object r2 = r0.f18602a
            f0.j r2 = (f0.j) r2
            s7.q.b(r6)
            goto L57
        L44:
            s7.q.b(r6)
            f0.n r6 = r5.r()
            r0.f18602a = r5
            r0.f18606e = r4
            java.lang.Object r6 = r6.b(r0)
            if (r6 != r1) goto L56
            goto L6b
        L56:
            r2 = r5
        L57:
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            f0.j$b r4 = r2.f18531i     // Catch: java.lang.Throwable -> L6f
            r0.f18602a = r2     // Catch: java.lang.Throwable -> L6f
            r0.f18603b = r6     // Catch: java.lang.Throwable -> L6f
            r0.f18606e = r3     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r6 = r4.c(r0)     // Catch: java.lang.Throwable -> L6f
            if (r6 != r1) goto L6c
        L6b:
            return r1
        L6c:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L6f:
            r0 = move-exception
            r1 = r6
            r6 = r0
            r0 = r2
        L73:
            f0.k r0 = r0.f18530h
            f0.q r2 = new f0.q
            r2.<init>(r6, r1)
            r0.c(r2)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.j.v(v7.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a7, code lost:
    
        if (r11 == r1) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c0, code lost:
    
        if (r11 == r1) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object w(boolean r10, v7.c r11) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.j.w(boolean, v7.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object x(v7.c cVar) {
        return f0.y.a(s(), cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(8:0|1|(2:3|(4:5|6|7|8))|83|6|7|8|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0067, code lost:
    
        r11 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0068, code lost:
    
        r7 = r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object y(boolean r10, v7.c r11) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.j.y(boolean, v7.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object z(boolean z5, v7.c cVar) {
        return O7.g.g(this.f18525c.t(), new q(z5, null), cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B(java.lang.Object r11, boolean r12, v7.c r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof f0.j.x
            if (r0 == 0) goto L13
            r0 = r13
            f0.j$x r0 = (f0.j.x) r0
            int r1 = r0.f18664d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f18664d = r1
            goto L18
        L13:
            f0.j$x r0 = new f0.j$x
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.f18662b
            java.lang.Object r1 = w7.b.e()
            int r2 = r0.f18664d
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r11 = r0.f18661a
            G7.A r11 = (G7.A) r11
            s7.q.b(r13)
            goto L56
        L2d:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L35:
            s7.q.b(r13)
            G7.A r5 = new G7.A
            r5.<init>()
            f0.x r13 = r10.s()
            f0.j$y r4 = new f0.j$y
            r9 = 0
            r6 = r10
            r7 = r11
            r8 = r12
            r4.<init>(r5, r6, r7, r8, r9)
            r0.f18661a = r5
            r0.f18664d = r3
            java.lang.Object r11 = r13.e(r4, r0)
            if (r11 != r1) goto L55
            return r1
        L55:
            r11 = r5
        L56:
            int r11 = r11.a
            java.lang.Integer r11 = x7.b.b(r11)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.j.B(java.lang.Object, boolean, v7.c):java.lang.Object");
    }

    @Override // f0.h
    public Object a(Function2 function2, v7.c cVar) {
        C1472A c1472a = (C1472A) cVar.getContext().b(C1472A.a.C0205a.f18500a);
        if (c1472a != null) {
            c1472a.d(this);
        }
        return O7.g.g(new C1472A(c1472a, this), new t(function2, null), cVar);
    }

    @Override // f0.h
    public R7.e getData() {
        return this.f18526d;
    }

    public final f0.x s() {
        return (f0.x) this.f18532j.getValue();
    }
}
