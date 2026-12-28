package androidx.work.impl;

import P0.AbstractC0299u;
import P0.InterfaceC0281b;
import Q0.C0319t;
import Q0.InterfaceC0306f;
import Q0.InterfaceC0321v;
import T0.s;
import Y0.n;
import Y0.w;
import Y0.x;
import Z0.z;
import android.content.Context;
import android.os.Build;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f8750a = AbstractC0299u.i("Schedulers");

    public static /* synthetic */ void b(List list, n nVar, androidx.work.a aVar, WorkDatabase workDatabase) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((InterfaceC0321v) it.next()).c(nVar.b());
        }
        f(aVar, workDatabase, list);
    }

    static InterfaceC0321v c(Context context, WorkDatabase workDatabase, androidx.work.a aVar) {
        if (Build.VERSION.SDK_INT >= 23) {
            s sVar = new s(context, workDatabase, aVar);
            z.c(context, SystemJobService.class, true);
            AbstractC0299u.e().a(f8750a, "Created SystemJobScheduler and enabled SystemJobService");
            return sVar;
        }
        InterfaceC0321v g5 = g(context, aVar.a());
        if (g5 != null) {
            return g5;
        }
        androidx.work.impl.background.systemalarm.f fVar = new androidx.work.impl.background.systemalarm.f(context);
        z.c(context, SystemAlarmService.class, true);
        AbstractC0299u.e().a(f8750a, "Created SystemAlarmScheduler");
        return fVar;
    }

    private static void d(x xVar, InterfaceC0281b interfaceC0281b, List list) {
        if (list.size() > 0) {
            long a5 = interfaceC0281b.a();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                xVar.d(((w) it.next()).f3458a, a5);
            }
        }
    }

    public static void e(final List list, C0319t c0319t, final Executor executor, final WorkDatabase workDatabase, final androidx.work.a aVar) {
        c0319t.e(new InterfaceC0306f() { // from class: Q0.w
            @Override // Q0.InterfaceC0306f
            public final void a(Y0.n nVar, boolean z5) {
                executor.execute(new Runnable() { // from class: Q0.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        androidx.work.impl.a.b(r1, nVar, r3, r4);
                    }
                });
            }
        });
    }

    public static void f(androidx.work.a aVar, WorkDatabase workDatabase, List list) {
        List list2;
        if (list == null || list.size() == 0) {
            return;
        }
        x K5 = workDatabase.K();
        workDatabase.e();
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                list2 = K5.p();
                d(K5, aVar.a(), list2);
            } else {
                list2 = null;
            }
            List h5 = K5.h(aVar.h());
            d(K5, aVar.a(), h5);
            if (list2 != null) {
                h5.addAll(list2);
            }
            List y5 = K5.y(200);
            workDatabase.D();
            workDatabase.i();
            if (h5.size() > 0) {
                w[] wVarArr = (w[]) h5.toArray(new w[h5.size()]);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    InterfaceC0321v interfaceC0321v = (InterfaceC0321v) it.next();
                    if (interfaceC0321v.b()) {
                        interfaceC0321v.d(wVarArr);
                    }
                }
            }
            if (y5.size() > 0) {
                w[] wVarArr2 = (w[]) y5.toArray(new w[y5.size()]);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    InterfaceC0321v interfaceC0321v2 = (InterfaceC0321v) it2.next();
                    if (!interfaceC0321v2.b()) {
                        interfaceC0321v2.d(wVarArr2);
                    }
                }
            }
        } catch (Throwable th) {
            workDatabase.i();
            throw th;
        }
    }

    private static InterfaceC0321v g(Context context, InterfaceC0281b interfaceC0281b) {
        try {
            InterfaceC0321v interfaceC0321v = (InterfaceC0321v) Class.forName("androidx.work.impl.background.gcm.GcmScheduler").getConstructor(Context.class, InterfaceC0281b.class).newInstance(context, interfaceC0281b);
            AbstractC0299u.e().a(f8750a, "Created androidx.work.impl.background.gcm.GcmScheduler");
            return interfaceC0321v;
        } catch (Throwable th) {
            AbstractC0299u.e().b(f8750a, "Unable to create GCM Scheduler", th);
            return null;
        }
    }
}
