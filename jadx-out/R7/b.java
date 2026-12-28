package R7;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class b extends R7.c {

    /* renamed from: e, reason: collision with root package name */
    private final kotlin.jvm.functions.Function2 f3847e;

    static final class a extends x7.AbstractC3462d {

        /* renamed from: a, reason: collision with root package name */
        java.lang.Object f3848a;

        /* renamed from: b, reason: collision with root package name */
        /* synthetic */ java.lang.Object f3849b;

        /* renamed from: d, reason: collision with root package name */
        int f3851d;

        a(v7.InterfaceC3351c interfaceC3351c) {
            super(interfaceC3351c);
        }

        @Override // x7.AbstractC3459a
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            this.f3849b = obj;
            this.f3851d |= Integer.MIN_VALUE;
            return R7.b.this.f(null, this);
        }
    }

    public /* synthetic */ b(kotlin.jvm.functions.Function2 function2, kotlin.coroutines.CoroutineContext coroutineContext, int i9, Q7.a aVar, int i10, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(function2, (i10 & 2) != 0 ? kotlin.coroutines.e.f27367a : coroutineContext, (i10 & 4) != 0 ? -2 : i9, (i10 & 8) != 0 ? Q7.a.f3600a : aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // R7.c, S7.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected java.lang.Object f(Q7.r r5, v7.InterfaceC3351c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof R7.b.a
            if (r0 == 0) goto L13
            r0 = r6
            R7.b$a r0 = (R7.b.a) r0
            int r1 = r0.f3851d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f3851d = r1
            goto L18
        L13:
            R7.b$a r0 = new R7.b$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f3849b
            java.lang.Object r1 = w7.b.e()
            int r2 = r0.f3851d
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.f3848a
            Q7.r r5 = (Q7.r) r5
            s7.AbstractC3244q.b(r6)
            goto L43
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            s7.AbstractC3244q.b(r6)
            r0.f3848a = r5
            r0.f3851d = r3
            java.lang.Object r6 = super.f(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            boolean r5 = r5.F()
            if (r5 == 0) goto L4c
            kotlin.Unit r5 = kotlin.Unit.f27331a
            return r5
        L4c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details."
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: R7.b.f(Q7.r, v7.c):java.lang.Object");
    }

    @Override // S7.e
    protected S7.e g(kotlin.coroutines.CoroutineContext coroutineContext, int i9, Q7.a aVar) {
        return new R7.b(this.f3847e, coroutineContext, i9, aVar);
    }

    public b(kotlin.jvm.functions.Function2 function2, kotlin.coroutines.CoroutineContext coroutineContext, int i9, Q7.a aVar) {
        super(function2, coroutineContext, i9, aVar);
        this.f3847e = function2;
    }
}
