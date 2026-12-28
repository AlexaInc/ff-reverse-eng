package L2;

import android.os.Handler;
import android.os.HandlerThread;
import com.garena.android.vodka.diagnostics.VodkaNativeDiagnostics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    private HandlerThread f1243b;

    /* renamed from: c, reason: collision with root package name */
    private Handler f1244c;

    /* renamed from: a, reason: collision with root package name */
    private final Object f1242a = new Object();

    /* renamed from: d, reason: collision with root package name */
    private volatile boolean f1245d = false;

    /* renamed from: e, reason: collision with root package name */
    private int f1246e = 0;

    /* renamed from: f, reason: collision with root package name */
    private volatile boolean f1247f = false;

    /* renamed from: g, reason: collision with root package name */
    private volatile boolean f1248g = false;

    /* renamed from: h, reason: collision with root package name */
    private final Runnable f1249h = new RunnableC0032a();

    /* renamed from: L2.a$a, reason: collision with other inner class name */
    class RunnableC0032a implements Runnable {
        RunnableC0032a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (a.this.f1242a) {
                if (a.this.f1245d && a.this.f1246e > 0 && a.this.f1248g) {
                    int i5 = a.this.f1246e;
                    Handler handler = a.this.f1244c;
                    a.this.i("periodic");
                    if (handler == null || i5 <= 0) {
                        return;
                    }
                    handler.postDelayed(this, i5);
                }
            }
        }
    }

    private void h() {
        if (this.f1243b == null) {
            HandlerThread handlerThread = new HandlerThread("vodka-audio-heap-trim", 10);
            this.f1243b = handlerThread;
            handlerThread.start();
            this.f1244c = new Handler(this.f1243b.getLooper());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(String str) {
        if (!this.f1247f) {
            VodkaNativeDiagnostics.f();
            return;
        }
        long nanoTime = System.nanoTime();
        O8.a.f("AudioHeapTrim").a("malloc_trim(0) reason=%s result=%d elapsedUs=%d", new Object[]{str, Integer.valueOf(VodkaNativeDiagnostics.f()), Long.valueOf((System.nanoTime() - nanoTime) / 1000)});
    }

    private void k() {
        if (this.f1244c != null) {
            this.f1244c = null;
        }
        HandlerThread handlerThread = this.f1243b;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            this.f1243b = null;
        }
    }

    public void g(boolean z5, int i5, boolean z6) {
        synchronized (this.f1242a) {
            try {
                this.f1247f = z6;
                if (z5 == this.f1245d && i5 == this.f1246e) {
                    return;
                }
                Handler handler = this.f1244c;
                if (handler != null) {
                    handler.removeCallbacks(this.f1249h);
                }
                this.f1245d = z5;
                this.f1246e = i5;
                if (!this.f1245d) {
                    this.f1248g = false;
                    O8.a.f("AudioHeapTrim").h("Audio heap trimmer disabled", new Object[0]);
                    k();
                    return;
                }
                int c5 = VodkaNativeDiagnostics.c(this.f1245d);
                String d5 = VodkaNativeDiagnostics.d(c5);
                this.f1248g = c5 != 0;
                if (!this.f1248g) {
                    O8.a.f("AudioHeapTrim").o("Audio heap trim has no usable native backend on this device; the allocator rejects mallopt(M_PURGE) and bionic does not export malloc_trim. Skipping the periodic schedule entirely — AUDIO_HEAP_TRIM cannot help here. Note that per-thread allocator state is not reclaimable by any trim; if native heap scales with thread count, reduce or recycle threads instead.", new Object[0]);
                    k();
                    return;
                }
                if (this.f1246e > 0) {
                    h();
                    this.f1244c.postDelayed(this.f1249h, this.f1246e);
                    O8.a.f("AudioHeapTrim").h("Audio heap trimmer enabled, intervalMs=%d (periodic + on-leave), backend=%s", new Object[]{Integer.valueOf(this.f1246e), d5});
                } else {
                    O8.a.f("AudioHeapTrim").h("Audio heap trimmer enabled, periodic off (on-leave only), backend=%s", new Object[]{d5});
                }
                if (this.f1246e <= 0) {
                    k();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void j() {
        synchronized (this.f1242a) {
            try {
                this.f1245d = false;
                this.f1246e = 0;
                this.f1248g = false;
                Handler handler = this.f1244c;
                if (handler != null) {
                    handler.removeCallbacks(this.f1249h);
                }
                k();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void l(String str) {
        synchronized (this.f1242a) {
            if (this.f1245d && this.f1248g) {
                i(str);
            }
        }
    }
}
