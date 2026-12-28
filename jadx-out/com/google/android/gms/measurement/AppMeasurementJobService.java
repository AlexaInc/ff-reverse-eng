package com.google.android.gms.measurement;

@android.annotation.TargetApi(com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF)
/* loaded from: /home/user/ff_apk/classes.dex */
public final class AppMeasurementJobService extends android.app.job.JobService implements r4.k0 {

    /* renamed from: a, reason: collision with root package name */
    private com.google.android.gms.measurement.internal.C1696m5 f18779a;

    private final com.google.android.gms.measurement.internal.C1696m5 d() {
        if (this.f18779a == null) {
            this.f18779a = new com.google.android.gms.measurement.internal.C1696m5(this);
        }
        return this.f18779a;
    }

    @Override // r4.k0
    public final boolean a(int i9) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // r4.k0
    public final void b(android.content.Intent intent) {
    }

    @Override // r4.k0
    public final void c(android.app.job.JobParameters jobParameters, boolean z9) {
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
    public void onRebind(android.content.Intent intent) {
        d();
        com.google.android.gms.measurement.internal.C1696m5.i(intent);
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(android.app.job.JobParameters jobParameters) {
        d().h(jobParameters);
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(android.app.job.JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.Service
    public boolean onUnbind(android.content.Intent intent) {
        d();
        com.google.android.gms.measurement.internal.C1696m5.j(intent);
        return true;
    }
}
