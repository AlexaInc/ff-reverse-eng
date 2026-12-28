package f0;

import O7.r0;
import kotlin.Unit;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    private final X7.a f18679a = X7.c.b(false, 1, (Object) null);

    /* renamed from: b, reason: collision with root package name */
    private final O7.u f18680b = O7.w.b((r0) null, 1, (Object) null);

    static final class a extends x7.d {

        /* renamed from: a, reason: collision with root package name */
        Object f18681a;

        /* renamed from: b, reason: collision with root package name */
        Object f18682b;

        /* renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f18683c;

        /* renamed from: e, reason: collision with root package name */
        int f18685e;

        a(v7.c cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.f18683c = obj;
            this.f18685e |= Integer.MIN_VALUE;
            return s.this.c(this);
        }
    }

    public final Object a(v7.c cVar) {
        Object O5 = this.f18680b.O(cVar);
        return O5 == w7.b.e() ? O5 : Unit.a;
    }

    protected abstract Object b(v7.c cVar);

    /* JADX WARN: Removed duplicated region for block: B:27:0x0072 A[Catch: all -> 0x0078, TRY_LEAVE, TryCatch #1 {all -> 0x0078, blocks: (B:25:0x006a, B:27:0x0072, B:30:0x007c), top: B:24:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c A[Catch: all -> 0x0078, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0078, blocks: (B:25:0x006a, B:27:0x0072, B:30:0x007c), top: B:24:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(v7.c r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof f0.s.a
            if (r0 == 0) goto L13
            r0 = r7
            f0.s$a r0 = (f0.s.a) r0
            int r1 = r0.f18685e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f18685e = r1
            goto L18
        L13:
            f0.s$a r0 = new f0.s$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f18683c
            java.lang.Object r1 = w7.b.e()
            int r2 = r0.f18685e
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L4c
            if (r2 == r4) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r1 = r0.f18682b
            X7.a r1 = (X7.a) r1
            java.lang.Object r0 = r0.f18681a
            f0.s r0 = (f0.s) r0
            s7.q.b(r7)     // Catch: java.lang.Throwable -> L35
            goto L8b
        L35:
            r7 = move-exception
            goto L96
        L37:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L3f:
            java.lang.Object r2 = r0.f18682b
            X7.a r2 = (X7.a) r2
            java.lang.Object r4 = r0.f18681a
            f0.s r4 = (f0.s) r4
            s7.q.b(r7)
            r7 = r2
            goto L6a
        L4c:
            s7.q.b(r7)
            O7.u r7 = r6.f18680b
            boolean r7 = r7.H()
            if (r7 == 0) goto L5a
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        L5a:
            X7.a r7 = r6.f18679a
            r0.f18681a = r6
            r0.f18682b = r7
            r0.f18685e = r4
            java.lang.Object r2 = r7.d(r5, r0)
            if (r2 != r1) goto L69
            goto L88
        L69:
            r4 = r6
        L6a:
            O7.u r2 = r4.f18680b     // Catch: java.lang.Throwable -> L78
            boolean r2 = r2.H()     // Catch: java.lang.Throwable -> L78
            if (r2 == 0) goto L7c
            kotlin.Unit r0 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L78
            r7.c(r5)
            return r0
        L78:
            r0 = move-exception
            r1 = r7
            r7 = r0
            goto L96
        L7c:
            r0.f18681a = r4     // Catch: java.lang.Throwable -> L78
            r0.f18682b = r7     // Catch: java.lang.Throwable -> L78
            r0.f18685e = r3     // Catch: java.lang.Throwable -> L78
            java.lang.Object r0 = r4.b(r0)     // Catch: java.lang.Throwable -> L78
            if (r0 != r1) goto L89
        L88:
            return r1
        L89:
            r1 = r7
            r0 = r4
        L8b:
            O7.u r7 = r0.f18680b     // Catch: java.lang.Throwable -> L35
            kotlin.Unit r0 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L35
            r7.A(r0)     // Catch: java.lang.Throwable -> L35
            r1.c(r5)
            return r0
        L96:
            r1.c(r5)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.s.c(v7.c):java.lang.Object");
    }
}
