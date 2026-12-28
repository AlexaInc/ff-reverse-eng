package com.google.android.gms.games.internal.v2.resolution;

/* loaded from: /home/user/ff_apk/classes.dex */
final class zza extends android.os.ResultReceiver {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.tasks.TaskCompletionSource f16702a;

    public zza() {
        super(new h4.A0(android.os.Looper.getMainLooper()));
        this.f16702a = new com.google.android.gms.tasks.TaskCompletionSource();
    }

    public final com.google.android.gms.tasks.Task i() {
        return this.f16702a.a();
    }

    @Override // android.os.ResultReceiver
    protected final void onReceiveResult(int i9, android.os.Bundle bundle) {
        android.content.Intent intent;
        super.onReceiveResult(i9, bundle);
        boolean z9 = i9 == -1;
        if (bundle == null) {
            intent = new android.content.Intent();
        } else {
            intent = (android.content.Intent) bundle.getParcelable("resultData");
            if (intent == null) {
                intent = new android.content.Intent();
            }
        }
        this.f16702a.e(z9 ? com.google.android.gms.games.internal.v2.resolution.b.c(intent) : com.google.android.gms.games.internal.v2.resolution.b.b(intent));
    }
}
