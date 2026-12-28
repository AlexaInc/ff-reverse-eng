package com.google.android.gms.games.internal.v2.appshortcuts;

import X3.s;
import android.content.Intent;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import z3.AbstractC2536a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class m extends s {

    /* renamed from: g, reason: collision with root package name */
    protected final TaskCompletionSource f13599g;

    m(TaskCompletionSource taskCompletionSource) {
        this.f13599g = taskCompletionSource;
    }

    public void Y0(Intent intent) {
        o(new Status(10));
    }

    @Override // X3.t
    public final void o(Status status) {
        this.f13599g.d(AbstractC2536a.a(status));
    }

    public void z1(zzh zzhVar) {
        o(new Status(10));
    }
}
