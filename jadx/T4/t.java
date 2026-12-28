package T4;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class t {

    /* renamed from: o, reason: collision with root package name */
    private static final Map f2602o = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    private final Context f2603a;

    /* renamed from: b, reason: collision with root package name */
    private final i f2604b;

    /* renamed from: g, reason: collision with root package name */
    private boolean f2609g;

    /* renamed from: h, reason: collision with root package name */
    private final Intent f2610h;

    /* renamed from: l, reason: collision with root package name */
    private ServiceConnection f2614l;

    /* renamed from: m, reason: collision with root package name */
    private IInterface f2615m;

    /* renamed from: n, reason: collision with root package name */
    private final com.google.android.play.core.review.f f2616n;

    /* renamed from: d, reason: collision with root package name */
    private final List f2606d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    private final Set f2607e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    private final Object f2608f = new Object();

    /* renamed from: j, reason: collision with root package name */
    private final IBinder.DeathRecipient f2612j = new IBinder.DeathRecipient() { // from class: T4.l
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            t.h(t.this);
        }
    };

    /* renamed from: k, reason: collision with root package name */
    private final AtomicInteger f2613k = new AtomicInteger(0);

    /* renamed from: c, reason: collision with root package name */
    private final String f2605c = "com.google.android.finsky.inappreviewservice.InAppReviewService";

    /* renamed from: i, reason: collision with root package name */
    private final WeakReference f2611i = new WeakReference(null);

    public t(Context context, i iVar, String str, Intent intent, com.google.android.play.core.review.f fVar, o oVar, byte[] bArr) {
        this.f2603a = context;
        this.f2604b = iVar;
        this.f2610h = intent;
        this.f2616n = fVar;
    }

    public static /* synthetic */ void h(t tVar) {
        tVar.f2604b.d("reportBinderDeath", new Object[0]);
        android.support.v4.media.session.b.a(tVar.f2611i.get());
        tVar.f2604b.d("%s : Binder has died.", tVar.f2605c);
        Iterator it = tVar.f2606d.iterator();
        while (it.hasNext()) {
            ((j) it.next()).c(tVar.s());
        }
        tVar.f2606d.clear();
        tVar.t();
    }

    static /* bridge */ /* synthetic */ void m(t tVar, j jVar) {
        if (tVar.f2615m != null || tVar.f2609g) {
            if (!tVar.f2609g) {
                jVar.run();
                return;
            } else {
                tVar.f2604b.d("Waiting to bind to the service.", new Object[0]);
                tVar.f2606d.add(jVar);
                return;
            }
        }
        tVar.f2604b.d("Initiate binding to the service.", new Object[0]);
        tVar.f2606d.add(jVar);
        s sVar = new s(tVar, null);
        tVar.f2614l = sVar;
        tVar.f2609g = true;
        if (tVar.f2603a.bindService(tVar.f2610h, sVar, 1)) {
            return;
        }
        tVar.f2604b.d("Failed to bind to the service.", new Object[0]);
        tVar.f2609g = false;
        Iterator it = tVar.f2606d.iterator();
        while (it.hasNext()) {
            ((j) it.next()).c(new u());
        }
        tVar.f2606d.clear();
    }

    static /* bridge */ /* synthetic */ void n(t tVar) {
        tVar.f2604b.d("linkToDeath", new Object[0]);
        try {
            tVar.f2615m.asBinder().linkToDeath(tVar.f2612j, 0);
        } catch (RemoteException e5) {
            tVar.f2604b.c(e5, "linkToDeath failed", new Object[0]);
        }
    }

    static /* bridge */ /* synthetic */ void o(t tVar) {
        tVar.f2604b.d("unlinkToDeath", new Object[0]);
        tVar.f2615m.asBinder().unlinkToDeath(tVar.f2612j, 0);
    }

    private final RemoteException s() {
        return new RemoteException(String.valueOf(this.f2605c).concat(" : Binder has died."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t() {
        synchronized (this.f2608f) {
            try {
                Iterator it = this.f2607e.iterator();
                while (it.hasNext()) {
                    ((TaskCompletionSource) it.next()).d(s());
                }
                this.f2607e.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Handler c() {
        Handler handler;
        Map map = f2602o;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f2605c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f2605c, 10);
                    handlerThread.start();
                    map.put(this.f2605c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f2605c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final IInterface e() {
        return this.f2615m;
    }

    public final void p(j jVar, final TaskCompletionSource taskCompletionSource) {
        synchronized (this.f2608f) {
            this.f2607e.add(taskCompletionSource);
            taskCompletionSource.a().addOnCompleteListener(new OnCompleteListener() { // from class: T4.k
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    t.this.q(taskCompletionSource, task);
                }
            });
        }
        synchronized (this.f2608f) {
            try {
                if (this.f2613k.getAndIncrement() > 0) {
                    this.f2604b.a("Already connected to the service.", new Object[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        c().post(new m(this, jVar.b(), jVar));
    }

    final /* synthetic */ void q(TaskCompletionSource taskCompletionSource, Task task) {
        synchronized (this.f2608f) {
            this.f2607e.remove(taskCompletionSource);
        }
    }

    public final void r(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f2608f) {
            this.f2607e.remove(taskCompletionSource);
        }
        synchronized (this.f2608f) {
            try {
                if (this.f2613k.get() > 0 && this.f2613k.decrementAndGet() > 0) {
                    this.f2604b.d("Leaving the connection open for other ongoing calls.", new Object[0]);
                } else {
                    c().post(new n(this));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
