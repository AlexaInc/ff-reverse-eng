package f0;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    private final R7.r f18672a;

    public k() {
        z zVar = z.f18714b;
        Intrinsics.d(zVar, "null cannot be cast to non-null type androidx.datastore.core.State<T of androidx.datastore.core.DataStoreInMemoryCache>");
        this.f18672a = R7.x.a(zVar);
    }

    public final v a() {
        return (v) this.f18672a.getValue();
    }

    public final R7.e b() {
        return this.f18672a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0029, code lost:
    
        if (r6.a() > r2.a()) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final f0.v c(f0.v r6) {
        /*
            r5 = this;
            java.lang.String r0 = "newState"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            R7.r r0 = r5.f18672a
        L7:
            java.lang.Object r1 = r0.getValue()
            r2 = r1
            f0.v r2 = (f0.v) r2
            boolean r3 = r2 instanceof f0.q
            if (r3 == 0) goto L14
            r3 = 1
            goto L1a
        L14:
            f0.z r3 = f0.z.f18714b
            boolean r3 = kotlin.jvm.internal.Intrinsics.a(r2, r3)
        L1a:
            if (r3 == 0) goto L1d
            goto L2b
        L1d:
            boolean r3 = r2 instanceof f0.C1478e
            if (r3 == 0) goto L2d
            int r3 = r6.a()
            int r4 = r2.a()
            if (r3 <= r4) goto L31
        L2b:
            r2 = r6
            goto L31
        L2d:
            boolean r3 = r2 instanceof f0.l
            if (r3 == 0) goto L38
        L31:
            boolean r1 = r0.c(r1, r2)
            if (r1 == 0) goto L7
            return r2
        L38:
            s7.n r6 = new s7.n
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.k.c(f0.v):f0.v");
    }
}
