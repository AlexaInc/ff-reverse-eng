package androidx.work.impl.background.systemalarm;

import O7.E;
import O7.r0;
import P0.AbstractC0299u;
import Q0.C0324y;
import U0.b;
import U0.k;
import U0.l;
import W0.o;
import Y0.n;
import Y0.w;
import Z0.K;
import android.content.Context;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.e;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class d implements U0.f, K.a {

    /* renamed from: x, reason: collision with root package name */
    private static final String f8774x = AbstractC0299u.i("DelayMetCommandHandler");

    /* renamed from: a, reason: collision with root package name */
    private final Context f8775a;

    /* renamed from: b, reason: collision with root package name */
    private final int f8776b;

    /* renamed from: c, reason: collision with root package name */
    private final n f8777c;

    /* renamed from: d, reason: collision with root package name */
    private final e f8778d;

    /* renamed from: e, reason: collision with root package name */
    private final k f8779e;

    /* renamed from: f, reason: collision with root package name */
    private final Object f8780f;

    /* renamed from: g, reason: collision with root package name */
    private int f8781g;

    /* renamed from: h, reason: collision with root package name */
    private final Executor f8782h;

    /* renamed from: i, reason: collision with root package name */
    private final Executor f8783i;

    /* renamed from: j, reason: collision with root package name */
    private PowerManager.WakeLock f8784j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f8785k;

    /* renamed from: l, reason: collision with root package name */
    private final C0324y f8786l;

    /* renamed from: v, reason: collision with root package name */
    private final E f8787v;

    /* renamed from: w, reason: collision with root package name */
    private volatile r0 f8788w;

    d(Context context, int i5, e eVar, C0324y c0324y) {
        this.f8775a = context;
        this.f8776b = i5;
        this.f8778d = eVar;
        this.f8777c = c0324y.a();
        this.f8786l = c0324y;
        o p5 = eVar.g().p();
        this.f8782h = eVar.f().c();
        this.f8783i = eVar.f().b();
        this.f8787v = eVar.f().a();
        this.f8779e = new k(p5);
        this.f8785k = false;
        this.f8781g = 0;
        this.f8780f = new Object();
    }

    private void d() {
        synchronized (this.f8780f) {
            try {
                if (this.f8788w != null) {
                    this.f8788w.c((CancellationException) null);
                }
                this.f8778d.h().b(this.f8777c);
                PowerManager.WakeLock wakeLock = this.f8784j;
                if (wakeLock != null && wakeLock.isHeld()) {
                    AbstractC0299u.e().a(f8774x, "Releasing wakelock " + this.f8784j + "for WorkSpec " + this.f8777c);
                    this.f8784j.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (this.f8781g != 0) {
            AbstractC0299u.e().a(f8774x, "Already started work for " + this.f8777c);
            return;
        }
        this.f8781g = 1;
        AbstractC0299u.e().a(f8774x, "onAllConstraintsMet for " + this.f8777c);
        if (this.f8778d.e().o(this.f8786l)) {
            this.f8778d.h().a(this.f8777c, 600000L, this);
        } else {
            d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        String b5 = this.f8777c.b();
        if (this.f8781g >= 2) {
            AbstractC0299u.e().a(f8774x, "Already stopped work for " + b5);
            return;
        }
        this.f8781g = 2;
        AbstractC0299u e5 = AbstractC0299u.e();
        String str = f8774x;
        e5.a(str, "Stopping work for WorkSpec " + b5);
        this.f8783i.execute(new e.b(this.f8778d, b.g(this.f8775a, this.f8777c), this.f8776b));
        if (!this.f8778d.e().k(this.f8777c.b())) {
            AbstractC0299u.e().a(str, "Processor does not have WorkSpec " + b5 + ". No need to reschedule");
            return;
        }
        AbstractC0299u.e().a(str, "WorkSpec " + b5 + " needs to be rescheduled");
        this.f8783i.execute(new e.b(this.f8778d, b.f(this.f8775a, this.f8777c), this.f8776b));
    }

    @Override // Z0.K.a
    public void a(n nVar) {
        AbstractC0299u.e().a(f8774x, "Exceeded time limits on execution for " + nVar);
        this.f8782h.execute(new S0.a(this));
    }

    @Override // U0.f
    public void e(w wVar, U0.b bVar) {
        if (bVar instanceof b.a) {
            this.f8782h.execute(new S0.b(this));
        } else {
            this.f8782h.execute(new S0.a(this));
        }
    }

    void f() {
        String b5 = this.f8777c.b();
        this.f8784j = Z0.E.b(this.f8775a, b5 + " (" + this.f8776b + ")");
        AbstractC0299u e5 = AbstractC0299u.e();
        String str = f8774x;
        e5.a(str, "Acquiring wakelock " + this.f8784j + "for WorkSpec " + b5);
        this.f8784j.acquire();
        w r5 = this.f8778d.g().q().K().r(b5);
        if (r5 == null) {
            this.f8782h.execute(new S0.a(this));
            return;
        }
        boolean l5 = r5.l();
        this.f8785k = l5;
        if (l5) {
            this.f8788w = l.c(this.f8779e, r5, this.f8787v, this);
            return;
        }
        AbstractC0299u.e().a(str, "No constraints for " + b5);
        this.f8782h.execute(new S0.b(this));
    }

    void g(boolean z5) {
        AbstractC0299u.e().a(f8774x, "onExecuted " + this.f8777c + ", " + z5);
        d();
        if (z5) {
            this.f8783i.execute(new e.b(this.f8778d, b.f(this.f8775a, this.f8777c), this.f8776b));
        }
        if (this.f8785k) {
            this.f8783i.execute(new e.b(this.f8778d, b.b(this.f8775a), this.f8776b));
        }
    }
}
