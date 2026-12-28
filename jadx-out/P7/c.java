package P7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class c extends P7.d implements O7.Q {

    /* renamed from: c, reason: collision with root package name */
    private final android.os.Handler f3343c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f3344d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f3345e;

    /* renamed from: f, reason: collision with root package name */
    private final P7.c f3346f;

    public static final class a implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ O7.InterfaceC0538l f3347a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ P7.c f3348b;

        public a(O7.InterfaceC0538l interfaceC0538l, P7.c cVar) {
            this.f3347a = interfaceC0538l;
            this.f3348b = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f3347a.l(this.f3348b, kotlin.Unit.f27331a);
        }
    }

    static final class b extends G7.n implements kotlin.jvm.functions.Function1 {

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ java.lang.Runnable f3350c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(java.lang.Runnable runnable) {
            super(1);
            this.f3350c = runnable;
        }

        public final void a(java.lang.Throwable th) {
            P7.c.this.f3343c.removeCallbacks(this.f3350c);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            a((java.lang.Throwable) obj);
            return kotlin.Unit.f27331a;
        }
    }

    private c(android.os.Handler handler, java.lang.String str, boolean z9) {
        super(null);
        this.f3343c = handler;
        this.f3344d = str;
        this.f3345e = z9;
        this.f3346f = z9 ? this : new P7.c(handler, str, true);
    }

    private final void X(kotlin.coroutines.CoroutineContext coroutineContext, java.lang.Runnable runnable) {
        O7.v0.c(coroutineContext, new java.util.concurrent.CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        O7.X.b().o(coroutineContext, runnable);
    }

    @Override // O7.D0
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public P7.c Q() {
        return this.f3346f;
    }

    @Override // O7.Q
    public void e(long j9, O7.InterfaceC0538l interfaceC0538l) {
        P7.c.a aVar = new P7.c.a(interfaceC0538l, this);
        if (this.f3343c.postDelayed(aVar, kotlin.ranges.d.e(j9, 4611686018427387903L))) {
            interfaceC0538l.p(new P7.c.b(aVar));
        } else {
            X(interfaceC0538l.getContext(), aVar);
        }
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof P7.c)) {
            return false;
        }
        P7.c cVar = (P7.c) obj;
        return cVar.f3343c == this.f3343c && cVar.f3345e == this.f3345e;
    }

    public int hashCode() {
        return java.lang.System.identityHashCode(this.f3343c) ^ (this.f3345e ? 1231 : 1237);
    }

    @Override // O7.E
    public void o(kotlin.coroutines.CoroutineContext coroutineContext, java.lang.Runnable runnable) {
        if (this.f3343c.post(runnable)) {
            return;
        }
        X(coroutineContext, runnable);
    }

    @Override // O7.E
    public boolean t(kotlin.coroutines.CoroutineContext coroutineContext) {
        return (this.f3345e && kotlin.jvm.internal.Intrinsics.a(android.os.Looper.myLooper(), this.f3343c.getLooper())) ? false : true;
    }

    @Override // O7.E
    public java.lang.String toString() {
        java.lang.String S8 = S();
        if (S8 != null) {
            return S8;
        }
        java.lang.String str = this.f3344d;
        if (str == null) {
            str = this.f3343c.toString();
        }
        if (!this.f3345e) {
            return str;
        }
        return str + ".immediate";
    }

    public /* synthetic */ c(android.os.Handler handler, java.lang.String str, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(handler, (i9 & 2) != 0 ? null : str);
    }

    public c(android.os.Handler handler, java.lang.String str) {
        this(handler, str, false);
    }
}
