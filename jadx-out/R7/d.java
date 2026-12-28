package R7;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class d implements R7.e {

    /* renamed from: a, reason: collision with root package name */
    private final R7.e f3853a;

    /* renamed from: b, reason: collision with root package name */
    public final kotlin.jvm.functions.Function1 f3854b;

    /* renamed from: c, reason: collision with root package name */
    public final kotlin.jvm.functions.Function2 f3855c;

    static final class a implements R7.f {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ G7.C f3857b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ R7.f f3858c;

        /* renamed from: R7.d$a$a, reason: collision with other inner class name */
        static final class C0071a extends x7.AbstractC3462d {

            /* renamed from: a, reason: collision with root package name */
            /* synthetic */ java.lang.Object f3859a;

            /* renamed from: c, reason: collision with root package name */
            int f3861c;

            C0071a(v7.InterfaceC3351c interfaceC3351c) {
                super(interfaceC3351c);
            }

            @Override // x7.AbstractC3459a
            public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                this.f3859a = obj;
                this.f3861c |= Integer.MIN_VALUE;
                return R7.d.a.this.e(null, this);
            }
        }

        a(G7.C c9, R7.f fVar) {
            this.f3857b = c9;
            this.f3858c = fVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
        @Override // R7.f
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object e(java.lang.Object r6, v7.InterfaceC3351c r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof R7.d.a.C0071a
                if (r0 == 0) goto L13
                r0 = r7
                R7.d$a$a r0 = (R7.d.a.C0071a) r0
                int r1 = r0.f3861c
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f3861c = r1
                goto L18
            L13:
                R7.d$a$a r0 = new R7.d$a$a
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.f3859a
                java.lang.Object r1 = w7.b.e()
                int r2 = r0.f3861c
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                s7.AbstractC3244q.b(r7)
                goto L67
            L29:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L31:
                s7.AbstractC3244q.b(r7)
                R7.d r7 = R7.d.this
                kotlin.jvm.functions.Function1 r7 = r7.f3854b
                java.lang.Object r7 = r7.invoke(r6)
                G7.C r2 = r5.f3857b
                java.lang.Object r2 = r2.f1230a
                T7.G r4 = S7.q.f4248a
                if (r2 == r4) goto L58
                R7.d r4 = R7.d.this
                kotlin.jvm.functions.Function2 r4 = r4.f3855c
                java.lang.Object r2 = r4.invoke(r2, r7)
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                if (r2 != 0) goto L55
                goto L58
            L55:
                kotlin.Unit r6 = kotlin.Unit.f27331a
                return r6
            L58:
                G7.C r2 = r5.f3857b
                r2.f1230a = r7
                R7.f r7 = r5.f3858c
                r0.f3861c = r3
                java.lang.Object r6 = r7.e(r6, r0)
                if (r6 != r1) goto L67
                return r1
            L67:
                kotlin.Unit r6 = kotlin.Unit.f27331a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: R7.d.a.e(java.lang.Object, v7.c):java.lang.Object");
        }
    }

    public d(R7.e eVar, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function2 function2) {
        this.f3853a = eVar;
        this.f3854b = function1;
        this.f3855c = function2;
    }

    @Override // R7.e
    public java.lang.Object b(R7.f fVar, v7.InterfaceC3351c interfaceC3351c) {
        G7.C c9 = new G7.C();
        c9.f1230a = S7.q.f4248a;
        java.lang.Object b9 = this.f3853a.b(new R7.d.a(c9, fVar), interfaceC3351c);
        return b9 == w7.b.e() ? b9 : kotlin.Unit.f27331a;
    }
}
