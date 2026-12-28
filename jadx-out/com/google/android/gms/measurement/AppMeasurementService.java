package com.google.android.gms.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AppMeasurementService extends android.app.Service implements r4.k0 {

    /* renamed from: a, reason: collision with root package name */
    private com.google.android.gms.measurement.internal.C1696m5 f18781a;

    private final com.google.android.gms.measurement.internal.C1696m5 d() {
        if (this.f18781a == null) {
            this.f18781a = new com.google.android.gms.measurement.internal.C1696m5(this);
        }
        return this.f18781a;
    }

    @Override // r4.k0
    public final boolean a(int i9) {
        return stopSelfResult(i9);
    }

    @Override // r4.k0
    public final void b(android.content.Intent intent) {
        r0.AbstractC3151a.b(intent);
    }

    @Override // r4.k0
    public final void c(android.app.job.JobParameters jobParameters, boolean z9) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // android.app.Service
    public android.os.IBinder onBind(android.content.Intent intent) {
        return d().b(intent);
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

    @Override // android.app.Service
    public int onStartCommand(android.content.Intent intent, int i9, int i10) {
        d().a(intent, i9, i10);
        return 2;
    }

    @Override // android.app.Service
    public boolean onUnbind(android.content.Intent intent) {
        d();
        com.google.android.gms.measurement.internal.C1696m5.j(intent);
        return true;
    }
}
