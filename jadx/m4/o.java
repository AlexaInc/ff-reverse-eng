package m4;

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
public final class o {

    /* renamed from: n, reason: collision with root package name */
    private static final Map f21891n = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    private final Context f21892a;

    /* renamed from: b, reason: collision with root package name */
    private final C2175d f21893b;

    /* renamed from: g, reason: collision with root package name */
    private boolean f21898g;

    /* renamed from: h, reason: collision with root package name */
    private final Intent f21899h;

    /* renamed from: l, reason: collision with root package name */
    private ServiceConnection f21903l;

    /* renamed from: m, reason: collision with root package name */
    private IInterface f21904m;

    /* renamed from: d, reason: collision with root package name */
    private final List f21895d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    private final Set f21896e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    private final Object f21897f = new Object();

    /* renamed from: j, reason: collision with root package name */
    private final IBinder.DeathRecipient f21901j = new IBinder.DeathRecipient() { // from class: m4.f
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            o.j(o.this);
        }
    };

    /* renamed from: k, reason: collision with root package name */
    private final AtomicInteger f21902k = new AtomicInteger(0);

    /* renamed from: c, reason: collision with root package name */
    private final String f21894c = "AgeSignalsService";

    /* renamed from: i, reason: collision with root package name */
    private final WeakReference f21900i = new WeakReference(null);

    public o(Context context, C2175d c2175d, String str, Intent intent, com.google.android.play.agesignals.k kVar, InterfaceC2181j interfaceC2181j) {
        this.f21892a = context;
        this.f21893b = c2175d;
        this.f21899h = intent;
    }

    public static /* synthetic */ void j(o oVar) {
        C2175d c2175d = oVar.f21893b;
        c2175d.c("reportBinderDeath", new Object[0]);
        android.support.v4.media.session.b.a(oVar.f21900i.get());
        c2175d.c("%s : Binder has died.", oVar.f21894c);
        List list = oVar.f21895d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((AbstractRunnableC2176e) it.next()).a(oVar.v());
        }
        list.clear();
        synchronized (oVar.f21897f) {
            oVar.w();
        }
    }

    public static /* synthetic */ void k(o oVar, TaskCompletionSource taskCompletionSource, Task task) {
        synchronized (oVar.f21897f) {
            oVar.f21896e.remove(taskCompletionSource);
        }
    }

    static /* bridge */ /* synthetic */ void o(final o oVar, final TaskCompletionSource taskCompletionSource) {
        oVar.f21896e.add(taskCompletionSource);
        taskCompletionSource.a().addOnCompleteListener(new OnCompleteListener() { // from class: m4.g
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                o.k(o.this, taskCompletionSource, task);
            }
        });
    }

    static /* bridge */ /* synthetic */ void q(o oVar, AbstractRunnableC2176e abstractRunnableC2176e) {
        if (oVar.f21904m != null || oVar.f21898g) {
            if (!oVar.f21898g) {
                abstractRunnableC2176e.run();
                return;
            } else {
                oVar.f21893b.c("Waiting to bind to the service.", new Object[0]);
                oVar.f21895d.add(abstractRunnableC2176e);
                return;
            }
        }
        C2175d c2175d = oVar.f21893b;
        c2175d.c("Initiate binding to the service.", new Object[0]);
        List list = oVar.f21895d;
        list.add(abstractRunnableC2176e);
        ServiceConnectionC2184m serviceConnectionC2184m = new ServiceConnectionC2184m(oVar, null);
        oVar.f21903l = serviceConnectionC2184m;
        oVar.f21898g = true;
        if (oVar.f21892a.bindService(oVar.f21899h, serviceConnectionC2184m, 1)) {
            return;
        }
        c2175d.c("Failed to bind to the service.", new Object[0]);
        oVar.f21898g = false;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((AbstractRunnableC2176e) it.next()).a(new p());
        }
        list.clear();
    }

    static /* bridge */ /* synthetic */ void r(o oVar) {
        oVar.f21893b.c("linkToDeath", new Object[0]);
        try {
            oVar.f21904m.asBinder().linkToDeath(oVar.f21901j, 0);
        } catch (RemoteException e5) {
            oVar.f21893b.b(e5, "linkToDeath failed", new Object[0]);
        }
    }

    static /* bridge */ /* synthetic */ void s(o oVar) {
        oVar.f21893b.c("unlinkToDeath", new Object[0]);
        oVar.f21904m.asBinder().unlinkToDeath(oVar.f21901j, 0);
    }

    private final RemoteException v() {
        return new RemoteException(String.valueOf(this.f21894c).concat(" : Binder has died."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w() {
        Set set = this.f21896e;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).d(v());
        }
        set.clear();
    }

    public final Handler c() {
        Handler handler;
        Map map = f21891n;
        synchronized (map) {
            try {
                String str = this.f21894c;
                if (!map.containsKey(str)) {
                    HandlerThread handlerThread = new HandlerThread(str, 10);
                    handlerThread.start();
                    map.put(str, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final IInterface e() {
        return this.f21904m;
    }

    public final void t(AbstractRunnableC2176e abstractRunnableC2176e, TaskCompletionSource taskCompletionSource) {
        c().post(new C2179h(this, abstractRunnableC2176e.c(), taskCompletionSource, abstractRunnableC2176e));
    }

    public final void u(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f21897f) {
            this.f21896e.remove(taskCompletionSource);
        }
        c().post(new C2180i(this));
    }
}
