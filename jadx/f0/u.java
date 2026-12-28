package f0;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class u implements n {

    /* renamed from: a, reason: collision with root package name */
    private final String f18696a;

    /* renamed from: b, reason: collision with root package name */
    private final X7.a f18697b;

    /* renamed from: c, reason: collision with root package name */
    private final C1474a f18698c;

    /* renamed from: d, reason: collision with root package name */
    private final R7.e f18699d;

    static final class a extends x7.d {

        /* renamed from: a, reason: collision with root package name */
        Object f18700a;

        /* renamed from: b, reason: collision with root package name */
        Object f18701b;

        /* renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f18702c;

        /* renamed from: e, reason: collision with root package name */
        int f18704e;

        a(v7.c cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.f18702c = obj;
            this.f18704e |= Integer.MIN_VALUE;
            return u.this.e(null, this);
        }
    }

    static final class b extends x7.d {

        /* renamed from: a, reason: collision with root package name */
        Object f18705a;

        /* renamed from: b, reason: collision with root package name */
        boolean f18706b;

        /* renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f18707c;

        /* renamed from: e, reason: collision with root package name */
        int f18709e;

        b(v7.c cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.f18707c = obj;
            this.f18709e |= Integer.MIN_VALUE;
            return u.this.d(null, this);
        }
    }

    static final class c extends x7.l implements Function2 {

        /* renamed from: a, reason: collision with root package name */
        int f18710a;

        c(v7.c cVar) {
            super(2, cVar);
        }

        public final v7.c create(Object obj, v7.c cVar) {
            return new c(cVar);
        }

        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(R7.f fVar, v7.c cVar) {
            return create(fVar, cVar).invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            w7.b.e();
            if (this.f18710a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s7.q.b(obj);
            return Unit.a;
        }
    }

    public u(String str) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        this.f18696a = str;
        this.f18697b = X7.c.b(false, 1, (Object) null);
        this.f18698c = new C1474a(0);
        this.f18699d = R7.g.n(new c(null));
    }

    @Override // f0.n
    public Object a(v7.c cVar) {
        return x7.b.b(this.f18698c.d());
    }

    @Override // f0.n
    public Object b(v7.c cVar) {
        return x7.b.b(this.f18698c.b());
    }

    @Override // f0.n
    public R7.e c() {
        return this.f18699d;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // f0.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object d(kotlin.jvm.functions.Function2 r7, v7.c r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof f0.u.b
            if (r0 == 0) goto L13
            r0 = r8
            f0.u$b r0 = (f0.u.b) r0
            int r1 = r0.f18709e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f18709e = r1
            goto L18
        L13:
            f0.u$b r0 = new f0.u$b
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f18707c
            java.lang.Object r1 = w7.b.e()
            int r2 = r0.f18709e
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            boolean r7 = r0.f18706b
            java.lang.Object r0 = r0.f18705a
            X7.a r0 = (X7.a) r0
            s7.q.b(r8)     // Catch: java.lang.Throwable -> L30
            goto L57
        L30:
            r8 = move-exception
            goto L61
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            s7.q.b(r8)
            X7.a r8 = r6.f18697b
            boolean r2 = r8.a(r4)
            java.lang.Boolean r5 = x7.b.a(r2)     // Catch: java.lang.Throwable -> L5d
            r0.f18705a = r8     // Catch: java.lang.Throwable -> L5d
            r0.f18706b = r2     // Catch: java.lang.Throwable -> L5d
            r0.f18709e = r3     // Catch: java.lang.Throwable -> L5d
            java.lang.Object r7 = r7.invoke(r5, r0)     // Catch: java.lang.Throwable -> L5d
            if (r7 != r1) goto L54
            return r1
        L54:
            r0 = r8
            r8 = r7
            r7 = r2
        L57:
            if (r7 == 0) goto L5c
            r0.c(r4)
        L5c:
            return r8
        L5d:
            r7 = move-exception
            r0 = r8
            r8 = r7
            r7 = r2
        L61:
            if (r7 == 0) goto L66
            r0.c(r4)
        L66:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.u.d(kotlin.jvm.functions.Function2, v7.c):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0058, code lost:
    
        if (r9.d((java.lang.Object) null, r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // f0.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object e(kotlin.jvm.functions.Function1 r8, v7.c r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof f0.u.a
            if (r0 == 0) goto L13
            r0 = r9
            f0.u$a r0 = (f0.u.a) r0
            int r1 = r0.f18704e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f18704e = r1
            goto L18
        L13:
            f0.u$a r0 = new f0.u$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f18702c
            java.lang.Object r1 = w7.b.e()
            int r2 = r0.f18704e
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L49
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r8 = r0.f18700a
            X7.a r8 = (X7.a) r8
            s7.q.b(r9)     // Catch: java.lang.Throwable -> L31
            goto L6b
        L31:
            r9 = move-exception
            goto L73
        L33:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3b:
            java.lang.Object r8 = r0.f18701b
            X7.a r8 = (X7.a) r8
            java.lang.Object r2 = r0.f18700a
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            s7.q.b(r9)
            r9 = r8
            r8 = r2
            goto L5b
        L49:
            s7.q.b(r9)
            X7.a r9 = r7.f18697b
            r0.f18700a = r8
            r0.f18701b = r9
            r0.f18704e = r4
            java.lang.Object r2 = r9.d(r5, r0)
            if (r2 != r1) goto L5b
            goto L67
        L5b:
            r0.f18700a = r9     // Catch: java.lang.Throwable -> L6f
            r0.f18701b = r5     // Catch: java.lang.Throwable -> L6f
            r0.f18704e = r3     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r8 = r8.invoke(r0)     // Catch: java.lang.Throwable -> L6f
            if (r8 != r1) goto L68
        L67:
            return r1
        L68:
            r6 = r9
            r9 = r8
            r8 = r6
        L6b:
            r8.c(r5)
            return r9
        L6f:
            r8 = move-exception
            r6 = r9
            r9 = r8
            r8 = r6
        L73:
            r8.c(r5)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.u.e(kotlin.jvm.functions.Function1, v7.c):java.lang.Object");
    }
}
