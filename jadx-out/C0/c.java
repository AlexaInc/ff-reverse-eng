package C0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class c {

    /* renamed from: m, reason: collision with root package name */
    public static final C0.c.a f244m = new C0.c.a(null);

    /* renamed from: a, reason: collision with root package name */
    public G0.h f245a;

    /* renamed from: b, reason: collision with root package name */
    private final android.os.Handler f246b;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.Runnable f247c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.Object f248d;

    /* renamed from: e, reason: collision with root package name */
    private long f249e;

    /* renamed from: f, reason: collision with root package name */
    private final java.util.concurrent.Executor f250f;

    /* renamed from: g, reason: collision with root package name */
    private int f251g;

    /* renamed from: h, reason: collision with root package name */
    private long f252h;

    /* renamed from: i, reason: collision with root package name */
    private G0.g f253i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f254j;

    /* renamed from: k, reason: collision with root package name */
    private final java.lang.Runnable f255k;

    /* renamed from: l, reason: collision with root package name */
    private final java.lang.Runnable f256l;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public c(long j9, java.util.concurrent.TimeUnit autoCloseTimeUnit, java.util.concurrent.Executor autoCloseExecutor) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(autoCloseTimeUnit, "autoCloseTimeUnit");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(autoCloseExecutor, "autoCloseExecutor");
        this.f246b = new android.os.Handler(android.os.Looper.getMainLooper());
        this.f248d = new java.lang.Object();
        this.f249e = autoCloseTimeUnit.toMillis(j9);
        this.f250f = autoCloseExecutor;
        this.f252h = android.os.SystemClock.uptimeMillis();
        this.f255k = new java.lang.Runnable() { // from class: C0.a
            @Override // java.lang.Runnable
            public final void run() {
                C0.c.f(C0.c.this);
            }
        };
        this.f256l = new java.lang.Runnable() { // from class: C0.b
            @Override // java.lang.Runnable
            public final void run() {
                C0.c.c(C0.c.this);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(C0.c this$0) {
        kotlin.Unit unit;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        synchronized (this$0.f248d) {
            try {
                if (android.os.SystemClock.uptimeMillis() - this$0.f252h < this$0.f249e) {
                    return;
                }
                if (this$0.f251g != 0) {
                    return;
                }
                java.lang.Runnable runnable = this$0.f247c;
                if (runnable != null) {
                    runnable.run();
                    unit = kotlin.Unit.f27331a;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    throw new java.lang.IllegalStateException("onAutoCloseCallback is null but it should have been set before use. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
                }
                G0.g gVar = this$0.f253i;
                if (gVar != null && gVar.isOpen()) {
                    gVar.close();
                }
                this$0.f253i = null;
                kotlin.Unit unit2 = kotlin.Unit.f27331a;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(C0.c this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f250f.execute(this$0.f256l);
    }

    public final void d() {
        synchronized (this.f248d) {
            try {
                this.f254j = true;
                G0.g gVar = this.f253i;
                if (gVar != null) {
                    gVar.close();
                }
                this.f253i = null;
                kotlin.Unit unit = kotlin.Unit.f27331a;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        synchronized (this.f248d) {
            try {
                int i9 = this.f251g;
                if (i9 <= 0) {
                    throw new java.lang.IllegalStateException("ref count is 0 or lower but we're supposed to decrement");
                }
                int i10 = i9 - 1;
                this.f251g = i10;
                if (i10 == 0) {
                    if (this.f253i == null) {
                        return;
                    } else {
                        this.f246b.postDelayed(this.f255k, this.f249e);
                    }
                }
                kotlin.Unit unit = kotlin.Unit.f27331a;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public final java.lang.Object g(kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(block, "block");
        try {
            return block.invoke(j());
        } finally {
            e();
        }
    }

    public final G0.g h() {
        return this.f253i;
    }

    public final G0.h i() {
        G0.h hVar = this.f245a;
        if (hVar != null) {
            return hVar;
        }
        kotlin.jvm.internal.Intrinsics.q("delegateOpenHelper");
        return null;
    }

    public final G0.g j() {
        synchronized (this.f248d) {
            this.f246b.removeCallbacks(this.f255k);
            this.f251g++;
            if (this.f254j) {
                throw new java.lang.IllegalStateException("Attempting to open already closed database.");
            }
            G0.g gVar = this.f253i;
            if (gVar != null && gVar.isOpen()) {
                return gVar;
            }
            G0.g R02 = i().R0();
            this.f253i = R02;
            return R02;
        }
    }

    public final void k(G0.h delegateOpenHelper) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(delegateOpenHelper, "delegateOpenHelper");
        m(delegateOpenHelper);
    }

    public final void l(java.lang.Runnable onAutoClose) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onAutoClose, "onAutoClose");
        this.f247c = onAutoClose;
    }

    public final void m(G0.h hVar) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(hVar, "<set-?>");
        this.f245a = hVar;
    }
}
