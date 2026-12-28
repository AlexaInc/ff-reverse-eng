package v0;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.SystemClock;
import android.text.format.DateUtils;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: v0.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC2420a extends AbstractC2421b {

    /* renamed from: i, reason: collision with root package name */
    private Executor f23172i;

    /* renamed from: j, reason: collision with root package name */
    private volatile RunnableC0255a f23173j;

    /* renamed from: k, reason: collision with root package name */
    private volatile RunnableC0255a f23174k;

    /* renamed from: l, reason: collision with root package name */
    private long f23175l;

    /* renamed from: m, reason: collision with root package name */
    private long f23176m;

    /* renamed from: n, reason: collision with root package name */
    private Handler f23177n;

    /* renamed from: v0.a$a, reason: collision with other inner class name */
    final class RunnableC0255a extends AbstractC2422c implements Runnable {

        /* renamed from: f, reason: collision with root package name */
        boolean f23178f;

        RunnableC0255a() {
        }

        @Override // v0.AbstractC2422c
        protected Object b() {
            return AbstractC2420a.this.E();
        }

        @Override // v0.AbstractC2422c
        protected void g(Object obj) {
            AbstractC2420a.this.y(this, obj);
        }

        @Override // v0.AbstractC2422c
        protected void h(Object obj) {
            AbstractC2420a.this.z(this, obj);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f23178f = false;
            AbstractC2420a.this.A();
        }
    }

    public AbstractC2420a(Context context) {
        super(context);
        this.f23176m = -10000L;
    }

    void A() {
        if (this.f23174k != null || this.f23173j == null) {
            return;
        }
        if (this.f23173j.f23178f) {
            this.f23173j.f23178f = false;
            this.f23177n.removeCallbacks(this.f23173j);
        }
        if (this.f23175l > 0 && SystemClock.uptimeMillis() < this.f23176m + this.f23175l) {
            this.f23173j.f23178f = true;
            this.f23177n.postAtTime(this.f23173j, this.f23176m + this.f23175l);
        } else {
            if (this.f23172i == null) {
                this.f23172i = B();
            }
            this.f23173j.c(this.f23172i);
        }
    }

    protected Executor B() {
        return AsyncTask.THREAD_POOL_EXECUTOR;
    }

    public abstract Object C();

    protected Object E() {
        return C();
    }

    @Override // v0.AbstractC2421b
    public void g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2;
        super.g(str, fileDescriptor, printWriter, strArr);
        if (this.f23173j != null) {
            printWriter.print(str);
            printWriter.print("mTask=");
            printWriter.print(this.f23173j);
            printWriter.print(" waiting=");
            printWriter.println(this.f23173j.f23178f);
        }
        if (this.f23174k != null) {
            printWriter.print(str);
            printWriter.print("mCancellingTask=");
            printWriter.print(this.f23174k);
            printWriter.print(" waiting=");
            printWriter.println(this.f23174k.f23178f);
        }
        if (this.f23175l != 0) {
            printWriter.print(str);
            printWriter.print("mUpdateThrottle=");
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            printWriter.print(DateUtils.formatElapsedTime(timeUnit.toSeconds(this.f23175l)));
            printWriter.print(" mLastLoadCompleteTime=");
            if (this.f23176m == -10000) {
                str2 = "--";
            } else {
                str2 = "-" + DateUtils.formatElapsedTime(timeUnit.toSeconds(SystemClock.uptimeMillis() - this.f23176m));
            }
            printWriter.print(str2);
            printWriter.println();
        }
    }

    @Override // v0.AbstractC2421b
    protected boolean l() {
        if (this.f23173j == null) {
            return false;
        }
        if (!j()) {
            m();
        }
        if (this.f23174k != null) {
            if (this.f23173j.f23178f) {
                this.f23173j.f23178f = false;
                this.f23177n.removeCallbacks(this.f23173j);
            }
            this.f23173j = null;
            return false;
        }
        if (this.f23173j.f23178f) {
            this.f23173j.f23178f = false;
            this.f23177n.removeCallbacks(this.f23173j);
            this.f23173j = null;
            return false;
        }
        boolean a5 = this.f23173j.a(false);
        if (a5) {
            this.f23174k = this.f23173j;
            x();
        }
        this.f23173j = null;
        return a5;
    }

    @Override // v0.AbstractC2421b
    protected void n() {
        super.n();
        b();
        this.f23173j = new RunnableC0255a();
        A();
    }

    void y(RunnableC0255a runnableC0255a, Object obj) {
        D(obj);
        if (this.f23174k == runnableC0255a) {
            t();
            this.f23176m = SystemClock.uptimeMillis();
            this.f23174k = null;
            e();
            A();
        }
    }

    void z(RunnableC0255a runnableC0255a, Object obj) {
        if (this.f23173j != runnableC0255a) {
            y(runnableC0255a, obj);
            return;
        }
        if (i()) {
            D(obj);
            return;
        }
        c();
        this.f23176m = SystemClock.uptimeMillis();
        this.f23173j = null;
        f(obj);
    }

    public void x() {
    }

    public void D(Object obj) {
    }
}
