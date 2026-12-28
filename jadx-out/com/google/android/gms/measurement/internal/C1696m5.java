package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.m5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1696m5 {

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f19519a;

    public C1696m5(android.content.Context context) {
        z3.AbstractC3519k.l(context);
        this.f19519a = context;
    }

    public static /* synthetic */ void c(com.google.android.gms.measurement.internal.C1696m5 c1696m5, android.app.job.JobParameters jobParameters) {
        android.util.Log.v("FA", "[sgtm] AppMeasurementJobService processed last Scion upload request.");
        ((r4.k0) c1696m5.f19519a).c(jobParameters, false);
    }

    public static /* synthetic */ void d(com.google.android.gms.measurement.internal.C1696m5 c1696m5, com.google.android.gms.measurement.internal.C1741t2 c1741t2, android.app.job.JobParameters jobParameters) {
        c1741t2.v().a("AppMeasurementJobService processed last upload request.");
        ((r4.k0) c1696m5.f19519a).c(jobParameters, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void e(com.google.android.gms.measurement.internal.C1696m5 c1696m5, int i9, com.google.android.gms.measurement.internal.C1741t2 c1741t2, android.content.Intent intent) {
        android.content.Context context = c1696m5.f19519a;
        r4.k0 k0Var = (r4.k0) context;
        if (k0Var.a(i9)) {
            c1741t2.v().b("Local AppMeasurementService processed last upload request. StartId", java.lang.Integer.valueOf(i9));
            com.google.android.gms.measurement.internal.X2.J(context, null, null).b().v().a("Completed wakeful intent.");
            k0Var.b(intent);
        }
    }

    public static final void i(android.content.Intent intent) {
        if (intent == null) {
            android.util.Log.e("FA", "onRebind called with null intent");
        } else {
            android.util.Log.v("FA", "onRebind called. action: ".concat(java.lang.String.valueOf(intent.getAction())));
        }
    }

    public static final boolean j(android.content.Intent intent) {
        if (intent == null) {
            android.util.Log.e("FA", "onUnbind called with null intent");
            return true;
        }
        android.util.Log.v("FA", "onUnbind called for intent. action: ".concat(java.lang.String.valueOf(intent.getAction())));
        return true;
    }

    private final void k(com.google.android.gms.measurement.internal.W5 w52, java.lang.Runnable runnable) {
        w52.f().A(new com.google.android.gms.measurement.internal.RunnableC1689l5(this, w52, runnable));
    }

    public final int a(final android.content.Intent intent, int i9, final int i10) {
        if (intent == null) {
            android.util.Log.w("FA", "AppMeasurementService started with null intent");
            return 2;
        }
        android.content.Context context = this.f19519a;
        com.google.android.gms.measurement.internal.X2 J9 = com.google.android.gms.measurement.internal.X2.J(context, null, null);
        final com.google.android.gms.measurement.internal.C1741t2 b9 = J9.b();
        java.lang.String action = intent.getAction();
        J9.a();
        b9.v().c("Local AppMeasurementService called. startId, action", java.lang.Integer.valueOf(i10), action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            k(com.google.android.gms.measurement.internal.W5.S0(context), new java.lang.Runnable() { // from class: r4.i0
                @Override // java.lang.Runnable
                public final void run() {
                    com.google.android.gms.measurement.internal.C1696m5.e(com.google.android.gms.measurement.internal.C1696m5.this, i10, b9, intent);
                }
            });
        }
        return 2;
    }

    public final android.os.IBinder b(android.content.Intent intent) {
        if (intent == null) {
            android.util.Log.e("FA", "onBind called with null intent");
            return null;
        }
        java.lang.String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new com.google.android.gms.measurement.internal.BinderC1742t3(com.google.android.gms.measurement.internal.W5.S0(this.f19519a), null);
        }
        android.util.Log.w("FA", "onBind received unknown action: ".concat(java.lang.String.valueOf(action)));
        return null;
    }

    public final void f() {
        android.util.Log.v("FA", this.f19519a.getClass().getSimpleName().concat(" is starting up."));
    }

    public final void g() {
        android.util.Log.v("FA", this.f19519a.getClass().getSimpleName().concat(" is shutting down."));
    }

    public final boolean h(final android.app.job.JobParameters jobParameters) {
        java.lang.String string = jobParameters.getExtras().getString("action");
        android.util.Log.v("FA", "onStartJob received action: ".concat(java.lang.String.valueOf(string)));
        if (j$.util.Objects.equals(string, "com.google.android.gms.measurement.UPLOAD")) {
            java.lang.String str = (java.lang.String) z3.AbstractC3519k.l(string);
            com.google.android.gms.measurement.internal.W5 S02 = com.google.android.gms.measurement.internal.W5.S0(this.f19519a);
            final com.google.android.gms.measurement.internal.C1741t2 b9 = S02.b();
            S02.a();
            b9.v().b("Local AppMeasurementJobService called. action", str);
            k(S02, new java.lang.Runnable() { // from class: r4.j0
                @Override // java.lang.Runnable
                public final void run() {
                    com.google.android.gms.measurement.internal.C1696m5.d(com.google.android.gms.measurement.internal.C1696m5.this, b9, jobParameters);
                }
            });
        }
        if (!j$.util.Objects.equals(string, "com.google.android.gms.measurement.SCION_UPLOAD")) {
            return true;
        }
        com.google.android.gms.internal.measurement.zzff z9 = com.google.android.gms.internal.measurement.zzff.z(this.f19519a, null, null, null, null);
        if (!((java.lang.Boolean) com.google.android.gms.measurement.internal.AbstractC1658h2.f19325U0.a(null)).booleanValue()) {
            return true;
        }
        z9.d(new java.lang.Runnable() { // from class: r4.h0
            @Override // java.lang.Runnable
            public final void run() {
                com.google.android.gms.measurement.internal.C1696m5.c(com.google.android.gms.measurement.internal.C1696m5.this, jobParameters);
            }
        });
        return true;
    }
}
