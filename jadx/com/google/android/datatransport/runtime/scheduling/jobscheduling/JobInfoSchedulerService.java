package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import b3.p;
import b3.u;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import m3.AbstractC2171a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class JobInfoSchedulerService extends JobService {
    @Override // android.app.job.JobService
    public boolean onStartJob(final JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i5 = jobParameters.getExtras().getInt("priority");
        int i6 = jobParameters.getExtras().getInt("attemptNumber");
        u.f(getApplicationContext());
        p.a d5 = p.a().b(string).d(AbstractC2171a.b(i5));
        if (string2 != null) {
            d5.c(Base64.decode(string2, 0));
        }
        u.c().e().m(d5.a(), i6, new Runnable() { // from class: i3.e
            @Override // java.lang.Runnable
            public final void run() {
                JobInfoSchedulerService.this.jobFinished(jobParameters, false);
            }
        });
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
