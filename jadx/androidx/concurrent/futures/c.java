package androidx.concurrent.futures;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class c {

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        Object f5464a;

        /* renamed from: b, reason: collision with root package name */
        d f5465b;

        /* renamed from: c, reason: collision with root package name */
        private f f5466c = f.x();

        /* renamed from: d, reason: collision with root package name */
        private boolean f5467d;

        a() {
        }

        private void e() {
            this.f5464a = null;
            this.f5465b = null;
            this.f5466c = null;
        }

        public void a(Runnable runnable, Executor executor) {
            f fVar = this.f5466c;
            if (fVar != null) {
                fVar.a(runnable, executor);
            }
        }

        void b() {
            this.f5464a = null;
            this.f5465b = null;
            this.f5466c.t(null);
        }

        public boolean c(Object obj) {
            this.f5467d = true;
            d dVar = this.f5465b;
            boolean z5 = dVar != null && dVar.d(obj);
            if (z5) {
                e();
            }
            return z5;
        }

        public boolean d() {
            this.f5467d = true;
            d dVar = this.f5465b;
            boolean z5 = dVar != null && dVar.c(true);
            if (z5) {
                e();
            }
            return z5;
        }

        public boolean f(Throwable th) {
            this.f5467d = true;
            d dVar = this.f5465b;
            boolean z5 = dVar != null && dVar.e(th);
            if (z5) {
                e();
            }
            return z5;
        }

        protected void finalize() {
            f fVar;
            d dVar = this.f5465b;
            if (dVar != null && !dVar.isDone()) {
                dVar.e(new b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f5464a));
            }
            if (this.f5467d || (fVar = this.f5466c) == null) {
                return;
            }
            fVar.t(null);
        }
    }

    static final class b extends Throwable {
        b(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* renamed from: androidx.concurrent.futures.c$c, reason: collision with other inner class name */
    public interface InterfaceC0089c {
        Object a(a aVar);
    }

    private static final class d implements Y4.d {

        /* renamed from: a, reason: collision with root package name */
        final WeakReference f5468a;

        /* renamed from: b, reason: collision with root package name */
        private final androidx.concurrent.futures.a f5469b = new a();

        class a extends androidx.concurrent.futures.a {
            a() {
            }

            @Override // androidx.concurrent.futures.a
            protected String q() {
                a aVar = (a) d.this.f5468a.get();
                if (aVar == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + aVar.f5464a + "]";
            }
        }

        d(a aVar) {
            this.f5468a = new WeakReference(aVar);
        }

        @Override // Y4.d
        public void a(Runnable runnable, Executor executor) {
            this.f5469b.a(runnable, executor);
        }

        boolean c(boolean z5) {
            return this.f5469b.cancel(z5);
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z5) {
            a aVar = (a) this.f5468a.get();
            boolean cancel = this.f5469b.cancel(z5);
            if (cancel && aVar != null) {
                aVar.b();
            }
            return cancel;
        }

        boolean d(Object obj) {
            return this.f5469b.t(obj);
        }

        boolean e(Throwable th) {
            return this.f5469b.u(th);
        }

        @Override // java.util.concurrent.Future
        public Object get() {
            return this.f5469b.get();
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f5469b.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f5469b.isDone();
        }

        public String toString() {
            return this.f5469b.toString();
        }

        @Override // java.util.concurrent.Future
        public Object get(long j5, TimeUnit timeUnit) {
            return this.f5469b.get(j5, timeUnit);
        }
    }

    public static Y4.d a(InterfaceC0089c interfaceC0089c) {
        a aVar = new a();
        d dVar = new d(aVar);
        aVar.f5465b = dVar;
        aVar.f5464a = interfaceC0089c.getClass();
        try {
            Object a5 = interfaceC0089c.a(aVar);
            if (a5 != null) {
                aVar.f5464a = a5;
                return dVar;
            }
        } catch (Exception e5) {
            dVar.e(e5);
        }
        return dVar;
    }
}
