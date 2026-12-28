package k;

import android.content.Context;
import android.os.RemoteException;
import androidx.concurrent.futures.c;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import l.C1974a;
import m.InterfaceC2164a;

/* renamed from: k.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC1674a {

    /* renamed from: a, reason: collision with root package name */
    static final ExecutorService f19552a = Executors.newCachedThreadPool();

    /* renamed from: b, reason: collision with root package name */
    static final ScheduledExecutorService f19553b = Executors.newSingleThreadScheduledExecutor();

    /* renamed from: c, reason: collision with root package name */
    private static final Object f19554c = new Object();

    /* renamed from: d, reason: collision with root package name */
    static final AtomicReference f19555d = new AtomicReference(null);

    /* renamed from: k.a$a, reason: collision with other inner class name */
    class C0228a implements c.InterfaceC0089c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f19556a;

        C0228a(Context context) {
            this.f19556a = context;
        }

        @Override // androidx.concurrent.futures.c.InterfaceC0089c
        public Object a(c.a aVar) {
            AbstractC1674a.g(this.f19556a, aVar);
            return "getAdvertisingIdInfo";
        }
    }

    /* renamed from: k.a$b */
    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f19557a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ c.a f19558b;

        b(Context context, c.a aVar) {
            this.f19557a = context;
            this.f19558b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                e b5 = AbstractC1674a.b(this.f19557a);
                AbstractC1674a.e(b5);
                this.f19558b.c(AbstractC1674a.c(b5.a()));
            } catch (IOException | InterruptedException | TimeoutException | k.d e5) {
                this.f19558b.f(e5);
            }
        }
    }

    /* renamed from: k.a$c */
    class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Future f19559a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ c.a f19560b;

        c(Future future, c.a aVar) {
            this.f19559a = future;
            this.f19560b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f19559a.isDone()) {
                return;
            }
            this.f19560b.f(new TimeoutException());
            this.f19559a.cancel(true);
        }
    }

    /* renamed from: k.a$d */
    class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f19561a;

        d(e eVar) {
            this.f19561a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            C1974a a5 = this.f19561a.a();
            if (a5.i(this.f19561a.b())) {
                k.b.a(AbstractC1674a.f19555d, a5, null);
            }
        }
    }

    /* renamed from: k.a$e */
    static abstract class e {
        e() {
        }

        static e c(C1974a c1974a, long j5) {
            return new f(c1974a, j5);
        }

        abstract C1974a a();

        abstract long b();
    }

    public static Y4.d a(Context context) {
        return androidx.concurrent.futures.c.a(new C0228a(context.getApplicationContext()));
    }

    static e b(Context context) {
        e h5;
        e h6 = h();
        if (h6 != null) {
            return h6;
        }
        synchronized (f19554c) {
            try {
                h5 = h();
                if (h5 == null) {
                    C1974a c1974a = new C1974a(context);
                    f19555d.set(c1974a);
                    h5 = e.c(c1974a, 0L);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return h5;
    }

    static k.c c(C1974a c1974a) {
        InterfaceC2164a c5 = c1974a.c();
        try {
            String id = c5.getId();
            if (id == null || id.trim().isEmpty()) {
                throw new k.d("Advertising ID Provider does not returns an Advertising ID.");
            }
            return k.c.a().b(id).d(c1974a.e()).c(c5.d0()).a();
        } catch (RemoteException e5) {
            throw new IOException("Remote exception", e5);
        } catch (RuntimeException e6) {
            throw new k.d("Advertising ID Provider throws a exception.", e6);
        }
    }

    public static boolean d(Context context) {
        return !k.e.a(context.getPackageManager()).isEmpty();
    }

    static void e(e eVar) {
        f19553b.schedule(new d(eVar), 30L, TimeUnit.SECONDS);
    }

    private static void f(Future future, c.a aVar) {
        f19553b.schedule(new c(future, aVar), 20L, TimeUnit.SECONDS);
    }

    static void g(Context context, c.a aVar) {
        f(f19552a.submit(new b(context, aVar)), aVar);
    }

    private static e h() {
        C1974a c1974a = (C1974a) f19555d.get();
        if (c1974a == null) {
            return null;
        }
        long a5 = c1974a.a();
        if (a5 >= 0) {
            return e.c(c1974a, a5);
        }
        return null;
    }
}
