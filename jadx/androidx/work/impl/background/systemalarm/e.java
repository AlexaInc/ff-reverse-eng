package androidx.work.impl.background.systemalarm;

import P0.AbstractC0299u;
import Q0.A;
import Q0.AbstractC0325z;
import Q0.C0319t;
import Q0.InterfaceC0306f;
import Q0.M;
import Q0.O;
import Q0.S;
import Y0.n;
import Z0.E;
import Z0.K;
import a1.InterfaceExecutorC0433a;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class e implements InterfaceC0306f {

    /* renamed from: l, reason: collision with root package name */
    static final String f8789l = AbstractC0299u.i("SystemAlarmDispatcher");

    /* renamed from: a, reason: collision with root package name */
    final Context f8790a;

    /* renamed from: b, reason: collision with root package name */
    final a1.c f8791b;

    /* renamed from: c, reason: collision with root package name */
    private final K f8792c;

    /* renamed from: d, reason: collision with root package name */
    private final C0319t f8793d;

    /* renamed from: e, reason: collision with root package name */
    private final S f8794e;

    /* renamed from: f, reason: collision with root package name */
    final androidx.work.impl.background.systemalarm.b f8795f;

    /* renamed from: g, reason: collision with root package name */
    final List f8796g;

    /* renamed from: h, reason: collision with root package name */
    Intent f8797h;

    /* renamed from: i, reason: collision with root package name */
    private c f8798i;

    /* renamed from: j, reason: collision with root package name */
    private A f8799j;

    /* renamed from: k, reason: collision with root package name */
    private final M f8800k;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (e.this.f8796g) {
                e eVar = e.this;
                eVar.f8797h = (Intent) eVar.f8796g.get(0);
            }
            Intent intent = e.this.f8797h;
            if (intent != null) {
                String action = intent.getAction();
                int intExtra = e.this.f8797h.getIntExtra("KEY_START_ID", 0);
                AbstractC0299u e5 = AbstractC0299u.e();
                String str = e.f8789l;
                e5.a(str, "Processing command " + e.this.f8797h + ", " + intExtra);
                PowerManager.WakeLock b5 = E.b(e.this.f8790a, action + " (" + intExtra + ")");
                try {
                    AbstractC0299u.e().a(str, "Acquiring operation wake lock (" + action + ") " + b5);
                    b5.acquire();
                    e eVar2 = e.this;
                    eVar2.f8795f.q(eVar2.f8797h, intExtra, eVar2);
                    AbstractC0299u.e().a(str, "Releasing operation wake lock (" + action + ") " + b5);
                    b5.release();
                    e.this.f8791b.b().execute(new d(e.this));
                } catch (Throwable th) {
                    try {
                        AbstractC0299u e6 = AbstractC0299u.e();
                        String str2 = e.f8789l;
                        e6.d(str2, "Unexpected error in onHandleIntent", th);
                        AbstractC0299u.e().a(str2, "Releasing operation wake lock (" + action + ") " + b5);
                        b5.release();
                        e.this.f8791b.b().execute(new d(e.this));
                    } catch (Throwable th2) {
                        AbstractC0299u.e().a(e.f8789l, "Releasing operation wake lock (" + action + ") " + b5);
                        b5.release();
                        e.this.f8791b.b().execute(new d(e.this));
                        throw th2;
                    }
                }
            }
        }
    }

    static class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final e f8802a;

        /* renamed from: b, reason: collision with root package name */
        private final Intent f8803b;

        /* renamed from: c, reason: collision with root package name */
        private final int f8804c;

        b(e eVar, Intent intent, int i5) {
            this.f8802a = eVar;
            this.f8803b = intent;
            this.f8804c = i5;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f8802a.b(this.f8803b, this.f8804c);
        }
    }

    interface c {
        void a();
    }

    static class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final e f8805a;

        d(e eVar) {
            this.f8805a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f8805a.d();
        }
    }

    e(Context context) {
        this(context, null, null, null);
    }

    private void c() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    private boolean j(String str) {
        c();
        synchronized (this.f8796g) {
            try {
                Iterator it = this.f8796g.iterator();
                while (it.hasNext()) {
                    if (str.equals(((Intent) it.next()).getAction())) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void l() {
        c();
        PowerManager.WakeLock b5 = E.b(this.f8790a, "ProcessCommand");
        try {
            b5.acquire();
            this.f8794e.r().d(new a());
        } finally {
            b5.release();
        }
    }

    @Override // Q0.InterfaceC0306f
    public void a(n nVar, boolean z5) {
        this.f8791b.b().execute(new b(this, androidx.work.impl.background.systemalarm.b.d(this.f8790a, nVar, z5), 0));
    }

    public boolean b(Intent intent, int i5) {
        AbstractC0299u e5 = AbstractC0299u.e();
        String str = f8789l;
        e5.a(str, "Adding command " + intent + " (" + i5 + ")");
        c();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            AbstractC0299u.e().k(str, "Unknown command. Ignoring");
            return false;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action) && j("ACTION_CONSTRAINTS_CHANGED")) {
            return false;
        }
        intent.putExtra("KEY_START_ID", i5);
        synchronized (this.f8796g) {
            try {
                boolean isEmpty = this.f8796g.isEmpty();
                this.f8796g.add(intent);
                if (isEmpty) {
                    l();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    void d() {
        AbstractC0299u e5 = AbstractC0299u.e();
        String str = f8789l;
        e5.a(str, "Checking if commands are complete.");
        c();
        synchronized (this.f8796g) {
            try {
                if (this.f8797h != null) {
                    AbstractC0299u.e().a(str, "Removing command " + this.f8797h);
                    if (!((Intent) this.f8796g.remove(0)).equals(this.f8797h)) {
                        throw new IllegalStateException("Dequeue-d command is not the first.");
                    }
                    this.f8797h = null;
                }
                InterfaceExecutorC0433a c5 = this.f8791b.c();
                if (!this.f8795f.p() && this.f8796g.isEmpty() && !c5.l()) {
                    AbstractC0299u.e().a(str, "No more commands & intents.");
                    c cVar = this.f8798i;
                    if (cVar != null) {
                        cVar.a();
                    }
                } else if (!this.f8796g.isEmpty()) {
                    l();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    C0319t e() {
        return this.f8793d;
    }

    a1.c f() {
        return this.f8791b;
    }

    S g() {
        return this.f8794e;
    }

    K h() {
        return this.f8792c;
    }

    M i() {
        return this.f8800k;
    }

    void k() {
        AbstractC0299u.e().a(f8789l, "Destroying SystemAlarmDispatcher");
        this.f8793d.m(this);
        this.f8798i = null;
    }

    void m(c cVar) {
        if (this.f8798i != null) {
            AbstractC0299u.e().c(f8789l, "A completion listener for SystemAlarmDispatcher already exists.");
        } else {
            this.f8798i = cVar;
        }
    }

    e(Context context, C0319t c0319t, S s5, M m5) {
        Context applicationContext = context.getApplicationContext();
        this.f8790a = applicationContext;
        this.f8799j = AbstractC0325z.b();
        s5 = s5 == null ? S.l(context) : s5;
        this.f8794e = s5;
        this.f8795f = new androidx.work.impl.background.systemalarm.b(applicationContext, s5.j().a(), this.f8799j);
        this.f8792c = new K(s5.j().k());
        c0319t = c0319t == null ? s5.n() : c0319t;
        this.f8793d = c0319t;
        a1.c r5 = s5.r();
        this.f8791b = r5;
        this.f8800k = m5 == null ? new O(c0319t, r5) : m5;
        c0319t.e(this);
        this.f8796g = new ArrayList();
        this.f8797h = null;
    }
}
