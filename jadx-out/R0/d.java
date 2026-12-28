package R0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private final P0.G f3720a;

    /* renamed from: b, reason: collision with root package name */
    private final Q0.M f3721b;

    /* renamed from: c, reason: collision with root package name */
    private final long f3722c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.Object f3723d;

    /* renamed from: e, reason: collision with root package name */
    private final java.util.Map f3724e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(P0.G runnableScheduler, Q0.M launcher) {
        this(runnableScheduler, launcher, 0L, 4, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(runnableScheduler, "runnableScheduler");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(launcher, "launcher");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(R0.d dVar, Q0.C0606y c0606y) {
        dVar.f3721b.c(c0606y, 3);
    }

    public final void b(Q0.C0606y token) {
        java.lang.Runnable runnable;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(token, "token");
        synchronized (this.f3723d) {
            runnable = (java.lang.Runnable) this.f3724e.remove(token);
        }
        if (runnable != null) {
            this.f3720a.b(runnable);
        }
    }

    public final void c(final Q0.C0606y token) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(token, "token");
        java.lang.Runnable runnable = new java.lang.Runnable() { // from class: R0.c
            @Override // java.lang.Runnable
            public final void run() {
                R0.d.d(R0.d.this, token);
            }
        };
        synchronized (this.f3723d) {
        }
        this.f3720a.a(this.f3722c, runnable);
    }

    public d(P0.G runnableScheduler, Q0.M launcher, long j9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(runnableScheduler, "runnableScheduler");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(launcher, "launcher");
        this.f3720a = runnableScheduler;
        this.f3721b = launcher;
        this.f3722c = j9;
        this.f3723d = new java.lang.Object();
        this.f3724e = new java.util.LinkedHashMap();
    }

    public /* synthetic */ d(P0.G g9, Q0.M m9, long j9, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(g9, m9, (i9 & 4) != 0 ? java.util.concurrent.TimeUnit.MINUTES.toMillis(90L) : j9);
    }
}
