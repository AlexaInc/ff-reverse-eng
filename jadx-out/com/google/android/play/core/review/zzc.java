package com.google.android.play.core.review;

/* loaded from: /home/user/ff_apk/classes.dex */
final class zzc extends android.os.ResultReceiver {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.tasks.TaskCompletionSource f21317a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzc(com.google.android.play.core.review.e eVar, android.os.Handler handler, com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource) {
        super(handler);
        this.f21317a = taskCompletionSource;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i9, android.os.Bundle bundle) {
        this.f21317a.e(null);
    }
}
