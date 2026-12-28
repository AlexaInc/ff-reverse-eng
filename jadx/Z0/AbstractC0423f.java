package Z0;

import P0.C0283d;
import P0.N;
import Q0.InterfaceC0321v;
import android.os.Build;
import androidx.work.b;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Z0.f, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0423f {
    public static final void a(WorkDatabase workDatabase, androidx.work.a aVar, Q0.G g5) {
        int i5;
        Intrinsics.checkNotNullParameter(workDatabase, "workDatabase");
        Intrinsics.checkNotNullParameter(aVar, "configuration");
        Intrinsics.checkNotNullParameter(g5, "continuation");
        if (Build.VERSION.SDK_INT < 24) {
            return;
        }
        List q5 = CollectionsKt.q(new Q0.G[]{g5});
        int i6 = 0;
        while (!q5.isEmpty()) {
            Q0.G g6 = (Q0.G) CollectionsKt.B(q5);
            List g7 = g6.g();
            Intrinsics.checkNotNullExpressionValue(g7, "current.work");
            if (g.x.a(g7) && g7.isEmpty()) {
                i5 = 0;
            } else {
                Iterator it = g7.iterator();
                i5 = 0;
                while (it.hasNext()) {
                    if (((N) it.next()).d().f3467j.g() && (i5 = i5 + 1) < 0) {
                        CollectionsKt.t();
                    }
                }
            }
            i6 += i5;
            List f5 = g6.f();
            if (f5 != null) {
                q5.addAll(f5);
            }
        }
        if (i6 == 0) {
            return;
        }
        int w5 = workDatabase.K().w();
        int b5 = aVar.b();
        if (w5 + i6 <= b5) {
            return;
        }
        throw new IllegalArgumentException("Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: " + b5 + ";\nalready enqueued count: " + w5 + ";\ncurrent enqueue operation count: " + i6 + ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed.");
    }

    public static final Y0.w b(Y0.w wVar) {
        Intrinsics.checkNotNullParameter(wVar, "workSpec");
        C0283d c0283d = wVar.f3467j;
        String str = wVar.f3460c;
        if (Intrinsics.a(str, ConstraintTrackingWorker.class.getName()) || !(c0283d.h() || c0283d.k())) {
            return wVar;
        }
        androidx.work.b a5 = new b.a().c(wVar.f3462e).h("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", str).a();
        String name = ConstraintTrackingWorker.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "name");
        return Y0.w.e(wVar, null, null, name, null, a5, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, null, 16777195, null);
    }

    public static final Y0.w c(Y0.w wVar) {
        Intrinsics.checkNotNullParameter(wVar, "workSpec");
        boolean g5 = wVar.f3462e.g("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", String.class);
        boolean g6 = wVar.f3462e.g("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME", String.class);
        boolean g7 = wVar.f3462e.g("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME", String.class);
        if (g5 || !g6 || !g7) {
            return wVar;
        }
        return Y0.w.e(wVar, null, null, "androidx.work.multiprocess.RemoteListenableDelegatingWorker", null, new b.a().c(wVar.f3462e).h("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", wVar.f3460c).a(), null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, null, 16777195, null);
    }

    private static final boolean d(List list, String str) {
        Class<?> cls;
        try {
            cls = Class.forName(str);
        } catch (ClassNotFoundException unused) {
        }
        if (g.x.a(list) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (cls.isAssignableFrom(((InterfaceC0321v) it.next()).getClass())) {
                return true;
            }
        }
        return false;
    }

    public static final Y0.w e(List list, Y0.w wVar) {
        Intrinsics.checkNotNullParameter(list, "schedulers");
        Intrinsics.checkNotNullParameter(wVar, "workSpec");
        Y0.w c5 = c(wVar);
        int i5 = Build.VERSION.SDK_INT;
        return (23 > i5 || i5 >= 26) ? (i5 > 22 || !d(list, "androidx.work.impl.background.gcm.GcmScheduler")) ? c5 : b(c5) : b(c5);
    }
}
