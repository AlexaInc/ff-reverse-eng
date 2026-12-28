package androidx.work.impl.background.systemjob;

import P0.AbstractC0299u;
import Q0.A;
import Q0.AbstractC0325z;
import Q0.C0319t;
import Q0.C0324y;
import Q0.InterfaceC0306f;
import Q0.M;
import Q0.O;
import Q0.S;
import Y0.n;
import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.net.Network;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.PersistableBundle;
import androidx.work.WorkerParameters;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class SystemJobService extends JobService implements InterfaceC0306f {

    /* renamed from: e, reason: collision with root package name */
    private static final String f8808e = AbstractC0299u.i("SystemJobService");

    /* renamed from: a, reason: collision with root package name */
    private S f8809a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f8810b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private final A f8811c = AbstractC0325z.c(false);

    /* renamed from: d, reason: collision with root package name */
    private M f8812d;

    static class a {
        static String[] a(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentAuthorities();
        }

        static Uri[] b(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentUris();
        }
    }

    static class b {
        static Network a(JobParameters jobParameters) {
            return jobParameters.getNetwork();
        }
    }

    static class c {
        static int a(JobParameters jobParameters) {
            return SystemJobService.c(jobParameters.getStopReason());
        }
    }

    private static void b(String str) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    static int c(int i5) {
        switch (i5) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return i5;
            default:
                return -512;
        }
    }

    private static n d(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new n(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // Q0.InterfaceC0306f
    public void a(n nVar, boolean z5) {
        b("onExecuted");
        AbstractC0299u.e().a(f8808e, nVar.b() + " executed on JobScheduler");
        JobParameters jobParameters = (JobParameters) this.f8810b.remove(nVar);
        this.f8811c.d(nVar);
        if (jobParameters != null) {
            jobFinished(jobParameters, z5);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            S l5 = S.l(getApplicationContext());
            this.f8809a = l5;
            C0319t n5 = l5.n();
            this.f8812d = new O(n5, this.f8809a.r());
            n5.e(this);
        } catch (IllegalStateException e5) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e5);
            }
            AbstractC0299u.e().k(f8808e, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        S s5 = this.f8809a;
        if (s5 != null) {
            s5.n().m(this);
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        WorkerParameters.a aVar;
        b("onStartJob");
        if (this.f8809a == null) {
            AbstractC0299u.e().a(f8808e, "WorkManager is not initialized; requesting retry.");
            jobFinished(jobParameters, true);
            return false;
        }
        n d5 = d(jobParameters);
        if (d5 == null) {
            AbstractC0299u.e().c(f8808e, "WorkSpec id not found!");
            return false;
        }
        if (this.f8810b.containsKey(d5)) {
            AbstractC0299u.e().a(f8808e, "Job is already being executed by SystemJobService: " + d5);
            return false;
        }
        AbstractC0299u.e().a(f8808e, "onStartJob for " + d5);
        this.f8810b.put(d5, jobParameters);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 24) {
            aVar = new WorkerParameters.a();
            if (a.b(jobParameters) != null) {
                aVar.f8688b = Arrays.asList(a.b(jobParameters));
            }
            if (a.a(jobParameters) != null) {
                aVar.f8687a = Arrays.asList(a.a(jobParameters));
            }
            if (i5 >= 28) {
                aVar.f8689c = b.a(jobParameters);
            }
        } else {
            aVar = null;
        }
        this.f8812d.d(this.f8811c.a(d5), aVar);
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        b("onStopJob");
        if (this.f8809a == null) {
            AbstractC0299u.e().a(f8808e, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        n d5 = d(jobParameters);
        if (d5 == null) {
            AbstractC0299u.e().c(f8808e, "WorkSpec id not found!");
            return false;
        }
        AbstractC0299u.e().a(f8808e, "onStopJob for " + d5);
        this.f8810b.remove(d5);
        C0324y d6 = this.f8811c.d(d5);
        if (d6 != null) {
            this.f8812d.e(d6, Build.VERSION.SDK_INT >= 31 ? c.a(jobParameters) : -512);
        }
        return !this.f8809a.n().j(d5.b());
    }
}
