package T0;

import P0.AbstractC0299u;
import P0.D;
import P0.L;
import Q0.InterfaceC0321v;
import Y0.w;
import Y0.x;
import Y0.z;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class s implements InterfaceC0321v {

    /* renamed from: f, reason: collision with root package name */
    private static final String f2489f = AbstractC0299u.i("SystemJobScheduler");

    /* renamed from: a, reason: collision with root package name */
    private final Context f2490a;

    /* renamed from: b, reason: collision with root package name */
    private final JobScheduler f2491b;

    /* renamed from: c, reason: collision with root package name */
    private final q f2492c;

    /* renamed from: d, reason: collision with root package name */
    private final WorkDatabase f2493d;

    /* renamed from: e, reason: collision with root package name */
    private final androidx.work.a f2494e;

    public s(Context context, WorkDatabase workDatabase, androidx.work.a aVar) {
        this(context, workDatabase, aVar, d.c(context), new q(context, aVar.a(), aVar.s()));
    }

    public static void a(Context context) {
        if (Build.VERSION.SDK_INT >= 34) {
            d.c(context).cancelAll();
        }
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        List g5 = g(context, jobScheduler);
        if (g5 == null || g5.isEmpty()) {
            return;
        }
        Iterator it = g5.iterator();
        while (it.hasNext()) {
            e(jobScheduler, ((JobInfo) it.next()).getId());
        }
    }

    private static void e(JobScheduler jobScheduler, int i5) {
        try {
            jobScheduler.cancel(i5);
        } catch (Throwable th) {
            AbstractC0299u.e().d(f2489f, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i5)), th);
        }
    }

    private static List f(Context context, JobScheduler jobScheduler, String str) {
        List<JobInfo> g5 = g(context, jobScheduler);
        if (g5 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        for (JobInfo jobInfo : g5) {
            Y0.n h5 = h(jobInfo);
            if (h5 != null && str.equals(h5.b())) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    static List g(Context context, JobScheduler jobScheduler) {
        List<JobInfo> b5 = d.b(jobScheduler);
        if (b5 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(b5.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : b5) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    private static Y0.n h(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new Y0.n(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    public static boolean i(Context context, WorkDatabase workDatabase) {
        JobScheduler c5 = d.c(context);
        List<JobInfo> g5 = g(context, c5);
        List a5 = workDatabase.H().a();
        boolean z5 = false;
        HashSet hashSet = new HashSet(g5 != null ? g5.size() : 0);
        if (g5 != null && !g5.isEmpty()) {
            for (JobInfo jobInfo : g5) {
                Y0.n h5 = h(jobInfo);
                if (h5 != null) {
                    hashSet.add(h5.b());
                } else {
                    e(c5, jobInfo.getId());
                }
            }
        }
        Iterator it = a5.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (!hashSet.contains((String) it.next())) {
                AbstractC0299u.e().a(f2489f, "Reconciling jobs");
                z5 = true;
                break;
            }
        }
        if (!z5) {
            return z5;
        }
        workDatabase.e();
        try {
            x K5 = workDatabase.K();
            Iterator it2 = a5.iterator();
            while (it2.hasNext()) {
                K5.d((String) it2.next(), -1L);
            }
            workDatabase.D();
            workDatabase.i();
            return z5;
        } catch (Throwable th) {
            workDatabase.i();
            throw th;
        }
    }

    @Override // Q0.InterfaceC0321v
    public boolean b() {
        return true;
    }

    @Override // Q0.InterfaceC0321v
    public void c(String str) {
        List f5 = f(this.f2490a, this.f2491b, str);
        if (f5 == null || f5.isEmpty()) {
            return;
        }
        Iterator it = f5.iterator();
        while (it.hasNext()) {
            e(this.f2491b, ((Integer) it.next()).intValue());
        }
        this.f2493d.H().f(str);
    }

    @Override // Q0.InterfaceC0321v
    public void d(w... wVarArr) {
        List f5;
        Z0.m mVar = new Z0.m(this.f2493d);
        for (w wVar : wVarArr) {
            this.f2493d.e();
            try {
                w r5 = this.f2493d.K().r(wVar.f3458a);
                if (r5 == null) {
                    AbstractC0299u.e().k(f2489f, "Skipping scheduling " + wVar.f3458a + " because it's no longer in the DB");
                    this.f2493d.D();
                } else if (r5.f3459b != L.ENQUEUED) {
                    AbstractC0299u.e().k(f2489f, "Skipping scheduling " + wVar.f3458a + " because it is no longer enqueued");
                    this.f2493d.D();
                } else {
                    Y0.n a5 = z.a(wVar);
                    Y0.i d5 = this.f2493d.H().d(a5);
                    int e5 = d5 != null ? d5.f3433c : mVar.e(this.f2494e.i(), this.f2494e.g());
                    if (d5 == null) {
                        this.f2493d.H().c(Y0.m.a(a5, e5));
                    }
                    j(wVar, e5);
                    if (Build.VERSION.SDK_INT == 23 && (f5 = f(this.f2490a, this.f2491b, wVar.f3458a)) != null) {
                        int indexOf = f5.indexOf(Integer.valueOf(e5));
                        if (indexOf >= 0) {
                            f5.remove(indexOf);
                        }
                        j(wVar, !f5.isEmpty() ? ((Integer) f5.get(0)).intValue() : mVar.e(this.f2494e.i(), this.f2494e.g()));
                    }
                    this.f2493d.D();
                }
            } finally {
                this.f2493d.i();
            }
        }
    }

    public void j(w wVar, int i5) {
        JobInfo a5 = this.f2492c.a(wVar, i5);
        AbstractC0299u e5 = AbstractC0299u.e();
        String str = f2489f;
        e5.a(str, "Scheduling work ID " + wVar.f3458a + "Job ID " + i5);
        try {
            if (this.f2491b.schedule(a5) == 0) {
                AbstractC0299u.e().k(str, "Unable to schedule work ID " + wVar.f3458a);
                if (wVar.f3474q && wVar.f3475r == D.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    wVar.f3474q = false;
                    AbstractC0299u.e().a(str, String.format("Scheduling a non-expedited job (work ID %s)", wVar.f3458a));
                    j(wVar, i5);
                }
            }
        } catch (IllegalStateException e6) {
            String a6 = d.a(this.f2490a, this.f2493d, this.f2494e);
            AbstractC0299u.e().c(f2489f, a6);
            IllegalStateException illegalStateException = new IllegalStateException(a6, e6);
            V.a l5 = this.f2494e.l();
            if (l5 == null) {
                throw illegalStateException;
            }
            l5.accept(illegalStateException);
        } catch (Throwable th) {
            AbstractC0299u.e().d(f2489f, "Unable to schedule " + wVar, th);
        }
    }

    public s(Context context, WorkDatabase workDatabase, androidx.work.a aVar, JobScheduler jobScheduler, q qVar) {
        this.f2490a = context;
        this.f2491b = jobScheduler;
        this.f2492c = qVar;
        this.f2493d = workDatabase;
        this.f2494e = aVar;
    }
}
