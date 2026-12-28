package H3;

/* loaded from: /home/user/ff_apk/classes.dex */
final class b implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Runnable f1382a;

    public b(java.lang.Runnable runnable, int i9) {
        this.f1382a = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        android.os.Process.setThreadPriority(0);
        this.f1382a.run();
    }
}
