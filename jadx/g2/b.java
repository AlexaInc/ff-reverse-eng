package g2;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b {

    /* renamed from: b, reason: collision with root package name */
    public static final a f18848b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final b f18849c = new b();

    /* renamed from: d, reason: collision with root package name */
    private static final int f18850d;

    /* renamed from: e, reason: collision with root package name */
    private static final int f18851e;

    /* renamed from: f, reason: collision with root package name */
    private static final int f18852f;

    /* renamed from: a, reason: collision with root package name */
    private final Executor f18853a = new ExecutorC0216b();

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ExecutorService a() {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(b.f18851e, b.f18852f, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            return threadPoolExecutor;
        }

        public final Executor b() {
            return b.f18849c.f18853a;
        }

        private a() {
        }
    }

    /* renamed from: g2.b$b, reason: collision with other inner class name */
    private static final class ExecutorC0216b implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "command");
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        f18850d = availableProcessors;
        f18851e = availableProcessors + 1;
        f18852f = (availableProcessors * 2) + 1;
    }

    private b() {
    }
}
