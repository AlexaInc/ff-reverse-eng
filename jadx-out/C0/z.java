package C0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class z implements java.util.concurrent.Executor {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.Executor f396a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.ArrayDeque f397b;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.Runnable f398c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.Object f399d;

    public z(java.util.concurrent.Executor executor) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(executor, "executor");
        this.f396a = executor;
        this.f397b = new java.util.ArrayDeque();
        this.f399d = new java.lang.Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(java.lang.Runnable command, C0.z this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(command, "$command");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            command.run();
        } finally {
            this$0.c();
        }
    }

    public final void c() {
        synchronized (this.f399d) {
            try {
                java.lang.Object poll = this.f397b.poll();
                java.lang.Runnable runnable = (java.lang.Runnable) poll;
                this.f398c = runnable;
                if (poll != null) {
                    this.f396a.execute(runnable);
                }
                kotlin.Unit unit = kotlin.Unit.f27331a;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(final java.lang.Runnable command) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(command, "command");
        synchronized (this.f399d) {
            try {
                this.f397b.offer(new java.lang.Runnable() { // from class: C0.y
                    @Override // java.lang.Runnable
                    public final void run() {
                        C0.z.b(command, this);
                    }
                });
                if (this.f398c == null) {
                    c();
                }
                kotlin.Unit unit = kotlin.Unit.f27331a;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
