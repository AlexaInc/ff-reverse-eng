package d6;

/* loaded from: /home/user/ff_apk/classes3.dex */
enum t implements java.util.concurrent.Executor {
    INSTANCE;

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable runnable) {
        android.os.Handler handler;
        handler = d6.C1912g.a().f23335a;
        handler.post(runnable);
    }
}
