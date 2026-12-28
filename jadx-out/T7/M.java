package T7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class M {

    /* renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ java.util.concurrent.atomic.AtomicIntegerFieldUpdater f4628b = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(T7.M.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* renamed from: a, reason: collision with root package name */
    private T7.N[] f4629a;

    private final T7.N[] g() {
        T7.N[] nArr = this.f4629a;
        if (nArr == null) {
            T7.N[] nArr2 = new T7.N[4];
            this.f4629a = nArr2;
            return nArr2;
        }
        if (c() < nArr.length) {
            return nArr;
        }
        java.lang.Object[] copyOf = java.util.Arrays.copyOf(nArr, c() * 2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
        T7.N[] nArr3 = (T7.N[]) copyOf;
        this.f4629a = nArr3;
        return nArr3;
    }

    private final void k(int i9) {
        f4628b.set(this, i9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0028, code lost:
    
        if (((java.lang.Comparable) r3).compareTo(r4) < 0) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void l(int r6) {
        /*
            r5 = this;
        L0:
            int r0 = r6 * 2
            int r1 = r0 + 1
            int r2 = r5.c()
            if (r1 < r2) goto Lb
            goto L3e
        Lb:
            T7.N[] r2 = r5.f4629a
            kotlin.jvm.internal.Intrinsics.c(r2)
            int r0 = r0 + 2
            int r3 = r5.c()
            if (r0 >= r3) goto L2b
            r3 = r2[r0]
            kotlin.jvm.internal.Intrinsics.c(r3)
            java.lang.Comparable r3 = (java.lang.Comparable) r3
            r4 = r2[r1]
            kotlin.jvm.internal.Intrinsics.c(r4)
            int r3 = r3.compareTo(r4)
            if (r3 >= 0) goto L2b
            goto L2c
        L2b:
            r0 = r1
        L2c:
            r1 = r2[r6]
            kotlin.jvm.internal.Intrinsics.c(r1)
            java.lang.Comparable r1 = (java.lang.Comparable) r1
            r2 = r2[r0]
            kotlin.jvm.internal.Intrinsics.c(r2)
            int r1 = r1.compareTo(r2)
            if (r1 > 0) goto L3f
        L3e:
            return
        L3f:
            r5.n(r6, r0)
            r6 = r0
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: T7.M.l(int):void");
    }

    private final void m(int i9) {
        while (i9 > 0) {
            T7.N[] nArr = this.f4629a;
            kotlin.jvm.internal.Intrinsics.c(nArr);
            int i10 = (i9 - 1) / 2;
            T7.N n9 = nArr[i10];
            kotlin.jvm.internal.Intrinsics.c(n9);
            T7.N n10 = nArr[i9];
            kotlin.jvm.internal.Intrinsics.c(n10);
            if (((java.lang.Comparable) n9).compareTo(n10) <= 0) {
                return;
            }
            n(i9, i10);
            i9 = i10;
        }
    }

    private final void n(int i9, int i10) {
        T7.N[] nArr = this.f4629a;
        kotlin.jvm.internal.Intrinsics.c(nArr);
        T7.N n9 = nArr[i10];
        kotlin.jvm.internal.Intrinsics.c(n9);
        T7.N n10 = nArr[i9];
        kotlin.jvm.internal.Intrinsics.c(n10);
        nArr[i9] = n9;
        nArr[i10] = n10;
        n9.d(i9);
        n10.d(i10);
    }

    public final void a(T7.N n9) {
        n9.b(this);
        T7.N[] g9 = g();
        int c9 = c();
        k(c9 + 1);
        g9[c9] = n9;
        n9.d(c9);
        m(c9);
    }

    public final T7.N b() {
        T7.N[] nArr = this.f4629a;
        if (nArr != null) {
            return nArr[0];
        }
        return null;
    }

    public final int c() {
        return f4628b.get(this);
    }

    public final boolean e() {
        return c() == 0;
    }

    public final T7.N f() {
        T7.N b9;
        synchronized (this) {
            b9 = b();
        }
        return b9;
    }

    public final boolean h(T7.N n9) {
        boolean z9;
        synchronized (this) {
            if (n9.a() == null) {
                z9 = false;
            } else {
                i(n9.f());
                z9 = true;
            }
        }
        return z9;
    }

    public final T7.N i(int i9) {
        T7.N[] nArr = this.f4629a;
        kotlin.jvm.internal.Intrinsics.c(nArr);
        k(c() - 1);
        if (i9 < c()) {
            n(i9, c());
            int i10 = (i9 - 1) / 2;
            if (i9 > 0) {
                T7.N n9 = nArr[i9];
                kotlin.jvm.internal.Intrinsics.c(n9);
                T7.N n10 = nArr[i10];
                kotlin.jvm.internal.Intrinsics.c(n10);
                if (((java.lang.Comparable) n9).compareTo(n10) < 0) {
                    n(i9, i10);
                    m(i10);
                }
            }
            l(i9);
        }
        T7.N n11 = nArr[c()];
        kotlin.jvm.internal.Intrinsics.c(n11);
        n11.b(null);
        n11.d(-1);
        nArr[c()] = null;
        return n11;
    }

    public final T7.N j() {
        T7.N i9;
        synchronized (this) {
            i9 = c() > 0 ? i(0) : null;
        }
        return i9;
    }
}
