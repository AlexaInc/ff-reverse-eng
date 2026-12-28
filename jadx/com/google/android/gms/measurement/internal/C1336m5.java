package com.google.android.gms.measurement.internal;

import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.internal.measurement.zzff;
import com.google.android.gms.measurement.internal.C1336m5;
import j$.util.Objects;
import z3.AbstractC2546k;

/* renamed from: com.google.android.gms.measurement.internal.m5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1336m5 {

    /* renamed from: a, reason: collision with root package name */
    private final Context f16436a;

    public C1336m5(Context context) {
        AbstractC2546k.l(context);
        this.f16436a = context;
    }

    public static /* synthetic */ void c(C1336m5 c1336m5, JobParameters jobParameters) {
        Log.v("FA", "[sgtm] AppMeasurementJobService processed last Scion upload request.");
        ((r4.k0) c1336m5.f16436a).c(jobParameters, false);
    }

    public static /* synthetic */ void d(C1336m5 c1336m5, C1381t2 c1381t2, JobParameters jobParameters) {
        c1381t2.v().a("AppMeasurementJobService processed last upload request.");
        ((r4.k0) c1336m5.f16436a).c(jobParameters, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void e(C1336m5 c1336m5, int i5, C1381t2 c1381t2, Intent intent) {
        Context context = c1336m5.f16436a;
        r4.k0 k0Var = (r4.k0) context;
        if (k0Var.a(i5)) {
            c1381t2.v().b("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i5));
            X2.J(context, null, null).b().v().a("Completed wakeful intent.");
            k0Var.b(intent);
        }
    }

    public static final void i(Intent intent) {
        if (intent == null) {
            Log.e("FA", "onRebind called with null intent");
        } else {
            Log.v("FA", "onRebind called. action: ".concat(String.valueOf(intent.getAction())));
        }
    }

    public static final boolean j(Intent intent) {
        if (intent == null) {
            Log.e("FA", "onUnbind called with null intent");
            return true;
        }
        Log.v("FA", "onUnbind called for intent. action: ".concat(String.valueOf(intent.getAction())));
        return true;
    }

    private final void k(W5 w5, Runnable runnable) {
        w5.f().A(new RunnableC1329l5(this, w5, runnable));
    }

    public final int a(final Intent intent, int i5, final int i6) {
        if (intent == null) {
            Log.w("FA", "AppMeasurementService started with null intent");
            return 2;
        }
        Context context = this.f16436a;
        X2 J5 = X2.J(context, null, null);
        final C1381t2 b5 = J5.b();
        String action = intent.getAction();
        J5.a();
        b5.v().c("Local AppMeasurementService called. startId, action", Integer.valueOf(i6), action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            k(W5.S0(context), new Runnable() { // from class: r4.i0
                @Override // java.lang.Runnable
                public final void run() {
                    C1336m5.e(C1336m5.this, i6, b5, intent);
                }
            });
        }
        return 2;
    }

    public final IBinder b(Intent intent) {
        if (intent == null) {
            Log.e("FA", "onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new BinderC1382t3(W5.S0(this.f16436a), null);
        }
        Log.w("FA", "onBind received unknown action: ".concat(String.valueOf(action)));
        return null;
    }

    public final void f() {
        Log.v("FA", this.f16436a.getClass().getSimpleName().concat(" is starting up."));
    }

    public final void g() {
        Log.v("FA", this.f16436a.getClass().getSimpleName().concat(" is shutting down."));
    }

    public final boolean h(final JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("action");
        Log.v("FA", "onStartJob received action: ".concat(String.valueOf(string)));
        if (Objects.equals(string, "com.google.android.gms.measurement.UPLOAD")) {
            String str = (String) AbstractC2546k.l(string);
            W5 S02 = W5.S0(this.f16436a);
            final C1381t2 b5 = S02.b();
            S02.a();
            b5.v().b("Local AppMeasurementJobService called. action", str);
            k(S02, new Runnable() { // from class: r4.j0
                @Override // java.lang.Runnable
                public final void run() {
                    C1336m5.d(C1336m5.this, b5, jobParameters);
                }
            });
        }
        if (!Objects.equals(string, "com.google.android.gms.measurement.SCION_UPLOAD")) {
            return true;
        }
        zzff z5 = zzff.z(this.f16436a, null, null, null, null);
        if (!((Boolean) AbstractC1298h2.f16242U0.a(null)).booleanValue()) {
            return true;
        }
        z5.d(new Runnable() { // from class: r4.h0
            @Override // java.lang.Runnable
            public final void run() {
                C1336m5.c(C1336m5.this, jobParameters);
            }
        });
        return true;
    }
}
