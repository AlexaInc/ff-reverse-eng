package R;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class g {

    private static class a implements Executor {

        /* renamed from: a, reason: collision with root package name */
        private final Handler f2154a;

        a(Handler handler) {
            this.f2154a = (Handler) V.g.g(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (this.f2154a.post((Runnable) V.g.g(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.f2154a + " is shutting down");
        }
    }

    public static Executor a(Handler handler) {
        return new a(handler);
    }
}
