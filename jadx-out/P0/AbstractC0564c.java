package P0;

/* renamed from: P0.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC0564c {

    /* renamed from: P0.c$a */
    public static final class a implements java.util.concurrent.ThreadFactory {

        /* renamed from: a, reason: collision with root package name */
        private final java.util.concurrent.atomic.AtomicInteger f3233a = new java.util.concurrent.atomic.AtomicInteger(0);

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f3234b;

        a(boolean z9) {
            this.f3234b = z9;
        }

        @Override // java.util.concurrent.ThreadFactory
        public java.lang.Thread newThread(java.lang.Runnable runnable) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(runnable, "runnable");
            return new java.lang.Thread(runnable, (this.f3234b ? "WM.task-" : "androidx.work-") + this.f3233a.incrementAndGet());
        }
    }

    /* renamed from: P0.c$b */
    public static final class b implements P0.I {
        b() {
        }

        @Override // P0.I
        public void a(java.lang.String label) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(label, "label");
            K0.a.c(label);
        }

        @Override // P0.I
        public void b() {
            K0.a.f();
        }

        @Override // P0.I
        public void c(java.lang.String methodName, int i9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(methodName, "methodName");
            K0.a.d(methodName, i9);
        }

        @Override // P0.I
        public void d(java.lang.String methodName, int i9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(methodName, "methodName");
            K0.a.a(methodName, i9);
        }

        @Override // P0.I
        public boolean isEnabled() {
            return K0.a.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.util.concurrent.Executor d(kotlin.coroutines.CoroutineContext coroutineContext) {
        kotlin.coroutines.d dVar = coroutineContext != null ? (kotlin.coroutines.d) coroutineContext.b(kotlin.coroutines.d.f27365D) : null;
        O7.E e9 = dVar instanceof O7.E ? (O7.E) dVar : null;
        if (e9 != null) {
            return O7.AbstractC0535j0.a(e9);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.util.concurrent.Executor e(boolean z9) {
        java.util.concurrent.ExecutorService newFixedThreadPool = java.util.concurrent.Executors.newFixedThreadPool(java.lang.Math.max(2, java.lang.Math.min(java.lang.Runtime.getRuntime().availableProcessors() - 1, 4)), new P0.AbstractC0564c.a(z9));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(newFixedThreadPool, "newFixedThreadPool(\n    …)),\n        factory\n    )");
        return newFixedThreadPool;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final P0.I f() {
        return new P0.AbstractC0564c.b();
    }
}
