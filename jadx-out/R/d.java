package R;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private boolean f3673a;

    /* renamed from: b, reason: collision with root package name */
    private R.d.a f3674b;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.Object f3675c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f3676d;

    public interface a {
        void a();
    }

    private void c() {
        while (this.f3676d) {
            try {
                wait();
            } catch (java.lang.InterruptedException unused) {
            }
        }
    }

    public void a() {
        synchronized (this) {
            try {
                if (this.f3673a) {
                    return;
                }
                this.f3673a = true;
                this.f3676d = true;
                R.d.a aVar = this.f3674b;
                java.lang.Object obj = this.f3675c;
                if (aVar != null) {
                    try {
                        aVar.a();
                    } catch (java.lang.Throwable th) {
                        synchronized (this) {
                            this.f3676d = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                if (obj != null) {
                    ((android.os.CancellationSignal) obj).cancel();
                }
                synchronized (this) {
                    this.f3676d = false;
                    notifyAll();
                }
            } finally {
            }
        }
    }

    public void b(R.d.a aVar) {
        synchronized (this) {
            try {
                c();
                if (this.f3674b == aVar) {
                    return;
                }
                this.f3674b = aVar;
                if (this.f3673a && aVar != null) {
                    aVar.a();
                }
            } finally {
            }
        }
    }
}
