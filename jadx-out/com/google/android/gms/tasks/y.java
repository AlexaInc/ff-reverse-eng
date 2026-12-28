package com.google.android.gms.tasks;

/* loaded from: /home/user/ff_apk/classes.dex */
final class y implements v4.InterfaceC3341c {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.tasks.TaskCompletionSource f19935a;

    y(com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource) {
        this.f19935a = taskCompletionSource;
    }

    @Override // v4.InterfaceC3341c
    public final void onCanceled() {
        com.google.android.gms.tasks.C c9;
        c9 = this.f19935a.f19883a;
        c9.c();
    }
}
