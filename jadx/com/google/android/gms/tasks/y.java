package com.google.android.gms.tasks;

import v4.InterfaceC2429c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class y implements InterfaceC2429c {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f16852a;

    y(TaskCompletionSource taskCompletionSource) {
        this.f16852a = taskCompletionSource;
    }

    @Override // v4.InterfaceC2429c
    public final void onCanceled() {
        C c5;
        c5 = this.f16852a.f16800a;
        c5.c();
    }
}
