package h0;

import f0.InterfaceC1473B;
import kotlin.jvm.internal.Intrinsics;
import o8.Q;
import o8.k;

/* renamed from: h0.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1525g extends C1520b implements InterfaceC1473B {

    /* renamed from: h0.g$a */
    static final class a extends x7.d {

        /* renamed from: a, reason: collision with root package name */
        Object f19034a;

        /* renamed from: b, reason: collision with root package name */
        Object f19035b;

        /* renamed from: c, reason: collision with root package name */
        Object f19036c;

        /* renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f19037d;

        /* renamed from: f, reason: collision with root package name */
        int f19039f;

        a(v7.c cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.f19037d = obj;
            this.f19039f |= Integer.MIN_VALUE;
            return C1525g.this.c(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1525g(k kVar, Q q5, InterfaceC1521c interfaceC1521c) {
        super(kVar, q5, interfaceC1521c);
        Intrinsics.checkNotNullParameter(kVar, "fileSystem");
        Intrinsics.checkNotNullParameter(q5, "path");
        Intrinsics.checkNotNullParameter(interfaceC1521c, "serializer");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(8:5|6|7|(1:(3:10|11|12)(2:42|43))(6:44|45|46|47|48|(1:50)(1:51))|13|(2:29|30)|15|(3:17|(2:24|25)|(2:20|21)(1:23))(1:28)))|66|6|7|(0)(0)|13|(0)|15|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0090, code lost:
    
        r9 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0091, code lost:
    
        r10 = r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0097 A[Catch: all -> 0x0090, TRY_LEAVE, TryCatch #0 {all -> 0x0090, blocks: (B:17:0x0097, B:28:0x00a4, B:41:0x008c, B:38:0x0087), top: B:7:0x0022, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a4 A[Catch: all -> 0x0090, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0090, blocks: (B:17:0x0097, B:28:0x00a4, B:41:0x008c, B:38:0x0087), top: B:7:0x0022, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0079 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0087 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // f0.InterfaceC1473B
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(java.lang.Object r9, v7.c r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof h0.C1525g.a
            if (r0 == 0) goto L13
            r0 = r10
            h0.g$a r0 = (h0.C1525g.a) r0
            int r1 = r0.f19039f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f19039f = r1
            goto L18
        L13:
            h0.g$a r0 = new h0.g$a
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f19037d
            java.lang.Object r1 = w7.b.e()
            int r2 = r0.f19039f
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r9 = r0.f19036c
            java.io.Closeable r9 = (java.io.Closeable) r9
            java.lang.Object r1 = r0.f19035b
            o8.i r1 = (o8.i) r1
            java.lang.Object r0 = r0.f19034a
            java.io.Closeable r0 = (java.io.Closeable) r0
            s7.q.b(r10)     // Catch: java.lang.Throwable -> L36
            goto L72
        L36:
            r10 = move-exception
            goto L85
        L38:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L40:
            s7.q.b(r10)
            r8.f()
            o8.k r10 = r8.g()
            o8.Q r2 = r8.h()
            o8.i r10 = r10.j(r2)
            r5 = 0
            o8.X r2 = o8.i.n(r10, r5, r3, r4)     // Catch: java.lang.Throwable -> La5
            o8.f r2 = o8.K.c(r2)     // Catch: java.lang.Throwable -> La5
            h0.c r5 = r8.i()     // Catch: java.lang.Throwable -> L81
            r0.f19034a = r10     // Catch: java.lang.Throwable -> L81
            r0.f19035b = r10     // Catch: java.lang.Throwable -> L81
            r0.f19036c = r2     // Catch: java.lang.Throwable -> L81
            r0.f19039f = r3     // Catch: java.lang.Throwable -> L81
            java.lang.Object r9 = r5.b(r9, r2, r0)     // Catch: java.lang.Throwable -> L81
            if (r9 != r1) goto L6f
            return r1
        L6f:
            r0 = r10
            r1 = r0
            r9 = r2
        L72:
            r1.flush()     // Catch: java.lang.Throwable -> L36
            kotlin.Unit r10 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L36
            if (r9 == 0) goto L7f
            r9.close()     // Catch: java.lang.Throwable -> L7d
            goto L7f
        L7d:
            r9 = move-exception
            goto L95
        L7f:
            r9 = r4
            goto L95
        L81:
            r9 = move-exception
            r0 = r10
            r10 = r9
            r9 = r2
        L85:
            if (r9 == 0) goto L93
            r9.close()     // Catch: java.lang.Throwable -> L8b
            goto L93
        L8b:
            r9 = move-exception
            s7.a.a(r10, r9)     // Catch: java.lang.Throwable -> L90
            goto L93
        L90:
            r9 = move-exception
            r10 = r0
            goto La6
        L93:
            r9 = r10
            r10 = r4
        L95:
            if (r9 != 0) goto La4
            kotlin.jvm.internal.Intrinsics.c(r10)     // Catch: java.lang.Throwable -> L90
            kotlin.Unit r9 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L90
            if (r0 == 0) goto Lb3
            r0.close()     // Catch: java.lang.Throwable -> La2
            goto Lb3
        La2:
            r4 = move-exception
            goto Lb3
        La4:
            throw r9     // Catch: java.lang.Throwable -> L90
        La5:
            r9 = move-exception
        La6:
            if (r10 == 0) goto Lb0
            r10.close()     // Catch: java.lang.Throwable -> Lac
            goto Lb0
        Lac:
            r10 = move-exception
            s7.a.a(r9, r10)
        Lb0:
            r7 = r4
            r4 = r9
            r9 = r7
        Lb3:
            if (r4 != 0) goto Lbb
            kotlin.jvm.internal.Intrinsics.c(r9)
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        Lbb:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.C1525g.c(java.lang.Object, v7.c):java.lang.Object");
    }
}
