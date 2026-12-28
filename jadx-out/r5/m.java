package r5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public enum m implements java.util.concurrent.Executor {
    INSTANCE;


    /* renamed from: b, reason: collision with root package name */
    private static final android.os.Handler f30560b = new android.os.Handler(android.os.Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public void execute(java.lang.Runnable runnable) {
        f30560b.post(runnable);
    }
}
