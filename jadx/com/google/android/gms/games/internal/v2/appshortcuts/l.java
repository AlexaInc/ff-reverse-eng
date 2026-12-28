package com.google.android.gms.games.internal.v2.appshortcuts;

import android.content.Intent;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class l extends m {
    l(n nVar, TaskCompletionSource taskCompletionSource) {
        super(taskCompletionSource);
    }

    @Override // com.google.android.gms.games.internal.v2.appshortcuts.m, X3.t
    public final void Y0(Intent intent) {
        if (intent == null) {
            o(new Status(17));
        } else {
            this.f13599g.e(intent);
        }
    }
}
