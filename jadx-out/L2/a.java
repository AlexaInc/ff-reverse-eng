package L2;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    private android.os.HandlerThread f2068b;

    /* renamed from: c, reason: collision with root package name */
    private android.os.Handler f2069c;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object f2067a = new java.lang.Object();

    /* renamed from: d, reason: collision with root package name */
    private volatile boolean f2070d = false;

    /* renamed from: e, reason: collision with root package name */
    private int f2071e = 0;

    /* renamed from: f, reason: collision with root package name */
    private volatile boolean f2072f = false;

    /* renamed from: g, reason: collision with root package name */
    private volatile boolean f2073g = false;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.Runnable f2074h = new L2.a.RunnableC0044a();

    /* renamed from: L2.a$a, reason: collision with other inner class name */
    class RunnableC0044a implements java.lang.Runnable {
        RunnableC0044a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (L2.a.this.f2067a) {
                if (L2.a.this.f2070d && L2.a.this.f2071e > 0 && L2.a.this.f2073g) {
                    int i9 = L2.a.this.f2071e;
                    android.os.Handler handler = L2.a.this.f2069c;
                    L2.a.this.i("periodic");
                    if (handler == null || i9 <= 0) {
                        return;
                    }
                    handler.postDelayed(this, i9);
                }
            }
        }
    }

    private void h() {
        if (this.f2068b == null) {
            android.os.HandlerThread handlerThread = new android.os.HandlerThread("vodka-audio-heap-trim", 10);
            this.f2068b = handlerThread;
            handlerThread.start();
            this.f2069c = new android.os.Handler(this.f2068b.getLooper());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(java.lang.String str) {
        if (!this.f2072f) {
            com.garena.android.vodka.diagnostics.VodkaNativeDiagnostics.f();
            return;
        }
        long nanoTime = java.lang.System.nanoTime();
        O8.a.f("AudioHeapTrim").a("malloc_trim(0) reason=%s result=%d elapsedUs=%d", str, java.lang.Integer.valueOf(com.garena.android.vodka.diagnostics.VodkaNativeDiagnostics.f()), java.lang.Long.valueOf((java.lang.System.nanoTime() - nanoTime) / 1000));
    }

    private void k() {
        if (this.f2069c != null) {
            this.f2069c = null;
        }
        android.os.HandlerThread handlerThread = this.f2068b;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            this.f2068b = null;
        }
    }

    public void g(boolean z9, int i9, boolean z10) {
        synchronized (this.f2067a) {
            try {
                this.f2072f = z10;
                if (z9 == this.f2070d && i9 == this.f2071e) {
                    return;
                }
                android.os.Handler handler = this.f2069c;
                if (handler != null) {
                    handler.removeCallbacks(this.f2074h);
                }
                this.f2070d = z9;
                this.f2071e = i9;
                if (!this.f2070d) {
                    this.f2073g = false;
                    O8.a.f("AudioHeapTrim").h("Audio heap trimmer disabled", new java.lang.Object[0]);
                    k();
                    return;
                }
                int c9 = com.garena.android.vodka.diagnostics.VodkaNativeDiagnostics.c(this.f2070d);
                java.lang.String d9 = com.garena.android.vodka.diagnostics.VodkaNativeDiagnostics.d(c9);
                this.f2073g = c9 != 0;
                if (!this.f2073g) {
                    O8.a.f("AudioHeapTrim").o("Audio heap trim has no usable native backend on this device; the allocator rejects mallopt(M_PURGE) and bionic does not export malloc_trim. Skipping the periodic schedule entirely — AUDIO_HEAP_TRIM cannot help here. Note that per-thread allocator state is not reclaimable by any trim; if native heap scales with thread count, reduce or recycle threads instead.", new java.lang.Object[0]);
                    k();
                    return;
                }
                if (this.f2071e > 0) {
                    h();
                    this.f2069c.postDelayed(this.f2074h, this.f2071e);
                    O8.a.f("AudioHeapTrim").h("Audio heap trimmer enabled, intervalMs=%d (periodic + on-leave), backend=%s", java.lang.Integer.valueOf(this.f2071e), d9);
                } else {
                    O8.a.f("AudioHeapTrim").h("Audio heap trimmer enabled, periodic off (on-leave only), backend=%s", d9);
                }
                if (this.f2071e <= 0) {
                    k();
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public void j() {
        synchronized (this.f2067a) {
            try {
                this.f2070d = false;
                this.f2071e = 0;
                this.f2073g = false;
                android.os.Handler handler = this.f2069c;
                if (handler != null) {
                    handler.removeCallbacks(this.f2074h);
                }
                k();
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public void l(java.lang.String str) {
        synchronized (this.f2067a) {
            if (this.f2070d && this.f2073g) {
                i(str);
            }
        }
    }
}
