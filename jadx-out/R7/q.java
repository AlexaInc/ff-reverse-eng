package R7;

/* loaded from: /home/user/ff_apk/classes3.dex */
abstract /* synthetic */ class q {

    public static final class a implements R7.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ R7.e f3946a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.functions.Function2 f3947b;

        /* renamed from: R7.q$a$a, reason: collision with other inner class name */
        public static final class C0073a implements R7.f {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ R7.f f3948a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ kotlin.jvm.functions.Function2 f3949b;

            /* renamed from: R7.q$a$a$a, reason: collision with other inner class name */
            public static final class C0074a extends x7.AbstractC3462d {

                /* renamed from: a, reason: collision with root package name */
                /* synthetic */ java.lang.Object f3950a;

                /* renamed from: b, reason: collision with root package name */
                int f3951b;

                /* renamed from: d, reason: collision with root package name */
                java.lang.Object f3953d;

                /* renamed from: e, reason: collision with root package name */
                java.lang.Object f3954e;

                public C0074a(v7.InterfaceC3351c interfaceC3351c) {
                    super(interfaceC3351c);
                }

                @Override // x7.AbstractC3459a
                public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                    this.f3950a = obj;
                    this.f3951b |= Integer.MIN_VALUE;
                    return R7.q.a.C0073a.this.e(null, this);
                }
            }

            public C0073a(R7.f fVar, kotlin.jvm.functions.Function2 function2) {
                this.f3948a = fVar;
                this.f3949b = function2;
            }

            /* JADX WARN: Code restructure failed: missing block: B:18:0x0067, code lost:
            
                if (r6.e(r2, r0) != r1) goto L23;
             */
            /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
            @Override // R7.f
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object e(java.lang.Object r6, v7.InterfaceC3351c r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof R7.q.a.C0073a.C0074a
                    if (r0 == 0) goto L13
                    r0 = r7
                    R7.q$a$a$a r0 = (R7.q.a.C0073a.C0074a) r0
                    int r1 = r0.f3951b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f3951b = r1
                    goto L18
                L13:
                    R7.q$a$a$a r0 = new R7.q$a$a$a
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.f3950a
                    java.lang.Object r1 = w7.b.e()
                    int r2 = r0.f3951b
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L3e
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    s7.AbstractC3244q.b(r7)
                    goto L6a
                L2c:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L34:
                    java.lang.Object r6 = r0.f3954e
                    R7.f r6 = (R7.f) r6
                    java.lang.Object r2 = r0.f3953d
                    s7.AbstractC3244q.b(r7)
                    goto L5c
                L3e:
                    s7.AbstractC3244q.b(r7)
                    R7.f r7 = r5.f3948a
                    kotlin.jvm.functions.Function2 r2 = r5.f3949b
                    r0.f3953d = r6
                    r0.f3954e = r7
                    r0.f3951b = r4
                    r4 = 6
                    G7.l.c(r4)
                    java.lang.Object r2 = r2.invoke(r6, r0)
                    r4 = 7
                    G7.l.c(r4)
                    if (r2 != r1) goto L5a
                    goto L69
                L5a:
                    r2 = r6
                    r6 = r7
                L5c:
                    r7 = 0
                    r0.f3953d = r7
                    r0.f3954e = r7
                    r0.f3951b = r3
                    java.lang.Object r6 = r6.e(r2, r0)
                    if (r6 != r1) goto L6a
                L69:
                    return r1
                L6a:
                    kotlin.Unit r6 = kotlin.Unit.f27331a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: R7.q.a.C0073a.e(java.lang.Object, v7.c):java.lang.Object");
            }
        }

        public a(R7.e eVar, kotlin.jvm.functions.Function2 function2) {
            this.f3946a = eVar;
            this.f3947b = function2;
        }

        @Override // R7.e
        public java.lang.Object b(R7.f fVar, v7.InterfaceC3351c interfaceC3351c) {
            java.lang.Object b9 = this.f3946a.b(new R7.q.a.C0073a(fVar, this.f3947b), interfaceC3351c);
            return b9 == w7.b.e() ? b9 : kotlin.Unit.f27331a;
        }
    }

    public static final R7.e a(R7.e eVar, kotlin.jvm.functions.Function2 function2) {
        return new R7.q.a(eVar, function2);
    }
}
