package V4;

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

/* renamed from: V4.f, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0350f {

    /* renamed from: o, reason: collision with root package name */
    private static final Map f3003o = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    private final Context f3004a;

    /* renamed from: b, reason: collision with root package name */
    private final z f3005b;

    /* renamed from: c, reason: collision with root package name */
    private final String f3006c;

    /* renamed from: g, reason: collision with root package name */
    private boolean f3010g;

    /* renamed from: h, reason: collision with root package name */
    private final Intent f3011h;

    /* renamed from: i, reason: collision with root package name */
    private final G f3012i;

    /* renamed from: m, reason: collision with root package name */
    private ServiceConnection f3016m;

    /* renamed from: n, reason: collision with root package name */
    private IInterface f3017n;

    /* renamed from: d, reason: collision with root package name */
    private final List f3007d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    private final Set f3008e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    private final Object f3009f = new Object();

    /* renamed from: k, reason: collision with root package name */
    private final IBinder.DeathRecipient f3014k = new IBinder.DeathRecipient() { // from class: V4.B
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            C0350f.k(C0350f.this);
        }
    };

    /* renamed from: l, reason: collision with root package name */
    private final AtomicInteger f3015l = new AtomicInteger(0);

    /* renamed from: j, reason: collision with root package name */
    private final WeakReference f3013j = new WeakReference(null);

    public C0350f(Context context, z zVar, String str, Intent intent, G g5, F f5) {
        this.f3004a = context;
        this.f3005b = zVar;
        this.f3006c = str;
        this.f3011h = intent;
        this.f3012i = g5;
    }

    public static /* synthetic */ void k(C0350f c0350f) {
        c0350f.f3005b.c("reportBinderDeath", new Object[0]);
        android.support.v4.media.session.b.a(c0350f.f3013j.get());
        c0350f.f3005b.c("%s : Binder has died.", c0350f.f3006c);
        Iterator it = c0350f.f3007d.iterator();
        while (it.hasNext()) {
            ((A) it.next()).a(c0350f.w());
        }
        c0350f.f3007d.clear();
        synchronized (c0350f.f3009f) {
            c0350f.x();
        }
    }

    static /* bridge */ /* synthetic */ void o(final C0350f c0350f, final TaskCompletionSource taskCompletionSource) {
        c0350f.f3008e.add(taskCompletionSource);
        taskCompletionSource.a().addOnCompleteListener(new OnCompleteListener() { // from class: V4.C
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                C0350f.this.u(taskCompletionSource, task);
            }
        });
    }

    static /* bridge */ /* synthetic */ void q(C0350f c0350f, A a5) {
        if (c0350f.f3017n != null || c0350f.f3010g) {
            if (!c0350f.f3010g) {
                a5.run();
                return;
            } else {
                c0350f.f3005b.c("Waiting to bind to the service.", new Object[0]);
                c0350f.f3007d.add(a5);
                return;
            }
        }
        c0350f.f3005b.c("Initiate binding to the service.", new Object[0]);
        c0350f.f3007d.add(a5);
        ServiceConnectionC0349e serviceConnectionC0349e = new ServiceConnectionC0349e(c0350f, null);
        c0350f.f3016m = serviceConnectionC0349e;
        c0350f.f3010g = true;
        if (c0350f.f3004a.bindService(c0350f.f3011h, serviceConnectionC0349e, 1)) {
            return;
        }
        c0350f.f3005b.c("Failed to bind to the service.", new Object[0]);
        c0350f.f3010g = false;
        Iterator it = c0350f.f3007d.iterator();
        while (it.hasNext()) {
            ((A) it.next()).a(new C0351g());
        }
        c0350f.f3007d.clear();
    }

    static /* bridge */ /* synthetic */ void r(C0350f c0350f) {
        c0350f.f3005b.c("linkToDeath", new Object[0]);
        try {
            c0350f.f3017n.asBinder().linkToDeath(c0350f.f3014k, 0);
        } catch (RemoteException e5) {
            c0350f.f3005b.b(e5, "linkToDeath failed", new Object[0]);
        }
    }

    static /* bridge */ /* synthetic */ void s(C0350f c0350f) {
        c0350f.f3005b.c("unlinkToDeath", new Object[0]);
        c0350f.f3017n.asBinder().unlinkToDeath(c0350f.f3014k, 0);
    }

    private final RemoteException w() {
        return new RemoteException(String.valueOf(this.f3006c).concat(" : Binder has died."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x() {
        Iterator it = this.f3008e.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).d(w());
        }
        this.f3008e.clear();
    }

    public final Handler c() {
        Handler handler;
        Map map = f3003o;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f3006c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f3006c, 10);
                    handlerThread.start();
                    map.put(this.f3006c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f3006c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final IInterface e() {
        return this.f3017n;
    }

    public final void t(A a5, TaskCompletionSource taskCompletionSource) {
        c().post(new D(this, a5.c(), taskCompletionSource, a5));
    }

    final /* synthetic */ void u(TaskCompletionSource taskCompletionSource, Task task) {
        synchronized (this.f3009f) {
            this.f3008e.remove(taskCompletionSource);
        }
    }

    public final void v(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f3009f) {
            this.f3008e.remove(taskCompletionSource);
        }
        c().post(new E(this));
    }
}
