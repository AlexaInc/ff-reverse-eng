package com.google.firebase.analytics;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class b implements java.util.concurrent.Callable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.firebase.analytics.FirebaseAnalytics f21818a;

    b(com.google.firebase.analytics.FirebaseAnalytics firebaseAnalytics) {
        this.f21818a = firebaseAnalytics;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ java.lang.Object call() {
        com.google.android.gms.internal.measurement.zzff zzffVar;
        zzffVar = this.f21818a.zzb;
        return zzffVar.C();
    }
}
