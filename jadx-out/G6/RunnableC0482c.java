package G6;

/* renamed from: G6.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class RunnableC0482c implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final G6.SurfaceHolderCallbackC0484e f1130a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f1131b = false;

    public RunnableC0482c(G6.SurfaceHolderCallbackC0484e surfaceHolderCallbackC0484e) {
        this.f1130a = surfaceHolderCallbackC0484e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            java.lang.Thread.sleep(5000L);
        } catch (java.lang.InterruptedException unused) {
            java.lang.Thread.currentThread().interrupt();
        }
        if (this.f1131b) {
            return;
        }
        int i9 = G6.SurfaceHolderCallbackC0484e.f1136f1;
        this.f1130a.b();
    }
}
