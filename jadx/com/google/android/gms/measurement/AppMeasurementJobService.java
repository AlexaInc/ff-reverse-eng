package com.google.android.gms.measurement;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import com.FF.voiceengine.FFVoiceConst;
import com.google.android.gms.measurement.internal.C1336m5;
import r4.k0;

@TargetApi(FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF)
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AppMeasurementJobService extends JobService implements k0 {

    /* renamed from: a, reason: collision with root package name */
    private C1336m5 f15696a;

    private final C1336m5 d() {
        if (this.f15696a == null) {
            this.f15696a = new C1336m5(this);
        }
        return this.f15696a;
    }

    @Override // r4.k0
    public final boolean a(int i5) {
        throw new UnsupportedOperationException();
    }

    @Override // r4.k0
    public final void b(Intent intent) {
    }

    @Override // r4.k0
    public final void c(JobParameters jobParameters, boolean z5) {
        jobFinished(jobParameters, false);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        d().f();
    }

    @Override // android.app.Service
    public void onDestroy() {
        d().g();
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        d();
        C1336m5.i(intent);
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        d().h(jobParameters);
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        d();
        C1336m5.j(intent);
        return true;
    }
}
