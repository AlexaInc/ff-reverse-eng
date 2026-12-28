package j$.util.stream;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class z3 implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Runnable f25887a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Runnable f25888b;

    public z3(java.lang.Runnable runnable, java.lang.Runnable runnable2) {
        this.f25887a = runnable;
        this.f25888b = runnable2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        java.lang.Runnable runnable = this.f25888b;
        try {
            this.f25887a.run();
            runnable.run();
        } catch (java.lang.Throwable th) {
            try {
                runnable.run();
            } catch (java.lang.Throwable th2) {
                try {
                    th.addSuppressed(th2);
                } catch (java.lang.Throwable unused) {
                }
            }
            throw th;
        }
    }
}
