package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import com.google.android.gms.measurement.internal.C1336m5;
import r0.AbstractC2303a;
import r4.k0;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AppMeasurementService extends Service implements k0 {

    /* renamed from: a, reason: collision with root package name */
    private C1336m5 f15698a;

    private final C1336m5 d() {
        if (this.f15698a == null) {
            this.f15698a = new C1336m5(this);
        }
        return this.f15698a;
    }

    @Override // r4.k0
    public final boolean a(int i5) {
        return stopSelfResult(i5);
    }

    @Override // r4.k0
    public final void b(Intent intent) {
        AbstractC2303a.b(intent);
    }

    @Override // r4.k0
    public final void c(JobParameters jobParameters, boolean z5) {
        throw new UnsupportedOperationException();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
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
    public void onRebind(Intent intent) {
        d();
        C1336m5.i(intent);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i5, int i6) {
        d().a(intent, i5, i6);
        return 2;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        d();
        C1336m5.j(intent);
        return true;
    }
}
