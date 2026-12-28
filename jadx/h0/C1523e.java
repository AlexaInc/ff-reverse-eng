package h0;

import f0.n;
import f0.x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import o8.Q;
import o8.k;

/* renamed from: h0.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1523e implements x {

    /* renamed from: a, reason: collision with root package name */
    private final k f19014a;

    /* renamed from: b, reason: collision with root package name */
    private final Q f19015b;

    /* renamed from: c, reason: collision with root package name */
    private final InterfaceC1521c f19016c;

    /* renamed from: d, reason: collision with root package name */
    private final n f19017d;

    /* renamed from: e, reason: collision with root package name */
    private final Function0 f19018e;

    /* renamed from: f, reason: collision with root package name */
    private final C1519a f19019f;

    /* renamed from: g, reason: collision with root package name */
    private final X7.a f19020g;

    /* renamed from: h0.e$a */
    static final class a extends x7.d {

        /* renamed from: a, reason: collision with root package name */
        Object f19021a;

        /* renamed from: b, reason: collision with root package name */
        Object f19022b;

        /* renamed from: c, reason: collision with root package name */
        boolean f19023c;

        /* renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f19024d;

        /* renamed from: f, reason: collision with root package name */
        int f19026f;

        a(v7.c cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.f19024d = obj;
            this.f19026f |= Integer.MIN_VALUE;
            return C1523e.this.d(null, this);
        }
    }

    /* renamed from: h0.e$b */
    static final class b extends x7.d {

        /* renamed from: a, reason: collision with root package name */
        Object f19027a;

        /* renamed from: b, reason: collision with root package name */
        Object f19028b;

        /* renamed from: c, reason: collision with root package name */
        Object f19029c;

        /* renamed from: d, reason: collision with root package name */
        Object f19030d;

        /* renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f19031e;

        /* renamed from: g, reason: collision with root package name */
        int f19033g;

        b(v7.c cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.f19031e = obj;
            this.f19033g |= Integer.MIN_VALUE;
            return C1523e.this.e(null, this);
        }
    }

    public C1523e(k kVar, Q q5, InterfaceC1521c interfaceC1521c, n nVar, Function0 function0) {
        Intrinsics.checkNotNullParameter(kVar, "fileSystem");
        Intrinsics.checkNotNullParameter(q5, "path");
        Intrinsics.checkNotNullParameter(interfaceC1521c, "serializer");
        Intrinsics.checkNotNullParameter(nVar, "coordinator");
        Intrinsics.checkNotNullParameter(function0, "onClose");
        this.f19014a = kVar;
        this.f19015b = q5;
        this.f19016c = interfaceC1521c;
        this.f19017d = nVar;
        this.f19018e = function0;
        this.f19019f = new C1519a(false);
        this.f19020g = X7.c.b(false, 1, (Object) null);
    }

    private final void f() {
        if (this.f19019f.a()) {
            throw new IllegalStateException("StorageConnection has already been disposed.");
        }
    }

    @Override // f0.x
    public n b() {
        return this.f19017d;
    }

    @Override // f0.InterfaceC1475b
    public void close() {
        this.f19019f.b(true);
        this.f19018e.invoke();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:(2:3|(8:5|6|7|(1:(3:10|11|12)(2:32|33))(6:34|35|36|37|38|(1:40)(1:41))|13|14|15|(2:(1:18)|19)(1:21)))|7|(0)(0)|13|14|15|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0072, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007d A[Catch: all -> 0x007e, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x007e, blocks: (B:21:0x007d, B:28:0x008e, B:31:0x008b, B:27:0x0086), top: B:7:0x0022, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v14, types: [h0.e] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v2, types: [h0.e$a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [h0.e] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r9v0, types: [F7.n] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v7 */
    @Override // f0.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object d(F7.n r9, v7.c r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof h0.C1523e.a
            if (r0 == 0) goto L13
            r0 = r10
            h0.e$a r0 = (h0.C1523e.a) r0
            int r1 = r0.f19026f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f19026f = r1
            goto L18
        L13:
            h0.e$a r0 = new h0.e$a
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f19024d
            java.lang.Object r1 = w7.b.e()
            int r2 = r0.f19026f
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            boolean r9 = r0.f19023c
            java.lang.Object r1 = r0.f19022b
            f0.b r1 = (f0.InterfaceC1475b) r1
            java.lang.Object r0 = r0.f19021a
            h0.e r0 = (h0.C1523e) r0
            s7.q.b(r10)     // Catch: java.lang.Throwable -> L34
            goto L6d
        L34:
            r10 = move-exception
            goto L86
        L36:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3e:
            s7.q.b(r10)
            r8.f()
            X7.a r10 = r8.f19020g
            boolean r10 = X7.a.a.b(r10, r4, r3, r4)
            h0.b r2 = new h0.b     // Catch: java.lang.Throwable -> L8f
            o8.k r5 = r8.f19014a     // Catch: java.lang.Throwable -> L8f
            o8.Q r6 = r8.f19015b     // Catch: java.lang.Throwable -> L8f
            h0.c r7 = r8.f19016c     // Catch: java.lang.Throwable -> L8f
            r2.<init>(r5, r6, r7)     // Catch: java.lang.Throwable -> L8f
            java.lang.Boolean r5 = x7.b.a(r10)     // Catch: java.lang.Throwable -> L80
            r0.f19021a = r8     // Catch: java.lang.Throwable -> L80
            r0.f19022b = r2     // Catch: java.lang.Throwable -> L80
            r0.f19023c = r10     // Catch: java.lang.Throwable -> L80
            r0.f19026f = r3     // Catch: java.lang.Throwable -> L80
            java.lang.Object r9 = r9.d(r2, r5, r0)     // Catch: java.lang.Throwable -> L80
            if (r9 != r1) goto L68
            return r1
        L68:
            r0 = r10
            r10 = r9
            r9 = r0
            r0 = r8
            r1 = r2
        L6d:
            r1.close()     // Catch: java.lang.Throwable -> L72
            r1 = r4
            goto L73
        L72:
            r1 = move-exception
        L73:
            if (r1 != 0) goto L7d
            if (r9 == 0) goto L7c
            X7.a r9 = r0.f19020g
            X7.a.a.c(r9, r4, r3, r4)
        L7c:
            return r10
        L7d:
            throw r1     // Catch: java.lang.Throwable -> L7e
        L7e:
            r10 = move-exception
            goto L94
        L80:
            r9 = move-exception
            r0 = r10
            r10 = r9
            r9 = r0
            r0 = r8
            r1 = r2
        L86:
            r1.close()     // Catch: java.lang.Throwable -> L8a
            goto L8e
        L8a:
            r1 = move-exception
            s7.a.a(r10, r1)     // Catch: java.lang.Throwable -> L7e
        L8e:
            throw r10     // Catch: java.lang.Throwable -> L7e
        L8f:
            r9 = move-exception
            r0 = r10
            r10 = r9
            r9 = r0
            r0 = r8
        L94:
            if (r9 == 0) goto L9b
            X7.a r9 = r0.f19020g
            X7.a.a.c(r9, r4, r3, r4)
        L9b:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.C1523e.d(F7.n, v7.c):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00cf A[Catch: all -> 0x00df, IOException -> 0x00e2, TRY_ENTER, TryCatch #2 {IOException -> 0x00e2, blocks: (B:19:0x00cf, B:21:0x00d7, B:26:0x00ef, B:33:0x00fe, B:36:0x00fb), top: B:7:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ef A[Catch: all -> 0x00df, IOException -> 0x00e2, TRY_ENTER, TRY_LEAVE, TryCatch #2 {IOException -> 0x00e2, blocks: (B:19:0x00cf, B:21:0x00d7, B:26:0x00ef, B:33:0x00fe, B:36:0x00fb), top: B:7:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v2, types: [h0.e$b, java.lang.Object, v7.c] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [o8.Q] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, o8.Q] */
    @Override // f0.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object e(kotlin.jvm.functions.Function2 r10, v7.c r11) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.C1523e.e(kotlin.jvm.functions.Function2, v7.c):java.lang.Object");
    }
}
