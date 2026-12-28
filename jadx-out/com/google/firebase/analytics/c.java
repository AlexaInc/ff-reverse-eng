package com.google.firebase.analytics;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class c implements java.util.concurrent.Callable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.firebase.analytics.FirebaseAnalytics f21819a;

    c(com.google.firebase.analytics.FirebaseAnalytics firebaseAnalytics) {
        this.f21819a = firebaseAnalytics;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ java.lang.Object call() {
        com.google.android.gms.internal.measurement.zzff zzffVar;
        zzffVar = this.f21819a.zzb;
        return zzffVar.A();
    }
}
