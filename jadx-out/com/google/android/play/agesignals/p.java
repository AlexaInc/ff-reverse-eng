package com.google.android.play.agesignals;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class p {

    /* renamed from: d, reason: collision with root package name */
    private static final m4.C2937d f21228d = new m4.C2937d("AgeSignalsService");

    /* renamed from: a, reason: collision with root package name */
    private final android.os.Handler f21229a = new android.os.Handler(android.os.Looper.getMainLooper());

    /* renamed from: b, reason: collision with root package name */
    private final android.content.Context f21230b;

    /* renamed from: c, reason: collision with root package name */
    final m4.o f21231c;

    /* JADX WARN: Type inference failed for: r6v0, types: [com.google.android.play.agesignals.k] */
    public p(android.content.Context context) {
        this.f21230b = context;
        if (m4.r.a(context)) {
            this.f21231c = new m4.o(context, f21228d, "AgeSignalsService", com.google.android.play.agesignals.h.f21213a, new java.lang.Object() { // from class: com.google.android.play.agesignals.k
            }, null);
        } else {
            this.f21231c = null;
        }
    }

    static /* bridge */ /* synthetic */ android.os.Bundle b() {
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putInt("playcore.version.code", 4);
        return bundle;
    }

    static /* bridge */ /* synthetic */ com.google.android.play.agesignals.b e(int i9) {
        com.google.android.play.agesignals.b.a b9 = com.google.android.play.agesignals.b.b();
        b9.b(java.lang.Integer.valueOf(i9));
        return b9.a();
    }

    static /* bridge */ /* synthetic */ void g(com.google.android.play.agesignals.p pVar, android.app.PendingIntent pendingIntent, android.app.Activity activity, com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource) {
        android.content.Intent intent = new android.content.Intent(activity, (java.lang.Class<?>) com.google.android.play.agesignals.AgeSharingConsentWrapperActivity.class);
        intent.putExtra("confirmation_intent", pendingIntent);
        intent.putExtra("result_receiver", new com.google.android.play.agesignals.zzg(pVar, pVar.f21229a, taskCompletionSource));
        activity.startActivity(intent);
    }

    private static com.google.android.gms.tasks.Task h(int i9) {
        f21228d.a("onError(%d)", java.lang.Integer.valueOf(i9));
        return com.google.android.gms.tasks.AbstractC1789c.e(new com.google.android.play.agesignals.c(i9));
    }

    private final boolean i() {
        try {
            return ((long) this.f21230b.getPackageManager().getPackageInfo(com.google.android.gms.common.GoogleApiAvailabilityLight.GOOGLE_PLAY_STORE_PACKAGE, 0).versionCode) >= 85222500;
        } catch (android.content.pm.PackageManager.NameNotFoundException e9) {
            f21228d.b(e9, "Phonesky not found.", new java.lang.Object[0]);
            return false;
        }
    }

    public final com.google.android.gms.tasks.Task c(com.google.android.play.agesignals.f fVar) {
        m4.o oVar = this.f21231c;
        if (oVar == null) {
            return h(-2);
        }
        if (!i()) {
            return h(-6);
        }
        com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource = new com.google.android.gms.tasks.TaskCompletionSource();
        oVar.t(new com.google.android.play.agesignals.l(this, taskCompletionSource, taskCompletionSource, fVar), taskCompletionSource);
        return taskCompletionSource.a();
    }

    public final com.google.android.gms.tasks.Task d(com.google.android.play.agesignals.a aVar) {
        m4.o oVar = this.f21231c;
        if (oVar == null) {
            return h(-2);
        }
        if (!i()) {
            return h(-6);
        }
        com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource = new com.google.android.gms.tasks.TaskCompletionSource();
        oVar.t(new com.google.android.play.agesignals.m(this, taskCompletionSource, taskCompletionSource, aVar), taskCompletionSource);
        return taskCompletionSource.a();
    }
}
