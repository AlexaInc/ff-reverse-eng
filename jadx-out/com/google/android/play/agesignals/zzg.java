package com.google.android.play.agesignals;

/* loaded from: /home/user/ff_apk/classes.dex */
final class zzg extends android.os.ResultReceiver {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.tasks.TaskCompletionSource f21248a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzg(com.google.android.play.agesignals.p pVar, android.os.Handler handler, com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource) {
        super(handler);
        this.f21248a = taskCompletionSource;
        j$.util.Objects.requireNonNull(pVar);
    }

    @Override // android.os.ResultReceiver
    protected final void onReceiveResult(int i9, android.os.Bundle bundle) {
        if (i9 == 1) {
            this.f21248a.e(com.google.android.play.agesignals.p.e(1));
        } else {
            this.f21248a.e(com.google.android.play.agesignals.p.e(2));
        }
    }
}
