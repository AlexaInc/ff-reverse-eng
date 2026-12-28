package P0;

import O7.j0;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: P0.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0282c {

    /* renamed from: P0.c$a */
    public static final class a implements ThreadFactory {

        /* renamed from: a, reason: collision with root package name */
        private final AtomicInteger f1845a = new AtomicInteger(0);

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f1846b;

        a(boolean z5) {
            this.f1846b = z5;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            return new Thread(runnable, (this.f1846b ? "WM.task-" : "androidx.work-") + this.f1845a.incrementAndGet());
        }
    }

    /* renamed from: P0.c$b */
    public static final class b implements I {
        b() {
        }

        @Override // P0.I
        public void a(String str) {
            Intrinsics.checkNotNullParameter(str, "label");
            K0.a.c(str);
        }

        @Override // P0.I
        public void b() {
            K0.a.f();
        }

        @Override // P0.I
        public void c(String str, int i5) {
            Intrinsics.checkNotNullParameter(str, "methodName");
            K0.a.d(str, i5);
        }

        @Override // P0.I
        public void d(String str, int i5) {
            Intrinsics.checkNotNullParameter(str, "methodName");
            K0.a.a(str, i5);
        }

        @Override // P0.I
        public boolean isEnabled() {
            return K0.a.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Executor d(CoroutineContext coroutineContext) {
        kotlin.coroutines.d b5 = coroutineContext != null ? coroutineContext.b(kotlin.coroutines.d.D) : null;
        O7.E e5 = b5 instanceof O7.E ? (O7.E) b5 : null;
        if (e5 != null) {
            return j0.a(e5);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Executor e(boolean z5) {
        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new a(z5));
        Intrinsics.checkNotNullExpressionValue(newFixedThreadPool, "newFixedThreadPool(\n    …)),\n        factory\n    )");
        return newFixedThreadPool;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final I f() {
        return new b();
    }
}
