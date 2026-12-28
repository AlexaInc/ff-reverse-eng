package T7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f4659a = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(T7.r.class, java.lang.Object.class, "_next$volatile");

    /* renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f4660b = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(T7.r.class, java.lang.Object.class, "_prev$volatile");

    /* renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f4661c = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(T7.r.class, java.lang.Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ java.lang.Object _next$volatile = this;
    private volatile /* synthetic */ java.lang.Object _prev$volatile = this;
    private volatile /* synthetic */ java.lang.Object _removedRef$volatile;

    public static abstract class a extends T7.AbstractC0636b {

        /* renamed from: b, reason: collision with root package name */
        public final T7.r f4662b;

        /* renamed from: c, reason: collision with root package name */
        public T7.r f4663c;

        public a(T7.r rVar) {
            this.f4662b = rVar;
        }

        @Override // T7.AbstractC0636b
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void b(T7.r rVar, java.lang.Object obj) {
            boolean z9 = obj == null;
            T7.r rVar2 = z9 ? this.f4662b : this.f4663c;
            if (rVar2 != null && androidx.concurrent.futures.b.a(T7.r.o(), rVar, this, rVar2) && z9) {
                T7.r rVar3 = this.f4662b;
                T7.r rVar4 = this.f4663c;
                kotlin.jvm.internal.Intrinsics.c(rVar4);
                rVar3.k(rVar4);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x004b, code lost:
    
        if (androidx.concurrent.futures.b.a(T7.r.f4659a, r3, r2, ((T7.A) r4).f4612a) != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final T7.r i(T7.z r8) {
        /*
            r7 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = p()
            java.lang.Object r0 = r0.get(r7)
            T7.r r0 = (T7.r) r0
            r1 = 0
            r2 = r0
        Lc:
            r3 = r1
        Ld:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = o()
            java.lang.Object r4 = r4.get(r2)
            if (r4 != r7) goto L25
            if (r0 != r2) goto L1a
            goto L2e
        L1a:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = p()
            boolean r0 = androidx.concurrent.futures.b.a(r1, r7, r0, r2)
            if (r0 != 0) goto L2e
            goto L0
        L25:
            boolean r5 = r7.r()
            if (r5 == 0) goto L2c
            return r1
        L2c:
            if (r4 != r8) goto L2f
        L2e:
            return r2
        L2f:
            boolean r5 = r4 instanceof T7.z
            if (r5 == 0) goto L39
            T7.z r4 = (T7.z) r4
            r4.a(r2)
            goto L0
        L39:
            boolean r5 = r4 instanceof T7.A
            if (r5 == 0) goto L5b
            if (r3 == 0) goto L50
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = o()
            T7.A r4 = (T7.A) r4
            T7.r r4 = r4.f4612a
            boolean r2 = androidx.concurrent.futures.b.a(r5, r3, r2, r4)
            if (r2 != 0) goto L4e
            goto L0
        L4e:
            r2 = r3
            goto Lc
        L50:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = p()
            java.lang.Object r2 = r4.get(r2)
            T7.r r2 = (T7.r) r2
            goto Ld
        L5b:
            java.lang.String r3 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }"
            kotlin.jvm.internal.Intrinsics.d(r4, r3)
            r3 = r4
            T7.r r3 = (T7.r) r3
            r6 = r3
            r3 = r2
            r2 = r6
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: T7.r.i(T7.z):T7.r");
    }

    private final T7.r j(T7.r rVar) {
        while (rVar.r()) {
            rVar = (T7.r) f4660b.get(rVar);
        }
        return rVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k(T7.r rVar) {
        T7.r rVar2;
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4660b;
        do {
            rVar2 = (T7.r) atomicReferenceFieldUpdater.get(rVar);
            if (l() != rVar) {
                return;
            }
        } while (!androidx.concurrent.futures.b.a(f4660b, rVar, rVar2, this));
        if (r()) {
            rVar.i(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater o() {
        return f4659a;
    }

    private final T7.A u() {
        T7.A a9 = (T7.A) f4661c.get(this);
        if (a9 != null) {
            return a9;
        }
        T7.A a10 = new T7.A(this);
        f4661c.set(this, a10);
        return a10;
    }

    public final boolean h(T7.r rVar) {
        f4660b.set(rVar, this);
        f4659a.set(rVar, this);
        while (l() == this) {
            if (androidx.concurrent.futures.b.a(f4659a, this, this, rVar)) {
                rVar.k(this);
                return true;
            }
        }
        return false;
    }

    public final java.lang.Object l() {
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4659a;
        while (true) {
            java.lang.Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof T7.z)) {
                return obj;
            }
            ((T7.z) obj).a(this);
        }
    }

    public final T7.r m() {
        T7.r rVar;
        java.lang.Object l9 = l();
        T7.A a9 = l9 instanceof T7.A ? (T7.A) l9 : null;
        if (a9 != null && (rVar = a9.f4612a) != null) {
            return rVar;
        }
        kotlin.jvm.internal.Intrinsics.d(l9, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        return (T7.r) l9;
    }

    public final T7.r n() {
        T7.r i9 = i(null);
        return i9 == null ? j((T7.r) f4660b.get(this)) : i9;
    }

    public boolean r() {
        return l() instanceof T7.A;
    }

    public boolean s() {
        return t() == null;
    }

    public final T7.r t() {
        java.lang.Object l9;
        T7.r rVar;
        do {
            l9 = l();
            if (l9 instanceof T7.A) {
                return ((T7.A) l9).f4612a;
            }
            if (l9 == this) {
                return (T7.r) l9;
            }
            kotlin.jvm.internal.Intrinsics.d(l9, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            rVar = (T7.r) l9;
        } while (!androidx.concurrent.futures.b.a(f4659a, this, l9, rVar.u()));
        rVar.i(null);
        return null;
    }

    public java.lang.String toString() {
        return new G7.t(this) { // from class: T7.r.b
            @Override // L7.f
            public java.lang.Object get() {
                return O7.L.a(this.receiver);
            }
        } + '@' + O7.L.b(this);
    }

    public final int v(T7.r rVar, T7.r rVar2, T7.r.a aVar) {
        f4660b.set(rVar, this);
        f4659a.set(rVar, rVar2);
        aVar.f4663c = rVar2;
        if (androidx.concurrent.futures.b.a(f4659a, this, rVar2, aVar)) {
            return aVar.a(this) == null ? 1 : 2;
        }
        return 0;
    }
}
