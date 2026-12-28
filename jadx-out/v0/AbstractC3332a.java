package v0;

/* renamed from: v0.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC3332a extends v0.AbstractC3333b {

    /* renamed from: i, reason: collision with root package name */
    private java.util.concurrent.Executor f31070i;

    /* renamed from: j, reason: collision with root package name */
    private volatile v0.AbstractC3332a.RunnableC0393a f31071j;

    /* renamed from: k, reason: collision with root package name */
    private volatile v0.AbstractC3332a.RunnableC0393a f31072k;

    /* renamed from: l, reason: collision with root package name */
    private long f31073l;

    /* renamed from: m, reason: collision with root package name */
    private long f31074m;

    /* renamed from: n, reason: collision with root package name */
    private android.os.Handler f31075n;

    /* renamed from: v0.a$a, reason: collision with other inner class name */
    final class RunnableC0393a extends v0.AbstractC3334c implements java.lang.Runnable {

        /* renamed from: f, reason: collision with root package name */
        boolean f31076f;

        RunnableC0393a() {
        }

        @Override // v0.AbstractC3334c
        protected java.lang.Object b() {
            return v0.AbstractC3332a.this.E();
        }

        @Override // v0.AbstractC3334c
        protected void g(java.lang.Object obj) {
            v0.AbstractC3332a.this.y(this, obj);
        }

        @Override // v0.AbstractC3334c
        protected void h(java.lang.Object obj) {
            v0.AbstractC3332a.this.z(this, obj);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f31076f = false;
            v0.AbstractC3332a.this.A();
        }
    }

    public AbstractC3332a(android.content.Context context) {
        super(context);
        this.f31074m = -10000L;
    }

    void A() {
        if (this.f31072k != null || this.f31071j == null) {
            return;
        }
        if (this.f31071j.f31076f) {
            this.f31071j.f31076f = false;
            this.f31075n.removeCallbacks(this.f31071j);
        }
        if (this.f31073l > 0 && android.os.SystemClock.uptimeMillis() < this.f31074m + this.f31073l) {
            this.f31071j.f31076f = true;
            this.f31075n.postAtTime(this.f31071j, this.f31074m + this.f31073l);
        } else {
            if (this.f31070i == null) {
                this.f31070i = B();
            }
            this.f31071j.c(this.f31070i);
        }
    }

    protected java.util.concurrent.Executor B() {
        return android.os.AsyncTask.THREAD_POOL_EXECUTOR;
    }

    public abstract java.lang.Object C();

    protected java.lang.Object E() {
        return C();
    }

    @Override // v0.AbstractC3333b
    public void g(java.lang.String str, java.io.FileDescriptor fileDescriptor, java.io.PrintWriter printWriter, java.lang.String[] strArr) {
        java.lang.String str2;
        super.g(str, fileDescriptor, printWriter, strArr);
        if (this.f31071j != null) {
            printWriter.print(str);
            printWriter.print("mTask=");
            printWriter.print(this.f31071j);
            printWriter.print(" waiting=");
            printWriter.println(this.f31071j.f31076f);
        }
        if (this.f31072k != null) {
            printWriter.print(str);
            printWriter.print("mCancellingTask=");
            printWriter.print(this.f31072k);
            printWriter.print(" waiting=");
            printWriter.println(this.f31072k.f31076f);
        }
        if (this.f31073l != 0) {
            printWriter.print(str);
            printWriter.print("mUpdateThrottle=");
            java.util.concurrent.TimeUnit timeUnit = java.util.concurrent.TimeUnit.MILLISECONDS;
            printWriter.print(android.text.format.DateUtils.formatElapsedTime(timeUnit.toSeconds(this.f31073l)));
            printWriter.print(" mLastLoadCompleteTime=");
            if (this.f31074m == -10000) {
                str2 = "--";
            } else {
                str2 = "-" + android.text.format.DateUtils.formatElapsedTime(timeUnit.toSeconds(android.os.SystemClock.uptimeMillis() - this.f31074m));
            }
            printWriter.print(str2);
            printWriter.println();
        }
    }

    @Override // v0.AbstractC3333b
    protected boolean l() {
        if (this.f31071j == null) {
            return false;
        }
        if (!j()) {
            m();
        }
        if (this.f31072k != null) {
            if (this.f31071j.f31076f) {
                this.f31071j.f31076f = false;
                this.f31075n.removeCallbacks(this.f31071j);
            }
            this.f31071j = null;
            return false;
        }
        if (this.f31071j.f31076f) {
            this.f31071j.f31076f = false;
            this.f31075n.removeCallbacks(this.f31071j);
            this.f31071j = null;
            return false;
        }
        boolean a9 = this.f31071j.a(false);
        if (a9) {
            this.f31072k = this.f31071j;
            x();
        }
        this.f31071j = null;
        return a9;
    }

    @Override // v0.AbstractC3333b
    protected void n() {
        super.n();
        b();
        this.f31071j = new v0.AbstractC3332a.RunnableC0393a();
        A();
    }

    void y(v0.AbstractC3332a.RunnableC0393a runnableC0393a, java.lang.Object obj) {
        D(obj);
        if (this.f31072k == runnableC0393a) {
            t();
            this.f31074m = android.os.SystemClock.uptimeMillis();
            this.f31072k = null;
            e();
            A();
        }
    }

    void z(v0.AbstractC3332a.RunnableC0393a runnableC0393a, java.lang.Object obj) {
        if (this.f31071j != runnableC0393a) {
            y(runnableC0393a, obj);
            return;
        }
        if (i()) {
            D(obj);
            return;
        }
        c();
        this.f31074m = android.os.SystemClock.uptimeMillis();
        this.f31071j = null;
        f(obj);
    }

    public void x() {
    }

    public void D(java.lang.Object obj) {
    }
}
