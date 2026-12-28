package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import d4.g;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import w3.AbstractC2442e;
import w3.i;
import z3.AbstractC2546k;

@KeepName
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class BasePendingResult<R extends i> extends AbstractC2442e {

    /* renamed from: m, reason: collision with root package name */
    static final ThreadLocal f12738m = new b();

    /* renamed from: b, reason: collision with root package name */
    protected final a f12740b;

    /* renamed from: c, reason: collision with root package name */
    protected final WeakReference f12741c;

    /* renamed from: g, reason: collision with root package name */
    private i f12745g;

    /* renamed from: h, reason: collision with root package name */
    private Status f12746h;

    /* renamed from: i, reason: collision with root package name */
    private volatile boolean f12747i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f12748j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f12749k;

    @KeepName
    private c resultGuardian;

    /* renamed from: a, reason: collision with root package name */
    private final Object f12739a = new Object();

    /* renamed from: d, reason: collision with root package name */
    private final CountDownLatch f12742d = new CountDownLatch(1);

    /* renamed from: e, reason: collision with root package name */
    private final ArrayList f12743e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    private final AtomicReference f12744f = new AtomicReference();

    /* renamed from: l, reason: collision with root package name */
    private boolean f12750l = false;

    public static class a extends g {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i5 = message.what;
            if (i5 == 1) {
                Pair pair = (Pair) message.obj;
                android.support.v4.media.session.b.a(pair.first);
                i iVar = (i) pair.second;
                try {
                    throw null;
                } catch (RuntimeException e5) {
                    BasePendingResult.m(iVar);
                    throw e5;
                }
            }
            if (i5 == 2) {
                ((BasePendingResult) message.obj).f(Status.f12722i);
                return;
            }
            Log.wtf("BasePendingResult", "Don't know how to handle message: " + i5, new Exception());
        }
    }

    protected BasePendingResult(com.google.android.gms.common.api.c cVar) {
        this.f12740b = new a(cVar != null ? cVar.d() : Looper.getMainLooper());
        this.f12741c = new WeakReference(cVar);
    }

    private final i i() {
        i iVar;
        synchronized (this.f12739a) {
            AbstractC2546k.q(!this.f12747i, "Result has already been consumed.");
            AbstractC2546k.q(g(), "Result is not ready.");
            iVar = this.f12745g;
            this.f12745g = null;
            this.f12747i = true;
        }
        android.support.v4.media.session.b.a(this.f12744f.getAndSet(null));
        return (i) AbstractC2546k.l(iVar);
    }

    private final void j(i iVar) {
        this.f12745g = iVar;
        this.f12746h = iVar.getStatus();
        this.f12742d.countDown();
        if (!this.f12748j && (this.f12745g instanceof w3.g)) {
            this.resultGuardian = new c(this, null);
        }
        ArrayList arrayList = this.f12743e;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((AbstractC2442e.a) arrayList.get(i5)).a(this.f12746h);
        }
        this.f12743e.clear();
    }

    public static void m(i iVar) {
        if (iVar instanceof w3.g) {
            try {
                ((w3.g) iVar).release();
            } catch (RuntimeException e5) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(iVar)), e5);
            }
        }
    }

    @Override // w3.AbstractC2442e
    public final void c(AbstractC2442e.a aVar) {
        AbstractC2546k.b(aVar != null, "Callback cannot be null.");
        synchronized (this.f12739a) {
            try {
                if (g()) {
                    aVar.a(this.f12746h);
                } else {
                    this.f12743e.add(aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // w3.AbstractC2442e
    public final i d(long j5, TimeUnit timeUnit) {
        if (j5 > 0) {
            AbstractC2546k.k("await must not be called on the UI thread when time is greater than zero.");
        }
        AbstractC2546k.q(!this.f12747i, "Result has already been consumed.");
        AbstractC2546k.q(true, "Cannot await if then() has been called.");
        try {
            if (!this.f12742d.await(j5, timeUnit)) {
                f(Status.f12722i);
            }
        } catch (InterruptedException unused) {
            f(Status.f12720g);
        }
        AbstractC2546k.q(g(), "Result is not ready.");
        return i();
    }

    protected abstract i e(Status status);

    public final void f(Status status) {
        synchronized (this.f12739a) {
            try {
                if (!g()) {
                    h(e(status));
                    this.f12749k = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean g() {
        return this.f12742d.getCount() == 0;
    }

    public final void h(i iVar) {
        synchronized (this.f12739a) {
            try {
                if (this.f12749k || this.f12748j) {
                    m(iVar);
                    return;
                }
                g();
                AbstractC2546k.q(!g(), "Results have already been set");
                AbstractC2546k.q(!this.f12747i, "Result has already been consumed");
                j(iVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l() {
        boolean z5 = true;
        if (!this.f12750l && !((Boolean) f12738m.get()).booleanValue()) {
            z5 = false;
        }
        this.f12750l = z5;
    }
}
