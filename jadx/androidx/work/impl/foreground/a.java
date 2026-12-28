package androidx.work.impl.foreground;

import O7.r0;
import P0.AbstractC0299u;
import P0.C0289j;
import Q0.InterfaceC0306f;
import Q0.S;
import U0.b;
import U0.f;
import U0.k;
import U0.l;
import Y0.n;
import Y0.w;
import Y0.z;
import a1.c;
import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class a implements InterfaceC0306f, f {

    /* renamed from: k, reason: collision with root package name */
    static final String f8820k = AbstractC0299u.i("SystemFgDispatcher");

    /* renamed from: a, reason: collision with root package name */
    private Context f8821a;

    /* renamed from: b, reason: collision with root package name */
    private S f8822b;

    /* renamed from: c, reason: collision with root package name */
    private final c f8823c;

    /* renamed from: d, reason: collision with root package name */
    final Object f8824d = new Object();

    /* renamed from: e, reason: collision with root package name */
    n f8825e;

    /* renamed from: f, reason: collision with root package name */
    final Map f8826f;

    /* renamed from: g, reason: collision with root package name */
    final Map f8827g;

    /* renamed from: h, reason: collision with root package name */
    final Map f8828h;

    /* renamed from: i, reason: collision with root package name */
    final k f8829i;

    /* renamed from: j, reason: collision with root package name */
    private b f8830j;

    /* renamed from: androidx.work.impl.foreground.a$a, reason: collision with other inner class name */
    class RunnableC0136a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f8831a;

        RunnableC0136a(String str) {
            this.f8831a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            w g5 = a.this.f8822b.n().g(this.f8831a);
            if (g5 == null || !g5.l()) {
                return;
            }
            synchronized (a.this.f8824d) {
                a.this.f8827g.put(z.a(g5), g5);
                a aVar = a.this;
                a.this.f8828h.put(z.a(g5), l.c(aVar.f8829i, g5, aVar.f8823c.a(), a.this));
            }
        }
    }

    interface b {
        void c(int i5, int i6, Notification notification);

        void d(int i5, Notification notification);

        void e(int i5);

        void stop();
    }

    a(Context context) {
        this.f8821a = context;
        S l5 = S.l(context);
        this.f8822b = l5;
        this.f8823c = l5.r();
        this.f8825e = null;
        this.f8826f = new LinkedHashMap();
        this.f8828h = new HashMap();
        this.f8827g = new HashMap();
        this.f8829i = new k(this.f8822b.p());
        this.f8822b.n().e(this);
    }

    public static Intent d(Context context, n nVar, C0289j c0289j) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", c0289j.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", c0289j.a());
        intent.putExtra("KEY_NOTIFICATION", c0289j.b());
        intent.putExtra("KEY_WORKSPEC_ID", nVar.b());
        intent.putExtra("KEY_GENERATION", nVar.a());
        return intent;
    }

    public static Intent f(Context context, n nVar, C0289j c0289j) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", nVar.b());
        intent.putExtra("KEY_GENERATION", nVar.a());
        intent.putExtra("KEY_NOTIFICATION_ID", c0289j.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", c0289j.a());
        intent.putExtra("KEY_NOTIFICATION", c0289j.b());
        return intent;
    }

    public static Intent g(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    private void h(Intent intent) {
        AbstractC0299u.e().f(f8820k, "Stopping foreground work for " + intent);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.f8822b.h(UUID.fromString(stringExtra));
    }

    private void i(Intent intent) {
        if (this.f8830j == null) {
            throw new IllegalStateException("handleNotify was called on the destroyed dispatcher");
        }
        int i5 = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        n nVar = new n(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        AbstractC0299u.e().a(f8820k, "Notifying with (id:" + intExtra + ", workSpecId: " + stringExtra + ", notificationType :" + intExtra2 + ")");
        if (notification == null) {
            throw new IllegalArgumentException("Notification passed in the intent was null.");
        }
        C0289j c0289j = new C0289j(intExtra, notification, intExtra2);
        this.f8826f.put(nVar, c0289j);
        C0289j c0289j2 = (C0289j) this.f8826f.get(this.f8825e);
        if (c0289j2 == null) {
            this.f8825e = nVar;
        } else {
            this.f8830j.d(intExtra, notification);
            if (Build.VERSION.SDK_INT >= 29) {
                Iterator it = this.f8826f.entrySet().iterator();
                while (it.hasNext()) {
                    i5 |= ((C0289j) ((Map.Entry) it.next()).getValue()).a();
                }
                c0289j = new C0289j(c0289j2.c(), c0289j2.b(), i5);
            } else {
                c0289j = c0289j2;
            }
        }
        this.f8830j.c(c0289j.c(), c0289j.a(), c0289j.b());
    }

    private void j(Intent intent) {
        AbstractC0299u.e().f(f8820k, "Started foreground service " + intent);
        this.f8823c.d(new RunnableC0136a(intent.getStringExtra("KEY_WORKSPEC_ID")));
    }

    @Override // Q0.InterfaceC0306f
    public void a(n nVar, boolean z5) {
        Map.Entry entry;
        synchronized (this.f8824d) {
            try {
                r0 r0Var = ((w) this.f8827g.remove(nVar)) != null ? (r0) this.f8828h.remove(nVar) : null;
                if (r0Var != null) {
                    r0Var.c((CancellationException) null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C0289j c0289j = (C0289j) this.f8826f.remove(nVar);
        if (nVar.equals(this.f8825e)) {
            if (this.f8826f.size() > 0) {
                Iterator it = this.f8826f.entrySet().iterator();
                Object next = it.next();
                while (true) {
                    entry = (Map.Entry) next;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                }
                this.f8825e = (n) entry.getKey();
                if (this.f8830j != null) {
                    C0289j c0289j2 = (C0289j) entry.getValue();
                    this.f8830j.c(c0289j2.c(), c0289j2.a(), c0289j2.b());
                    this.f8830j.e(c0289j2.c());
                }
            } else {
                this.f8825e = null;
            }
        }
        b bVar = this.f8830j;
        if (c0289j == null || bVar == null) {
            return;
        }
        AbstractC0299u.e().a(f8820k, "Removing Notification (id: " + c0289j.c() + ", workSpecId: " + nVar + ", notificationType: " + c0289j.a());
        bVar.e(c0289j.c());
    }

    @Override // U0.f
    public void e(w wVar, U0.b bVar) {
        if (bVar instanceof b.C0053b) {
            String str = wVar.f3458a;
            AbstractC0299u.e().a(f8820k, "Constraints unmet for WorkSpec " + str);
            this.f8822b.v(z.a(wVar), ((b.C0053b) bVar).a());
        }
    }

    void k(Intent intent) {
        AbstractC0299u.e().f(f8820k, "Stopping foreground service");
        b bVar = this.f8830j;
        if (bVar != null) {
            bVar.stop();
        }
    }

    void l() {
        this.f8830j = null;
        synchronized (this.f8824d) {
            try {
                Iterator it = this.f8828h.values().iterator();
                while (it.hasNext()) {
                    ((r0) it.next()).c((CancellationException) null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f8822b.n().m(this);
    }

    void m(Intent intent) {
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            j(intent);
            i(intent);
        } else if ("ACTION_NOTIFY".equals(action)) {
            i(intent);
        } else if ("ACTION_CANCEL_WORK".equals(action)) {
            h(intent);
        } else if ("ACTION_STOP_FOREGROUND".equals(action)) {
            k(intent);
        }
    }

    void n(int i5, int i6) {
        AbstractC0299u.e().f(f8820k, "Foreground service timed out, FGS type: " + i6);
        for (Map.Entry entry : this.f8826f.entrySet()) {
            if (((C0289j) entry.getValue()).a() == i6) {
                this.f8822b.v((n) entry.getKey(), -128);
            }
        }
        b bVar = this.f8830j;
        if (bVar != null) {
            bVar.stop();
        }
    }

    void o(b bVar) {
        if (this.f8830j != null) {
            AbstractC0299u.e().c(f8820k, "A callback already exists.");
        } else {
            this.f8830j = bVar;
        }
    }
}
