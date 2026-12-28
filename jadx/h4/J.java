package h4;

import android.app.Activity;
import android.app.Application;
import android.app.PendingIntent;
import android.content.pm.PackageInfo;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.games_v2.zzaf;
import com.google.android.gms.internal.games_v2.zzy;
import com.google.android.gms.tasks.AbstractC1428b;
import com.google.android.gms.tasks.AbstractC1429c;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Locale;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;
import w3.C2438a;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class J implements InterfaceC1574t {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicReference f19118a = new AtomicReference(G.UNINITIALIZED);

    /* renamed from: b, reason: collision with root package name */
    private final AtomicReference f19119b = new AtomicReference(F.AUTOMATIC);

    /* renamed from: c, reason: collision with root package name */
    private final Queue f19120c = new ArrayDeque();

    /* renamed from: d, reason: collision with root package name */
    private final AtomicReference f19121d = new AtomicReference();

    /* renamed from: e, reason: collision with root package name */
    private final AtomicReference f19122e = new AtomicReference();

    /* renamed from: f, reason: collision with root package name */
    private final Application f19123f;

    /* renamed from: g, reason: collision with root package name */
    private final U3.p f19124g;

    /* renamed from: h, reason: collision with root package name */
    private final K f19125h;

    /* renamed from: i, reason: collision with root package name */
    private final com.google.android.gms.games.internal.v2.resolution.a f19126i;

    J(Application application, U3.p pVar, com.google.android.gms.games.internal.v2.resolution.a aVar, K k5) {
        this.f19123f = application;
        this.f19124g = pVar;
        this.f19126i = aVar;
        this.f19125h = k5;
    }

    private static C2438a h() {
        return new C2438a(new Status(4));
    }

    private static Task i(AtomicReference atomicReference, TaskCompletionSource taskCompletionSource) {
        int ordinal = ((G) atomicReference.get()).ordinal();
        if (ordinal == 0) {
            return AbstractC1429c.e(new C2438a(new Status(10)));
        }
        if (ordinal == 2) {
            return AbstractC1429c.f(T3.c.f2536b);
        }
        if (ordinal == 3) {
            return AbstractC1429c.f(T3.c.f2537c);
        }
        if (taskCompletionSource == null) {
            return AbstractC1429c.f(T3.c.f2537c);
        }
        Task a5 = taskCompletionSource.a();
        if (a5.isSuccessful()) {
            return ((Boolean) a5.getResult()).booleanValue() ? AbstractC1429c.f(T3.c.f2536b) : AbstractC1429c.f(T3.c.f2537c);
        }
        final TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
        a5.addOnCompleteListener(U0.a(), new OnCompleteListener() { // from class: h4.D
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                TaskCompletionSource taskCompletionSource3 = TaskCompletionSource.this;
                if (task.isSuccessful() && ((Boolean) task.getResult()).booleanValue()) {
                    taskCompletionSource3.e(T3.c.f2536b);
                } else {
                    taskCompletionSource3.e(T3.c.f2537c);
                }
            }
        });
        return taskCompletionSource2.a();
    }

    private static Task j(final V0 v02) {
        if (n()) {
            return (Task) v02.zza();
        }
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        AbstractC1428b.f16802a.execute(new Runnable() { // from class: h4.B
            @Override // java.lang.Runnable
            public final void run() {
                Object zza = V0.this.zza();
                final TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                ((Task) zza).addOnCompleteListener(new OnCompleteListener() { // from class: h4.z
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public final void onComplete(Task task) {
                        TaskCompletionSource taskCompletionSource3 = TaskCompletionSource.this;
                        if (task.isSuccessful()) {
                            taskCompletionSource3.e(task.getResult());
                            return;
                        }
                        Exception exception = task.getException();
                        F0.a(exception);
                        taskCompletionSource3.d(exception);
                    }
                });
            }
        });
        return taskCompletionSource.a();
    }

    private final void k(final TaskCompletionSource taskCompletionSource, final zzy zzyVar) {
        AbstractC1579v0.a("GamesApiManager", "Attempting authentication: ".concat(zzyVar.toString()));
        this.f19125h.a(zzyVar).addOnCompleteListener(AbstractC1428b.f16802a, new OnCompleteListener() { // from class: h4.C
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                J.this.e(taskCompletionSource, zzyVar, task);
            }
        });
    }

    private final void l(final TaskCompletionSource taskCompletionSource, final int i5, PendingIntent pendingIntent, boolean z5, boolean z6) {
        Activity a5;
        AbstractC2546k.e("Must be called on the main thread.");
        int a6 = com.google.android.gms.common.util.d.a(this.f19123f, "com.google.android.gms");
        Locale locale = Locale.US;
        AbstractC1579v0.a("GamesApiManager", String.format(locale, "GmsCore version is %d", Integer.valueOf(a6)));
        if (a6 < 220812000) {
            PackageInfo b5 = com.google.android.gms.common.util.d.b(this.f19123f, GoogleApiAvailabilityLight.GOOGLE_PLAY_STORE_PACKAGE);
            if (b5 == null) {
                AbstractC1579v0.a("GamesApiManager", "PlayStore is not installed");
            } else {
                int i6 = b5.versionCode;
                if (i6 < 82470600) {
                    AbstractC1579v0.a("GamesApiManager", String.format(locale, "PlayStore version is below resolution threshold: %s", Integer.valueOf(i6)));
                } else {
                    AbstractC1579v0.a("GamesApiManager", "Installed PlayStore version can be used for resolution.");
                }
            }
            AbstractC1579v0.f("GamesApiManager", "PlayStore is too old or not available and the version of GmsCore would attempt PGA installation on automatic sign-in. Skipping it.");
            taskCompletionSource.e(Boolean.FALSE);
            this.f19118a.set(G.AUTHENTICATION_FAILED);
            return;
        }
        if (z5 && pendingIntent != null && (a5 = this.f19124g.a()) != null) {
            com.google.android.gms.games.internal.v2.resolution.a.b(a5, pendingIntent).addOnCompleteListener(AbstractC1428b.f16802a, new OnCompleteListener() { // from class: h4.x
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    J.this.f(taskCompletionSource, i5, task);
                }
            });
            AbstractC1579v0.a("GamesApiManager", "Resolution triggered");
            return;
        }
        boolean a7 = AbstractC1580w.a(this.f19119b, F.AUTOMATIC_PENDING_EXPLICIT, F.EXPLICIT);
        if (!z6 && a7) {
            AbstractC1579v0.a("GamesApiManager", "Consumed pending explicit sign-in. Attempting explicit sign-in");
            k(taskCompletionSource, zzy.I2(0));
            return;
        }
        taskCompletionSource.e(Boolean.FALSE);
        this.f19118a.set(G.AUTHENTICATION_FAILED);
        Iterator it = this.f19120c.iterator();
        while (it.hasNext()) {
            ((I) it.next()).c(h());
            it.remove();
        }
    }

    private final void m(int i5) {
        F f5;
        AbstractC1579v0.a("GamesApiManager", "startAuthenticationIfNecessary() signInType: " + i5);
        AbstractC2546k.e("Must be called on the main thread.");
        AtomicReference atomicReference = this.f19118a;
        G g5 = G.UNINITIALIZED;
        G g6 = G.AUTHENTICATING;
        boolean a5 = AbstractC1580w.a(atomicReference, g5, g6);
        int i6 = 0;
        if (!a5) {
            if (i5 != 1) {
                if (AbstractC1580w.a(this.f19118a, G.AUTHENTICATION_FAILED, g6)) {
                    i5 = 0;
                } else {
                    AbstractC1579v0.a("GamesApiManager", "Explicit sign-in during existing authentication. Marking pending explicit sign-in: " + AbstractC1580w.a(this.f19119b, F.AUTOMATIC, F.AUTOMATIC_PENDING_EXPLICIT));
                }
            }
            AbstractC1579v0.a("GamesApiManager", "Authentication attempt skipped. Already authenticated or authenticating. State: ".concat(String.valueOf(this.f19118a.get())));
            return;
        }
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f19121d.get();
        if (taskCompletionSource != null) {
            taskCompletionSource.d(new IllegalStateException("New authentication attempt in progress"));
        }
        TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
        this.f19121d.set(taskCompletionSource2);
        AtomicReference atomicReference2 = this.f19119b;
        if (i5 == 0) {
            f5 = F.EXPLICIT;
        } else {
            f5 = F.AUTOMATIC;
            i6 = 1;
        }
        atomicReference2.set(f5);
        k(taskCompletionSource2, zzy.I2(i6));
    }

    private static boolean n() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    @Override // h4.InterfaceC1574t
    public final Task a() {
        return i(this.f19118a, (TaskCompletionSource) this.f19121d.get());
    }

    @Override // h4.InterfaceC1574t
    public final Task b(C1561m c1561m) {
        G g5 = (G) this.f19118a.get();
        AbstractC1579v0.e("GamesApiManager", "Executing API call with authentication state: ".concat(String.valueOf(g5)));
        if (g5 == G.AUTHENTICATED) {
            return c1561m.a((GoogleApi) this.f19122e.get());
        }
        if (g5 == G.AUTHENTICATION_FAILED) {
            return AbstractC1429c.e(h());
        }
        if (g5 == G.UNINITIALIZED) {
            return AbstractC1429c.e(new C2438a(new Status(10)));
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        final I i5 = new I(c1561m, taskCompletionSource);
        Runnable runnable = new Runnable() { // from class: h4.y
            @Override // java.lang.Runnable
            public final void run() {
                J.this.g(i5);
            }
        };
        if (n()) {
            runnable.run();
        } else {
            AbstractC1428b.f16802a.execute(runnable);
        }
        return taskCompletionSource.a();
    }

    final /* synthetic */ Task c() {
        m(1);
        return i(this.f19118a, (TaskCompletionSource) this.f19121d.get());
    }

    final /* synthetic */ Task d() {
        m(0);
        return i(this.f19118a, (TaskCompletionSource) this.f19121d.get());
    }

    final /* synthetic */ void e(TaskCompletionSource taskCompletionSource, zzy zzyVar, Task task) {
        if (!task.isSuccessful()) {
            Exception exception = task.getException();
            F0.a(exception);
            AbstractC1579v0.b("GamesApiManager", "Authentication task failed", exception);
            l(taskCompletionSource, zzyVar.zza(), null, false, !zzyVar.c());
            return;
        }
        O o5 = (O) task.getResult();
        if (!o5.e()) {
            AbstractC1579v0.a("GamesApiManager", "Failed to authenticate: ".concat(String.valueOf(o5)));
            l(taskCompletionSource, zzyVar.zza(), o5.a(), true, !zzyVar.c());
            return;
        }
        String d5 = o5.d();
        if (d5 == null) {
            AbstractC1579v0.f("GamesApiManager", "Unexpected state: game run token absent");
            l(taskCompletionSource, zzyVar.zza(), null, false, !zzyVar.c());
            return;
        }
        AbstractC1579v0.a("GamesApiManager", "Successfully authenticated");
        AbstractC2546k.e("Must be called on the main thread.");
        T3.s b5 = T3.u.b();
        b5.d(2101523);
        b5.c(GoogleSignInAccount.I2());
        b5.a(d5);
        U3.r a5 = U3.t.a();
        a5.b(true);
        a5.c(true);
        a5.a(true);
        b5.b(a5.d());
        C1556j0 c1556j0 = new C1556j0(this.f19123f, b5.e());
        this.f19122e.set(c1556j0);
        this.f19118a.set(G.AUTHENTICATED);
        taskCompletionSource.e(Boolean.TRUE);
        Iterator it = this.f19120c.iterator();
        while (it.hasNext()) {
            ((I) it.next()).a(c1556j0);
            it.remove();
        }
    }

    final /* synthetic */ void f(TaskCompletionSource taskCompletionSource, int i5, Task task) {
        if (!task.isSuccessful()) {
            Exception exception = task.getException();
            F0.a(exception);
            AbstractC1579v0.g("GamesApiManager", "Resolution failed", exception);
            l(taskCompletionSource, i5, null, false, true);
            return;
        }
        com.google.android.gms.games.internal.v2.resolution.b bVar = (com.google.android.gms.games.internal.v2.resolution.b) task.getResult();
        if (bVar.d()) {
            AbstractC1579v0.a("GamesApiManager", "Resolution successful");
            k(taskCompletionSource, zzy.J2(i5, zzaf.I2(bVar.a())));
        } else {
            AbstractC1579v0.a("GamesApiManager", "Resolution attempt was canceled");
            l(taskCompletionSource, i5, null, false, true);
        }
    }

    final /* synthetic */ void g(I i5) {
        AbstractC2546k.e("Must be called on the main thread.");
        G g5 = (G) this.f19118a.get();
        if (g5 == G.AUTHENTICATED) {
            i5.a((GoogleApi) this.f19122e.get());
        } else if (g5 == G.AUTHENTICATION_FAILED) {
            i5.c(h());
        } else {
            this.f19120c.add(i5);
        }
    }

    @Override // h4.InterfaceC1574t
    public final Task zza() {
        return j(new V0() { // from class: h4.A
            @Override // h4.V0
            public final Object zza() {
                return J.this.c();
            }
        });
    }

    @Override // h4.InterfaceC1574t
    public final Task zzb() {
        return j(new V0() { // from class: h4.E
            @Override // h4.V0
            public final Object zza() {
                return J.this.d();
            }
        });
    }
}
