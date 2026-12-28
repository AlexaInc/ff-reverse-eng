package g;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.Executor f24000a;

    /* renamed from: b, reason: collision with root package name */
    private final kotlin.jvm.functions.Function0 f24001b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Object f24002c;

    /* renamed from: d, reason: collision with root package name */
    private int f24003d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f24004e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f24005f;

    /* renamed from: g, reason: collision with root package name */
    private final java.util.List f24006g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.Runnable f24007h;

    public t(java.util.concurrent.Executor executor, kotlin.jvm.functions.Function0 reportFullyDrawn) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(executor, "executor");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reportFullyDrawn, "reportFullyDrawn");
        this.f24000a = executor;
        this.f24001b = reportFullyDrawn;
        this.f24002c = new java.lang.Object();
        this.f24006g = new java.util.ArrayList();
        this.f24007h = new java.lang.Runnable() { // from class: g.s
            @Override // java.lang.Runnable
            public final void run() {
                g.t.d(g.t.this);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(g.t this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        synchronized (this$0.f24002c) {
            try {
                this$0.f24004e = false;
                if (this$0.f24003d == 0 && !this$0.f24005f) {
                    this$0.f24001b.invoke();
                    this$0.b();
                }
                kotlin.Unit unit = kotlin.Unit.f27331a;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.f24002c) {
            try {
                this.f24005f = true;
                java.util.Iterator it = this.f24006g.iterator();
                while (it.hasNext()) {
                    ((kotlin.jvm.functions.Function0) it.next()).invoke();
                }
                this.f24006g.clear();
                kotlin.Unit unit = kotlin.Unit.f27331a;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c() {
        boolean z9;
        synchronized (this.f24002c) {
            z9 = this.f24005f;
        }
        return z9;
    }
}
