package H3;

import android.os.Process;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final Runnable f888a;

    public b(Runnable runnable, int i5) {
        this.f888a = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(0);
        this.f888a.run();
    }
}
