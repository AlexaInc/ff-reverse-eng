package T7;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class O {

    /* renamed from: a, reason: collision with root package name */
    public final kotlin.coroutines.CoroutineContext f4630a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Object[] f4631b;

    /* renamed from: c, reason: collision with root package name */
    private final O7.N0[] f4632c;

    /* renamed from: d, reason: collision with root package name */
    private int f4633d;

    public O(kotlin.coroutines.CoroutineContext coroutineContext, int i9) {
        this.f4630a = coroutineContext;
        this.f4631b = new java.lang.Object[i9];
        this.f4632c = new O7.N0[i9];
    }

    public final void a(O7.N0 n02, java.lang.Object obj) {
        java.lang.Object[] objArr = this.f4631b;
        int i9 = this.f4633d;
        objArr[i9] = obj;
        O7.N0[] n0Arr = this.f4632c;
        this.f4633d = i9 + 1;
        kotlin.jvm.internal.Intrinsics.d(n02, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        n0Arr[i9] = n02;
    }

    public final void b(kotlin.coroutines.CoroutineContext coroutineContext) {
        int length = this.f4632c.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i9 = length - 1;
            O7.N0 n02 = this.f4632c[length];
            kotlin.jvm.internal.Intrinsics.c(n02);
            n02.x(coroutineContext, this.f4631b[length]);
            if (i9 < 0) {
                return;
            } else {
                length = i9;
            }
        }
    }
}
