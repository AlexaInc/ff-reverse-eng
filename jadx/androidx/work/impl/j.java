package androidx.work.impl;

import F7.q;
import G7.k;
import O7.E;
import O7.H;
import O7.I;
import P0.F;
import Q0.C0319t;
import Q0.InterfaceC0321v;
import Q0.O;
import Q0.S;
import W0.o;
import a1.InterfaceExecutorC0433a;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class j {

    /* synthetic */ class a extends k implements q {

        /* renamed from: a, reason: collision with root package name */
        public static final a f8834a = new a();

        a() {
            super(6, j.class, "createSchedulers", "createSchedulers(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;)Ljava/util/List;", 1);
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final List invoke(Context context, androidx.work.a aVar, a1.c cVar, WorkDatabase workDatabase, o oVar, C0319t c0319t) {
            Intrinsics.checkNotNullParameter(context, "p0");
            Intrinsics.checkNotNullParameter(aVar, "p1");
            Intrinsics.checkNotNullParameter(cVar, "p2");
            Intrinsics.checkNotNullParameter(workDatabase, "p3");
            Intrinsics.checkNotNullParameter(oVar, "p4");
            Intrinsics.checkNotNullParameter(c0319t, "p5");
            return j.b(context, aVar, cVar, workDatabase, oVar, c0319t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List b(Context context, androidx.work.a aVar, a1.c cVar, WorkDatabase workDatabase, o oVar, C0319t c0319t) {
        InterfaceC0321v c5 = androidx.work.impl.a.c(context, workDatabase, aVar);
        Intrinsics.checkNotNullExpressionValue(c5, "createBestAvailableBackg…kDatabase, configuration)");
        return CollectionsKt.n(new InterfaceC0321v[]{c5, new R0.b(context, aVar, oVar, c0319t, new O(c0319t, cVar), cVar)});
    }

    public static final S c(Context context, androidx.work.a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aVar, "configuration");
        return e(context, aVar, null, null, null, null, null, 124, null);
    }

    public static final S d(Context context, androidx.work.a aVar, a1.c cVar, WorkDatabase workDatabase, o oVar, C0319t c0319t, q qVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aVar, "configuration");
        Intrinsics.checkNotNullParameter(cVar, "workTaskExecutor");
        Intrinsics.checkNotNullParameter(workDatabase, "workDatabase");
        Intrinsics.checkNotNullParameter(oVar, "trackers");
        Intrinsics.checkNotNullParameter(c0319t, "processor");
        Intrinsics.checkNotNullParameter(qVar, "schedulersCreator");
        return new S(context.getApplicationContext(), aVar, cVar, workDatabase, (List) qVar.invoke(context, aVar, cVar, workDatabase, oVar, c0319t), c0319t, oVar);
    }

    public static /* synthetic */ S e(Context context, androidx.work.a aVar, a1.c cVar, WorkDatabase workDatabase, o oVar, C0319t c0319t, q qVar, int i5, Object obj) {
        o oVar2;
        if ((i5 & 4) != 0) {
            cVar = new a1.d(aVar.m());
        }
        a1.c cVar2 = cVar;
        if ((i5 & 8) != 0) {
            WorkDatabase.a aVar2 = WorkDatabase.f8741p;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            InterfaceExecutorC0433a c5 = cVar2.c();
            Intrinsics.checkNotNullExpressionValue(c5, "workTaskExecutor.serialTaskExecutor");
            workDatabase = aVar2.b(applicationContext, c5, aVar.a(), context.getResources().getBoolean(F.f1814a));
        }
        if ((i5 & 16) != 0) {
            Context applicationContext2 = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "context.applicationContext");
            oVar2 = new o(applicationContext2, cVar2, null, null, null, null, 60, null);
        } else {
            oVar2 = oVar;
        }
        return d(context, aVar, cVar2, workDatabase, oVar2, (i5 & 32) != 0 ? new C0319t(context.getApplicationContext(), aVar, cVar2, workDatabase) : c0319t, (i5 & 64) != 0 ? a.f8834a : qVar);
    }

    public static final H f(a1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "taskExecutor");
        E a5 = cVar.a();
        Intrinsics.checkNotNullExpressionValue(a5, "taskExecutor.taskCoroutineDispatcher");
        return I.a(a5);
    }
}
