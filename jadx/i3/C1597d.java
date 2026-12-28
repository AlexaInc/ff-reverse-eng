package i3;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import f3.AbstractC1483a;
import j3.InterfaceC1619d;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.zip.Adler32;
import m3.AbstractC2171a;

/* renamed from: i3.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C1597d implements x {

    /* renamed from: a, reason: collision with root package name */
    private final Context f19298a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC1619d f19299b;

    /* renamed from: c, reason: collision with root package name */
    private final f f19300c;

    public C1597d(Context context, InterfaceC1619d interfaceC1619d, f fVar) {
        this.f19298a = context;
        this.f19299b = interfaceC1619d;
        this.f19300c = fVar;
    }

    private boolean d(JobScheduler jobScheduler, int i5, int i6) {
        Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            JobInfo next = it.next();
            int i7 = next.getExtras().getInt("attemptNumber");
            if (next.getId() == i5) {
                if (i7 >= i6) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // i3.x
    public void a(b3.p pVar, int i5) {
        b(pVar, i5, false);
    }

    @Override // i3.x
    public void b(b3.p pVar, int i5, boolean z5) {
        ComponentName componentName = new ComponentName(this.f19298a, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.f19298a.getSystemService("jobscheduler");
        int c5 = c(pVar);
        if (!z5 && d(jobScheduler, c5, i5)) {
            AbstractC1483a.b("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", pVar);
            return;
        }
        long d02 = this.f19299b.d0(pVar);
        JobInfo.Builder c6 = this.f19300c.c(new JobInfo.Builder(c5, componentName), pVar.d(), d02, i5);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i5);
        persistableBundle.putString("backendName", pVar.b());
        persistableBundle.putInt("priority", AbstractC2171a.a(pVar.d()));
        if (pVar.c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(pVar.c(), 0));
        }
        c6.setExtras(persistableBundle);
        AbstractC1483a.c("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", pVar, Integer.valueOf(c5), Long.valueOf(this.f19300c.g(pVar.d(), d02, i5)), Long.valueOf(d02), Integer.valueOf(i5));
        jobScheduler.schedule(c6.build());
    }

    int c(b3.p pVar) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.f19298a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(pVar.b().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(AbstractC2171a.a(pVar.d())).array());
        if (pVar.c() != null) {
            adler32.update(pVar.c());
        }
        return (int) adler32.getValue();
    }
}
