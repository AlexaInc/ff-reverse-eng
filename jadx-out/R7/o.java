package R7;

/* loaded from: /home/user/ff_apk/classes3.dex */
abstract /* synthetic */ class o {

    public static final class a implements R7.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ R7.e f3918a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.functions.Function2 f3919b;

        public a(R7.e eVar, kotlin.jvm.functions.Function2 function2) {
            this.f3918a = eVar;
            this.f3919b = function2;
        }

        @Override // R7.e
        public java.lang.Object b(R7.f fVar, v7.InterfaceC3351c interfaceC3351c) {
            java.lang.Object b9 = this.f3918a.b(new R7.o.b(new G7.z(), fVar, this.f3919b), interfaceC3351c);
            return b9 == w7.b.e() ? b9 : kotlin.Unit.f27331a;
        }
    }

    static final class b implements R7.f {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ G7.z f3920a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ R7.f f3921b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.functions.Function2 f3922c;

        static final class a extends x7.AbstractC3462d {

            /* renamed from: a, reason: collision with root package name */
            java.lang.Object f3923a;

            /* renamed from: b, reason: collision with root package name */
            java.lang.Object f3924b;

            /* renamed from: c, reason: collision with root package name */
            /* synthetic */ java.lang.Object f3925c;

            /* renamed from: e, reason: collision with root package name */
            int f3927e;

            a(v7.InterfaceC3351c interfaceC3351c) {
                super(interfaceC3351c);
            }

            @Override // x7.AbstractC3459a
            public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                this.f3925c = obj;
                this.f3927e |= Integer.MIN_VALUE;
                return R7.o.b.this.e(null, this);
            }
        }

        b(G7.z zVar, R7.f fVar, kotlin.jvm.functions.Function2 function2) {
            this.f3920a = zVar;
            this.f3921b = fVar;
            this.f3922c = function2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0085, code lost:
        
            if (r8.e(r7, r0) == r1) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0056, code lost:
        
            if (r8.e(r7, r0) == r1) goto L33;
         */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x008b  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0045  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
        @Override // R7.f
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object e(java.lang.Object r7, v7.InterfaceC3351c r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof R7.o.b.a
                if (r0 == 0) goto L13
                r0 = r8
                R7.o$b$a r0 = (R7.o.b.a) r0
                int r1 = r0.f3927e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f3927e = r1
                goto L18
            L13:
                R7.o$b$a r0 = new R7.o$b$a
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.f3925c
                java.lang.Object r1 = w7.b.e()
                int r2 = r0.f3927e
                r3 = 3
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L45
                if (r2 == r5) goto L41
                if (r2 == r4) goto L37
                if (r2 != r3) goto L2f
                s7.AbstractC3244q.b(r8)
                goto L88
            L2f:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L37:
                java.lang.Object r7 = r0.f3924b
                java.lang.Object r2 = r0.f3923a
                R7.o$b r2 = (R7.o.b) r2
                s7.AbstractC3244q.b(r8)
                goto L6c
            L41:
                s7.AbstractC3244q.b(r8)
                goto L59
            L45:
                s7.AbstractC3244q.b(r8)
                G7.z r8 = r6.f3920a
                boolean r8 = r8.f1250a
                if (r8 == 0) goto L5c
                R7.f r8 = r6.f3921b
                r0.f3927e = r5
                java.lang.Object r7 = r8.e(r7, r0)
                if (r7 != r1) goto L59
                goto L87
            L59:
                kotlin.Unit r7 = kotlin.Unit.f27331a
                return r7
            L5c:
                kotlin.jvm.functions.Function2 r8 = r6.f3922c
                r0.f3923a = r6
                r0.f3924b = r7
                r0.f3927e = r4
                java.lang.Object r8 = r8.invoke(r7, r0)
                if (r8 != r1) goto L6b
                goto L87
            L6b:
                r2 = r6
            L6c:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                if (r8 != 0) goto L8b
                G7.z r8 = r2.f3920a
                r8.f1250a = r5
                R7.f r8 = r2.f3921b
                r2 = 0
                r0.f3923a = r2
                r0.f3924b = r2
                r0.f3927e = r3
                java.lang.Object r7 = r8.e(r7, r0)
                if (r7 != r1) goto L88
            L87:
                return r1
            L88:
                kotlin.Unit r7 = kotlin.Unit.f27331a
                return r7
            L8b:
                kotlin.Unit r7 = kotlin.Unit.f27331a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: R7.o.b.e(java.lang.Object, v7.c):java.lang.Object");
        }
    }

    public static final class c implements R7.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ R7.e f3928a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.functions.Function2 f3929b;

        public static final class a extends x7.AbstractC3462d {

            /* renamed from: a, reason: collision with root package name */
            /* synthetic */ java.lang.Object f3930a;

            /* renamed from: b, reason: collision with root package name */
            int f3931b;

            /* renamed from: d, reason: collision with root package name */
            java.lang.Object f3933d;

            public a(v7.InterfaceC3351c interfaceC3351c) {
                super(interfaceC3351c);
            }

            @Override // x7.AbstractC3459a
            public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                this.f3930a = obj;
                this.f3931b |= Integer.MIN_VALUE;
                return R7.o.c.this.b(null, this);
            }
        }

        public c(R7.e eVar, kotlin.jvm.functions.Function2 function2) {
            this.f3928a = eVar;
            this.f3929b = function2;
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0037  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
        @Override // R7.e
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object b(R7.f r6, v7.InterfaceC3351c r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof R7.o.c.a
                if (r0 == 0) goto L13
                r0 = r7
                R7.o$c$a r0 = (R7.o.c.a) r0
                int r1 = r0.f3931b
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f3931b = r1
                goto L18
            L13:
                R7.o$c$a r0 = new R7.o$c$a
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.f3930a
                java.lang.Object r1 = w7.b.e()
                int r2 = r0.f3931b
                r3 = 1
                if (r2 == 0) goto L37
                if (r2 != r3) goto L2f
                java.lang.Object r6 = r0.f3933d
                R7.o$d r6 = (R7.o.d) r6
                s7.AbstractC3244q.b(r7)     // Catch: S7.a -> L2d
                goto L53
            L2d:
                r7 = move-exception
                goto L50
            L2f:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L37:
                s7.AbstractC3244q.b(r7)
                R7.e r7 = r5.f3928a
                R7.o$d r2 = new R7.o$d
                kotlin.jvm.functions.Function2 r4 = r5.f3929b
                r2.<init>(r4, r6)
                r0.f3933d = r2     // Catch: S7.a -> L4e
                r0.f3931b = r3     // Catch: S7.a -> L4e
                java.lang.Object r6 = r7.b(r2, r0)     // Catch: S7.a -> L4e
                if (r6 != r1) goto L53
                return r1
            L4e:
                r7 = move-exception
                r6 = r2
            L50:
                S7.m.a(r7, r6)
            L53:
                kotlin.Unit r6 = kotlin.Unit.f27331a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: R7.o.c.b(R7.f, v7.c):java.lang.Object");
        }
    }

    public static final class d implements R7.f {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.functions.Function2 f3934a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ R7.f f3935b;

        public static final class a extends x7.AbstractC3462d {

            /* renamed from: a, reason: collision with root package name */
            java.lang.Object f3936a;

            /* renamed from: b, reason: collision with root package name */
            /* synthetic */ java.lang.Object f3937b;

            /* renamed from: c, reason: collision with root package name */
            int f3938c;

            /* renamed from: e, reason: collision with root package name */
            java.lang.Object f3940e;

            public a(v7.InterfaceC3351c interfaceC3351c) {
                super(interfaceC3351c);
            }

            @Override // x7.AbstractC3459a
            public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                this.f3937b = obj;
                this.f3938c |= Integer.MIN_VALUE;
                return R7.o.d.this.e(null, this);
            }
        }

        public d(kotlin.jvm.functions.Function2 function2, R7.f fVar) {
            this.f3934a = function2;
            this.f3935b = fVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0078, code lost:
        
            if (r2.e(r9, r0) == r1) goto L24;
         */
        /* JADX WARN: Removed duplicated region for block: B:12:0x007e  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0081  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x006b  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x007b  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
        @Override // R7.f
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object e(java.lang.Object r8, v7.InterfaceC3351c r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof R7.o.d.a
                if (r0 == 0) goto L13
                r0 = r9
                R7.o$d$a r0 = (R7.o.d.a) r0
                int r1 = r0.f3938c
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f3938c = r1
                goto L18
            L13:
                R7.o$d$a r0 = new R7.o$d$a
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.f3937b
                java.lang.Object r1 = w7.b.e()
                int r2 = r0.f3938c
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L46
                if (r2 == r4) goto L38
                if (r2 != r3) goto L30
                java.lang.Object r8 = r0.f3936a
                R7.o$d r8 = (R7.o.d) r8
                s7.AbstractC3244q.b(r9)
                goto L7c
            L30:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L38:
                java.lang.Object r8 = r0.f3940e
                java.lang.Object r2 = r0.f3936a
                R7.o$d r2 = (R7.o.d) r2
                s7.AbstractC3244q.b(r9)
                r6 = r9
                r9 = r8
                r8 = r2
                r2 = r6
                goto L63
            L46:
                s7.AbstractC3244q.b(r9)
                kotlin.jvm.functions.Function2 r9 = r7.f3934a
                r0.f3936a = r7
                r0.f3940e = r8
                r0.f3938c = r4
                r2 = 6
                G7.l.c(r2)
                java.lang.Object r9 = r9.invoke(r8, r0)
                r2 = 7
                G7.l.c(r2)
                if (r9 != r1) goto L60
                goto L7a
            L60:
                r2 = r9
                r9 = r8
                r8 = r7
            L63:
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                if (r2 == 0) goto L7b
                R7.f r2 = r8.f3935b
                r0.f3936a = r8
                r5 = 0
                r0.f3940e = r5
                r0.f3938c = r3
                java.lang.Object r9 = r2.e(r9, r0)
                if (r9 != r1) goto L7c
            L7a:
                return r1
            L7b:
                r4 = 0
            L7c:
                if (r4 == 0) goto L81
                kotlin.Unit r8 = kotlin.Unit.f27331a
                return r8
            L81:
                S7.a r9 = new S7.a
                r9.<init>(r8)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: R7.o.d.e(java.lang.Object, v7.c):java.lang.Object");
        }
    }

    public static final R7.e a(R7.e eVar, kotlin.jvm.functions.Function2 function2) {
        return new R7.o.a(eVar, function2);
    }

    public static final R7.e b(R7.e eVar, kotlin.jvm.functions.Function2 function2) {
        return new R7.o.c(eVar, function2);
    }
}
