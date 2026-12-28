package androidx.lifecycle;

import androidx.lifecycle.AbstractC0515k;
import java.util.Map;
import u.C2403b;

/* renamed from: androidx.lifecycle.x, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0527x {

    /* renamed from: k, reason: collision with root package name */
    static final Object f7366k = new Object();

    /* renamed from: a, reason: collision with root package name */
    final Object f7367a;

    /* renamed from: b, reason: collision with root package name */
    private C2403b f7368b;

    /* renamed from: c, reason: collision with root package name */
    int f7369c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f7370d;

    /* renamed from: e, reason: collision with root package name */
    private volatile Object f7371e;

    /* renamed from: f, reason: collision with root package name */
    volatile Object f7372f;

    /* renamed from: g, reason: collision with root package name */
    private int f7373g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f7374h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f7375i;

    /* renamed from: j, reason: collision with root package name */
    private final Runnable f7376j;

    /* renamed from: androidx.lifecycle.x$a */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (AbstractC0527x.this.f7367a) {
                obj = AbstractC0527x.this.f7372f;
                AbstractC0527x.this.f7372f = AbstractC0527x.f7366k;
            }
            AbstractC0527x.this.o(obj);
        }
    }

    /* renamed from: androidx.lifecycle.x$b */
    private class b extends d {
        b(B b5) {
            super(b5);
        }

        @Override // androidx.lifecycle.AbstractC0527x.d
        boolean k() {
            return true;
        }
    }

    /* renamed from: androidx.lifecycle.x$c */
    class c extends d implements InterfaceC0519o {

        /* renamed from: e, reason: collision with root package name */
        final r f7379e;

        c(r rVar, B b5) {
            super(b5);
            this.f7379e = rVar;
        }

        @Override // androidx.lifecycle.InterfaceC0519o
        public void d(r rVar, AbstractC0515k.a aVar) {
            AbstractC0515k.b b5 = this.f7379e.getLifecycle().b();
            if (b5 == AbstractC0515k.b.DESTROYED) {
                AbstractC0527x.this.n(this.f7381a);
                return;
            }
            AbstractC0515k.b bVar = null;
            while (bVar != b5) {
                c(k());
                bVar = b5;
                b5 = this.f7379e.getLifecycle().b();
            }
        }

        @Override // androidx.lifecycle.AbstractC0527x.d
        void i() {
            this.f7379e.getLifecycle().d(this);
        }

        @Override // androidx.lifecycle.AbstractC0527x.d
        boolean j(r rVar) {
            return this.f7379e == rVar;
        }

        @Override // androidx.lifecycle.AbstractC0527x.d
        boolean k() {
            return this.f7379e.getLifecycle().b().b(AbstractC0515k.b.STARTED);
        }
    }

    /* renamed from: androidx.lifecycle.x$d */
    private abstract class d {

        /* renamed from: a, reason: collision with root package name */
        final B f7381a;

        /* renamed from: b, reason: collision with root package name */
        boolean f7382b;

        /* renamed from: c, reason: collision with root package name */
        int f7383c = -1;

        d(B b5) {
            this.f7381a = b5;
        }

        void c(boolean z5) {
            if (z5 == this.f7382b) {
                return;
            }
            this.f7382b = z5;
            AbstractC0527x.this.c(z5 ? 1 : -1);
            if (this.f7382b) {
                AbstractC0527x.this.e(this);
            }
        }

        void i() {
        }

        boolean j(r rVar) {
            return false;
        }

        abstract boolean k();
    }

    public AbstractC0527x(Object obj) {
        this.f7367a = new Object();
        this.f7368b = new C2403b();
        this.f7369c = 0;
        this.f7372f = f7366k;
        this.f7376j = new a();
        this.f7371e = obj;
        this.f7373g = 0;
    }

    static void b(String str) {
        if (t.c.g().b()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    private void d(d dVar) {
        if (dVar.f7382b) {
            if (!dVar.k()) {
                dVar.c(false);
                return;
            }
            int i5 = dVar.f7383c;
            int i6 = this.f7373g;
            if (i5 >= i6) {
                return;
            }
            dVar.f7383c = i6;
            dVar.f7381a.d(this.f7371e);
        }
    }

    void c(int i5) {
        int i6 = this.f7369c;
        this.f7369c = i5 + i6;
        if (this.f7370d) {
            return;
        }
        this.f7370d = true;
        while (true) {
            try {
                int i7 = this.f7369c;
                if (i6 == i7) {
                    this.f7370d = false;
                    return;
                }
                boolean z5 = i6 == 0 && i7 > 0;
                boolean z6 = i6 > 0 && i7 == 0;
                if (z5) {
                    k();
                } else if (z6) {
                    l();
                }
                i6 = i7;
            } catch (Throwable th) {
                this.f7370d = false;
                throw th;
            }
        }
    }

    void e(d dVar) {
        if (this.f7374h) {
            this.f7375i = true;
            return;
        }
        this.f7374h = true;
        do {
            this.f7375i = false;
            if (dVar != null) {
                d(dVar);
                dVar = null;
            } else {
                C2403b.d e5 = this.f7368b.e();
                while (e5.hasNext()) {
                    d((d) ((Map.Entry) e5.next()).getValue());
                    if (this.f7375i) {
                        break;
                    }
                }
            }
        } while (this.f7375i);
        this.f7374h = false;
    }

    public Object f() {
        Object obj = this.f7371e;
        if (obj != f7366k) {
            return obj;
        }
        return null;
    }

    int g() {
        return this.f7373g;
    }

    public boolean h() {
        return this.f7369c > 0;
    }

    public void i(r rVar, B b5) {
        b("observe");
        if (rVar.getLifecycle().b() == AbstractC0515k.b.DESTROYED) {
            return;
        }
        c cVar = new c(rVar, b5);
        d dVar = (d) this.f7368b.h(b5, cVar);
        if (dVar != null && !dVar.j(rVar)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVar != null) {
            return;
        }
        rVar.getLifecycle().a(cVar);
    }

    public void j(B b5) {
        b("observeForever");
        b bVar = new b(b5);
        d dVar = (d) this.f7368b.h(b5, bVar);
        if (dVar instanceof c) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVar != null) {
            return;
        }
        bVar.c(true);
    }

    protected void k() {
    }

    protected void l() {
    }

    protected void m(Object obj) {
        boolean z5;
        synchronized (this.f7367a) {
            z5 = this.f7372f == f7366k;
            this.f7372f = obj;
        }
        if (z5) {
            t.c.g().c(this.f7376j);
        }
    }

    public void n(B b5) {
        b("removeObserver");
        d dVar = (d) this.f7368b.j(b5);
        if (dVar == null) {
            return;
        }
        dVar.i();
        dVar.c(false);
    }

    protected void o(Object obj) {
        b("setValue");
        this.f7373g++;
        this.f7371e = obj;
        e(null);
    }

    public AbstractC0527x() {
        this.f7367a = new Object();
        this.f7368b = new C2403b();
        this.f7369c = 0;
        Object obj = f7366k;
        this.f7372f = obj;
        this.f7376j = new a();
        this.f7371e = obj;
        this.f7373g = -1;
    }
}
