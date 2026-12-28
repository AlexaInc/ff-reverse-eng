package com.google.android.play.agesignals;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class zzg extends ResultReceiver {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f18165a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzg(p pVar, Handler handler, TaskCompletionSource taskCompletionSource) {
        super(handler);
        this.f18165a = taskCompletionSource;
        Objects.requireNonNull(pVar);
    }

    @Override // android.os.ResultReceiver
    protected final void onReceiveResult(int i5, Bundle bundle) {
        if (i5 == 1) {
            this.f18165a.e(p.e(1));
        } else {
            this.f18165a.e(p.e(2));
        }
    }
}
