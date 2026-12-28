package Y4;

import X4.h;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class b extends c {

    private static final class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final Future f3585a;

        /* renamed from: b, reason: collision with root package name */
        final Y4.a f3586b;

        a(Future future, Y4.a aVar) {
            this.f3585a = future;
            this.f3586b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f3586b.onSuccess(b.b(this.f3585a));
            } catch (Error e5) {
                e = e5;
                this.f3586b.onFailure(e);
            } catch (RuntimeException e6) {
                e = e6;
                this.f3586b.onFailure(e);
            } catch (ExecutionException e7) {
                this.f3586b.onFailure(e7.getCause());
            }
        }

        public String toString() {
            return X4.d.a(this).c(this.f3586b).toString();
        }
    }

    public static void a(d dVar, Y4.a aVar, Executor executor) {
        h.h(aVar);
        dVar.a(new a(dVar, aVar), executor);
    }

    public static Object b(Future future) {
        h.o(future.isDone(), "Future was expected to be done: %s", future);
        return e.a(future);
    }
}
