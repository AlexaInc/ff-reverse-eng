package com.google.android.play.core.review;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class zzc extends ResultReceiver {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f18234a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzc(e eVar, Handler handler, TaskCompletionSource taskCompletionSource) {
        super(handler);
        this.f18234a = taskCompletionSource;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i5, Bundle bundle) {
        this.f18234a.e(null);
    }
}
