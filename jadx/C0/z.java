package C0;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class z implements Executor {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f321a;

    /* renamed from: b, reason: collision with root package name */
    private final ArrayDeque f322b;

    /* renamed from: c, reason: collision with root package name */
    private Runnable f323c;

    /* renamed from: d, reason: collision with root package name */
    private final Object f324d;

    public z(Executor executor) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.f321a = executor;
        this.f322b = new ArrayDeque();
        this.f324d = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(Runnable runnable, z zVar) {
        Intrinsics.checkNotNullParameter(runnable, "$command");
        Intrinsics.checkNotNullParameter(zVar, "this$0");
        try {
            runnable.run();
        } finally {
            zVar.c();
        }
    }

    public final void c() {
        synchronized (this.f324d) {
            try {
                Object poll = this.f322b.poll();
                Runnable runnable = (Runnable) poll;
                this.f323c = runnable;
                if (poll != null) {
                    this.f321a.execute(runnable);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(final Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "command");
        synchronized (this.f324d) {
            try {
                this.f322b.offer(new Runnable() { // from class: C0.y
                    @Override // java.lang.Runnable
                    public final void run() {
                        z.b(runnable, this);
                    }
                });
                if (this.f323c == null) {
                    c();
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
