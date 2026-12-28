package R;

import android.os.CancellationSignal;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private boolean f2149a;

    /* renamed from: b, reason: collision with root package name */
    private a f2150b;

    /* renamed from: c, reason: collision with root package name */
    private Object f2151c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f2152d;

    public interface a {
        void a();
    }

    private void c() {
        while (this.f2152d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public void a() {
        synchronized (this) {
            try {
                if (this.f2149a) {
                    return;
                }
                this.f2149a = true;
                this.f2152d = true;
                a aVar = this.f2150b;
                Object obj = this.f2151c;
                if (aVar != null) {
                    try {
                        aVar.a();
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.f2152d = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                if (obj != null) {
                    ((CancellationSignal) obj).cancel();
                }
                synchronized (this) {
                    this.f2152d = false;
                    notifyAll();
                }
            } finally {
            }
        }
    }

    public void b(a aVar) {
        synchronized (this) {
            try {
                c();
                if (this.f2150b == aVar) {
                    return;
                }
                this.f2150b = aVar;
                if (this.f2149a && aVar != null) {
                    aVar.a();
                }
            } finally {
            }
        }
    }
}
