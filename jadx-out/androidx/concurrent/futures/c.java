package androidx.concurrent.futures;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class c {

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        java.lang.Object f8407a;

        /* renamed from: b, reason: collision with root package name */
        androidx.concurrent.futures.c.d f8408b;

        /* renamed from: c, reason: collision with root package name */
        private androidx.concurrent.futures.f f8409c = androidx.concurrent.futures.f.x();

        /* renamed from: d, reason: collision with root package name */
        private boolean f8410d;

        a() {
        }

        private void e() {
            this.f8407a = null;
            this.f8408b = null;
            this.f8409c = null;
        }

        public void a(java.lang.Runnable runnable, java.util.concurrent.Executor executor) {
            androidx.concurrent.futures.f fVar = this.f8409c;
            if (fVar != null) {
                fVar.a(runnable, executor);
            }
        }

        void b() {
            this.f8407a = null;
            this.f8408b = null;
            this.f8409c.t(null);
        }

        public boolean c(java.lang.Object obj) {
            this.f8410d = true;
            androidx.concurrent.futures.c.d dVar = this.f8408b;
            boolean z9 = dVar != null && dVar.d(obj);
            if (z9) {
                e();
            }
            return z9;
        }

        public boolean d() {
            this.f8410d = true;
            androidx.concurrent.futures.c.d dVar = this.f8408b;
            boolean z9 = dVar != null && dVar.c(true);
            if (z9) {
                e();
            }
            return z9;
        }

        public boolean f(java.lang.Throwable th) {
            this.f8410d = true;
            androidx.concurrent.futures.c.d dVar = this.f8408b;
            boolean z9 = dVar != null && dVar.e(th);
            if (z9) {
                e();
            }
            return z9;
        }

        protected void finalize() {
            androidx.concurrent.futures.f fVar;
            androidx.concurrent.futures.c.d dVar = this.f8408b;
            if (dVar != null && !dVar.isDone()) {
                dVar.e(new androidx.concurrent.futures.c.b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f8407a));
            }
            if (this.f8410d || (fVar = this.f8409c) == null) {
                return;
            }
            fVar.t(null);
        }
    }

    static final class b extends java.lang.Throwable {
        b(java.lang.String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public synchronized java.lang.Throwable fillInStackTrace() {
            return this;
        }
    }

    /* renamed from: androidx.concurrent.futures.c$c, reason: collision with other inner class name */
    public interface InterfaceC0153c {
        java.lang.Object a(androidx.concurrent.futures.c.a aVar);
    }

    private static final class d implements Y4.d {

        /* renamed from: a, reason: collision with root package name */
        final java.lang.ref.WeakReference f8411a;

        /* renamed from: b, reason: collision with root package name */
        private final androidx.concurrent.futures.a f8412b = new androidx.concurrent.futures.c.d.a();

        class a extends androidx.concurrent.futures.a {
            a() {
            }

            @Override // androidx.concurrent.futures.a
            protected java.lang.String q() {
                androidx.concurrent.futures.c.a aVar = (androidx.concurrent.futures.c.a) androidx.concurrent.futures.c.d.this.f8411a.get();
                if (aVar == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + aVar.f8407a + "]";
            }
        }

        d(androidx.concurrent.futures.c.a aVar) {
            this.f8411a = new java.lang.ref.WeakReference(aVar);
        }

        @Override // Y4.d
        public void a(java.lang.Runnable runnable, java.util.concurrent.Executor executor) {
            this.f8412b.a(runnable, executor);
        }

        boolean c(boolean z9) {
            return this.f8412b.cancel(z9);
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z9) {
            androidx.concurrent.futures.c.a aVar = (androidx.concurrent.futures.c.a) this.f8411a.get();
            boolean cancel = this.f8412b.cancel(z9);
            if (cancel && aVar != null) {
                aVar.b();
            }
            return cancel;
        }

        boolean d(java.lang.Object obj) {
            return this.f8412b.t(obj);
        }

        boolean e(java.lang.Throwable th) {
            return this.f8412b.u(th);
        }

        @Override // java.util.concurrent.Future
        public java.lang.Object get() {
            return this.f8412b.get();
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f8412b.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f8412b.isDone();
        }

        public java.lang.String toString() {
            return this.f8412b.toString();
        }

        @Override // java.util.concurrent.Future
        public java.lang.Object get(long j9, java.util.concurrent.TimeUnit timeUnit) {
            return this.f8412b.get(j9, timeUnit);
        }
    }

    public static Y4.d a(androidx.concurrent.futures.c.InterfaceC0153c interfaceC0153c) {
        androidx.concurrent.futures.c.a aVar = new androidx.concurrent.futures.c.a();
        androidx.concurrent.futures.c.d dVar = new androidx.concurrent.futures.c.d(aVar);
        aVar.f8408b = dVar;
        aVar.f8407a = interfaceC0153c.getClass();
        try {
            java.lang.Object a9 = interfaceC0153c.a(aVar);
            if (a9 != null) {
                aVar.f8407a = a9;
                return dVar;
            }
        } catch (java.lang.Exception e9) {
            dVar.e(e9);
        }
        return dVar;
    }
}
