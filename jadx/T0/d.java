package T0;

import P0.AbstractC0299u;
import android.app.job.JobScheduler;
import android.content.Context;
import android.os.Build;
import androidx.work.impl.WorkDatabase;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    private static final String f2483a;

    static {
        String i5 = AbstractC0299u.i("SystemJobScheduler");
        Intrinsics.checkNotNullExpressionValue(i5, "tagWithPrefix(\"SystemJobScheduler\")");
        f2483a = i5;
    }

    public static final String a(Context context, WorkDatabase workDatabase, androidx.work.a aVar) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workDatabase, "workDatabase");
        Intrinsics.checkNotNullParameter(aVar, "configuration");
        int i5 = Build.VERSION.SDK_INT;
        int i6 = i5 >= 31 ? 150 : 100;
        int size = workDatabase.K().j().size();
        String str2 = "<faulty JobScheduler failed to getPendingJobs>";
        if (i5 >= 34) {
            JobScheduler c5 = c(context);
            List b5 = b(c5);
            if (b5 != null) {
                List g5 = s.g(context, c5);
                int size2 = g5 != null ? b5.size() - g5.size() : 0;
                String str3 = null;
                if (size2 == 0) {
                    str = null;
                } else {
                    str = size2 + " of which are not owned by WorkManager";
                }
                Object systemService = context.getSystemService("jobscheduler");
                Intrinsics.d(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
                List g6 = s.g(context, (JobScheduler) systemService);
                int size3 = g6 != null ? g6.size() : 0;
                if (size3 != 0) {
                    str3 = size3 + " from WorkManager in the default namespace";
                }
                str2 = CollectionsKt.V(CollectionsKt.p(new String[]{b5.size() + " jobs in \"androidx.work.systemjobscheduler\" namespace", str, str3}), ",\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            }
        } else {
            List g7 = s.g(context, c(context));
            if (g7 != null) {
                str2 = g7.size() + " jobs from WorkManager";
            }
        }
        return "JobScheduler " + i6 + " job limit exceeded.\nIn JobScheduler there are " + str2 + ".\nThere are " + size + " jobs tracked by WorkManager's database;\nthe Configuration limit is " + aVar.h() + '.';
    }

    public static final List b(JobScheduler jobScheduler) {
        Intrinsics.checkNotNullParameter(jobScheduler, "<this>");
        try {
            return a.f2481a.a(jobScheduler);
        } catch (Throwable th) {
            AbstractC0299u.e().d(f2483a, "getAllPendingJobs() is not reliable on this device.", th);
            return null;
        }
    }

    public static final JobScheduler c(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Object systemService = context.getSystemService("jobscheduler");
        Intrinsics.d(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
        JobScheduler jobScheduler = (JobScheduler) systemService;
        return Build.VERSION.SDK_INT >= 34 ? c.f2482a.a(jobScheduler) : jobScheduler;
    }
}
