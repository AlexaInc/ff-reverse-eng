package w5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    private final w5.C3375g f31947a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers f31948b;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.String f31949c;

    /* renamed from: d, reason: collision with root package name */
    private final w5.o.a f31950d = new w5.o.a(false);

    /* renamed from: e, reason: collision with root package name */
    private final w5.o.a f31951e = new w5.o.a(true);

    /* renamed from: f, reason: collision with root package name */
    private final w5.k f31952f = new w5.k(128);

    /* renamed from: g, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicMarkableReference f31953g = new java.util.concurrent.atomic.AtomicMarkableReference(null, false);

    /* JADX INFO: Access modifiers changed from: private */
    class a {

        /* renamed from: a, reason: collision with root package name */
        final java.util.concurrent.atomic.AtomicMarkableReference f31954a;

        /* renamed from: b, reason: collision with root package name */
        private final java.util.concurrent.atomic.AtomicReference f31955b = new java.util.concurrent.atomic.AtomicReference(null);

        /* renamed from: c, reason: collision with root package name */
        private final boolean f31956c;

        public a(boolean z9) {
            this.f31956c = z9;
            this.f31954a = new java.util.concurrent.atomic.AtomicMarkableReference(new w5.C3373e(64, z9 ? 8192 : 1024), false);
        }

        public static /* synthetic */ void a(w5.o.a aVar) {
            aVar.f31955b.set(null);
            aVar.d();
        }

        private void c() {
            java.lang.Runnable runnable = new java.lang.Runnable() { // from class: w5.n
                @Override // java.lang.Runnable
                public final void run() {
                    w5.o.a.a(w5.o.a.this);
                }
            };
            if (k.b.a(this.f31955b, null, runnable)) {
                w5.o.this.f31948b.f22126b.e(runnable);
            }
        }

        private void d() {
            java.util.Map map;
            synchronized (this) {
                try {
                    if (this.f31954a.isMarked()) {
                        map = ((w5.C3373e) this.f31954a.getReference()).a();
                        java.util.concurrent.atomic.AtomicMarkableReference atomicMarkableReference = this.f31954a;
                        atomicMarkableReference.set((w5.C3373e) atomicMarkableReference.getReference(), false);
                    } else {
                        map = null;
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
            if (map != null) {
                w5.o.this.f31947a.r(w5.o.this.f31949c, map, this.f31956c);
            }
        }

        public java.util.Map b() {
            return ((w5.C3373e) this.f31954a.getReference()).a();
        }

        public boolean e(java.lang.String str, java.lang.String str2) {
            synchronized (this) {
                try {
                    if (!((w5.C3373e) this.f31954a.getReference()).d(str, str2)) {
                        return false;
                    }
                    java.util.concurrent.atomic.AtomicMarkableReference atomicMarkableReference = this.f31954a;
                    atomicMarkableReference.set((w5.C3373e) atomicMarkableReference.getReference(), true);
                    c();
                    return true;
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }

        public void f(java.util.Map map) {
            synchronized (this) {
                ((w5.C3373e) this.f31954a.getReference()).e(map);
                java.util.concurrent.atomic.AtomicMarkableReference atomicMarkableReference = this.f31954a;
                atomicMarkableReference.set((w5.C3373e) atomicMarkableReference.getReference(), true);
            }
            c();
        }
    }

    public o(java.lang.String str, com.google.firebase.crashlytics.internal.persistence.FileStore fileStore, com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers crashlyticsWorkers) {
        this.f31949c = str;
        this.f31947a = new w5.C3375g(fileStore);
        this.f31948b = crashlyticsWorkers;
    }

    public static /* synthetic */ void b(w5.o oVar, java.lang.String str, java.util.Map map, java.util.List list) {
        if (oVar.i() != null) {
            oVar.f31947a.t(str, oVar.i());
        }
        if (!map.isEmpty()) {
            oVar.f31947a.q(str, map);
        }
        if (list.isEmpty()) {
            return;
        }
        oVar.f31947a.s(str, list);
    }

    public static w5.o j(java.lang.String str, com.google.firebase.crashlytics.internal.persistence.FileStore fileStore, com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers crashlyticsWorkers) {
        w5.C3375g c3375g = new w5.C3375g(fileStore);
        w5.o oVar = new w5.o(str, fileStore, crashlyticsWorkers);
        ((w5.C3373e) oVar.f31950d.f31954a.getReference()).e(c3375g.i(str, false));
        ((w5.C3373e) oVar.f31951e.f31954a.getReference()).e(c3375g.i(str, true));
        oVar.f31953g.set(c3375g.k(str), false);
        oVar.f31952f.c(c3375g.j(str));
        return oVar;
    }

    public static java.lang.String k(java.lang.String str, com.google.firebase.crashlytics.internal.persistence.FileStore fileStore) {
        return new w5.C3375g(fileStore).k(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        boolean z9;
        java.lang.String str;
        synchronized (this.f31953g) {
            try {
                z9 = false;
                if (this.f31953g.isMarked()) {
                    str = i();
                    this.f31953g.set(str, false);
                    z9 = true;
                } else {
                    str = null;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        if (z9) {
            this.f31947a.t(this.f31949c, str);
        }
    }

    public java.util.Map f(java.util.Map map) {
        if (map.isEmpty()) {
            return this.f31950d.b();
        }
        java.util.HashMap hashMap = new java.util.HashMap(this.f31950d.b());
        int i9 = 0;
        for (java.util.Map.Entry entry : map.entrySet()) {
            java.lang.String c9 = w5.C3373e.c((java.lang.String) entry.getKey(), 1024);
            if (hashMap.size() < 64 || hashMap.containsKey(c9)) {
                hashMap.put(c9, w5.C3373e.c((java.lang.String) entry.getValue(), 1024));
            } else {
                i9++;
            }
        }
        if (i9 > 0) {
            s5.f.f().k("Ignored " + i9 + " keys when adding event specific keys. Maximum allowable: 1024");
        }
        return j$.util.DesugarCollections.unmodifiableMap(hashMap);
    }

    public java.util.Map g() {
        return this.f31951e.b();
    }

    public java.util.List h() {
        return this.f31952f.a();
    }

    public java.lang.String i() {
        return (java.lang.String) this.f31953g.getReference();
    }

    public boolean m(java.lang.String str, java.lang.String str2) {
        return this.f31950d.e(str, str2);
    }

    public void n(java.util.Map map) {
        this.f31950d.f(map);
    }

    public boolean o(java.lang.String str, java.lang.String str2) {
        return this.f31951e.e(str, str2);
    }

    public void p(final java.lang.String str) {
        synchronized (this.f31949c) {
            this.f31949c = str;
            final java.util.Map b9 = this.f31950d.b();
            final java.util.List b10 = this.f31952f.b();
            this.f31948b.f22126b.e(new java.lang.Runnable() { // from class: w5.l
                @Override // java.lang.Runnable
                public final void run() {
                    w5.o.b(w5.o.this, str, b9, b10);
                }
            });
        }
    }

    public void q(java.lang.String str) {
        java.lang.String c9 = w5.C3373e.c(str, 1024);
        synchronized (this.f31953g) {
            try {
                if (com.google.firebase.crashlytics.internal.common.AbstractC1843h.z(c9, (java.lang.String) this.f31953g.getReference())) {
                    return;
                }
                this.f31953g.set(c9, true);
                this.f31948b.f22126b.e(new java.lang.Runnable() { // from class: w5.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        w5.o.this.l();
                    }
                });
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
