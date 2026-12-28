package x3;

import android.os.Handler;
import java.util.concurrent.Executor;

/* renamed from: x3.x, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final /* synthetic */ class ExecutorC2497x implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Handler f24006a;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f24006a.post(runnable);
    }
}
