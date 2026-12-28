package v0;

import android.os.Binder;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: v0.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class AbstractC2422c {

    /* renamed from: e, reason: collision with root package name */
    private static Handler f23188e;

    /* renamed from: b, reason: collision with root package name */
    private volatile e f23190b = e.PENDING;

    /* renamed from: c, reason: collision with root package name */
    final AtomicBoolean f23191c = new AtomicBoolean();

    /* renamed from: d, reason: collision with root package name */
    final AtomicBoolean f23192d = new AtomicBoolean();

    /* renamed from: a, reason: collision with root package name */
    private final FutureTask f23189a = new b(new a());

    /* renamed from: v0.c$a */
    class a implements Callable {
        a() {
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            AbstractC2422c.this.f23192d.set(true);
            Object obj = null;
            try {
                Process.setThreadPriority(10);
                obj = AbstractC2422c.this.b();
                Binder.flushPendingCommands();
                return obj;
            } finally {
            }
        }
    }

    /* renamed from: v0.c$b */
    class b extends FutureTask {
        b(Callable callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            try {
                AbstractC2422c.this.j(get());
            } catch (InterruptedException e5) {
                Log.w("AsyncTask", e5);
            } catch (CancellationException unused) {
                AbstractC2422c.this.j(null);
            } catch (ExecutionException e6) {
                throw new RuntimeException("An error occurred while executing doInBackground()", e6.getCause());
            } catch (Throwable th) {
                throw new RuntimeException("An error occurred while executing doInBackground()", th);
            }
        }
    }

    /* renamed from: v0.c$c, reason: collision with other inner class name */
    class RunnableC0256c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f23195a;

        RunnableC0256c(Object obj) {
            this.f23195a = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC2422c.this.d(this.f23195a);
        }
    }

    /* renamed from: v0.c$d */
    static /* synthetic */ class d {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f23197a;

        static {
            int[] iArr = new int[e.values().length];
            f23197a = iArr;
            try {
                iArr[e.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23197a[e.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: v0.c$e */
    public enum e {
        PENDING,
        RUNNING,
        FINISHED
    }

    AbstractC2422c() {
    }

    private static Handler e() {
        Handler handler;
        synchronized (AbstractC2422c.class) {
            try {
                if (f23188e == null) {
                    f23188e = new Handler(Looper.getMainLooper());
                }
                handler = f23188e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final boolean a(boolean z5) {
        this.f23191c.set(true);
        return this.f23189a.cancel(z5);
    }

    protected abstract Object b();

    public final void c(Executor executor) {
        if (this.f23190b == e.PENDING) {
            this.f23190b = e.RUNNING;
            executor.execute(this.f23189a);
            return;
        }
        int i5 = d.f23197a[this.f23190b.ordinal()];
        if (i5 == 1) {
            throw new IllegalStateException("Cannot execute task: the task is already running.");
        }
        if (i5 == 2) {
            throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
        }
        throw new IllegalStateException("We should never reach this state");
    }

    void d(Object obj) {
        if (f()) {
            g(obj);
        } else {
            h(obj);
        }
        this.f23190b = e.FINISHED;
    }

    public final boolean f() {
        return this.f23191c.get();
    }

    protected abstract void g(Object obj);

    protected abstract void h(Object obj);

    void i(Object obj) {
        e().post(new RunnableC0256c(obj));
    }

    void j(Object obj) {
        if (this.f23192d.get()) {
            return;
        }
        i(obj);
    }
}
