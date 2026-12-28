package com.google.android.gms.games.internal.v2.appshortcuts;

/* loaded from: /home/user/ff_apk/classes.dex */
final class l extends com.google.android.gms.games.internal.v2.appshortcuts.m {
    l(com.google.android.gms.games.internal.v2.appshortcuts.n nVar, com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource) {
        super(taskCompletionSource);
    }

    @Override // com.google.android.gms.games.internal.v2.appshortcuts.m, X3.t
    public final void Y0(android.content.Intent intent) {
        if (intent == null) {
            o(new com.google.android.gms.common.api.Status(17));
        } else {
            this.f16682g.e(intent);
        }
    }
}
