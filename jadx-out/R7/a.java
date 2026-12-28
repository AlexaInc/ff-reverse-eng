package R7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class a implements R7.e {

    /* renamed from: R7.a$a, reason: collision with other inner class name */
    static final class C0070a extends x7.AbstractC3462d {

        /* renamed from: a, reason: collision with root package name */
        java.lang.Object f3843a;

        /* renamed from: b, reason: collision with root package name */
        /* synthetic */ java.lang.Object f3844b;

        /* renamed from: d, reason: collision with root package name */
        int f3846d;

        C0070a(v7.InterfaceC3351c interfaceC3351c) {
            super(interfaceC3351c);
        }

        @Override // x7.AbstractC3459a
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            this.f3844b = obj;
            this.f3846d |= Integer.MIN_VALUE;
            return R7.a.this.b(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // R7.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(R7.f r6, v7.InterfaceC3351c r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof R7.a.C0070a
            if (r0 == 0) goto L13
            r0 = r7
            R7.a$a r0 = (R7.a.C0070a) r0
            int r1 = r0.f3846d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f3846d = r1
            goto L18
        L13:
            R7.a$a r0 = new R7.a$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f3844b
            java.lang.Object r1 = w7.b.e()
            int r2 = r0.f3846d
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r6 = r0.f3843a
            S7.r r6 = (S7.r) r6
            s7.AbstractC3244q.b(r7)     // Catch: java.lang.Throwable -> L2d
            goto L4f
        L2d:
            r7 = move-exception
            goto L59
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            s7.AbstractC3244q.b(r7)
            S7.r r7 = new S7.r
            kotlin.coroutines.CoroutineContext r2 = r0.getContext()
            r7.<init>(r6, r2)
            r0.f3843a = r7     // Catch: java.lang.Throwable -> L55
            r0.f3846d = r3     // Catch: java.lang.Throwable -> L55
            java.lang.Object r6 = r5.d(r7, r0)     // Catch: java.lang.Throwable -> L55
            if (r6 != r1) goto L4e
            return r1
        L4e:
            r6 = r7
        L4f:
            r6.releaseIntercepted()
            kotlin.Unit r6 = kotlin.Unit.f27331a
            return r6
        L55:
            r6 = move-exception
            r4 = r7
            r7 = r6
            r6 = r4
        L59:
            r6.releaseIntercepted()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: R7.a.b(R7.f, v7.c):java.lang.Object");
    }

    public abstract java.lang.Object d(R7.f fVar, v7.InterfaceC3351c interfaceC3351c);
}
