package com.google.android.gms.games.internal.v2.resolution;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.ResultReceiver;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import h4.A0;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class zza extends ResultReceiver {

    /* renamed from: a, reason: collision with root package name */
    private final TaskCompletionSource f13619a;

    public zza() {
        super(new A0(Looper.getMainLooper()));
        this.f13619a = new TaskCompletionSource();
    }

    public final Task i() {
        return this.f13619a.a();
    }

    @Override // android.os.ResultReceiver
    protected final void onReceiveResult(int i5, Bundle bundle) {
        Intent intent;
        super.onReceiveResult(i5, bundle);
        boolean z5 = i5 == -1;
        if (bundle == null) {
            intent = new Intent();
        } else {
            intent = (Intent) bundle.getParcelable("resultData");
            if (intent == null) {
                intent = new Intent();
            }
        }
        this.f13619a.e(z5 ? b.c(intent) : b.b(intent));
    }
}
