package Q0;

import P0.AbstractC0299u;
import P0.EnumC0288i;
import Z0.AbstractC0421d;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Build;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.ForceStopRunnable;
import java.util.List;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class S extends P0.M {

    /* renamed from: m, reason: collision with root package name */
    private static final String f1989m = AbstractC0299u.i("WorkManagerImpl");

    /* renamed from: n, reason: collision with root package name */
    private static S f1990n = null;

    /* renamed from: o, reason: collision with root package name */
    private static S f1991o = null;

    /* renamed from: p, reason: collision with root package name */
    private static final Object f1992p = new Object();

    /* renamed from: b, reason: collision with root package name */
    private Context f1993b;

    /* renamed from: c, reason: collision with root package name */
    private androidx.work.a f1994c;

    /* renamed from: d, reason: collision with root package name */
    private WorkDatabase f1995d;

    /* renamed from: e, reason: collision with root package name */
    private a1.c f1996e;

    /* renamed from: f, reason: collision with root package name */
    private List f1997f;

    /* renamed from: g, reason: collision with root package name */
    private C0319t f1998g;

    /* renamed from: h, reason: collision with root package name */
    private Z0.A f1999h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f2000i = false;

    /* renamed from: j, reason: collision with root package name */
    private BroadcastReceiver.PendingResult f2001j;

    /* renamed from: k, reason: collision with root package name */
    private final W0.o f2002k;

    /* renamed from: l, reason: collision with root package name */
    private final O7.H f2003l;

    static class a {
        static boolean a(Context context) {
            boolean isDeviceProtectedStorage;
            isDeviceProtectedStorage = context.isDeviceProtectedStorage();
            return isDeviceProtectedStorage;
        }
    }

    public S(Context context, androidx.work.a aVar, a1.c cVar, WorkDatabase workDatabase, List list, C0319t c0319t, W0.o oVar) {
        Context applicationContext = context.getApplicationContext();
        if (Build.VERSION.SDK_INT >= 24 && a.a(applicationContext)) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        AbstractC0299u.h(new AbstractC0299u.a(aVar.j()));
        this.f1993b = applicationContext;
        this.f1996e = cVar;
        this.f1995d = workDatabase;
        this.f1998g = c0319t;
        this.f2002k = oVar;
        this.f1994c = aVar;
        this.f1997f = list;
        O7.H f5 = androidx.work.impl.j.f(cVar);
        this.f2003l = f5;
        this.f1999h = new Z0.A(this.f1995d);
        androidx.work.impl.a.e(list, this.f1998g, cVar.c(), this.f1995d, aVar);
        this.f1996e.d(new ForceStopRunnable(applicationContext, this));
        E.c(f5, this.f1993b, aVar, workDatabase);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0018, code lost:
    
        r3 = r3.getApplicationContext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x001e, code lost:
    
        if (Q0.S.f1991o != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0020, code lost:
    
        Q0.S.f1991o = androidx.work.impl.j.c(r3, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0026, code lost:
    
        Q0.S.f1990n = Q0.S.f1991o;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void f(android.content.Context r3, androidx.work.a r4) {
        /*
            java.lang.Object r0 = Q0.S.f1992p
            monitor-enter(r0)
            Q0.S r1 = Q0.S.f1990n     // Catch: java.lang.Throwable -> L14
            if (r1 == 0) goto L16
            Q0.S r2 = Q0.S.f1991o     // Catch: java.lang.Throwable -> L14
            if (r2 != 0) goto Lc
            goto L16
        Lc:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L14
            java.lang.String r4 = "WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information."
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L14
            throw r3     // Catch: java.lang.Throwable -> L14
        L14:
            r3 = move-exception
            goto L2c
        L16:
            if (r1 != 0) goto L2a
            android.content.Context r3 = r3.getApplicationContext()     // Catch: java.lang.Throwable -> L14
            Q0.S r1 = Q0.S.f1991o     // Catch: java.lang.Throwable -> L14
            if (r1 != 0) goto L26
            Q0.S r3 = androidx.work.impl.j.c(r3, r4)     // Catch: java.lang.Throwable -> L14
            Q0.S.f1991o = r3     // Catch: java.lang.Throwable -> L14
        L26:
            Q0.S r3 = Q0.S.f1991o     // Catch: java.lang.Throwable -> L14
            Q0.S.f1990n = r3     // Catch: java.lang.Throwable -> L14
        L2a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            return
        L2c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Q0.S.f(android.content.Context, androidx.work.a):void");
    }

    public static /* synthetic */ Unit g(S s5) {
        if (Build.VERSION.SDK_INT >= 23) {
            T0.s.a(s5.i());
        }
        s5.q().K().z();
        androidx.work.impl.a.f(s5.j(), s5.q(), s5.o());
        return Unit.a;
    }

    public static S k() {
        synchronized (f1992p) {
            try {
                S s5 = f1990n;
                if (s5 != null) {
                    return s5;
                }
                return f1991o;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static S l(Context context) {
        S k5;
        synchronized (f1992p) {
            try {
                k5 = k();
                if (k5 == null) {
                    context.getApplicationContext();
                    throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return k5;
    }

    @Override // P0.M
    public P0.y b(List list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        return new G(this, list).b();
    }

    @Override // P0.M
    public P0.y d(String str, EnumC0288i enumC0288i, List list) {
        return new G(this, str, enumC0288i, list).b();
    }

    public P0.y h(UUID uuid) {
        return AbstractC0421d.e(uuid, this);
    }

    public Context i() {
        return this.f1993b;
    }

    public androidx.work.a j() {
        return this.f1994c;
    }

    public Z0.A m() {
        return this.f1999h;
    }

    public C0319t n() {
        return this.f1998g;
    }

    public List o() {
        return this.f1997f;
    }

    public W0.o p() {
        return this.f2002k;
    }

    public WorkDatabase q() {
        return this.f1995d;
    }

    public a1.c r() {
        return this.f1996e;
    }

    public void s() {
        synchronized (f1992p) {
            try {
                this.f2000i = true;
                BroadcastReceiver.PendingResult pendingResult = this.f2001j;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f2001j = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void t() {
        P0.J.a(j().n(), "ReschedulingWork", new Function0() { // from class: Q0.P
            public final Object invoke() {
                return S.g(S.this);
            }
        });
    }

    public void u(BroadcastReceiver.PendingResult pendingResult) {
        synchronized (f1992p) {
            try {
                BroadcastReceiver.PendingResult pendingResult2 = this.f2001j;
                if (pendingResult2 != null) {
                    pendingResult2.finish();
                }
                this.f2001j = pendingResult;
                if (this.f2000i) {
                    pendingResult.finish();
                    this.f2001j = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void v(Y0.n nVar, int i5) {
        this.f1996e.d(new Z0.D(this.f1998g, new C0324y(nVar), true, i5));
    }
}
